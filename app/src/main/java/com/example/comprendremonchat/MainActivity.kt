package com.laurena.comprendremonchat

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Feedback
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.core.content.FileProvider
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.util.Locale

private val Context.dataStore by preferencesDataStore(name = "comprendre_mon_chat_state")

sealed interface AppScreen {
    data object Accueil : AppScreen
    data object Onboarding : AppScreen
    data object Questionnaire : AppScreen
    data object Chargement : AppScreen
    data object Resultat : AppScreen
    data object Dictionnaire : AppScreen
    data class DictionnaireDetail(val ficheId: String) : AppScreen
    data object Alimentation : AppScreen
    data object Feedback : AppScreen
    data object Historique : AppScreen
    data class HistoriqueAnimal(val cle: String) : AppScreen
    data class HistoriqueDetail(val bilanId: String) : AppScreen
    data class Comparaison(val idAvant: String, val idApres: String) : AppScreen
    data object Parametres : AppScreen
}

fun AppScreen.toStorageValue(): String = when (this) {
    AppScreen.Accueil -> "accueil"
    AppScreen.Onboarding -> "accueil"
    AppScreen.Questionnaire -> "questionnaire"
    AppScreen.Chargement -> "questionnaire"
    AppScreen.Resultat -> "resultat"
    AppScreen.Dictionnaire -> "dictionnaire"
    is AppScreen.DictionnaireDetail -> "dictionnaire_detail:${this.ficheId}"
    AppScreen.Alimentation -> "alimentation"
    AppScreen.Feedback -> "accueil"
    AppScreen.Historique -> "historique"
    is AppScreen.HistoriqueAnimal -> "historique"
    is AppScreen.HistoriqueDetail -> "historique"
    is AppScreen.Comparaison -> "historique"
    AppScreen.Parametres -> "accueil"
}

fun screenFromStorage(value: String): AppScreen = when {
    value == "questionnaire" -> AppScreen.Questionnaire
    value == "resultat" -> AppScreen.Resultat
    value == "dictionnaire" -> AppScreen.Dictionnaire
    value.startsWith("dictionnaire_detail:") -> {
        val ficheId = value.removePrefix("dictionnaire_detail:")
        if (ficheId.isBlank()) AppScreen.Dictionnaire else AppScreen.DictionnaireDetail(ficheId)
    }
    value == "alimentation" -> AppScreen.Alimentation
    value == "historique" -> AppScreen.Historique
    else -> AppScreen.Accueil
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        // Forcer la locale
        val locale = Locale.getDefault()
        val config = resources.configuration
        config.setLocale(locale)
        @Suppress("DEPRECATION")
        resources.updateConfiguration(config, resources.displayMetrics)

        setContent {
            ComprendreMonchatTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ComprendreMonchatApp()
                }
            }
        }
    }
}

