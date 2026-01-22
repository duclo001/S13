package com.example.semaine13

class adaptateurCartes( var context: Context
                        var paquetDeCartes: PaquetDeCartes) { : BaseAdapter() {

override fun getCount(): Int {
    return paquetDeCartes.taille()
}

override fun getItem(position: Int): Any? {
    return paquetDeCartes.getCarte(position = position)
}

override fun getItemId(position: Int): Long {
    return position.toLong()
}






}