# Click Tracker - Kafka Streams Project

Ce projet est une application distribuée utilisant **Kafka**, **Kafka Streams**, **Spring Boot** et **Docker** pour suivre le nombre de clics des utilisateurs en temps réel.

##  Architecture

- **Producteur Kafka Web** : Interface web avec bouton de clic.
- **Kafka Topic** : `clicks` pour envoyer les clics.
- **Kafka Streams** : Application qui compte les clics par utilisateur.
- **Deux Topics de sortie** :
    - `click-counts` → affiche l'utilisateur qui fait un `"click"` dans le terminal.
    - `click-counts-numeric` → contient le nombre total de clics de chaque utilsateur.
- **API REST** : Fournit le nombre de clics par utilisateur via `/clicks/count`.



##  Technologies

- Java 21
- Spring Boot 
- Apache Kafka
- Kafka Streams
- Docker et Docker Compose



## Captures d'écran

### Utilisateurs qui cliquant sur le bouton :
<img src="screenshots/image-1.JPG">

### Nombre de clics par utilisateur :
<img src="screenshots/image-2.JPG">
