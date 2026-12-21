package data

import androidx.compose.runtime.mutableStateListOf


object FilmDataSource {
    val films = mutableStateListOf<Film>()
    init{
        //Harry Potter y la piedra filosofal
        val f1=Film()
        f1.id=films.size
        f1.title="Harry Potter y la piedra filosofal"
        f1.director="Chris Columbus"
        f1.imageResId= com.campusdigitalfp.filmoteca.R.drawable.harry_potter_y_la_piedra_filosofal
        f1.comments="Una aventura mágica en Hogwarts"
        f1.format=Film.FORMAT_DVD
        f1.genre=Film.GENRE_ACTION
        f1.imdbUrl="https://www.imdb.com/es-es/title/tt0241527/"
        f1.year=2001
        films.add(f1)

        //Regreso al futuro
        val f2=Film()
        f2.id=films.size
        f2.title="Regreso al futuro"
        f2.director="Robert Zemeckis"
        f2.imageResId= com.campusdigitalfp.filmoteca.R.drawable.regreso_al_futuro
        f2.comments=""
        f2.format=Film.FORMAT_DIGITAL
        f2.genre=Film.GENRE_SCIFI
        f2.imdbUrl="https://www.imdb.com/es-es/title/tt0088763/?ref_=nv_sr_srsg_0_tt_8_nm_0_in_0_q_REGRESo+al"
        f2.year=1985
        films.add(f2)

        //El rey león
        val f3=Film()
        f3.id=films.size
        f3.title="El rey león"
        f3.director="\"Roger Allers, Rob Minkoff"
        f3.imageResId= com.campusdigitalfp.filmoteca.R.drawable.el_rey_leon
        f3.comments="Una historia de crecimiento y responsabilidad"
        f3.format=Film.FORMAT_BLURAY
        f3.genre=Film.GENRE_ACTION
        f3.imdbUrl="https://www.imdb.com/es-es/title/tt0110357/?ref_=nv_sr_srsg_0_tt_7_nm_1_in_0_q_EL+REY+LEON"
        f3.year=1994
        films.add(f3)

        //Los juegos del hambre
        val f4=Film()
        f4.id=films.size
        f4.title="Los juegos del hambre"
        f4.director="Gary Ross"
        f4.imageResId= com.campusdigitalfp.filmoteca.R.drawable.hunger_games
        f4.comments=""
        f4.format=Film.FORMAT_DIGITAL
        f4.genre=Film.GENRE_SCIFI
        f4.imdbUrl="https://www.imdb.com/es-es/title/tt1392170/?ref_=int_alltitles_t_2"
        f4.year=2012
        films.add(f4)

    }
}