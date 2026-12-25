package com.example.mycity.data

import com.example.mycity.model.CitySpot
import com.example.mycity.model.SpotCategory
import com.example.mycity.R


object SpotsRepository {
    val spots: List<CitySpot> = listOf(
        // Рестораны
        CitySpot(
            1, "Грузинское бистро", "пр. Советский, 44", "4.8",
            "Уютное заведение с традиционной грузинской кухней, горячими хачапури, хинкали и блюдами на мангале.",
            R.drawable.gruzinskoe_bistro, SpotCategory.RESTAURANTS
        ),
        CitySpot(
            2, "Империя", "ул. Красноармейская, 120", "4.7",
            "Ресторан с классическим интерьером, банкетными залами и разнообразным меню европейской кухни.",
            R.drawable.imperia, SpotCategory.RESTAURANTS
        ),
        CitySpot(
            3, "Прованс", "пр. Ленина, 33", "4.8",
            "Атмосферный ресторан во французском стиле с авторскими блюдами, десертами и спокойной обстановкой.",
            R.drawable.provans, SpotCategory.RESTAURANTS
        ),


        // Парки
        CitySpot(
            4, "Парк Антошка", "пр. Ленина, 39А", "4.7",
            "Городской парк развлечений и прогулок рядом с набережной Искитимки, популярный для семейного отдыха.",
            R.drawable.antoskhka, SpotCategory.PARKS
        ),
        CitySpot(
            5, "Парк Ангелов", "пр. Ленина, 35", "4.9",
            "Современный мемориальный парк с музыкальной башней, искусственным водопадом и зелёными аллеями.",
            R.drawable.park_angelov, SpotCategory.PARKS
        ),
        CitySpot(
            6, "Парк Победы им. Г.К. Жукова", "ул. Мичурина, 13", "4.9",
            "Благоустроенный парк с прогулочными дорожками, выставкой военной техники и зонами отдыха у реки.",
            R.drawable.park_zukova, SpotCategory.PARKS
        ),


        // Кофейни
        CitySpot(
            7, "CoffeeLand", "пр. Советский, 35", "4.7",
            "Кофейня с большим выбором классического и авторского кофе, десертов и напитков навынос.",
            R.drawable.coffeland, SpotCategory.CAFES
        ),
        CitySpot(
            8, "Ростерия", "ул. Весенняя, 15", "4.8",
            "Локальная кофейня со свежей обжаркой зерна, альтернативными способами заваривания и выпечкой.",
            R.drawable.rosteria, SpotCategory.CAFES
        ),
        CitySpot(
            9, "Traveler's Coffee", "пр. Советский, 32", "4.7",
            "Популярная сеть кофеен в центре города с завтраками, десертами и удобными местами для работы.",
            R.drawable.travalers_coffe, SpotCategory.CAFES
        ),


        // Кинотеатры
        CitySpot(
            10, "Космос", "ул. Дзержинского, 2", "4.7",
            "Один из старейших кинотеатров Кемерово с обновлёнными залами, качественным звуком и широким репертуаром.",
            R.drawable.kosmos, SpotCategory.CINEMAS
        ),
        CitySpot(
            11, "Rio Cinema", "пр. Советский, 42", "4.7",
            "Современный кинотеатр с комфортными креслами, несколькими залами и удобным расположением.",
            R.drawable.rio, SpotCategory.CINEMAS
        ),
        CitySpot(
            12, "Юбилейный", "пр. Ленина, 59А", "4.8",
            "Кинотеатр в ТРК «Променад-3» с уютными залами, свежими премьерами и фуд-кортом рядом.",
            R.drawable.yubileyniy, SpotCategory.CINEMAS
        ),


        // ТЦ
        CitySpot(
            13, "ТЦ Гринвич", "пр. Молодёжный, 2", "4.6",
            "Компактный торговый центр в районе ФПК с магазинами, кафе и повседневными сервисами.",
            R.drawable.grinvich, SpotCategory.MALLS
        ),
        CitySpot(
            14, "ТРЦ Лапландия", "пр. Октябрьский, 34", "4.8",
            "Один из крупнейших торгово-развлекательных центров города с магазинами, фуд-кортом и кинотеатром.",
            R.drawable.laplandiya, SpotCategory.MALLS
        ),
        CitySpot(
            15, "ТЦ Летосити", "пр. Московский, 19", "4.8",
            "Современный торговый центр с панорамными окнами, просторным фуд-кортом и зонами отдыха.",
            R.drawable.leto, SpotCategory.MALLS
        )
    )


    fun getByCategory(category: SpotCategory): List<CitySpot> =
        spots.filter { it.category == category }
}



