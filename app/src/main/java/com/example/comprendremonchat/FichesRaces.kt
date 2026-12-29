package com.laurena.comprendremonchat

// ═══════════════════════════════════════════════════════════
// FICHES RACES — encadré du « Profil de race » (déc. 2026)
// Textes courts tirés des fiches races de laurenaharoy.com,
// avec un lien vers la fiche complète dans la langue de l'appli.
// ═══════════════════════════════════════════════════════════

data class FicheRace(
    val comportement: String,
    val sante: String,
    val esperanceVie: String,
    val url: String
)

private const val SITE = "https://www.laurenaharoy.com"

private fun urlFiche(fr: String, en: String, de: String, es: String): String = when (appLang()) {
    AppLang.EN -> "$SITE/en/breeds/$en/"
    AppLang.DE -> "$SITE/de/rassen/$de/"
    AppLang.ES -> "$SITE/es/razas/$es/"
    else -> "$SITE/fr/races/$fr/"
}

fun titreFicheComportement(): String = tr(
    "Ce qui peut expliquer certains comportements",
    "What can explain some behaviors",
    "Was manches Verhalten erklären kann",
    "Lo que puede explicar ciertos comportamientos")

fun titreFicheSante(): String = tr("Santé à surveiller", "Health points to watch", "Gesundheit im Blick", "Salud a vigilar")

fun titreFicheEsperance(): String = tr("Espérance de vie", "Life expectancy", "Lebenserwartung", "Esperanza de vida")

fun boutonFicheComplete(): String = tr(
    "Lire la fiche complète",
    "Read the full breed guide",
    "Das ganze Rasseporträt lesen",
    "Leer la ficha completa")

