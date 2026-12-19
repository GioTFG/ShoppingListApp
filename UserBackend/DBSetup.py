"""
Studente:  Giovanni Ancora
Matricola: 391457
Progetto:  App per la sessione invernale a.a. 2026-27 di Applicazioni Mobili e Pervasive

Questo file è utilizzato per l'inizializzazione del database SQLite che verrà poi utilizzato nell'app per gestire
gli account degli utenti, attraverso l'API definita in LoginAPI.py
"""

import sqlite3

connection = sqlite3.connect("users.db")
cursor = connection.cursor()

cursor.execute("CREATE TABLE IF NOT EXISTS users("
               "email STRING PRIMARY KEY "
               "password STRING "
               "name STRING "
               ""       #TODO: Vedi alti parametri da inserire per gli utenti in fasi avanzate
               ")")