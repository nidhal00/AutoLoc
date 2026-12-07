#!/usr/bin/env bash
# À lancer À LA RACINE de ton dépôt cloné (là où il y a README.md et le dossier autoloc-api).
# Il crée plusieurs commits logiques, avec TON identité git et la date du jour.
set -e

git add autoloc-api/pom.xml
git commit -m "Ajout des dépendances MapStruct et springdoc (Swagger) dans le pom.xml"

git add autoloc-api/src/main/java/tn/esprit/autoloc/domain
git commit -m "Atelier 2 : associations entre entités (ManyToOne, OneToMany, ManyToMany, OneToOne)"

git add autoloc-api/src/main/java/tn/esprit/autoloc/repository
git commit -m "Atelier 4 : repositories Spring Data JPA et méthodes dérivées"

git add autoloc-api/src/main/java/tn/esprit/autoloc/exception autoloc-api/src/main/java/tn/esprit/autoloc/validation
git commit -m "Gestion globale des exceptions et validation métier des véhicules"

git add autoloc-api/src/main/java/tn/esprit/autoloc/web/dto autoloc-api/src/main/java/tn/esprit/autoloc/mapper
git commit -m "Atelier 6 : DTO et mappers MapStruct"

git add autoloc-api/src/main/java/tn/esprit/autoloc/service
git commit -m "Atelier 4 : couche service (CRUD, recherches, tarification avec patron Stratégie)"

git add autoloc-api/src/main/java/tn/esprit/autoloc/web/controller autoloc-api/src/main/java/tn/esprit/autoloc/config
git commit -m "Atelier 5 : contrôleurs REST et configuration Swagger"

git add -A
git commit -m "Mise à jour du README (avancement du projet)"

git log --oneline
