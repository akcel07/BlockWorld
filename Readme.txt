UFR des Sciences
Université de Caen Normandie
Département Mathématiques-Informatique
Année universitaire 2025–2026
Unité YSINL5D2 – Aide à la décision et intelligence artificielle


─────────────────────────────────────────────
Projet : Monde Des Blocs
──────────────────────────────────────────────

Étudiants :
- Mahdi MOBAREK (Numéro étudiant : 22309722)
- Akcel ARAB (Numéro étudiant : 22309718)

Niveau : L3 Informatique



Tout d'abord, on ouvre un terminal dans le répertoire source src de notre projet.
### Compilation :

	javac -d ../build -cp .:../lib/blocksworld.jar:../lib/bwgenerator.jar modelling/*.java planning/*.java cp/*.java datamining/*.java blocksworld/*.java

## Execution :

	java -cp ../build:../lib/blocksworld.jar:../lib/bwgenerator.jar blocksworld.NOM_CLASSE_EXECUTABLE
