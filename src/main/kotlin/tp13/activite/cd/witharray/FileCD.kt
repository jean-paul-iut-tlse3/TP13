import tp13.activite.cd.CompactDisc

class FileCD (val capacite : Int = 3 ) {
    /**
     * Classe décrivant une file de CompactDisc (CD)
     * utilisant un tableau circulaire
     */

    private var tete : Int
    private var queue : Int
    private var nbElem : Int

    init {
        this.tete = 0
        this.queue = -1
        this.nbElem = 0
        require(this.capacite > 0) { "La capacité doit être > 0" }
    }

    // Tableau de taille fixe contenant les éléments de la File
    // initialisé avec des pointeurs null
    private val elements: Array<CompactDisc?> = arrayOfNulls(capacite)
    /**
         * @return le nombre d'éléments dans la file.
         */
        fun taille(): Int {
            return this.nbElem
        }

        /**
         * @return le dernier élément de la file.
         */
        fun queue(): CompactDisc? {
            check(this.nbElem!=0) { "Aucun CD dans la file."}
            return this.elements[this.queue]
        }

        /**
         * @return le premier élément de la file.
         */
        fun tete(): CompactDisc? {
            check(this.nbElem!=0)  { "Aucun CD dans la file."}
            return this.elements[this.tete]
        }

    /**
     * @return true si la file est vide, false sinon.
     */
    fun estVide(): Boolean {
        return this.nbElem == 0
    }

    /**
     * @return true si la file est pleine, false sinon.
     */
    fun estPleine(): Boolean {
        return this.nbElem == this.capacite
    }

    /**
         * Positionne en queue de file le [cd] passé en paramètre.
         *
         * @param cd le compact disc à ajouter à la file
         */
        fun enfile(cd: CompactDisc) {
            check(this.nbElem != this.capacite) { "La file est pleine !!!"}
            this.queue++
            if (this.queue == this.capacite) this.queue = 0
            this.elements[this.queue]=cd
            this.nbElem++
        }

        /**
         * @return le premier élément de la file et le sort de la file.
         */
        fun desenfile():CompactDisc? {
            check(this.nbElem!=0) { "Aucun CD dans la file."}
            // On récupère l'élément en tête tout en mettant à jour la tête
            val enTete = this.elements[this.tete]
            // On libère potentiellement l'élément en tête tout en mettant à jour la tête
            this.elements[this.tete++]=null
            // On effectue le modulo pour simuler l'aspect circulaire
            if (this.tete == this.capacite) this.tete = 0
            // Mise à jour du nombre d'éléments dans la file
            this.nbElem--

            return enTete
        }

        /**
         * Vide proprement la file afin que tous les objets soit libérés
         */
        fun vide() {
            // On libère potentiellement tous les éléments
            for (i in 0 ..< this.capacite) this.elements[i]=null
            // On repositionne tous les attributs
            this.tete=0
            this.queue=-1
            this.nbElem=0
        }

    }