@Composable
fun ComprendreMonchatApp() {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val questions = remember { questionsApplication() }

    var indexQuestion by remember { mutableStateOf(0) }

    var montrerLettre by remember { mutableStateOf(false) }
    // Demande d'avis Google Play, proposée après l'affichage d'un nouveau bilan
    var proposerAvis by remember { mutableStateOf(false) }

    var lettreVue by remember { mutableStateOf(false) }
    var screen by remember { mutableStateOf<AppScreen>(AppScreen.Accueil) }
    // Page d'information affichée avant de lancer un nouveau questionnaire
    var afficherInfo by remember { mutableStateOf(false) }
    LaunchedEffect(screen) { if (screen != AppScreen.Accueil) afficherInfo = false }
    var hasSavedProgress by remember { mutableStateOf(false) }
    var isLoaded by remember { mutableStateOf(false) }
    var screenAvantFeedback by remember { mutableStateOf<AppScreen>(AppScreen.Accueil) }

    val reponsesTexte = remember { mutableStateMapOf<String, String>() }
    val reponsesChoix = remember { mutableStateMapOf<String, Int>() }

    val bilans by HistoriqueManager.getBilans(context).collectAsState(initial = emptyList())

    // Historique classé par animal : s'il y a plusieurs animaux, on passe par la liste des animaux
    val nbAnimaux = bilans.map { it.cleAnimal() }.distinct().size
    fun ecranHistoriquePour(cle: String?): AppScreen =
        if (cle != null && nbAnimaux > 1) AppScreen.HistoriqueAnimal(cle) else AppScreen.Historique
    fun retourDepuisBilan(bilanId: String): AppScreen =
        ecranHistoriquePour(bilans.firstOrNull { it.id == bilanId }?.cleAnimal())

    fun saveState() {
        scope.launch {
            context.dataStore.edit { prefs ->
                prefs[stringPreferencesKey("screen")] = screen.toStorageValue()
                prefs[intPreferencesKey("index")] = indexQuestion
                prefs[stringPreferencesKey("reponsesTexte")] =
                    JSONObject(reponsesTexte.toMap()).toString()
                prefs[stringPreferencesKey("reponsesChoix")] =
                    JSONObject(reponsesChoix.toMap()).toString()
            }
            hasSavedProgress = reponsesTexte.isNotEmpty() || reponsesChoix.isNotEmpty()
        }
    }

    fun clearSavedState() {
        scope.launch {
            context.dataStore.edit { prefs -> prefs.clear() }
            hasSavedProgress = false
        }
    }

    LaunchedEffect(Unit) {
        val prefs = context.dataStore.data.first()
        val onboardingFait = prefs[stringPreferencesKey("onboarding_done")] == "true"
        val savedScreen = prefs[stringPreferencesKey("screen")] ?: "accueil"
        val savedIndex = prefs[intPreferencesKey("index")] ?: 0
        val texteJson = prefs[stringPreferencesKey("reponsesTexte")]
        val choixJson = prefs[stringPreferencesKey("reponsesChoix")]

        if (!texteJson.isNullOrBlank()) {
            val texteObj = JSONObject(texteJson)
            for (key in texteObj.keys()) reponsesTexte[key] = texteObj.getString(key)
        }
        if (!choixJson.isNullOrBlank()) {
            val choixObj = JSONObject(choixJson)
            for (key in choixObj.keys()) reponsesChoix[key] = choixObj.getInt(key)
        }

        hasSavedProgress = reponsesTexte.isNotEmpty() || reponsesChoix.isNotEmpty()

        screen = when {
            !onboardingFait -> AppScreen.Onboarding
            hasSavedProgress -> screenFromStorage(savedScreen)
            else -> AppScreen.Accueil
        }
        if (hasSavedProgress && onboardingFait) indexQuestion = savedIndex

        isLoaded = true
    }

    fun marquerOnboardingFait() {
        scope.launch {
            context.dataStore.edit { prefs ->
                prefs[stringPreferencesKey("onboarding_done")] = "true"
            }
        }
    }

    fun reinitialiserOnboarding() {
        scope.launch {
            context.dataStore.edit { prefs ->
                prefs.remove(stringPreferencesKey("onboarding_done"))
            }
        }
    }

    val questionsVisibles = remember(reponsesChoix.toMap()) {
        questions.filter { questionDoitEtreAffichee(it, reponsesChoix) }
    }

    LaunchedEffect(questionsVisibles.size, isLoaded) {
        if (!isLoaded) return@LaunchedEffect
        if (questionsVisibles.isEmpty()) indexQuestion = 0
        else if (indexQuestion > questionsVisibles.lastIndex) indexQuestion = questionsVisibles.lastIndex
    }

    fun envoyerFeedbackEmail(categorie: String, ecran: String, message: String, version: String) {
        val nomAppli = tr("Comprendre mon chat", "Understanding My Cat", "Meine Katze verstehen", "Comprender a mi gato")
        val sujet = "[$nomAppli] $categorie — $ecran"
        val corps = tr(
            "Catégorie : $categorie\nÉcran concerné : $ecran\nVersion appli : $version\n\nMessage :\n$message\n\n---\nEnvoyé depuis l'application $nomAppli",
            "Category: $categorie\nAffected screen: $ecran\nApp version: $version\n\nMessage:\n$message\n\n---\nSent from the $nomAppli app",
            "Kategorie: $categorie\nBetroffener Bildschirm: $ecran\nApp-Version: $version\n\nNachricht:\n$message\n\n---\nGesendet aus der App $nomAppli",
            "Categoría: $categorie\nPantalla afectada: $ecran\nVersión de la aplicación: $version\n\nMensaje:\n$message\n\n---\nEnviado desde la aplicación $nomAppli"
        )

        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            putExtra(Intent.EXTRA_EMAIL, arrayOf("laurenaharoy@yahoo.fr"))
            putExtra(Intent.EXTRA_SUBJECT, sujet)
            putExtra(Intent.EXTRA_TEXT, corps)
        }
        try {
            context.startActivity(Intent.createChooser(intent, tr("Envoyer le signalement", "Send report", "Meldung senden", "Enviar el reporte")))
        } catch (e: Exception) {
            scope.launch {
                snackbarHostState.showSnackbar(tr("Aucune application email trouvée sur cet appareil.", "No email app found on this device.", "Auf diesem Gerät wurde keine E-Mail-App gefunden.", "No se encontró ninguna aplicación de correo en este dispositivo."))
            }
        }
    }

    BackHandler(enabled = screen != AppScreen.Accueil && screen != AppScreen.Onboarding) {
        when (screen) {
            AppScreen.Questionnaire -> {
                if (montrerLettre) montrerLettre = false
                else if (indexQuestion > 0) { indexQuestion--; saveState() }
                else { screen = AppScreen.Accueil; saveState() }
            }
            AppScreen.Chargement -> { screen = AppScreen.Questionnaire; saveState() }
            AppScreen.Resultat -> { screen = AppScreen.Questionnaire; saveState() }
            AppScreen.Dictionnaire -> { screen = AppScreen.Accueil; saveState() }
            is AppScreen.DictionnaireDetail -> { screen = AppScreen.Dictionnaire; saveState() }
            AppScreen.Alimentation -> { screen = AppScreen.Accueil; saveState() }
            AppScreen.Feedback -> { screen = screenAvantFeedback }
            AppScreen.Historique -> { screen = AppScreen.Accueil; saveState() }
            is AppScreen.HistoriqueAnimal -> { screen = AppScreen.Historique }
            is AppScreen.HistoriqueDetail -> { screen = retourDepuisBilan((screen as AppScreen.HistoriqueDetail).bilanId) }
            is AppScreen.Comparaison -> { screen = retourDepuisBilan((screen as AppScreen.Comparaison).idApres) }
            AppScreen.Parametres -> { screen = AppScreen.Accueil }
            AppScreen.Accueil, AppScreen.Onboarding -> Unit
        }
    }


    AppBackground {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                val context = androidx.compose.ui.platform.LocalContext.current
                val titreEcran = when (screen) {
                    AppScreen.Accueil -> ""
                    AppScreen.Onboarding -> ""
                    AppScreen.Questionnaire -> ""
                    AppScreen.Chargement -> tr("Analyse", "Analysis", "Analyse", "Análisis")
                    AppScreen.Resultat -> tr("Résultat", "Results", "Ergebnis", "Resultado")
                    AppScreen.Dictionnaire -> ""
                    is AppScreen.DictionnaireDetail -> ""
                    AppScreen.Alimentation -> ""
                    AppScreen.Feedback -> tr("Signalement", "Report an issue", "Meldung", "Reportar un problema")
                    AppScreen.Historique -> tr("Historique des bilans", "Assessment history", "Verlauf der Einschätzungen", "Historial de evaluaciones")
                    is AppScreen.HistoriqueAnimal -> tr("Historique des bilans", "Assessment history", "Verlauf der Einschätzungen", "Historial de evaluaciones")
                    is AppScreen.HistoriqueDetail -> tr("Détail du bilan", "Assessment detail", "Details der Einschätzung", "Detalle de la evaluación")
                    is AppScreen.Comparaison -> tr("Comparaison", "Comparison", "Vergleich", "Comparación")
                    AppScreen.Parametres -> ""
                }

                val onBack: (() -> Unit)? = if (screen != AppScreen.Accueil && screen != AppScreen.Chargement) {
                    {
                        when (screen) {
                            AppScreen.Questionnaire -> {
                                if (montrerLettre) montrerLettre = false
                                else if (indexQuestion > 0) indexQuestion--
                                else screen = AppScreen.Accueil
                                saveState()
                            }
                            AppScreen.Resultat -> { screen = AppScreen.Questionnaire; saveState() }
                            AppScreen.Dictionnaire -> { screen = AppScreen.Accueil; saveState() }
                            is AppScreen.DictionnaireDetail -> { screen = AppScreen.Dictionnaire; saveState() }
                            AppScreen.Alimentation -> { screen = AppScreen.Accueil; saveState() }
                            AppScreen.Feedback -> screen = screenAvantFeedback
                            AppScreen.Historique -> { screen = AppScreen.Accueil; saveState() }
                            is AppScreen.HistoriqueAnimal -> screen = AppScreen.Historique
                            is AppScreen.HistoriqueDetail -> screen = retourDepuisBilan((screen as AppScreen.HistoriqueDetail).bilanId)
                            is AppScreen.Comparaison -> screen = retourDepuisBilan((screen as AppScreen.Comparaison).idApres)
                            AppScreen.Parametres -> screen = AppScreen.Accueil
                            else -> Unit
                        }
                    }
                } else null

                val actions: @Composable () -> Unit = {
                    when (screen) {
                        AppScreen.Accueil -> {
                            if (bilans.isNotEmpty()) {
                                IconButton(onClick = {
                                    screen = AppScreen.Historique
                                    saveState()
                                }) {
                                    Icon(
                                        Icons.Rounded.History,
                                        contentDescription = tr("Historique des bilans", "Assessment history", "Verlauf der Einschätzungen", "Historial de evaluaciones"),
                                        tint = androidx.compose.material3.MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }
                            IconButton(onClick = { screen = AppScreen.Parametres }) {
                                Icon(
                                    Icons.Rounded.Settings,
                                    contentDescription = tr("Paramètres", "Settings", "Einstellungen", "Ajustes"),
                                    tint = androidx.compose.material3.MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                        AppScreen.Chargement, AppScreen.Feedback, AppScreen.Onboarding, AppScreen.Parametres -> Unit
                        else -> {
                            IconButton(onClick = {
                                screenAvantFeedback = screen
                                screen = AppScreen.Feedback
                            }) {
                                Icon(
                                    Icons.Rounded.Feedback,
                                    contentDescription = tr("Signaler un problème", "Report an issue", "Ein Problem melden", "Reportar un problema"),
                                    tint = androidx.compose.material3.MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                    }
                }

                // Pas de barre du haut pendant l'introduction : elle recouvrait le bouton « Passer »
                if (screen != AppScreen.Onboarding) PremiumTopBarWithActions(
                    title = titreEcran,
                    onBack = onBack,
                    actions = actions
                )
            }
        ) { padding ->

            if (!isLoaded) {
                ChargementMinimal()
                return@Scaffold
            }

            when (screen) {
                AppScreen.Onboarding -> {
                    OnboardingScreen(
                        onTerminer = {
                            marquerOnboardingFait()
                            screen = AppScreen.Accueil
                        }
                    )
                }

                AppScreen.Accueil -> {
                    if (afficherInfo) {
                        BackHandler { afficherInfo = false }
                        InfoAvantQuestionnaireScreen(
                            modifier = Modifier.padding(padding),
                            onCommencer = {
                                afficherInfo = false
                                reponsesTexte.clear()
                                reponsesChoix.clear()
                                indexQuestion = 0; lettreVue = false
                                screen = AppScreen.Questionnaire
                                clearSavedState()
                                saveState()
                            }
                        )
                        return@Scaffold
                    }
                    AccueilScreen(
                        modifier = Modifier.padding(padding),
                        hasSavedProgress = hasSavedProgress,
                        onCommencer = { afficherInfo = true },
                        onReprendre = {
                            // Reprendre à la première question sans réponse (et non depuis le début)
                            val premiereSansReponse = questionsVisibles.indexOfFirst { q ->
                                when (q) {
                                    is QuestionTexte -> reponsesTexte[q.id].isNullOrBlank()
                                    is QuestionChoix -> reponsesChoix[q.id] == null
                                }
                            }
                            indexQuestion = if (premiereSansReponse >= 0) premiereSansReponse else questionsVisibles.lastIndex.coerceAtLeast(0)
                            screen = AppScreen.Questionnaire; saveState()
                        },
                        onDictionnaire = { screen = AppScreen.Dictionnaire; saveState() },
                        onAlimentation = { screen = AppScreen.Alimentation; saveState() }
                    )
                }

                AppScreen.Questionnaire -> {
                    if (montrerLettre) {
                        LettreMiCheminScreen(
                            modifier = Modifier.padding(padding),
                            nomChat = reponsesTexte["nom_chat"].orEmpty(),
                            onContinuer = { montrerLettre = false },
                            onPause = { montrerLettre = false; screen = AppScreen.Accueil; saveState() }
                        )
                    } else if (questionsVisibles.isNotEmpty()) {
                        val question = questionsVisibles[indexQuestion]
                        QuestionnaireScreen(
                            modifier = Modifier.padding(padding),
                            question = question,
                            progress = (indexQuestion + 1f) / questionsVisibles.size,
                            numero = indexQuestion + 1,
                            total = questionsVisibles.size,
                            valeurTexte = reponsesTexte[question.id].orEmpty(),
                            choixSelectionne = reponsesChoix[question.id],
                            nomChat = reponsesTexte["nom_chat"].orEmpty(),
                            onValeurChangee = { reponsesTexte[question.id] = it; saveState() },
                            onChoixSelectionne = { reponsesChoix[question.id] = it; effacerReponsesMasquees(questions, reponsesChoix); saveState() },
                            onSuivant = {
                                if (indexQuestion < questionsVisibles.lastIndex) {
                                    indexQuestion++
                                    // Lettre d'encouragement à mi-parcours (une fois par session)
                                    if (!lettreVue && questionsVisibles.size >= 10 && indexQuestion == questionsVisibles.size / 2) {
                                        lettreVue = true
                                        montrerLettre = true
                                    }
                                }
                                else screen = AppScreen.Chargement
                                saveState()
                            }
                        )
                    }
                }

                AppScreen.Chargement -> {
                    ChargementAnalyseScreen(
                        modifier = Modifier.padding(padding),
                        onTermine = {
                            // Le bilan est sauvegardé une seule fois, à la fin du questionnaire
                            // (et non à chaque affichage de l'écran de résultat, ce qui créait des doublons)
                            val analyseFinale = QuestionnaireEngine.calculerResultat(questions, reponsesTexte, reponsesChoix)
                            val nomFinal = reponsesTexte["nom_chat"].orEmpty()
                            scope.launch { HistoriqueManager.sauvegarderBilan(context, nomFinal, analyseFinale) }
                            proposerAvis = true
                            screen = AppScreen.Resultat
                            saveState()
                        }
                    )
                }

                AppScreen.Resultat -> {
                    // Laisse le temps de lire le bilan avant de proposer de noter l'appli
                    LaunchedEffect(proposerAvis) {
                        if (proposerAvis) {
                            delay(20_000)
                            proposerAvis = false
                            AvisPlayStore.demanderSiPossible(context)
                        }
                    }

                    val analyse = QuestionnaireEngine.calculerResultat(
                        questions, reponsesTexte, reponsesChoix
                    )

                    val textePartage = construireTextePartageBilan(
                        reponsesTexte["nom_chat"].orEmpty(), analyse
                    )

                    ResultatScreen(
                        modifier = Modifier.padding(padding),
                        nomChat = reponsesTexte["nom_chat"].orEmpty(),
                        analyse = analyse,
                        onShare = {
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, textePartage)
                            }
                            context.startActivity(Intent.createChooser(intent, tr("Partager", "Share", "Teilen", "Compartir")))
                        },
                        onCopy = {
                            clipboard.setText(AnnotatedString(textePartage))
                            scope.launch { snackbarHostState.showSnackbar(tr("Copié", "Copied", "Kopiert", "Copiado")) }
                        },
                        onExportPdf = {
                            val file = PdfExporter.exporterBilanPdf(
                                context = context,
                                nomChat = reponsesTexte["nom_chat"].orEmpty(),
                                analyse = analyse
                            )
                            val uri = FileProvider.getUriForFile(
                                context, "${context.packageName}.fileprovider", file
                            )
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "application/pdf"
                                putExtra(Intent.EXTRA_STREAM, uri)
                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            }
                            context.startActivity(Intent.createChooser(intent, tr("Partager le PDF", "Share PDF", "PDF teilen", "Compartir el PDF")))
                        },
                        onRecommencer = {
                            reponsesTexte.clear()
                            reponsesChoix.clear()
                            indexQuestion = 0; lettreVue = false
                            screen = AppScreen.Accueil
                            clearSavedState()
                        },
                        onOpenFiche = { ficheId ->
                            screen = AppScreen.DictionnaireDetail(ficheId)
                            saveState()
                        },
                        onOpenAlimentation = {
                            screen = AppScreen.Alimentation
                            saveState()
                        },
                        onOpenHistorique = {
                            // Ouvre directement les bilans du chat qui vient d'être évalué
                            screen = ecranHistoriquePour(nomChatAffiche(reponsesTexte["nom_chat"].orEmpty()).trim().lowercase(Locale.ROOT))
                            saveState()
                        }
                    )
                }

                AppScreen.Dictionnaire -> {
                    DictionnaireInfoScreen(
                        modifier = Modifier.padding(padding),
                        onOpenFiche = { ficheId ->
                            screen = AppScreen.DictionnaireDetail(ficheId)
                            saveState()
                        }
                    )
                }

                is AppScreen.DictionnaireDetail -> {
                    val ficheId = (screen as AppScreen.DictionnaireDetail).ficheId
                    DictionnaireDetailScreen(modifier = Modifier.padding(padding), ficheId = ficheId)
                }

                AppScreen.Alimentation -> {
                    DictionnaireScreen(modifier = Modifier.padding(padding))
                }

                AppScreen.Feedback -> {
                    FeedbackScreen(
                        modifier = Modifier.padding(padding),
                        ecranActuel = screenAvantFeedback.toStorageValue(),
                        onEnvoyer = { categorie, ecran, message ->
                            val version = try {
                                context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "?"
                            } catch (e: Exception) { "?" }
                            envoyerFeedbackEmail(categorie, ecran, message, version)
                        },
                        onRetour = { screen = screenAvantFeedback }
                    )
                }

                AppScreen.Historique -> {
                    if (nbAnimaux > 1) {
                        AnimauxHistoriqueScreen(
                            modifier = Modifier.padding(padding),
                            bilans = bilans,
                            onOuvrirAnimal = { cle -> screen = AppScreen.HistoriqueAnimal(cle) },
                            onSupprimerTout = {
                                scope.launch { HistoriqueManager.supprimerTout(context) }
                            }
                        )
                    } else {
                        // Un seul animal : on affiche directement ses bilans
                        HistoriqueComparableScreen(
                            modifier = Modifier.padding(padding),
                            bilans = bilans,
                            nomAnimal = bilans.firstOrNull()?.nomAfficheHistorique(),
                            onOuvrirBilan = { bilanId -> screen = AppScreen.HistoriqueDetail(bilanId) },
                            onSupprimerBilan = { bilanId ->
                                scope.launch { HistoriqueManager.supprimerBilan(context, bilanId) }
                            },
                            onSupprimerTout = {
                                scope.launch { HistoriqueManager.supprimerTout(context) }
                            },
                            onBasculerReference = { bilanId ->
                                scope.launch { HistoriqueManager.definirReference(context, bilanId) }
                            },
                            onComparer = { idAvant, idApres ->
                                screen = AppScreen.Comparaison(idAvant, idApres)
                            }
                        )
                    }
                }

                is AppScreen.HistoriqueAnimal -> {
                    val cle = (screen as AppScreen.HistoriqueAnimal).cle
                    val bilansAnimal = bilans.filter { it.cleAnimal() == cle }
                    if (bilansAnimal.isEmpty()) {
                        LaunchedEffect(cle) { screen = AppScreen.Historique }
                    } else {
                        HistoriqueComparableScreen(
                            modifier = Modifier.padding(padding),
                            bilans = bilansAnimal,
                            nomAnimal = bilansAnimal.first().nomAfficheHistorique(),
                            onOuvrirBilan = { bilanId -> screen = AppScreen.HistoriqueDetail(bilanId) },
                            onSupprimerBilan = { bilanId ->
                                scope.launch { HistoriqueManager.supprimerBilan(context, bilanId) }
                            },
                            onSupprimerTout = {
                                scope.launch {
                                    HistoriqueManager.supprimerBilansAnimal(context, cle)
                                    screen = AppScreen.Historique
                                }
                            },
                            onBasculerReference = { bilanId ->
                                scope.launch { HistoriqueManager.definirReference(context, bilanId) }
                            },
                            onComparer = { idAvant, idApres ->
                                screen = AppScreen.Comparaison(idAvant, idApres)
                            }
                        )
                    }
                }

                is AppScreen.Comparaison -> {
                    val comparaison = screen as AppScreen.Comparaison
                    val avant = bilans.firstOrNull { it.id == comparaison.idAvant }
                    val apres = bilans.firstOrNull { it.id == comparaison.idApres }
                    if (avant != null && apres != null) {
                        ComparaisonBilansScreen(
                            modifier = Modifier.padding(padding),
                            avant = avant,
                            apres = apres,
                            onPartagerPdf = {
                                val file = ComparaisonPdfExporter.exporterComparaisonPdf(context, avant, apres)
                                val uri = FileProvider.getUriForFile(
                                    context, "${context.packageName}.fileprovider", file
                                )
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "application/pdf"
                                    putExtra(Intent.EXTRA_STREAM, uri)
                                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                }
                                context.startActivity(Intent.createChooser(intent, tr("Partager le PDF", "Share PDF", "PDF teilen", "Compartir el PDF")))
                            }
                        )
                    }
                }

                is AppScreen.HistoriqueDetail -> {
                    val bilanId = (screen as AppScreen.HistoriqueDetail).bilanId
                    val bilan = bilans.firstOrNull { it.id == bilanId }
                    if (bilan != null) {
                        HistoriqueDetailScreen(
                            modifier = Modifier.padding(padding),
                            bilan = bilan,
                            onSupprimer = {
                                val retour = retourDepuisBilan(bilanId)
                                scope.launch {
                                    HistoriqueManager.supprimerBilan(context, bilanId)
                                    screen = retour
                                }
                            }
                        )
                    }
                }

                AppScreen.Parametres -> {
                    ParametresScreen(
                        modifier = Modifier.padding(padding),
                        onRevoirOnboarding = {
                            reinitialiserOnboarding()
                            screen = AppScreen.Onboarding
                        }
                    )
                }
            }
        }
    }
}

/** Efface les réponses des questions qui ne doivent plus s'afficher
 *  (ex. « Envers qui ? » quand on repasse « A-t-il mordu ? » à Non),
 *  pour qu'elles ne comptent plus dans le bilan. */
fun effacerReponsesMasquees(questions: List<Question>, reponsesChoix: MutableMap<String, Int>) {
    while (true) {
        val masquees = questions
            .filter { reponsesChoix.containsKey(it.id) && !questionDoitEtreAffichee(it, reponsesChoix) }
            .map { it.id }
        if (masquees.isEmpty()) return
        masquees.forEach { reponsesChoix.remove(it) }
    }
}

fun questionDoitEtreAffichee(question: Question, reponsesChoix: Map<String, Int>): Boolean {
    return when (question.id) {
        "vie_interieur" -> reponsesChoix["acces_exterieur"] != 0
        // Le type (urine / selles) n'est demandé que si les besoins hors litière sont occasionnels ou réguliers,
        // pas pour un épisode exceptionnel
        "proprete_type" -> (reponsesChoix["proprete_stress"] ?: 0) >= 2
        // Les précisions sur le comportement ne s'affichent que si l'utilisateur a répondu « Oui » à « a_un_probleme »
        "apparition", "duree_probleme", "evolution_probleme", "frequence_probleme",
        "intensite_probleme", "generalisation_probleme" -> reponsesChoix["a_un_probleme"] != 1
        "chaleur_marquage" -> reponsesChoix["sterilise"] == 3 && (reponsesChoix["marquage_urinaire"] ?: 0) != 0
        "marquage_habitude_post_sterilisation" -> reponsesChoix["sterilise"] == 1 && (reponsesChoix["marquage_urinaire"] ?: 0) != 0
        "senior_desorientation" -> reponsesChoix["age"] == 3
        "senior_vocalise_nocturne" -> reponsesChoix["age"] == 3
        "a_deja_griffe_mordu" -> reponsesChoix["agressivite_caresses"] != 0
        "cible_agression", "nature_griffure", "frequence_griffure", "quand_griffure" -> reponsesChoix["a_deja_griffe_mordu"] == 1
        "lieu_residence" -> showConsultation()
        else -> true
    }
}

fun construireTextePartageBilan(nomChat: String, analyse: ResultatAnalyse): String {
    val nom = nomChatAffiche(nomChat)
    val titrePartage = tr("Bilan émotionnel pour $nom", "Emotional assessment for $nom", "Emotionale Einschätzung für $nom", "Evaluación emocional de $nom")
    val hypotheseLabel = tr("Hypothèse :", "Hypothesis:", "Hypothese:", "Hipótesis:")
    val prioriteLabel = tr("Priorité :", "Priority:", "Priorität:", "Prioridad:")
    val scoresLabel = tr("Scores :", "Scores:", "Werte:", "Puntuaciones:")
    val securiteLabel = tr("Sécurité émotionnelle", "Emotional security", "Emotionale Sicherheit", "Seguridad emocional")
    val lienLabel = tr("Lien humain", "Human bond", "Bindung zum Menschen", "Vínculo con el humano")
    val instinctsLabel = tr("Instincts", "Instincts", "Instinkte", "Instintos")
    val cohabLabel = tr("Cohabitation", "Living together", "Zusammenleben", "Convivencia")
    val avertissement = tr("⚠️ Bilan indicatif", "⚠️ Assessment — for guidance only", "⚠️ Einschätzung zur Orientierung", "⚠️ Evaluación orientativa")
    val sep = tr(" : ", ": ", ": ", ": ")

    return "$titrePartage\n\n$hypotheseLabel\n${analyse.hypothesePrincipale}\n\n$prioriteLabel\n${textePrioriteAction(analyse.prioriteAction)}\n\n${analyse.syntheseAvancee}\n\n$scoresLabel\n$securiteLabel$sep${QuestionnaireEngine.libelleNiveauAxe(analyse.niveauPeur)}\n$lienLabel$sep${QuestionnaireEngine.libelleNiveauAxe(analyse.niveauAttachement)}\n$instinctsLabel$sep${QuestionnaireEngine.libelleNiveauAxe(analyse.niveauImpulsivite)}\n$cohabLabel$sep${QuestionnaireEngine.libelleNiveauAxe(analyse.niveauReactivite)}\n\n$avertissement"
}