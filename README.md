# SpamGuard — Détection intelligente de SMS frauduleux

Application mobile Android (Java, architecture MVVM) connectée à une API REST Python (FastAPI) embarquant un modèle de Machine Learning entraîné sur le dataset SMS Spam Collection.

**Établissement :** SUP'PTIC Yaoundé — Filière ITT2B (Groupe 4)

## Membres du binôme et répartition des tâches

* **Étudiant A :** YAKAWA GREGOIRE BIHINA (`yagrebita1`) — Pipeline ML (TF-IDF + entraînement/évaluation), API REST FastAPI, écran Historique Android et intégration continue (`develop` → `main`).
* **Étudiant B :** ASSIGUI TCHUNGUI VEDEKOI ALBERT (`avadaifranck-cpu`) — Architecture réseau Android (Retrofit, Repository, ViewModel), écran principal d'analyse et écran d'informations du modèle ML.

---

## Architecture du projet

```text
SpamGuard/
├── ml/                         # Données, entraînement et sérialisation du modèle
│   ├── data/spam.csv           # Jeu de données SMS (5 574 messages)
│   ├── train.py                # Prétraitement TF-IDF, entraînement et évaluation
│   └── modele/
│       ├── spam_model.joblib   # Pipeline retenu sérialisé
│       └── metrics.json        # Métriques d'évaluation du modèle retenu
├── api/                        # Serveur REST FastAPI
│   └── main.py                 # Endpoints /api/sante, /api/modele, /api/analyser
├── requirements.txt            # Dépendances Python
└── android/                    # Application mobile Android (Java / Material 3)
    └── app/src/main/
        ├── java/com/supptic/spamguard/
        │   ├── model/          # Modèles de données (RequeteAnalyse, ReponseAnalyse, InfosModele)
        │   ├── network/        # Client Retrofit et interface ApiService
        │   ├── data/           # AnalyseRepository et gestion de l'historique
        │   ├── viewmodel/      # AnalyseViewModel (LiveData)
        │   └── ui/             # MainActivity, HistoriqueActivity, ModeleActivity, AnalyseAdapter
        └── res/                # Layouts XML, menus, thèmes et ressources