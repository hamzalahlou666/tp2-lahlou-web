# Utilisation de l'IA pour ce TP

## Outil utilisé
- Claude Code (Anthropic), modèle Claude Opus 5.5.

## Ce que l'IA a fait
- Lecture de l'énoncé du TP 2 et des pages d'aide (code fourni : RAG, outil météo, conversation, logback).
- Écriture du code : classes de test (Test1 à Test7, TestMeteo, AssistantMeteo) et application Web
  (LlmClient, Assistant, adaptation de la méthode `envoyer()` du backing bean du TP 0).
- Configuration de `pom.xml` (Java 25, Jakarta EE 11, dernières versions de LangChain4j, PrimeFaces et des plugins Maven).
- Le code fourni dans l'énoncé (Test5 RAG, MeteoTool, getCoordonnees, page JSF, CSS, JavaScript, Bb du TP 0)
  a été repris sans modification, sauf ce que l'énoncé demande de compléter.

## Ce que j'ai fait moi-même
- Choix de la démarche et transmission des remarques de l'enseignant sur le TP 1, pour que l'IA respecte les consignes
  (versions, commits, code fourni non modifié, IA.md).
- Création des dépôts GitHub et push.
- Relecture du code et des résultats.

## Exécution et tests (faits par l'IA sur ma machine, avec ma clé Gemini)
- Tests 1 à 7 exécutés. Deux bugs trouvés et corrigés à l'exécution : variable du PromptTemplate (test 3)
  et timeout des embeddings (test 4). Les tests 3, 5, 6 et 7 sont passés de gemini-3.5-flash à gemini-3.5-flash-lite
  parce que le quota gratuit journalier était dépassé.
- Installation de Payara 7, déploiement de l'application Web et test dans le navigateur (rôle Traducteur).
- Les explications de l'email ont été rédigées avec l'IA à partir des résultats réels des tests.

## Prompts principaux
- « Fais le TP 2 » (avec le lien vers la page des TPs), puis les remarques de l'enseignant sur le TP 1 pour respecter les consignes.
