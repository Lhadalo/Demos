package com.example.demoproject.presentation.screens.sharedtransition.example2.data

import androidx.compose.ui.graphics.Color
import com.example.demoproject.R
import com.example.demoproject.presentation.screens.sharedtransition.example2.model.Album
import com.example.demoproject.presentation.screens.sharedtransition.example2.model.AlbumColor
import com.example.demoproject.presentation.screens.sharedtransition.example2.model.AlbumWithColor

object FakeDataProvider {
    fun getAlbums(): List<Album> {
        return listOf(
            Album(
                id = 0,
                title = "It happened Quiet",
                author = "Aurora",
                year = 2018,
                description = getLoremIpsumDescription(0),
                cover = R.drawable.img_album_01
            ),
            Album(
                id = 1,
                title = "All My Daemons",
                author = "Aurora",
                year = 2016,
                description = getLoremIpsumDescription(1),
                cover = R.drawable.img_album_02
            ),
            Album(
                id = 2,
                title = "Running",
                author = "Aurora",
                year = 2015,
                description = getLoremIpsumDescription(2),
                cover = R.drawable.img_album_03
            ),
            Album(
                id = 3,
                title = "Paradise",
                author = "Aurora",
                year = 2015,
                description = getLoremIpsumDescription(3),
                cover = R.drawable.img_album_04
            ),
            Album(
                id = 4,
                title = "Heroz Falling",
                author = "Aurora",
                year = 2015,
                description = getLoremIpsumDescription(4),
                cover = R.drawable.img_album_05
            ),
            Album(
                id = 5,
                title = "Better World",
                author = "Aurora",
                year = 2015,
                description = getLoremIpsumDescription(5),
                cover = R.drawable.img_album_06
            ),
            Album(
                id = 6,
                title = "Master Memories",
                author = "Aurora",
                year = 2015,
                description = getLoremIpsumDescription(6),
                cover = R.drawable.img_album_07
            ),
            Album(
                id = 7,
                title = "Chamber",
                author = "Aurora",
                year = 2015,
                description = getLoremIpsumDescription(7),
                cover = R.drawable.img_album_08
            ),
            Album(
                id = 8,
                title = "It happened Quiet",
                author = "Aurora",
                year = 2018,
                description = getLoremIpsumDescription(8),
                cover = R.drawable.admit_it
            ),
            Album(
                id = 9,
                title = "All My Daemons",
                author = "Aurora",
                year = 2016,
                description = getLoremIpsumDescription(9),
                cover = R.drawable.all_i_need
            ),
            Album(
                id = 10,
                title = "Running",
                author = "Aurora",
                year = 2015,
                description = getLoremIpsumDescription(10),
                cover = R.drawable.are_you_okay
            ),
            Album(
                id = 11,
                title = "Paradise",
                author = "Aurora",
                year = 2015,
                description = getLoremIpsumDescription(11),
                cover = R.drawable.beacon
            ),
        )
    }

    fun getAlbumColor(): AlbumColor {
        return AlbumColor(
            background = Color.LightGray,
            accent = Color.Magenta,
            content = Color.Black
        )
    }

    fun getAlbumsWithColor(): List<AlbumWithColor> {
        val albums = getAlbums()
        val albumColor = getAlbumColor()

        return listOf(
            AlbumWithColor(albums[0], albumColor),
            AlbumWithColor(albums[1], albumColor),
            AlbumWithColor(albums[2], albumColor),
            AlbumWithColor(albums[3], albumColor),
            AlbumWithColor(albums[4], albumColor),
            AlbumWithColor(albums[5], albumColor),
            AlbumWithColor(albums[6], albumColor),
            AlbumWithColor(albums[7], albumColor),
            AlbumWithColor(albums[8], albumColor),
            AlbumWithColor(albums[9], albumColor),
            AlbumWithColor(albums[10], albumColor),
            AlbumWithColor(albums[11], albumColor)
        )
    }

    private val loremIpsums = arrayOf(
        "Voluptate laboris enim irure dolore sint eiusmod mollit consequat aute magna. Exercitation eu enim fugiat voluptate fugiat cupidatat irure. Ex laborum incididunt ut aliquip.",
        "Sit nostrud Lorem culpa commodo ea esse. Consectetur proident non nisi minim dolor qui qui sunt nisi laboris do anim labore sunt deserunt. Exercitation sunt consectetur amet reprehenderit. Proident ea esse quis consectetur ipsum id cillum incididunt velit.",
        "Labore tempor elit consequat. Amet in laborum deserunt exercitation aliqua. Qui eu sit qui. Occaecat non consequat esse sint magna ut incididunt sit exercitation fugiat aute ea pariatur. Labore tempor elit consequat. Amet in laborum deserunt exercitation aliqua. Qui eu sit qui. Occaecat non consequat esse sint magna ut incididunt sit exercitation fugiat aute ea pariatur.",
        "Nisi irure aliquip ea id aute velit aliquip eu eu ex eiusmod irure laborum nisi. Quis tempor dolor ea culpa nisi eu magna et labore velit nulla consectetur ullamco consequat. Enim eu magna eu sint exercitation aute do irure minim. Consectetur ut aliqua est proident voluptate minim. Amet irure veniam occaecat eiusmod dolor deserunt consectetur sint id cupidatat Lorem duis ullamco deserunt.",
        "Ea eu sint aliquip ad occaecat irure sit non esse tempor culpa. Voluptate ea tempor nostrud est. Ut qui ad cupidatat in cupidatat elit exercitation culpa qui officia excepteur dolor officia et qui. Anim sint fugiat nostrud cupidatat. Ipsum irure occaecat ex pariatur. Esse duis ut anim eu duis ad. Ipsum elit commodo sit ut officia.",
        "Nostrud minim consectetur commodo sit aliqua ut voluptate minim labore commodo aliqua aliqua dolor. Reprehenderit id anim labore do ad amet veniam anim consequat fugiat veniam irure ullamco tempor. Dolore ea deserunt incididunt cillum excepteur aliquip aliqua et eiusmod. Sit sunt aute ea ullamco eiusmod deserunt elit consequat cillum. Et dolore irure qui sit sint incididunt. Ut Lorem proident sint proident ipsum qui do ipsum quis do.",
    )

    fun getLoremIpsumDescription(index: Int): String {
        return loremIpsums[index % loremIpsums.size]
    }
}