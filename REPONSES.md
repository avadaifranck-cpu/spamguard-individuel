# Compte-rendu opposé — SpamGuard (API Hébergée & API Locale)

- **Étudiant :** ASSIGUI TCHUNGUI VEDEKOI ALBERT
- **Filière / Classe :** SUP'PTIC Yaoundé — ITT3 RC

---

## Vue inversée — Résilience réseau et scénarios d'échec (Partie D)

| # | Cas de rupture | Déclencheur | Issue côté client | Cause racine |
|---|---|---|---|---|
| 1 | Texte vide ou uniquement des blancs | Soumission d'une chaîne `"   "` | Réponse HTTP non satisfaisante (`isSuccessful() == false`, code `400`/`422`) | Validation côté serveur refusant l'absence de contenu utile. |
| 2 | Route inexistante sur l'API | Chemin modifié (`api/sant`) | Réponse HTTP `404` (`onResponse`, `isSuccessful() == false`) | Endpoint absent sur le serveur distant malgré une connexion établie. |
| 3 | Protocole non sécurisé (`http://`) | Requête en clair vers l'hôte | Échec de connexion / rejet cleartext (`onFailure`) | Politique de sécurité Android et exigence HTTPS du serveur. |
| 4 | Nom de domaine invalide | Faute de frappe dans l'URL | `UnknownHostException` (`onFailure`) | Résolution DNS impossible pour un hôte inexistant. |
| 5 | Absence totale de connectivité | Mode avion activé | `UnknownHostException` / `ConnectException` (`onFailure`) | Coupure des interfaces réseau avant même l'émission HTTP. |

---

## Architecture MVVM et contrôle de santé `/api/sante` (Partie C)
- **Vue (`MainActivity`) :** strictement passive ; observe uniquement les `LiveData` et actualise `chipServeur` sans aucune dépendance Retrofit ou OkHttp.
- **ViewModel (`AnalyseViewModel`) :** isole l'état UI (`getEtatServeur()`) et déclenche `verifierServeur()` face aux rotations d'écran.
- **Repository (`AnalyseRepository`) :** orchestre l'exécution asynchrone (`.enqueue(...)`) et publie `Resultat` (`CHARGEMENT`, `SUCCES`, `ERREUR`).
- **Couche réseau (`ApiService` & `RetrofitClient`) :** expose `@GET("api/sante")` et `@POST("api/analyser")` sur base HTTPS.
- **Modèle (`EtatServeur`) :** structure les données de santé retournées par le service.

---

## Déploiement sur appareil physique et API distante (Partie B)
- Abandon du serveur local PC au profit de la cible distante `https://spamguard.sikapal.org/`.
- Suppression de l'autorisation de trafic local en clair (`usesCleartextTraffic` / `networkSecurityConfig`) tout en maintenant la permission `INTERNET`.
- Validation directe sur téléphone physique avec deux captures d'écran : état en ligne (pastille verte) et état hors ligne en mode avion (pastille rouge).

---

## Retour sur la phase initiale en local (Partie 1)
- Lors de l'étape locale, l'application dépendait d'un backend hébergé sur poste (`10.0.2.2` ou IP LAN) et d'une configuration autorisant temporairement le trafic non chiffré (`http://`).
- Les appels `POST /api/analyser` permettaient de valider le cycle requête/réponse JSON (`RequeteAnalyse` -> `ReponseAnalyse`) avant le passage en environnement distant sécurisé.

---

## Référentiel des routes exposées (Partie A)

| Route | Verbe HTTP | Charge utile / Entrée | Sortie attendue | Fonction |
|---|---|---|---|---|
| `/api/analyser` | `POST` | JSON `RequeteAnalyse` (texte à évaluer) | JSON `ReponseAnalyse` (diagnostic spam/fiable et score) | Classifier un message entrant |
| `/api/sante` | `GET` | Aucune | JSON d'état (`statut`) | Contrôler la disponibilité du serveur |

---

## Questions de compréhension (réponses directes)

1. **Séparation MVVM sans Retrofit dans `MainActivity` :** évite le couplage UI/réseau, préserve l'état lors des changements de configuration et prévient les fuites mémoire liées au cycle de vie.
2. **Distinction `onFailure` vs `onResponse` (`isSuccessful() == false`) :** `onFailure` traduit une rupture de transport/réseau/TLS avant réponse valide ; `onResponse` avec `isSuccessful() == false` signifie qu'une réponse HTTP d'erreur (`4xx`/`5xx`) a bien été reçue.
3. **Passage en HTTPS et retrait de `usesCleartextTraffic` :** impose le chiffrement en transit et l'authentification du serveur, empêchant l'écoute ou l'altération des données en production.
