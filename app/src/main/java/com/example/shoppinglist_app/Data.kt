package com.example.shoppinglist_app

import androidx.annotation.DrawableRes
import java.time.LocalDate
import java.time.format.DateTimeFormatter

const val DEBUG_TAG = "GIO"

enum class ActivityLevel(val multiplier: Double) {
    // Appunti: Questo è un enum di associazione:
    //          Oltre a dichiarare i possibili valori, ne definisce per
    //          ognuno di essi altri valori associati.
    Sedentary(1.2), Light(1.375),
    Moderate(1.55), Intense(1.725),
}

//TODO: Aggiungi email qui, mentre l'username se lo passano per parametro i vari composable
//      ProfileSetup deve aggiungere il campo per modificare l'email
//      ProfileInfo deve mostrare l'email
//      ProfileSetup deve mostrare "now editing profile for [username]"...
//TODO: Vedi per dato del contatto del nutrizionista (???)
data class ProfileInfo(
    val name: String,
    val age: Int,
    val gender: Char,
    val height: Int, // In cm
    val weight: Int, // In kg
    val activityLevel: ActivityLevel,
    val budget: Int, // In centesimi di euro
)

data class Product(
    val barcode: Int,
    val kcalPer100g: Double,            // Deve averlo per il calcolo, al massimo chiede all'utente
    // se l'equivalente ottenuto dall'API è nullo
    val areKcalUserInput: Boolean = false,
    val name: String? = null,
    val brand: String? = null,
    val gramsPerPackage: Int? = null,   // Contenuto totale della confezione in grammi
    val gramsPerPortion: Int? = null,   // Usato per avere dei valori preimpostati all'aggiunta di prodotti come consumati nel diario
    val proteinPer100g: Double? = null,
    val areProteinUserInput: Boolean = false,
    val fatsPer100g: Double? = null,
    val areFatsUserInput: Boolean = false,
    val carbsPer100g: Double? = null,
    val areCarbsUserInput: Boolean = false,
    val lastUpdate: String? = null,     // Data e ora scritta come ISO-8601

    @param:DrawableRes val imageId: Int? = null, // Non so se implemento le immagini (consumo di
    // memoria di archiviazione e tante richieste API)

    /*TODO: DATI CHE SERVIRANNO NEL BACKEND
    val lastUsed: String? = null,       // Data e ora dell'ultima volta in cui è stato cercato/usato
                                        // in un diario o in una lista della spesa
    */
)

data class ProductConsumation(
    val product: Product,
    val grams: Int,
) {
    val totalKcal: Double = grams * product.kcalPer100g / 100
}

data class DayDiary(
    val date: LocalDate,
    val kcalRequired: Double,
    val breakfastProducts: List<ProductConsumation> = listOf(),
    val lunchProducts: List<ProductConsumation> = listOf(),
    val dinnerProducts: List<ProductConsumation> = listOf(),
    val breakProducts: List<ProductConsumation> = listOf(),
) {
    val breakfastTotalKcal: Double = breakfastProducts.sumOf { it.totalKcal }

    val lunchTotalKcal: Double = lunchProducts.sumOf { it.totalKcal }
    val dinnerTotalKcal: Double = dinnerProducts.sumOf { it.totalKcal }
    val breakTotalKcal: Double = breakProducts.sumOf { it.totalKcal }
    val kcalConsumed: Double =
        breakfastTotalKcal + lunchTotalKcal + dinnerTotalKcal + breakTotalKcal
}

data class ShoppingListEntry(
    val product: Product,
    val number: Int,                    // Numero di confezioni
    val pricePerProduct: Int? = null,   // In centesimi, se nullo è perché la lista della spesa ancora non è in checkout
)

enum class ShoppingListState { PLANNED, ACTIVE, CONFIRMED }

data class ShoppingList(
    val list: List<ShoppingListEntry>,
    val date: LocalDate? = null,   // Se è nulla, è quella ancora aperta
    val status: ShoppingListState = ShoppingListState.PLANNED
) {
    fun totalPrice(): Int = list.sumOf { (it.pricePerProduct ?: 0) * it.number }
    fun totalPriceAsString(): String = "%.2f€".format(totalPrice() / 100.0)

    fun getDateAsString(): String = when (status) {
        ShoppingListState.ACTIVE -> "N/A"
        ShoppingListState.PLANNED -> "N/A"
        ShoppingListState.CONFIRMED -> when (date) {
            null -> "Impossible state: confirmed but date unavailable"
            else -> date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        }
    }

    fun isAPriceMissing(): Boolean = list.any { it.pricePerProduct == null }

    fun getName(): String = when (status) {
        ShoppingListState.PLANNED -> "Planned"
        ShoppingListState.ACTIVE -> "Currently active"
        ShoppingListState.CONFIRMED -> getDateAsString()
    }
}