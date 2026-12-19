package com.laurena.comprendremonchat

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

// ═══════════════════════════════════════════════════════════
// TOP BAR AVEC ACTIONS
// ═══════════════════════════════════════════════════════════

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PremiumTopBarWithActions(
    title: String,
    onBack: (() -> Unit)?,
    actions: @Composable () -> Unit = {}
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                title,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleLarge
            )
        },
        navigationIcon = {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = tr("Retour", "Back", "Zurück", "Volver"),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        },
        actions = { actions() },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
    )
}

// ═══════════════════════════════════════════════════════════
// FEEDBACK SCREEN
// ═══════════════════════════════════════════════════════════

data class CategorieSignalement(
    val id: String,
    val label: String,
    val description: String,
    val icon: ImageVector
)

fun categoriesSignalement(): List<CategorieSignalement> = trList(
    listOf(
        CategorieSignalement("bug", "Bug / Problème technique", "L'appli plante, un bouton ne fonctionne pas, un écran est bloqué…", Icons.Rounded.BugReport),
        CategorieSignalement("contenu", "Contenu incorrect", "Une information semble erronée, un texte est incompréhensible…", Icons.Rounded.HelpOutline),
        CategorieSignalement("suggestion", "Suggestion", "Une idée pour améliorer l'appli ou ajouter une fonctionnalité…", Icons.Rounded.Lightbulb),
        CategorieSignalement("autre", "Autre", "Tout ce qui ne rentre pas dans les catégories ci-dessus.", Icons.Rounded.MoreHoriz)
    ),
    listOf(
        CategorieSignalement("bug", "Bug / Technical issue", "The app crashes, a button doesn't work, a screen is frozen…", Icons.Rounded.BugReport),
        CategorieSignalement("contenu", "Incorrect content", "Information seems wrong, a text is unclear…", Icons.Rounded.HelpOutline),
        CategorieSignalement("suggestion", "Suggestion", "An idea to improve the app or add a feature…", Icons.Rounded.Lightbulb),
        CategorieSignalement("autre", "Other", "Anything that doesn't fit the categories above.", Icons.Rounded.MoreHoriz)
    ),
    listOf(
        CategorieSignalement("bug", "Fehler / Technisches Problem", "Die App stürzt ab, eine Schaltfläche funktioniert nicht, ein Bildschirm hängt…", Icons.Rounded.BugReport),
        CategorieSignalement("contenu", "Fehlerhafter Inhalt", "Eine Information scheint falsch, ein Text ist unverständlich…", Icons.Rounded.HelpOutline),
        CategorieSignalement("suggestion", "Vorschlag", "Eine Idee, um die App zu verbessern oder eine Funktion hinzuzufügen…", Icons.Rounded.Lightbulb),
        CategorieSignalement("autre", "Sonstiges", "Alles, was in keine der obigen Kategorien passt.", Icons.Rounded.MoreHoriz)
    ),
    listOf(
        CategorieSignalement("bug", "Error / Problema técnico", "La aplicación se bloquea o se cierra inesperadamente, un botón no funciona, una pantalla se queda bloqueada…", Icons.Rounded.BugReport),
        CategorieSignalement("contenu", "Contenido incorrecto", "Una información parece errónea, un texto no se entiende…", Icons.Rounded.HelpOutline),
        CategorieSignalement("suggestion", "Sugerencia", "Una idea para mejorar la aplicación o añadir una función…", Icons.Rounded.Lightbulb),
        CategorieSignalement("autre", "Otro", "Todo lo que no encaja en las categorías anteriores.", Icons.Rounded.MoreHoriz)
    )
)

fun ecransDisponibles(): List<String> = trList(
    listOf(
        "Accueil", "Onboarding", "Questionnaire", "Résultat",
        "Dictionnaire comportemental", "Alimentation", "Historique", "Général / Autre"
    ),
    listOf(
        "Home", "Onboarding", "Questionnaire", "Results",
        "Behavioral dictionary", "Nutrition", "History", "General / Other"
    ),
    listOf(
        "Startseite", "Einführung", "Fragebogen", "Ergebnis",
        "Verhaltenslexikon", "Ernährung", "Verlauf", "Allgemein / Sonstiges"
    ),
    listOf(
        "Inicio", "Introducción", "Cuestionario", "Resultado",
        "Diccionario de comportamiento", "Alimentación", "Historial", "General / Otro"
    )
)

