package com.learnhow2code.paquetdecartes

// Classe Carte avec constructeur paramétré
class Carte(valeur: Int, famille: Famille?) {
    // Declaration enum Familles de cartes
    enum class Famille {
        Pique,
        Coeur,
        Carreau,
        Trèfle
    }

    // Declaration de valeur avec accesseurs
    var valeur = 2 // 2 à 14 (As)
        // Mutateur de valeur (s'assure que la valeur fournie est valide)
        set(value) {
            if (value < 2)
                field = 2
            else if (value > 14) field = 14
            else
                field = value
        }

    // Declaration de famille avec accesseurs
    private var famille = Famille.Pique

    // Initialisation de constructeur paramétré
    init {
        this.valeur = valeur
        if (famille != null) {
            this.famille = famille
        }
    }

    // Retourne une chaîne décrivant textuellement la carte
    fun descriptionTextuelle(): String {
        var s: String // chaîne construite
        s = when (valeur) {
            2 -> "Deux"
            3 -> "Trois"
            4 -> "Quatre"
            5 -> "Cinq"
            6 -> "Six"
            7 -> "Sept"
            8 -> "Huit"
            9 -> "Neuf"
            10 -> "Dix"
            11 -> "Valet"
            12 -> "Dame"
            13 -> "Roi"
            14 -> "As"
            else -> Integer.toString(valeur) // ne devrait jamais se produire
        }

        // On y ajoute ensuite la famille
        s += " de "
        s += when (famille) {
            Famille.Pique -> " Pique"
            Famille.Coeur -> " Coeur"
            Famille.Carreau -> " Carreau"
            Famille.Trèfle -> " Trèfle"
            else -> " ???" // ça ne devrait pas se produire!
        }
        return s
    }

    // Retourne une chaîne décrivant la carte de façon abrégée
    fun descriptionAbregee(): String {
        var s: String // chaîne construite

        // On commence par la valeur de la carte
        s =
            if (valeur == 11) "V"
            else if (valeur == 12) "D"
            else if (valeur == 13) "R"
            else if (valeur == 14) "A"
            else Integer.toString(valeur)

        when (famille) {
            Famille.Pique -> s += '\u2660'
            Famille.Coeur -> s += '\u2764'
            Famille.Carreau -> s += '\u2666'
            Famille.Trèfle -> s += '\u2663'
            else -> s += " ???" // ça ne devrait pas se produire!
        }
        return s
    }

    // Retourne une chaîne décrivant la carte
    override fun toString(): String {
        return descriptionTextuelle() + " (" + descriptionAbregee() + ")"
    }
    // Retourne le nom de drawable (dans R) correspondant a la carte.
    fun getDrawable(): String{
        var drawable: String = when (this.famille) {
            Famille.Pique -> "pique"
            Famille.Coeur -> "coeur"
            Famille.Carreau -> "carreau"
            Famille.Trèfle -> "trefle"
            else -> " ???" // ça ne devrait pas se produire!
        }

        drawable += "_"

        drawable += when (valeur) {
            2 -> "2"
            3 -> "3"
            4 -> "4"
            5 -> "5"
            6 -> "6"
            7 -> "7"
            8 -> "8"
            9 -> "9"
            10 -> "10"
            11 -> "11"
            12 -> "12"
            13 -> "13"
            14 -> "14"
            else -> Integer.toString(valeur) // ne devrait jamais se produire
        }
        return drawable
    }
}