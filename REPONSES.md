# Réponses aux questions de cours et analyse de test — SpamGuard

## 1. Étape 1 — Exactitude d'un modèle naïf et limites de l'exactitude (Accuracy)
- Exactitude d'un modèle qui répond toujours ham : environ 86,6 % (part de la classe majoritaire ham dans le dataset SMS Spam Collection, contre environ 13,4 % de spam).
- Pourquoi l'exactitude seule est trompeuse : sur un dataset déséquilibré, prédire toujours ham donne 86,6 % d'exactitude mais laisse passer 100 % des spams (rappel spam = 0 %). Il faut regarder précision, rappel et F1 sur la classe spam.

## 2. Étape 1 — Faux positif vs Faux négatif et métrique prioritaire
- Erreur la plus grave : un faux négatif (arnaque classée ham) laisse passer une fraude (risque financier / code PIN / Mobile Money) ; un faux positif (message fiable classé spam) peut masquer un SMS légitime et nuire à la confiance. Dans un filtre anti-arnaque, le faux négatif est particulièrement critique pour la sécurité.
- Métrique à surveiller en priorité : le rappel (recall) sur la classe spam pour ne rater aucune arnaque, équilibré avec la précision via le score F1.

## 3. Étape 5 — Persistance de l'historique après fermeture complète de l'application
- Que devient l'historique : il est perdu / vidé lorsqu'on ferme complètement l'application puis qu'on la rouvre.
- Pourquoi : l'historique est stocké en mémoire (RAM) dans AnalyseRepository (MutableLiveData / liste en mémoire) et non sur disque ; la fermeture du processus libère la mémoire.
- Comment le conserver : utiliser une base locale SQLite / Room (comme dans le TP Carnet de Personnes) ou une sauvegarde locale persistante.

## 4. Étape 4 — Test d'un SMS d'arnaque en français
Testé sur un SMS d'arnaque en français (ex. gain Mobile Money / lien urgent) : le modèle entraîné sur le dataset anglais SMS Spam Collection reconnaît mal ou classe en ham les messages en français car le vocabulaire TF-IDF est appris sur l'anglais.