/** Fiche de la race à partir de l'identifiant de CategorieRace (null pour « autre »). */
fun ficheRace(id: String): FicheRace? = when (id) {

    "europeen" -> FicheRace(
        tr("Chasseur dans l'âme, il peut, en appartement et faute de stimulation, attaquer les pieds, détruire des objets ou miauler la nuit. Le stress peut aussi déclencher une cystite, avec des urines fréquentes, parfois hors de la litière.",
            "A born hunter, in a flat and without enough stimulation he may attack feet, destroy things or meow at night. Stress can also trigger cystitis, with frequent urination, sometimes outside the litter box.",
            "Als geborener Jäger kann er in der Wohnung und ohne genug Beschäftigung Füße angreifen, Dinge zerstören oder nachts miauen. Stress kann außerdem eine Blasenentzündung auslösen, mit häufigem Urinieren, manchmal neben dem Katzenklo.",
            "Cazador nato: en un piso y sin suficiente estimulación, puede atacar los pies, destrozar objetos o maullar de noche. El estrés también puede provocar una cistitis, con micciones frecuentes, a veces fuera del arenero."),
        tr("Cystite idiopathique, obésité, tartre et gingivite, insuffisance rénale chronique, hyperthyroïdie. Pas de maladie génétique propre à la race.",
            "Idiopathic cystitis, obesity, tartar and gingivitis, chronic kidney disease, hyperthyroidism. No genetic disease specific to the breed.",
            "Idiopathische Blasenentzündung, Übergewicht, Zahnstein und Zahnfleischentzündung, chronische Niereninsuffizienz, Schilddrüsenüberfunktion. Keine rassetypische Erbkrankheit.",
            "Cistitis idiopática, obesidad, sarro y gingivitis, insuficiencia renal crónica, hipertiroidismo. No tiene ninguna enfermedad genética propia de la raza."),
        tr("souvent 15 ans ou plus, beaucoup dépassent 18 ans", "often 15 years or more, many live past 18", "oft 15 Jahre oder mehr, viele werden über 18", "a menudo 15 años o más; muchos superan los 18"),
        urlFiche("chat-europeen", "european-shorthair", "europaeisch-kurzhaar", "europeo-de-pelo-corto"))

    "maine_coon" -> FicheRace(
        tr("Il garde un grand besoin de jeu toute sa vie et supporte mal d'être seul. L'ennui peut se traduire par des destructions, des courses la nuit ou des demandes incessantes.",
            "He keeps a strong need to play all his life and copes poorly with being alone. Boredom can show as destruction, racing around at night or constant demands.",
            "Er behält sein Leben lang ein großes Spielbedürfnis und kommt schlecht damit zurecht, allein zu sein. Langeweile kann sich in Zerstörung, nächtlichem Herumrennen oder ständigem Einfordern zeigen.",
            "Conserva toda su vida una gran necesidad de jugar y lleva mal quedarse solo. El aburrimiento puede traducirse en destrozos, carreras nocturnas o demandas constantes."),
        tr("Cardiomyopathie hypertrophique (maladie du cœur souvent silencieuse), dysplasie de la hanche et du coude, amyotrophie spinale, tartre et gingivite. Une douleur aux articulations peut rendre l'entrée dans la litière difficile et entraîner des pipis à côté.",
            "Hypertrophic cardiomyopathy (an often silent heart disease), hip and elbow dysplasia, spinal muscular atrophy, tartar and gingivitis. Joint pain can make getting into the litter box hard and lead to peeing outside it.",
            "Hypertrophe Kardiomyopathie (eine oft stumme Herzkrankheit), Hüft- und Ellenbogendysplasie, spinale Muskelatrophie, Zahnstein und Zahnfleischentzündung. Gelenkschmerzen können den Einstieg ins Katzenklo erschweren und dazu führen, dass sie daneben pinkelt.",
            "Miocardiopatía hipertrófica (una enfermedad del corazón a menudo silenciosa), displasia de cadera y de codo, atrofia muscular espinal, sarro y gingivitis. El dolor en las articulaciones puede dificultar la entrada al arenero y provocar que orine fuera."),
        tr("12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),
        urlFiche("maine-coon", "maine-coon", "maine-coon", "maine-coon"))

    "persan" -> FicheRace(
        tr("Sensible au stress (déménagement, travaux, visites), il se cache, mange moins ou se lèche. Des poils sales ou emmêlés à l'arrière-train peuvent lui faire éviter le bac.",
            "Sensitive to stress (moving house, building work, visitors), he hides, eats less or over-grooms. Dirty or matted fur around the hindquarters can make him avoid the litter box.",
            "Stressempfindlich (Umzug, Bauarbeiten, Besuch): Er versteckt sich, frisst weniger oder putzt sich übermäßig. Verschmutztes oder verfilztes Fell am Hinterteil kann dazu führen, dass er das Katzenklo meidet.",
            "Sensible al estrés (mudanza, obras, visitas): se esconde, come menos o se lame en exceso. El pelo sucio o enredado en los cuartos traseros puede hacer que evite el arenero."),
        tr("Polykystose rénale, syndrome brachycéphale, problèmes des yeux et des dents, cardiomyopathie hypertrophique.",
            "Polycystic kidney disease, brachycephalic syndrome, eye and dental problems, hypertrophic cardiomyopathy.",
            "Polyzystische Nierenerkrankung, Brachyzephalie-Syndrom, Augen- und Zahnprobleme, hypertrophe Kardiomyopathie.",
            "Poliquistosis renal, síndrome braquicefálico, problemas oculares y dentales, miocardiopatía hipertrófica."),
        tr("12 à 17 ans", "12 to 17 years", "12 bis 17 Jahre", "de 12 a 17 años"),
        urlFiche("persan", "persian", "perserkatze", "persa"))

    "siamois" -> FicheRace(
        tr("Très bavard et très attaché, il peut miauler beaucoup (surtout la nuit) et mal vivre la solitude. Le stress ou l'ennui peut le pousser à se lécher jusqu'à perdre ses poils.",
            "Very talkative and very attached, he may meow a lot (especially at night) and cope badly with being alone. Stress or boredom can push him to lick himself until he loses fur.",
            "Sehr gesprächig und sehr anhänglich: Er kann viel miauen (vor allem nachts) und das Alleinsein schlecht verkraften. Stress oder Langeweile können ihn dazu bringen, sich zu belecken, bis ihm das Fell ausgeht.",
            "Muy hablador y muy apegado, puede maullar mucho (sobre todo de noche) y llevar mal la soledad. El estrés o el aburrimiento pueden llevarlo a lamerse hasta perder pelo."),
        tr("Atrophie progressive de la rétine, amylose hépatique, asthme, tartre et gingivite, queue nouée.",
            "Progressive retinal atrophy, hepatic amyloidosis, asthma, tartar and gingivitis, kinked tail.",
            "Progressive Retinaatrophie, Leberamyloidose, Asthma, Zahnstein und Zahnfleischentzündung, Knickschwanz.",
            "Atrofia progresiva de retina, amiloidosis hepática, asma, sarro y gingivitis, cola anudada."),
        tr("souvent 15 à 20 ans", "often 15 to 20 years", "oft 15 bis 20 Jahre", "a menudo de 15 a 20 años"),
        urlFiche("siamois", "siamese", "siamkatze", "siames"))

    "ragdoll" -> FicheRace(
        tr("Très attaché, il supporte mal de rester seul. Peu bagarreur, il subit les autres chats sans se défendre : il se cache ou se lèche. Sans jeu, il devient sédentaire et grossit.",
            "Very attached, he copes poorly with being left alone. Not a fighter, he puts up with other cats without defending himself: he hides or over-grooms. Without play, he becomes sedentary and gains weight.",
            "Sehr anhänglich, verträgt er das Alleinsein schlecht. Er ist kein Kämpfer und lässt sich von anderen Katzen alles gefallen, ohne sich zu wehren: Er versteckt sich oder putzt sich übermäßig. Ohne Spiel wird er träge und nimmt zu.",
            "Muy apegado, lleva mal quedarse solo. Poco peleón, aguanta a los otros gatos sin defenderse: se esconde o se lame. Sin juego, se vuelve sedentario y engorda."),
        tr("Cardiomyopathie hypertrophique, polykystose rénale, calculs urinaires (surtout chez le mâle), obésité.",
            "Hypertrophic cardiomyopathy, polycystic kidney disease, urinary stones (especially in males), obesity.",
            "Hypertrophe Kardiomyopathie, polyzystische Nierenerkrankung, Harnsteine (vor allem bei Katern), Übergewicht.",
            "Miocardiopatía hipertrófica, poliquistosis renal, cálculos urinarios (sobre todo en machos), obesidad."),
        tr("12 à 17 ans", "12 to 17 years", "12 bis 17 Jahre", "de 12 a 17 años"),
        urlFiche("ragdoll", "ragdoll", "ragdoll", "ragdoll"))

    "bengal" -> FicheRace(
        tr("Très vif, il s'ennuie vite, ce qui donne des destructions, des jeux brutaux et des morsures. Le marquage urinaire est plus fréquent que chez d'autres races, surtout chez le mâle stressé ou quand des chats rôdent dehors.",
            "Very lively, he gets bored quickly, which leads to destruction, rough play and biting. Urine marking is more common than in other breeds, especially in stressed males or when cats roam outside.",
            "Sehr lebhaft, langweilt er sich schnell, was zu Zerstörung, groben Spielen und Bissen führt. Harnmarkieren kommt häufiger vor als bei anderen Rassen, vor allem bei gestressten Katern oder wenn draußen Katzen herumstreifen.",
            "Muy vivo, se aburre rápido, lo que provoca destrozos, juegos bruscos y mordiscos. El marcaje con orina es más frecuente que en otras razas, sobre todo en machos estresados o cuando hay gatos rondando fuera."),
        tr("Cardiomyopathie hypertrophique, déficit en pyruvate kinase, atrophie progressive de la rétine, intestin sensible.",
            "Hypertrophic cardiomyopathy, pyruvate kinase deficiency, progressive retinal atrophy, sensitive digestion.",
            "Hypertrophe Kardiomyopathie, Pyruvatkinase-Mangel, progressive Retinaatrophie, empfindlicher Darm.",
            "Miocardiopatía hipertrófica, déficit de piruvato quinasa, atrofia progresiva de retina, intestino sensible."),
        tr("12 à 16 ans", "12 to 16 years", "12 bis 16 Jahre", "de 12 a 16 años"),
        urlFiche("bengal", "bengal", "bengal", "bengali"))

    "british" -> FicheRace(
        tr("Il n'aime pas être porté ni retenu et peut griffer ou mordre. Sans jeu, il devient sédentaire, grossit et réclame à manger. Le surpoids peut rendre l'entrée dans le bac difficile.",
            "He dislikes being picked up or held and may scratch or bite. Without play, he becomes sedentary, gains weight and begs for food. Being overweight can make getting into the litter box hard.",
            "Er mag es nicht, hochgehoben oder festgehalten zu werden, und kann kratzen oder beißen. Ohne Spiel wird er träge, nimmt zu und bettelt um Futter. Übergewicht kann den Einstieg ins Katzenklo erschweren.",
            "No le gusta que lo cojan ni que lo sujeten, y puede arañar o morder. Sin juego, se vuelve sedentario, engorda y pide comida. El sobrepeso puede dificultar la entrada al arenero."),
        tr("Cardiomyopathie hypertrophique, polykystose rénale, obésité et diabète, tartre et gingivite.",
            "Hypertrophic cardiomyopathy, polycystic kidney disease, obesity and diabetes, tartar and gingivitis.",
            "Hypertrophe Kardiomyopathie, polyzystische Nierenerkrankung, Übergewicht und Diabetes, Zahnstein und Zahnfleischentzündung.",
            "Miocardiopatía hipertrófica, poliquistosis renal, obesidad y diabetes, sarro y gingivitis."),
        tr("12 à 17 ans", "12 to 17 years", "12 bis 17 Jahre", "de 12 a 17 años"),
        urlFiche("british-shorthair", "british-shorthair", "britisch-kurzhaar", "british-shorthair"))

    "abyssin" -> FicheRace(
        tr("Très actif, il fait des bêtises s'il s'ennuie et vit mal l'enfermement (il miaule, gratte aux portes). Le stress peut le pousser à se lécher jusqu'à perdre ses poils.",
            "Very active, he gets into mischief when bored and copes badly with being shut in (he meows, scratches at doors). Stress can push him to lick himself until he loses fur.",
            "Sehr aktiv, stellt er aus Langeweile Unfug an und verträgt es schlecht, eingesperrt zu sein (er miaut, kratzt an Türen). Stress kann ihn dazu bringen, sich zu belecken, bis ihm das Fell ausgeht.",
            "Muy activo, hace travesuras si se aburre y lleva mal el encierro (maúlla, araña las puertas). El estrés puede llevarlo a lamerse hasta perder pelo."),
        tr("Atrophie progressive de la rétine, déficit en pyruvate kinase, amylose rénale, gingivite, luxation de la rotule.",
            "Progressive retinal atrophy, pyruvate kinase deficiency, renal amyloidosis, gingivitis, luxating kneecap.",
            "Progressive Retinaatrophie, Pyruvatkinase-Mangel, Nierenamyloidose, Zahnfleischentzündung, Patellaluxation.",
            "Atrofia progresiva de retina, déficit de piruvato quinasa, amiloidosis renal, gingivitis, luxación de rótula."),
        tr("12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),
        urlFiche("abyssin", "abyssinian", "abessinier", "abisinio"))

    "sacre_birmanie" -> FicheRace(
        tr("Très sociable, il supporte mal la solitude (il miaule, se lèche, fait ses besoins hors de la litière). Il n'aime pas l'agitation. Face à un chat dominant, il subit sans se défendre et peut éviter la litière.",
            "Very sociable, he copes poorly with being alone (he meows, over-grooms, eliminates outside the litter box). He dislikes a hectic home. Faced with a dominant cat, he puts up with it without defending himself and may avoid the litter box.",
            "Sehr gesellig, verträgt er das Alleinsein schlecht (er miaut, putzt sich übermäßig, macht neben das Katzenklo). Trubel mag er nicht. Gegenüber einer dominanten Katze lässt er sich alles gefallen und kann das Katzenklo meiden.",
            "Muy sociable, lleva mal la soledad (maúlla, se lame, hace sus necesidades fuera del arenero). No le gusta el ajetreo. Frente a un gato dominante, lo aguanta sin defenderse y puede evitar el arenero."),
        tr("Cardiomyopathie hypertrophique, insuffisance rénale chronique, tartre et gingivite, surpoids.",
            "Hypertrophic cardiomyopathy, chronic kidney disease, tartar and gingivitis, excess weight.",
            "Hypertrophe Kardiomyopathie, chronische Niereninsuffizienz, Zahnstein und Zahnfleischentzündung, Übergewicht.",
            "Miocardiopatía hipertrófica, insuficiencia renal crónica, sarro y gingivitis, sobrepeso."),
        tr("12 à 16 ans", "12 to 16 years", "12 bis 16 Jahre", "de 12 a 16 años"),
        urlFiche("sacre-de-birmanie", "birman", "heilige-birma", "sagrado-de-birmania"))

    "sphynx" -> FicheRace(
        tr("Très dépendant de la présence humaine, il vit mal la solitude et réclame sans cesse de l'attention quand il s'ennuie. Mal habitué à la toilette, il peut se débattre, griffer ou mordre.",
            "Very dependent on human company, he copes badly with being alone and constantly seeks attention when bored. If not used to grooming, he may struggle, scratch or bite.",
            "Sehr auf menschliche Gesellschaft angewiesen, verkraftet er das Alleinsein schlecht und fordert ständig Aufmerksamkeit, wenn er sich langweilt. Ist er die Pflege nicht gewohnt, kann er sich wehren, kratzen oder beißen.",
            "Muy dependiente de la presencia humana, lleva mal la soledad y reclama atención sin parar cuando se aburre. Si no está acostumbrado al aseo, puede resistirse, arañar o morder."),
        tr("Cardiomyopathie hypertrophique, problèmes de peau, myopathie héréditaire, gingivite.",
            "Hypertrophic cardiomyopathy, skin problems, hereditary myopathy, gingivitis.",
            "Hypertrophe Kardiomyopathie, Hautprobleme, erbliche Myopathie, Zahnfleischentzündung.",
            "Miocardiopatía hipertrófica, problemas de piel, miopatía hereditaria, gingivitis."),
        tr("12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),
        urlFiche("sphynx", "sphynx", "sphynx", "sphynx"))

    "oriental" -> FicheRace(
        tr("Extrêmement attaché, il vit mal les absences (il miaule, détruit, arrête de manger) et réclame à voix haute. Le stress peut le pousser à se lécher jusqu'à perdre ses poils, ou à mâchonner des tissus.",
            "Extremely attached, he copes badly with absences (he meows, destroys things, stops eating) and demands loudly. Stress can push him to lick himself until he loses fur, or to chew fabric.",
            "Extrem anhänglich, verkraftet er Abwesenheiten schlecht (er miaut, zerstört Dinge, hört auf zu fressen) und fordert lautstark. Stress kann ihn dazu bringen, sich kahl zu lecken oder auf Stoffen herumzukauen.",
            "Extremadamente apegado, lleva mal las ausencias (maúlla, destroza, deja de comer) y reclama a voz en grito. El estrés puede llevarlo a lamerse hasta perder pelo o a mordisquear tejidos."),
        tr("Amylose, atrophie progressive de la rétine, asthme, tartre et gingivite.",
            "Amyloidosis, progressive retinal atrophy, asthma, tartar and gingivitis.",
            "Amyloidose, progressive Retinaatrophie, Asthma, Zahnstein und Zahnfleischentzündung.",
            "Amiloidosis, atrofia progresiva de retina, asma, sarro y gingivitis."),
        tr("souvent 15 ans et plus", "often 15 years or more", "oft 15 Jahre und mehr", "a menudo 15 años o más"),
        urlFiche("oriental", "oriental-shorthair", "orientalisch-kurzhaar", "oriental"))

    "thai" -> FicheRace(
        tr("Il vit mal la solitude (il réclame, mâchouille, se lèche), vocalise pour obtenir de l'attention et a du mal à partager son humain.",
            "He copes badly with being alone (he demands, chews, over-grooms), vocalizes to get attention and finds it hard to share his human.",
            "Er verkraftet das Alleinsein schlecht (er fordert, kaut herum, putzt sich übermäßig), ruft, um Aufmerksamkeit zu bekommen, und teilt seinen Menschen nur ungern.",
            "Lleva mal la soledad (reclama, mordisquea, se lame), maúlla para llamar la atención y le cuesta compartir a su humano."),
        tr("Atrophie progressive de la rétine, tartre et gingivite, queue nouée, strabisme.",
            "Progressive retinal atrophy, tartar and gingivitis, kinked tail, squint.",
            "Progressive Retinaatrophie, Zahnstein und Zahnfleischentzündung, Knickschwanz, Schielen.",
            "Atrofia progresiva de retina, sarro y gingivitis, cola anudada, estrabismo."),
        tr("souvent 15 à 20 ans", "often 15 to 20 years", "oft 15 bis 20 Jahre", "a menudo de 15 a 20 años"),
        urlFiche("thai", "thai", "thai", "thai"))

    "norvegien" -> FicheRace(
        tr("Sans arbre à chat solide et sans hauteur, il fait des dégâts. L'ennui peut mener à des attaques de pieds. Voir des chats dehors sans pouvoir sortir peut provoquer du marquage et des tensions avec un autre chat.",
            "Without a sturdy cat tree and high places, he causes damage. Boredom can lead to foot attacks. Seeing cats outside without being able to go out can trigger marking and tension with another cat.",
            "Ohne stabilen Kratzbaum und erhöhte Plätze richtet er Schäden an. Langeweile kann zu Angriffen auf die Füße führen. Katzen draußen zu sehen, ohne hinauszukönnen, kann Markieren und Spannungen mit einer anderen Katze auslösen.",
            "Sin un árbol rascador sólido ni lugares en altura, causa destrozos. El aburrimiento puede llevarlo a atacar los pies. Ver gatos fuera sin poder salir puede provocar marcaje y tensiones con otro gato."),
        tr("Glycogénose de type IV, cardiomyopathie hypertrophique, déficit en pyruvate kinase, dysplasie.",
            "Glycogen storage disease type IV, hypertrophic cardiomyopathy, pyruvate kinase deficiency, dysplasia.",
            "Glykogenspeicherkrankheit Typ IV, hypertrophe Kardiomyopathie, Pyruvatkinase-Mangel, Dysplasie.",
            "Glucogenosis tipo IV, miocardiopatía hipertrófica, déficit de piruvato quinasa, displasia."),
        tr("14 à 16 ans", "14 to 16 years", "14 bis 16 Jahre", "de 14 a 16 años"),
        urlFiche("chat-des-forets-norvegiennes", "norwegian-forest-cat", "norwegische-waldkatze", "bosque-de-noruega"))

    "chartreux" -> FicheRace(
        tr("Gourmand et posé, il devient vite sédentaire et grognon s'il ne joue pas. Très attaché à une personne, il vit mal ses absences. Il a un instinct de chasse marqué.",
            "Greedy and calm, he quickly becomes sedentary and grumpy if he doesn't play. Very attached to one person, he copes badly with their absences. He has a strong hunting instinct.",
            "Verfressen und gelassen, wird er schnell träge und mürrisch, wenn er nicht spielt. Er hängt sehr an einer Person und verkraftet ihre Abwesenheit schlecht. Sein Jagdtrieb ist ausgeprägt.",
            "Glotón y tranquilo, se vuelve rápido sedentario y gruñón si no juega. Muy apegado a una persona, lleva mal sus ausencias. Tiene un instinto de caza marcado."),
        tr("Luxation de la rotule (sa principale faiblesse), obésité, tartre et gingivite.",
            "Luxating kneecap (the breed's main weakness), obesity, tartar and gingivitis.",
            "Patellaluxation (die größte Schwachstelle der Rasse), Übergewicht, Zahnstein und Zahnfleischentzündung.",
            "Luxación de rótula (su principal punto débil), obesidad, sarro y gingivitis."),
        tr("12 à 16 ans, souvent plus", "12 to 16 years, often longer", "12 bis 16 Jahre, oft länger", "de 12 a 16 años, a menudo más"),
        urlFiche("chartreux", "chartreux", "kartaeuser", "cartujo"))

    "savannah" -> FicheRace(
        tr("Il s'ennuie vite et détruit. Le marquage urinaire est fréquent en cas de stress ou de chats qui rôdent dehors. Son instinct de chasse très fort met en danger les petits animaux, et il peut harceler un chat plus calme.",
            "He gets bored quickly and destroys things. Urine marking is common with stress or when cats roam outside. His very strong hunting instinct puts small pets at risk, and he may harass a calmer cat.",
            "Er langweilt sich schnell und zerstört Dinge. Harnmarkieren ist bei Stress oder wenn draußen Katzen herumstreifen häufig. Sein sehr starker Jagdtrieb gefährdet kleine Haustiere, und er kann eine ruhigere Katze bedrängen.",
            "Se aburre rápido y destroza. El marcaje con orina es frecuente con estrés o cuando hay gatos rondando fuera. Su instinto de caza muy fuerte pone en peligro a los animales pequeños, y puede acosar a un gato más tranquilo."),
        tr("Cardiomyopathie hypertrophique, intestin sensible, stérilité fréquente des mâles des premières générations.",
            "Hypertrophic cardiomyopathy, sensitive digestion, frequent sterility in early-generation males.",
            "Hypertrophe Kardiomyopathie, empfindlicher Darm, häufige Unfruchtbarkeit der Kater früher Generationen.",
            "Miocardiopatía hipertrófica, intestino sensible, esterilidad frecuente en los machos de las primeras generaciones."),
        tr("12 à 20 ans", "12 to 20 years", "12 bis 20 Jahre", "de 12 a 20 años"),
        urlFiche("savannah", "savannah", "savannah", "savannah"))

    "siberien" -> FicheRace(
        tr("Peu stimulé, il devient envahissant (il réclame, fait tomber des objets, miaule la nuit). Jeune, il peut mordiller ou griffer s'il a appris à jouer avec les mains. Son instinct de chasse est vif.",
            "Under-stimulated, he becomes intrusive (he demands, knocks things over, meows at night). When young, he may nip or scratch if he learned to play with hands. His hunting instinct is keen.",
            "Ohne genug Beschäftigung wird er aufdringlich (er fordert, wirft Dinge herunter, miaut nachts). Jung kann er knabbern oder kratzen, wenn er gelernt hat, mit Händen zu spielen. Sein Jagdtrieb ist ausgeprägt.",
            "Poco estimulado, se vuelve invasivo (reclama, tira objetos, maúlla de noche). De joven, puede mordisquear o arañar si aprendió a jugar con las manos. Su instinto de caza es vivo."),
        tr("Cardiomyopathie hypertrophique, déficit en pyruvate kinase, prise de poids, boules de poils.",
            "Hypertrophic cardiomyopathy, pyruvate kinase deficiency, weight gain, hairballs.",
            "Hypertrophe Kardiomyopathie, Pyruvatkinase-Mangel, Gewichtszunahme, Haarballen.",
            "Miocardiopatía hipertrófica, déficit de piruvato quinasa, aumento de peso, bolas de pelo."),
        tr("12 à 18 ans", "12 to 18 years", "12 bis 18 Jahre", "de 12 a 18 años"),
        urlFiche("siberien", "siberian-cat", "sibirische-katze", "gato-siberiano"))

    "scottish_fold" -> FicheRace(
        tr("Beaucoup de ses troubles viennent de la douleur articulaire. Il peut grogner ou mordre quand on le touche, sauter moins, et faire ses besoins hors du bac s'il a mal pour l'enjamber.",
            "Many of his problems come from joint pain. He may growl or bite when touched, jump less, and eliminate outside the litter box if stepping over the edge hurts.",
            "Viele seiner Probleme kommen von Gelenkschmerzen. Er kann knurren oder beißen, wenn man ihn berührt, weniger springen und neben das Katzenklo machen, wenn ihm das Hineinsteigen wehtut.",
            "Muchos de sus problemas vienen del dolor articular. Puede gruñir o morder cuando lo tocan, saltar menos y hacer sus necesidades fuera del arenero si le duele pasar por encima del borde."),
        tr("Ostéochondrodysplasie (liée aux oreilles pliées), cardiomyopathie hypertrophique, polykystose rénale, otites.",
            "Osteochondrodysplasia (linked to the folded ears), hypertrophic cardiomyopathy, polycystic kidney disease, ear infections.",
            "Osteochondrodysplasie (verbunden mit den Faltohren), hypertrophe Kardiomyopathie, polyzystische Nierenerkrankung, Ohrentzündungen.",
            "Osteocondrodisplasia (ligada a las orejas plegadas), miocardiopatía hipertrófica, poliquistosis renal, otitis."),
        tr("11 à 15 ans", "11 to 15 years", "11 bis 15 Jahre", "de 11 a 15 años"),
        urlFiche("scottish-fold", "scottish-fold", "scottish-fold", "scottish-fold"))

    "exotic" -> FicheRace(
        tr("Peu sportif, il devient vite sédentaire. Sensible aux changements, il se cache, mange moins ou se lèche. Très attaché, il vit mal les longues absences.",
            "Not very sporty, he quickly becomes sedentary. Sensitive to change, he hides, eats less or over-grooms. Very attached, he copes badly with long absences.",
            "Wenig sportlich, wird er schnell träge. Empfindlich gegenüber Veränderungen, versteckt er sich, frisst weniger oder putzt sich übermäßig. Sehr anhänglich, verkraftet er lange Abwesenheiten schlecht.",
            "Poco deportista, se vuelve rápido sedentario. Sensible a los cambios, se esconde, come menos o se lame. Muy apegado, lleva mal las ausencias largas."),
        tr("Polykystose rénale, syndrome brachycéphale, larmoiement et ulcères de la cornée, problèmes dentaires, cardiomyopathie hypertrophique.",
            "Polycystic kidney disease, brachycephalic syndrome, runny eyes and corneal ulcers, dental problems, hypertrophic cardiomyopathy.",
            "Polyzystische Nierenerkrankung, Brachyzephalie-Syndrom, Tränenfluss und Hornhautgeschwüre, Zahnprobleme, hypertrophe Kardiomyopathie.",
            "Poliquistosis renal, síndrome braquicefálico, lagrimeo y úlceras de córnea, problemas dentales, miocardiopatía hipertrófica."),
        tr("12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),
        urlFiche("exotic-shorthair", "exotic-shorthair", "exotic-shorthair", "exotico-de-pelo-corto"))

    "bleu_russe" -> FicheRace(
        tr("Timide, il se cache face aux inconnus. Les changements le stressent : il se cache, mange moins, se lèche. Très attaché, il vit mal les longues absences.",
            "Shy, he hides from strangers. Changes stress him: he hides, eats less, over-grooms. Very attached, he copes badly with long absences.",
            "Schüchtern, versteckt er sich vor Fremden. Veränderungen stressen ihn: Er versteckt sich, frisst weniger, putzt sich übermäßig. Sehr anhänglich, verkraftet er lange Abwesenheiten schlecht.",
            "Tímido, se esconde ante los desconocidos. Los cambios lo estresan: se esconde, come menos, se lame. Muy apegado, lleva mal las ausencias largas."),
        tr("Obésité, cystite idiopathique (liée au stress), tartre et gingivite.",
            "Obesity, idiopathic cystitis (linked to stress), tartar and gingivitis.",
            "Übergewicht, idiopathische Blasenentzündung (stressbedingt), Zahnstein und Zahnfleischentzündung.",
            "Obesidad, cistitis idiopática (ligada al estrés), sarro y gingivitis."),
        tr("souvent 15 à 20 ans", "often 15 to 20 years", "oft 15 bis 20 Jahre", "a menudo de 15 a 20 años"),
        urlFiche("bleu-russe", "russian-blue", "russisch-blau", "azul-ruso"))

    "angora_turc" -> FicheRace(
        tr("S'il ne se dépense pas, il fait des bêtises et réclame sans cesse. Il aime tout contrôler et peut mal accepter un nouvel animal. Il supporte mal la solitude.",
            "If he doesn't burn off energy, he gets into mischief and demands constantly. He likes to control everything and may not accept a new animal well. He copes poorly with being alone.",
            "Wenn er sich nicht austoben kann, stellt er Unfug an und fordert ständig. Er will alles kontrollieren und kann ein neues Tier schlecht akzeptieren. Das Alleinsein verträgt er schlecht.",
            "Si no gasta energía, hace travesuras y reclama sin parar. Le gusta controlarlo todo y puede aceptar mal a un animal nuevo. Lleva mal la soledad."),
        tr("Surdité congénitale (pelage blanc, yeux bleus ou impairs), cardiomyopathie hypertrophique, ataxie héréditaire.",
            "Congenital deafness (white coat, blue or odd eyes), hypertrophic cardiomyopathy, hereditary ataxia.",
            "Angeborene Taubheit (weißes Fell, blaue oder verschiedenfarbige Augen), hypertrophe Kardiomyopathie, erbliche Ataxie.",
            "Sordera congénita (pelaje blanco, ojos azules o de distinto color), miocardiopatía hipertrófica, ataxia hereditaria."),
        tr("12 à 18 ans", "12 to 18 years", "12 bis 18 Jahre", "de 12 a 18 años"),
        urlFiche("angora-turc", "turkish-angora", "tuerkisch-angora", "angora-turco"))

    "devon_rex" -> FicheRace(
        tr("Il supporte mal la solitude. Très gourmand, il vole la nourriture. S'il s'ennuie, il invente ses propres jeux, comme la chasse aux pieds ou l'escalade des rideaux.",
            "He copes poorly with being alone. Very greedy, he steals food. When bored, he invents his own games, like hunting feet or climbing curtains.",
            "Das Alleinsein verträgt er schlecht. Sehr verfressen, stiehlt er Futter. Wenn er sich langweilt, erfindet er eigene Spiele, etwa Jagd auf Füße oder Klettern an Vorhängen.",
            "Lleva mal la soledad. Muy glotón, roba comida. Si se aburre, inventa sus propios juegos, como cazar pies o trepar por las cortinas."),
        tr("Myopathie héréditaire, cardiomyopathie hypertrophique, luxation de la rotule, peau grasse et cérumen abondant.",
            "Hereditary myopathy, hypertrophic cardiomyopathy, luxating kneecap, oily skin and heavy earwax.",
            "Erbliche Myopathie, hypertrophe Kardiomyopathie, Patellaluxation, fettige Haut und viel Ohrenschmalz.",
            "Miopatía hereditaria, miocardiopatía hipertrófica, luxación de rótula, piel grasa y abundante cerumen."),
        tr("12 à 16 ans", "12 to 16 years", "12 bis 16 Jahre", "de 12 a 16 años"),
        urlFiche("devon-rex", "devon-rex", "devon-rex", "devon-rex"))

    "somali" -> FicheRace(
        tr("S'il s'ennuie, il grimpe partout, fait tomber les objets et explore les placards. Son énergie de chasseur peut se reporter sur les mains et les chevilles, et il vit mal la solitude.",
            "If bored, he climbs everywhere, knocks things over and explores the cupboards. His hunting energy can turn to hands and ankles, and he copes poorly with being alone.",
            "Langweilt er sich, klettert er überall hinauf, wirft Gegenstände herunter und erkundet die Schränke. Seine Jagdenergie kann sich auf Hände und Knöchel richten, und er verträgt das Alleinsein schlecht.",
            "Si se aburre, trepa por todas partes, tira objetos y explora los armarios. Su energía de cazador puede dirigirse a las manos y los tobillos, y lleva mal la soledad."),
        tr("Déficit en pyruvate kinase, atrophie progressive de la rétine, amylose rénale, gingivite et maladie parodontale.",
            "Pyruvate kinase deficiency, progressive retinal atrophy, renal amyloidosis, gingivitis and periodontal disease.",
            "Pyruvatkinase-Mangel, progressive Retinaatrophie, Nierenamyloidose, Zahnfleischentzündung und Parodontitis.",
            "Déficit de piruvato quinasa, atrofia progresiva de retina, amiloidosis renal, gingivitis y enfermedad periodontal."),
        tr("12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),
        urlFiche("somali", "somali", "somali", "somali"))

    "burmese" -> FicheRace(
        tr("Seul, il peut miauler, détruire ou se lécher excessivement. Il réclame bruyamment l'attention, et certains tètent ou avalent de la laine, des vêtements ou des élastiques.",
            "Alone, he may meow, destroy things or over-groom. He noisily demands attention, and some suck on or swallow wool, clothes or hair ties.",
            "Allein kann er miauen, zerstören oder sich übermäßig putzen. Er fordert lautstark Aufmerksamkeit, und manche nuckeln an Wolle, Kleidung oder Haargummis oder verschlucken sie.",
            "Solo, puede maullar, destrozar o lamerse en exceso. Reclama atención ruidosamente, y algunos chupan o tragan lana, ropa o gomas del pelo."),
        tr("Diabète, hypokaliémie (faiblesse musculaire), syndrome douloureux oro-facial, gangliosidose (rare).",
            "Diabetes, hypokalemia (muscle weakness), orofacial pain syndrome, gangliosidosis (rare).",
            "Diabetes, Hypokaliämie (Muskelschwäche), orofaziales Schmerzsyndrom, Gangliosidose (selten).",
            "Diabetes, hipopotasemia (debilidad muscular), síndrome de dolor orofacial, gangliosidosis (rara)."),
        tr("12 à 16 ans", "12 to 16 years", "12 bis 16 Jahre", "de 12 a 16 años"),
        urlFiche("burmese", "burmese", "burma", "burmes"))

    "cornish_rex" -> FicheRace(
        tr("S'il s'ennuie, il ouvre les placards, fait tomber les objets et vole la nourriture. Très joueur, il peut mordre les mains et les pieds, et il vit mal la solitude.",
            "If bored, he opens cupboards, knocks things over and steals food. Very playful, he may bite hands and feet, and he copes poorly with being alone.",
            "Langweilt er sich, öffnet er Schränke, wirft Gegenstände herunter und stiehlt Futter. Sehr verspielt, kann er in Hände und Füße beißen, und er verträgt das Alleinsein schlecht.",
            "Si se aburre, abre los armarios, tira objetos y roba comida. Muy juguetón, puede morder manos y pies, y lleva mal la soledad."),
        tr("Cardiomyopathie hypertrophique, peau grasse et coups de soleil, luxation de la rotule, particularités de groupe sanguin.",
            "Hypertrophic cardiomyopathy, oily skin and sunburn, luxating kneecap, blood group particularities.",
            "Hypertrophe Kardiomyopathie, fettige Haut und Sonnenbrand, Patellaluxation, Besonderheiten der Blutgruppe.",
            "Miocardiopatía hipertrófica, piel grasa y quemaduras solares, luxación de rótula, particularidades del grupo sanguíneo."),
        tr("11 à 15 ans", "11 to 15 years", "11 bis 15 Jahre", "de 11 a 15 años"),
        urlFiche("cornish-rex", "cornish-rex", "cornish-rex", "cornish-rex"))

    "mau_egyptien" -> FicheRace(
        tr("Il peut se cacher longtemps lors d'une visite, d'un déménagement ou d'une arrivée. Sans assez de dépense, il court partout la nuit, et manipulé contre son gré, il peut griffer ou mordre.",
            "He may hide for a long time during a visit, a move or a new arrival. Without enough exercise he races around at night, and handled against his will he may scratch or bite.",
            "Bei Besuch, Umzug oder Neuzugang kann er sich lange verstecken. Ohne genug Auslastung rast er nachts herum, und gegen seinen Willen angefasst, kann er kratzen oder beißen.",
            "Puede esconderse mucho tiempo durante una visita, una mudanza o una llegada. Sin suficiente desgaste corre por todas partes de noche, y si se le manipula contra su voluntad puede arañar o morder."),
        tr("Cardiomyopathie hypertrophique, déficit en pyruvate kinase, calculs urinaires.",
            "Hypertrophic cardiomyopathy, pyruvate kinase deficiency, urinary stones.",
            "Hypertrophe Kardiomyopathie, Pyruvatkinase-Mangel, Harnsteine.",
            "Miocardiopatía hipertrófica, déficit de piruvato quinasa, cálculos urinarios."),
        tr("12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),
        urlFiche("mau-egyptien", "egyptian-mau", "aegyptische-mau", "mau-egipcio"))

    "turc_van" -> FicheRace(
        tr("Il n'aime pas être porté ni retenu, et peut griffer ou mordre si on insiste. S'il s'ennuie, il grimpe partout et joue dans les gamelles d'eau, et il partage mal son territoire avec d'autres chats.",
            "He doesn't like being carried or held, and may scratch or bite if you insist. If bored, he climbs everywhere and plays in water bowls, and he finds it hard to share his territory with other cats.",
            "Er mag nicht getragen oder festgehalten werden und kann kratzen oder beißen, wenn man darauf besteht. Langweilt er sich, klettert er überall hinauf und spielt in den Wassernäpfen, und er teilt sein Revier nur ungern mit anderen Katzen.",
            "No le gusta que lo lleven en brazos ni que lo sujeten, y puede arañar o morder si se insiste. Si se aburre, trepa por todas partes y juega en los cuencos de agua, y le cuesta compartir su territorio con otros gatos."),
        tr("Cardiomyopathie hypertrophique, surdité possible chez les chats aux yeux bleus, tendance à grossir.",
            "Hypertrophic cardiomyopathy, possible deafness in blue-eyed cats, tendency to put on weight.",
            "Hypertrophe Kardiomyopathie, mögliche Taubheit bei blauäugigen Katzen, Neigung zum Zunehmen.",
            "Miocardiopatía hipertrófica, posible sordera en los gatos de ojos azules, tendencia a engordar."),
        tr("12 à 17 ans", "12 to 17 years", "12 bis 17 Jahre", "de 12 a 17 años"),
        urlFiche("turc-de-van", "turkish-van", "tuerkisch-van", "van-turco"))

    "british_longhair" -> FicheRace(
        tr("Très calme, il peut passer ses journées à dormir et à manger s'il n'est pas stimulé. Il n'aime pas être porté, et un changement (déménagement, nouvel animal) peut le pousser à se cacher ou à moins manger.",
            "Very calm, he may spend his days sleeping and eating if not stimulated. He doesn't like being carried, and a change (moving house, a new animal) can make him hide or eat less.",
            "Sehr ruhig, kann er seine Tage mit Schlafen und Fressen verbringen, wenn er nicht angeregt wird. Er mag nicht getragen werden, und eine Veränderung (Umzug, neues Tier) kann ihn dazu bringen, sich zu verstecken oder weniger zu fressen.",
            "Muy tranquilo, puede pasarse el día durmiendo y comiendo si no se le estimula. No le gusta que lo lleven en brazos, y un cambio (mudanza, animal nuevo) puede hacer que se esconda o coma menos."),
        tr("Cardiomyopathie hypertrophique, polykystose rénale, obésité, gingivite.",
            "Hypertrophic cardiomyopathy, polycystic kidney disease, obesity, gingivitis.",
            "Hypertrophe Kardiomyopathie, polyzystische Nierenerkrankung, Übergewicht, Zahnfleischentzündung.",
            "Miocardiopatía hipertrófica, poliquistosis renal, obesidad, gingivitis."),
        tr("12 à 17 ans", "12 to 17 years", "12 bis 17 Jahre", "de 12 a 17 años"),
        urlFiche("british-longhair", "british-longhair", "britisch-langhaar", "british-longhair"))

    "balinais" -> FicheRace(
        tr("Il « parle » beaucoup et fort, et peut réclamer avec insistance, surtout la nuit. Seul, il peut miauler, détruire ou se lécher excessivement, et s'il s'ennuie, il explore et ouvre les placards.",
            "He \"talks\" a lot and loudly, and may demand insistently, especially at night. Alone, he may meow, destroy things or over-groom, and if bored he explores and opens cupboards.",
            "Er „spricht“ viel und laut und kann beharrlich fordern, vor allem nachts. Allein kann er miauen, zerstören oder sich übermäßig putzen, und langweilt er sich, erkundet er alles und öffnet Schränke.",
            "«Habla» mucho y alto, y puede reclamar con insistencia, sobre todo de noche. Solo, puede maullar, destrozar o lamerse en exceso, y si se aburre lo explora todo y abre los armarios."),
        tr("Atrophie progressive de la rétine, léger strabisme sans gravité, amylose hépatique, asthme, tartre et gingivite.",
            "Progressive retinal atrophy, harmless slight squint, hepatic amyloidosis, asthma, tartar and gingivitis.",
            "Progressive Retinaatrophie, harmloses leichtes Schielen, Leberamyloidose, Asthma, Zahnstein und Zahnfleischentzündung.",
            "Atrofia progresiva de retina, ligero estrabismo sin gravedad, amiloidosis hepática, asma, sarro y gingivitis."),
        tr("12 à 18 ans", "12 to 18 years", "12 bis 18 Jahre", "de 12 a 18 años"),
        urlFiche("balinais", "balinese", "balinese", "balines"))

    else -> null
}
