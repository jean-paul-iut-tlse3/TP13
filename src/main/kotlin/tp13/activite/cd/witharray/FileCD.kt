package tp13.activite.cd.withArray

import tp13.activite.cd.CompactDisc

class FileCD (val capacite : Int) {
    /**
     * Classe décrivant une file de CompactDisc (CD)
     */
        init {
            require(capacite > 0) { "La capacité doit être > 0" }
        }
        // Tableau de taille fixe contenant les éléments de la File
        private val elements: Array<CompactDisc?> = arrayOfNulls(capacite)

        private var tete: Int = 0
        private var queue: Int = -1
        private var nbElem = 0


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
            require(this.nbElem!=0) { "Aucun CD dans la file."}
            return this.elements[this.queue]
        }

        /**
         * @return le premier élément de la file.
         */
        fun tete(): CompactDisc? {
            require(this.nbElem!=0)  { "Aucun CD dans la file."}
            return this.elements[this.tete]
        }

        /**
         * @return true si la file est vide, false sinon.
         */
        fun estVide(): Boolean {
            return this.nbElem == 0
        }

        /**
         * Positionne en queue de file le [cd] passé en paramètre.
         *
         * @param cd le compact disc à ajouter à la file
         */
        fun enfile(cd: CompactDisc) {
            require(this.nbElem!=capacite) { "La file est pleine !!!"}
            if (this.queue++ == this.capacite) this.queue = 0
            this.elements[this.queue]=cd
            this.nbElem++
        }

        /**
         * @return le premier élément de la file et le sort de la file.
         */
        fun desenfile(): CompactDisc? {
            require(this.nbElem!=0) { "Aucun CD dans la file."}
            val elem = this.elements[this.tete]
            if (this.tete++ == this.capacite) this.tete = 0
            this.nbElem--
            return elem
        }

        /**
         * Vide la file.
         */
        fun vide() {
            this.tete = 0
            this.queue = -1
            this.nbElem = 0
        }

    }