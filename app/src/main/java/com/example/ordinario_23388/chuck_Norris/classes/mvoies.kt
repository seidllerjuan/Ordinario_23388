package com.example.ordinario_23388.chuck_Norris.classes

class mvoies {
    fun GenerateContent():List<peliculasSeries>{
        val categoryList = mutableListOf<peliculasSeries>()
        categoryList.add(
            peliculasSeries(
                Nombre = "Mcquade El solitario",
                Imagen = com.example.ordinario_23388.R.drawable.mcquade
            )
        )
        categoryList.add(
            peliculasSeries(
                Nombre = "Prisioneros de guerra",
                Imagen = com.example.ordinario_23388.R.drawable.prisionero
            )
        )
        categoryList.add(
            peliculasSeries(
                Nombre = "Walker Texas Ranger",
                Imagen = com.example.ordinario_23388.R.drawable.texas_ranger
            )
        )
        categoryList.add(
            peliculasSeries(
                Nombre = "Logans War: Bound by honor",
                Imagen = com.example.ordinario_23388.R.drawable.logan
            )
        )


        return categoryList
    }
}