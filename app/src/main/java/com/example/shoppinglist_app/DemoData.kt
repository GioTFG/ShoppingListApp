package com.example.shoppinglist_app

import java.time.LocalDate

/**
 * Questa pagina contiene dati di prova usati principalmente nelle Preview per testare le UI.
 */

val products: List<Product> = listOf(
    Product(barcode = 10010, name = "Cereali buonissimi", brand = "Marca wow",
        kcalPer100g = 100.0, lastUpdate = "2026-12-30T11:26Z", gramsPerPackage = 300),
    Product(barcode = 10011, name = "Cereali buonissimissimi", brand = "Marca wow però con il nome più lungo",
        kcalPer100g = 200.0, lastUpdate = "2026-12-30T11:27Z", gramsPerPackage = 1000),
    Product(barcode = 10012, name = "Fusilli gnam",
        kcalPer100g = 250.0, lastUpdate = "2026-12-30T11:28Z"),
    Product(barcode = 10013, name = "Olè", brand = "Nonloso",
        kcalPer100g = 50.0, gramsPerPackage = 50),
    Product(barcode = 10014, name = "Cerali buonissimissimissimissimissimi", brand = "Marca lunga lunga lunga",
        kcalPer100g = 500.0, gramsPerPackage = 1000),
)

val shoppingLists: List<ShoppingList> = listOf(
    ShoppingList(
        list = listOf(
            ShoppingListEntry(products[0], 3),
            ShoppingListEntry(products[3], 1),
        )
    ),
    ShoppingList(
        list = listOf(
            ShoppingListEntry(products[1], 2, 500),
            ShoppingListEntry(products[2], 5, 100),
            ShoppingListEntry(products[3], 10), // ACTIVE: l'utente è a fare la spesa, sta compilando
        ), status = ShoppingListState.ACTIVE
    ),
    ShoppingList(
        list = listOf(
            ShoppingListEntry(products[2], 1, 500),
        ), date = LocalDate.of(2026, 12, 20),
        status = ShoppingListState.CONFIRMED,
    ),
    ShoppingList(
        list = listOf(
            ShoppingListEntry(products[0], 2, 200),
            ShoppingListEntry(products[1], 3, 499),
            ShoppingListEntry(products[2], 4, 49),
            ShoppingListEntry(products[3], 5, 99),
            ShoppingListEntry(products[4], 10, 899),
        ), date = LocalDate.of(2026, 12, 8),
        status = ShoppingListState.CONFIRMED
    ),
)