/** Libellé traduit de l’écran d’origine, à partir de son identifiant interne. */
fun libelleEcranFeedback(identifiant: String): String {
    val ecrans = ecransDisponibles()
    val index = when {
        identifiant == "accueil" -> 0
        identifiant == "questionnaire" -> 2
        identifiant == "resultat" -> 3
        identifiant.startsWith("dictionnaire") -> 4
        identifiant == "alimentation" -> 5
        identifiant == "historique" -> 6
        else -> 7
    }
    return ecrans.getOrElse(index) { ecrans.last() }
}

@Composable
fun FeedbackScreen(
    modifier: Modifier = Modifier,
    ecranActuel: String,
    onEnvoyer: (categorie: String, ecran: String, message: String) -> Unit,
    onRetour: () -> Unit
) {
    val categories = categoriesSignalement()
    val ecrans = ecransDisponibles()

    var categorieSelectionnee by remember { mutableStateOf<CategorieSignalement?>(null) }
    var ecranSelectionne by remember { mutableStateOf(libelleEcranFeedback(ecranActuel)) }
    var message by remember { mutableStateOf("") }
    var envoye by remember { mutableStateOf(false) }

    val peutEnvoyer = categorieSelectionnee != null && message.trim().length >= 10

    EditorialContainer(
        modifier = modifier.fillMaxSize()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            if (envoye) {
                PremiumCard(centered = true) {
                    Box(
                        modifier = Modifier.size(56.dp).clip(CircleShape)
                            .background(PremiumPalette.Primary.copy(alpha = 0.12f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.Send, contentDescription = null, tint = PremiumPalette.Primary, modifier = Modifier.size(26.dp))
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        tr("Merci pour votre retour !", "Thank you for your feedback!", "Danke für Ihre Rückmeldung!", "¡Gracias por tu mensaje!"),
                        style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        tr("Votre message a bien été transmis. Il contribuera à améliorer l'application.", "Your message has been sent. It will help improve the app.", "Ihre Nachricht wurde gesendet. Sie hilft, die App zu verbessern.", "Tu mensaje se ha enviado correctamente. Ayudará a mejorar la aplicación."),
                        textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    PrimaryGlowButton(text = tr("Retour", "Back", "Zurück", "Volver"), onClick = onRetour)
                }
            } else {
                PremiumCard(centered = true) {
                    EditorialKicker(tr("Signalement", "Report", "Meldung", "Reporte"), centered = true)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        tr("Quelque chose ne va pas ?", "Something wrong?", "Stimmt etwas nicht?", "¿Algo no va bien?"),
                        style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        tr("Votre retour est précieux. Décrivez le problème ou la suggestion.", "Your feedback is valuable. Describe the issue or suggestion.", "Ihre Rückmeldung ist wertvoll. Beschreiben Sie das Problem oder Ihren Vorschlag.", "Tus comentarios son valiosos. Describe el problema o la sugerencia."),
                        textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                PremiumCard {
                    EditorialKicker(tr("Type de signalement", "Report type", "Art der Meldung", "Tipo de reporte"))
                    Spacer(modifier = Modifier.height(12.dp))
                    categories.forEach { categorie ->
                        val selected = categorieSelectionnee?.id == categorie.id
                        val bgColor by animateColorAsState(
                            targetValue = if (selected) PremiumPalette.Accent.copy(alpha = 0.18f)
                            else if (isSystemInDarkTheme()) Color(0xFF231B17) else Color(0xFFFCF9F6),
                            animationSpec = tween(200), label = "cat_${categorie.id}"
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)
                                .clip(RoundedCornerShape(16.dp)).background(bgColor)
                                .border(1.dp, if (selected) PremiumPalette.Primary else MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
                                .clickable { categorieSelectionnee = categorie }.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier.size(38.dp).clip(CircleShape)
                                    .background(if (selected) PremiumPalette.Primary.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(categorie.icon, contentDescription = null,
                                    tint = if (selected) PremiumPalette.Primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(20.dp))
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(categorie.label, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold,
                                    color = if (selected) PremiumPalette.Primary else MaterialTheme.colorScheme.onSurface)
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(categorie.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }

                PremiumCard {
                    EditorialKicker(tr("Écran concerné", "Affected screen", "Betroffener Bildschirm", "Pantalla afectada"))
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        ecrans.chunked(2).forEach { row ->
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                row.forEach { ecran ->
                                    val selected = ecranSelectionne == ecran
                                    Box(
                                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(12.dp))
                                            .background(if (selected) PremiumPalette.Accent.copy(alpha = 0.18f) else if (isSystemInDarkTheme()) Color(0xFF231B17) else Color(0xFFF0E5DC))
                                            .border(1.dp, if (selected) PremiumPalette.Primary else MaterialTheme.colorScheme.outline, RoundedCornerShape(12.dp))
                                            .clickable { ecranSelectionne = ecran }
                                            .padding(vertical = 10.dp, horizontal = 8.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(ecran, style = MaterialTheme.typography.labelMedium,
                                            color = if (selected) PremiumPalette.Primary else MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center,
                                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal)
                                    }
                                }
                                if (row.size == 1) Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }

                PremiumCard {
                    EditorialKicker(tr("Description", "Description", "Beschreibung", "Descripción"))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        tr("Décrivez le problème ou votre suggestion avec le plus de détails possible.", "Describe the issue or your suggestion in as much detail as possible.", "Beschreiben Sie das Problem oder Ihren Vorschlag so genau wie möglich.", "Describe el problema o tu sugerencia con el mayor detalle posible."),
                        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = message, onValueChange = { message = it },
                        modifier = Modifier.fillMaxWidth().height(140.dp),
                        placeholder = {
                            Text(
                                tr("Ex. : Sur l'écran résultat, le bouton PDF ne fonctionne pas…", "E.g.: On the result screen, the PDF button doesn't work…", "z. B.: Auf dem Ergebnisbildschirm funktioniert die Schaltfläche PDF nicht…", "Ej.: En la pantalla de resultados, el botón PDF no funciona…")
                            )
                        },
                        shape = RoundedCornerShape(16.dp), maxLines = 8,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PremiumPalette.Primary, unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                            focusedTextColor = MaterialTheme.colorScheme.onSurface, unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                            cursorColor = PremiumPalette.Primary, focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface
                        )
                    )
                    if (message.trim().isNotEmpty() && message.trim().length < 10) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            tr("Ajoutez quelques détails pour nous aider à comprendre.", "Add a few more details to help us understand.", "Fügen Sie ein paar Details hinzu, damit wir es besser verstehen.", "Añade algunos detalles para ayudarnos a entender."),
                            style = MaterialTheme.typography.bodySmall, color = PremiumPalette.PrioriteModere
                        )
                    }
                }

                PrimaryGlowButton(
                    text = tr("Envoyer le signalement", "Send report", "Meldung senden", "Enviar el reporte"),
                    onClick = {
                        if (peutEnvoyer) {
                            onEnvoyer(categorieSelectionnee!!.label, ecranSelectionne, message.trim())
                            envoye = true
                        }
                    },
                    enabled = peutEnvoyer,
                    leading = { Icon(Icons.Rounded.Send, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp)) }
                )

                PremiumCard(centered = true) {
                    EditorialKicker(tr("Confidentialité", "Privacy", "Datenschutz", "Privacidad"), centered = true)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        tr("Votre signalement est envoyé par email directement. Aucune donnée personnelle n'est collectée automatiquement.", "Your report is sent directly by email. No personal data is collected automatically.", "Ihre Meldung wird direkt per E-Mail gesendet. Es werden keine personenbezogenen Daten automatisch erhoben.", "Tu reporte se envía directamente por correo electrónico. No se recopila automáticamente ningún dato personal."),
                        style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

// ═══════════════════════════════════════════════════════════
// HISTORIQUE SCREEN
// ═══════════════════════════════════════════════════════════

@Composable
fun HistoriqueScreen(
    modifier: Modifier = Modifier,
    bilans: List<BilanSauvegarde>,
    onOuvrirBilan: (String) -> Unit,
    onSupprimerBilan: (String) -> Unit,
    onSupprimerTout: () -> Unit
) {
    var showConfirmSupprimerTout by remember { mutableStateOf(false) }

    if (showConfirmSupprimerTout) {
        AlertDialog(
            onDismissRequest = { showConfirmSupprimerTout = false },
            title = { Text(tr("Supprimer tout l'historique ?", "Delete all history?", "Gesamten Verlauf löschen?", "¿Eliminar todo el historial?")) },
            text = { Text(tr("Cette action est irréversible. Tous les bilans sauvegardés seront supprimés définitivement.", "This action cannot be undone. All saved assessments will be permanently deleted.", "Diese Aktion kann nicht rückgängig gemacht werden. Alle gespeicherten Einschätzungen werden endgültig gelöscht.", "Esta acción no se puede deshacer. Todas las evaluaciones guardadas se eliminarán definitivamente.")) },
            confirmButton = {
                Button(onClick = { onSupprimerTout(); showConfirmSupprimerTout = false },
                    colors = ButtonDefaults.buttonColors(containerColor = PremiumPalette.PrioriteUrgente)
                ) { Text(tr("Supprimer tout", "Delete all", "Alles löschen", "Eliminar todo"), color = Color.White) }
            },
            dismissButton = { TextButton(onClick = { showConfirmSupprimerTout = false }) { Text(tr("Annuler", "Cancel", "Abbrechen", "Cancelar")) } }
        )
    }

    EditorialContainer(
        modifier = modifier.fillMaxSize().windowInsetsPadding(WindowInsets.navigationBars)
            .verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            PremiumCard(centered = true) {
                Box(modifier = Modifier.size(48.dp).clip(CircleShape).background(PremiumPalette.Primary.copy(alpha = 0.12f)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Rounded.History, contentDescription = null, tint = PremiumPalette.Primary, modifier = Modifier.size(24.dp))
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    tr("Historique des bilans", "Assessment history", "Verlauf der Einschätzungen", "Historial de evaluaciones"),
                    style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    if (bilans.isEmpty()) {
                        tr("Aucun bilan sauvegardé pour l'instant.", "No saved assessments yet.", "Noch keine gespeicherte Einschätzung.", "Todavía no hay evaluaciones guardadas.")
                    } else {
                        trList("${bilans.size} bilan${if (bilans.size > 1) "s" else ""} sauvegardé${if (bilans.size > 1) "s" else ""}", "${bilans.size} saved assessment${if (bilans.size > 1) "s" else ""}", "${bilans.size} gespeicherte Einschätzung${if (bilans.size > 1) "en" else ""}", if (bilans.size > 1) "${bilans.size} evaluaciones guardadas" else "${bilans.size} evaluación guardada")
                    },
                    textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (bilans.isEmpty()) {
                PremiumCard(centered = true) {
                    Icon(Icons.Rounded.Pets, contentDescription = null, tint = PremiumPalette.Accent, modifier = Modifier.size(40.dp))
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        tr("Les bilans réalisés apparaîtront ici automatiquement après chaque questionnaire complété.", "Completed assessments will appear here automatically after each questionnaire.", "Ihre Einschätzungen erscheinen hier automatisch nach jedem abgeschlossenen Fragebogen.", "Las evaluaciones aparecerán aquí automáticamente después de cada cuestionario completado."),
                        textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                bilans.forEach { bilan ->
                    BilanHistoriqueItem(bilan = bilan, onOuvrir = { onOuvrirBilan(bilan.id) }, onSupprimer = { onSupprimerBilan(bilan.id) })
                }
                Spacer(modifier = Modifier.height(4.dp))
                Button(
                    onClick = { showConfirmSupprimerTout = true },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSystemInDarkTheme()) Color(0xFF3D1209) else Color(0xFFFFF0EC),
                        contentColor = PremiumPalette.PrioriteUrgente
                    )
                ) {
                    Icon(Icons.Rounded.DeleteSweep, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        tr("Supprimer tout l'historique", "Delete all history", "Gesamten Verlauf löschen", "Eliminar todo el historial"),
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun BilanHistoriqueItem(bilan: BilanSauvegarde, onOuvrir: () -> Unit, onSupprimer: () -> Unit) {
    var showConfirm by remember { mutableStateOf(false) }

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text(tr("Supprimer ce bilan ?", "Delete this assessment?", "Diese Einschätzung löschen?", "¿Eliminar esta evaluación?")) },
            text = { Text(tr("Le bilan de ${bilan.nomAfficheHistorique()} du ${bilan.dateAffichee()} sera supprimé définitivement.", "The assessment for ${bilan.nomAfficheHistorique()} on ${bilan.dateAffichee()} will be permanently deleted.", "Die Einschätzung von ${bilan.nomAfficheHistorique()} vom ${bilan.dateAffichee()} wird endgültig gelöscht.", "La evaluación de ${bilan.nomAfficheHistorique()} del ${bilan.dateAffichee()} se eliminará definitivamente.")) },
            confirmButton = {
                Button(onClick = { onSupprimer(); showConfirm = false },
                    colors = ButtonDefaults.buttonColors(containerColor = PremiumPalette.PrioriteUrgente)
                ) { Text(tr("Supprimer", "Delete", "Löschen", "Eliminar"), color = Color.White) }
            },
            dismissButton = { TextButton(onClick = { showConfirm = false }) { Text(tr("Annuler", "Cancel", "Abbrechen", "Cancelar")) } }
        )
    }

    val priorite = bilan.prioriteActionEnum()
    val couleurPriorite = when (priorite) {
        PrioriteAction.FAIBLE -> PremiumPalette.PrioriteFaible
        PrioriteAction.MODEREE -> PremiumPalette.PrioriteModere
        PrioriteAction.ELEVEE -> PremiumPalette.PrioriteElevee
        PrioriteAction.URGENTE -> PremiumPalette.PrioriteUrgente
    }

    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onOuvrir),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = if (isSystemInDarkTheme()) Color(0xFF231B17) else PremiumPalette.PaperSoft),
        border = BorderStroke(1.dp, if (bilan.aDejaMordu) PremiumPalette.MorsureBorder else if (isSystemInDarkTheme()) Color(0xFF56433B) else PremiumPalette.Border)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(bilan.nomAfficheHistorique(), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(bilan.dateAffichee(), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    if (bilan.aDejaMordu) Icon(Icons.Rounded.Warning, contentDescription = null, tint = PremiumPalette.PrioriteUrgente, modifier = Modifier.size(18.dp))
                    IconButton(onClick = { showConfirm = true }, modifier = Modifier.size(34.dp)) {
                        Icon(Icons.Rounded.Delete, contentDescription = tr("Supprimer", "Delete", "Löschen", "Eliminar"), tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(18.dp))
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(if (isSystemInDarkTheme()) Color(0xFF342923) else Color(0xFFF0E5DC)).padding(horizontal = 10.dp, vertical = 5.dp)) {
                    Text(bilan.profilTypeAffiche(), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Box(modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(couleurPriorite.copy(alpha = 0.12f)).padding(horizontal = 10.dp, vertical = 5.dp)) {
                    Text(textePrioriteAction(priorite), style = MaterialTheme.typography.labelSmall, color = couleurPriorite, fontWeight = FontWeight.SemiBold)
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            QuatreAxesMini(peur = bilan.peur, attachement = bilan.attachement, impulsivite = bilan.impulsivite, reactivite = bilan.reactivite)
        }
    }
}

@Composable
fun QuatreAxesMini(peur: Int, attachement: Int, impulsivite: Int, reactivite: Int) {
    val axes = trList(
        listOf(
            "Sécurité" to peur, "Lien" to attachement,
            "Instincts" to impulsivite, "Cohabitation" to reactivite
        ),
        listOf(
            "Security" to peur, "Bond" to attachement,
            "Instincts" to impulsivite, "Living together" to reactivite
        ),
        listOf(
            "Sicherheit" to peur, "Bindung" to attachement,
            "Instinkte" to impulsivite, "Zusammenleben" to reactivite
        ),
        listOf(
            "Seguridad" to peur, "Vínculo" to attachement,
            "Instintos" to impulsivite, "Convivencia" to reactivite
        )
    )
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        axes.forEach { (label, score) ->
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, softWrap = false, modifier = Modifier.width(112.dp))
                Box(modifier = Modifier.weight(1f).height(5.dp).clip(RoundedCornerShape(999.dp)).background(if (isSystemInDarkTheme()) Color(0xFF342923) else Color(0xFFE9DED5))) {
                    Box(modifier = Modifier.fillMaxWidth((score / 100f).coerceIn(0f, 1f)).height(5.dp).clip(RoundedCornerShape(999.dp)).background(PremiumPalette.PrimarySoft))
                }
                Text(QuestionnaireEngine.libelleNiveauAxe(QuestionnaireEngine.calculerNiveauAxe(score)), style = MaterialTheme.typography.labelSmall, color = PremiumPalette.PrimarySoft, modifier = Modifier.width(96.dp), textAlign = TextAlign.End)
            }
        }
    }
}

// ═══════════════════════════════════════════════════════════
// HISTORIQUE DETAIL SCREEN
// ═══════════════════════════════════════════════════════════

@Composable
fun HistoriqueDetailScreen(modifier: Modifier = Modifier, bilan: BilanSauvegarde, onSupprimer: () -> Unit) {
    var showConfirm by remember { mutableStateOf(false) }

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text(tr("Supprimer ce bilan ?", "Delete this assessment?", "Diese Einschätzung löschen?", "¿Eliminar esta evaluación?")) },
            text = { Text(tr("Cette action est irréversible.", "This action cannot be undone.", "Diese Aktion kann nicht rückgängig gemacht werden.", "Esta acción no se puede deshacer.")) },
            confirmButton = {
                Button(onClick = { onSupprimer(); showConfirm = false },
                    colors = ButtonDefaults.buttonColors(containerColor = PremiumPalette.PrioriteUrgente)
                ) { Text(tr("Supprimer", "Delete", "Löschen", "Eliminar"), color = Color.White) }
            },
            dismissButton = { TextButton(onClick = { showConfirm = false }) { Text(tr("Annuler", "Cancel", "Abbrechen", "Cancelar")) } }
        )
    }

    val priorite = bilan.prioriteActionEnum()
    val situation = bilan.niveauSituationEnum()

    EditorialContainer(
        modifier = modifier.fillMaxSize().windowInsetsPadding(WindowInsets.navigationBars)
            .verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {

            if (bilan.aDejaMordu) AlerteMorsureCard(bilan.nomAfficheHistorique())

            PremiumCard(centered = true) {
                EditorialKicker(tr("Bilan sauvegardé", "Saved assessment", "Gespeicherte Einschätzung", "Evaluación guardada"), centered = true)
                Spacer(modifier = Modifier.height(10.dp))
                Text(bilan.nomAfficheHistorique(), style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(6.dp))
                Text(bilan.dateAffichee(), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(10.dp))
                AccentChip(bilan.profilTypeAffiche())
            }

            PremiumCard(centered = true) {
                EditorialKicker(tr("Synthèse", "Summary", "Zusammenfassung", "Resumen"), centered = true)
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)) {
                    val couleur = when (priorite) {
                        PrioriteAction.FAIBLE -> PremiumPalette.PrioriteFaible
                        PrioriteAction.MODEREE -> PremiumPalette.PrioriteModere
                        PrioriteAction.ELEVEE -> PremiumPalette.PrioriteElevee
                        PrioriteAction.URGENTE -> PremiumPalette.PrioriteUrgente
                    }
                    Box(modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(couleur.copy(alpha = 0.12f)).padding(horizontal = 14.dp, vertical = 8.dp)) {
                        Text("${tr("Priorité : ", "Priority: ", "Priorität: ", "Prioridad: ")}${textePrioriteAction(priorite)}", color = couleur, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.labelLarge)
                    }
                    Box(modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(if (isSystemInDarkTheme()) Color(0xFF342923) else Color(0xFFF0E5DC)).padding(horizontal = 14.dp, vertical = 8.dp)) {
                        Text(texteNiveauSituation(situation), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            PremiumCard(centered = true) {
                EditorialKicker(tr("Carte du profil", "Profile card", "Profilkarte", "Tarjeta del perfil"), centered = true)
                Spacer(modifier = Modifier.height(14.dp))
                QuatreAxesMini(peur = bilan.peur, attachement = bilan.attachement, impulsivite = bilan.impulsivite, reactivite = bilan.reactivite)
            }

            PremiumCard(centered = true) {
                EditorialKicker(tr("Lecture principale", "Main interpretation", "Wichtigste Deutung", "Interpretación principal"), centered = true)
                Spacer(modifier = Modifier.height(10.dp))
                Text(bilan.hypotheseAffichee(), textAlign = TextAlign.Center, style = MaterialTheme.typography.bodyLarge)
            }

            PremiumCard(centered = true) {
                EditorialKicker(tr("Première piste concrète", "First concrete step", "Ein erster konkreter Ansatz", "Primer paso concreto"), centered = true)
                Spacer(modifier = Modifier.height(10.dp))
                Text(bilan.conseilAffiche(), textAlign = TextAlign.Center)
            }

            PremiumCard(centered = true) {
                EditorialKicker(tr("Rappel", "Note", "Zur Erinnerung", "Recuerda"), centered = true)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    tr("Ce bilan est un enregistrement indicatif. La situation de votre chat a pu évoluer depuis.", "This assessment is a record for guidance only. Your cat's situation may have changed since then.", "Diese Einschätzung ist eine Momentaufnahme zur Orientierung. Die Situation Ihrer Katze kann sich seitdem verändert haben.", "Esta evaluación es un registro orientativo. La situación de tu gato puede haber cambiado desde entonces."),
                    textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Button(
                onClick = { showConfirm = true },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSystemInDarkTheme()) Color(0xFF3D1209) else Color(0xFFFFF0EC),
                    contentColor = PremiumPalette.PrioriteUrgente
                )
            ) {
                Icon(Icons.Rounded.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    tr("Supprimer ce bilan", "Delete this assessment", "Diese Einschätzung löschen", "Eliminar esta evaluación"),
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}