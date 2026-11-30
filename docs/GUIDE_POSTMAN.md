# Guide Postman

La collection `AutoLoc_API_Tests.postman_collection.json` utilise la variable
`baseUrl`, initialisée à `http://localhost:8080`.

La collection inclut les routes disponibles pour les clients, véhicules,
réservations, agences et recherches de maintenances. Créer d'abord les données
nécessaires, puis reporter les identifiants retournés dans le body d'une
réservation.

## Atelier Spring Data JPA Keywords

Le dossier **04 - Atelier Spring Data JPA Keywords** teste les 18 scénarios de
l'atelier avec les méthodes dérivées des repositories. Exécuter les requêtes
après avoir ajouté des véhicules, agences, réservations et maintenances
correspondant aux filtres.

Les principales routes de recherche sont :

| Scénarios | Route |
|---|---|
| 1-3, 5-6, 8-13, 17-18 | `/api/vehicules/...` |
| 4 et 7 | `/api/agences/recherche/...` |
| 14 et 15 | `/api/reservations/recherche/...` |
| 16 | `/api/maintenances/recherche/date-fin?du=AAAA-MM-JJ&au=AAAA-MM-JJ` |

Les valeurs d'énumération acceptées comprennent `CITADINE`, `BERLINE`, `SUV`,
`UTILITAIRE` pour les catégories et `DISPONIBLE`, `LOUE`, `MAINTENANCE` pour
les statuts des véhicules. Les dates doivent suivre le format ISO
`AAAA-MM-JJ`.
