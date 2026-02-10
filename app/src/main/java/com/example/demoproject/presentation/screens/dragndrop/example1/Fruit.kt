package com.example.demoproject.presentation.screens.dragndrop.example1

data class Fruit(
    val id: Int,
    val name: String,
    val emoji: String
) {
    companion object {
        fun samples(): Array<Fruit> {
            return arrayOf(
                Fruit(
                    id = 0,
                    name = "Apple",
                    emoji = "\uD83C\uDF4E"
                ),
                Fruit(
                    id = 1,
                    name = "Banana",
                    emoji = "\uD83C\uDF4C"
                ),
                Fruit(
                    id = 2,
                    name = "Cherry",
                    emoji = "\uD83C\uDF52"
                ),
                Fruit(
                    id = 3,
                    name = "Kiwi",
                    emoji = "\uD83E\uDD5D"
                ),
                Fruit(
                    id = 4,
                    name = "Strawberry",
                    emoji = "\uD83C\uDF53"
                ),
                Fruit(
                    id = 5,
                    name = "Ananas",
                    emoji = "\uD83C\uDF4D"
                ),
            )
        }
    }
}