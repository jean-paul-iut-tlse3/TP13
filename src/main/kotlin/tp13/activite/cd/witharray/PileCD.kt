package tp13.activite.cd.withArray

import tp13.activite.cd.CompactDisc

class PileCD (val capacite : Int){


    init {
        require(capacite > 0) { "La capacité doit être > 0" }
    }
    // Tableau de taille fixe contenant les éléments de la Pile
    private val elements: Array<CompactDisc?> = arrayOfNulls(capacite)
    private var prochain = 0


    /**
     * retourne le nombre d'éléments dans la pile.
     */
    fun taille(): Int {
        return this.prochain
    }

    /**
     * @return true si la liste est vide, false sinon
     */
    fun estVide(): Boolean {
        return this.prochain == 0
    }
    /**
     * Ajoute le [cd] passé en paramètre en haut de la pile.
     *
     * @param cd le CD à ajouter à la pile.
     */
    fun empile(cd: CompactDisc) {
        require(this.prochain<this.capacite){ "La pile est pleine "}
        this.elements[this.prochain]=cd
        this.prochain++
    }
    /**
     * Sort de la pile le CD actuellement au sommet de la pile.
     *
     * @return le CD sorti du sommet de la pile.
     */
    fun depile(): CompactDisc? {
        require(this.prochain!=0) { "Aucun CD dans la pile."}
        this.prochain--
        val dernier = this.elements[this.prochain]
        // On pense à nettoyer
        this.elements[this.prochain]=null
        return dernier
    }

    /**
     * @return le CD au sommet de la pile.
     */
    fun sommet(): CompactDisc? {
        require(this.prochain!=0) { "Aucun CD dans la pile."}
        return (this.elements[this.prochain-1])
    }
    /**
     * Vide la pile.
     *
     */
    fun vide() {
        // On nettoie ce qui reste
        for (i in 0 until this.prochain) this.elements[i]=null
        this.prochain = 0
    }


}