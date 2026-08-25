# reactive-banking-core

# Comandos 
DOCKER
- docker compose down
- docker compose up -d
- Verificar la existencia de la llave:
  docker exec -it redis-payments redis-cli keys "payment:1fc4a3c8-211e-4168-88f9-4994be2bf1bd"
- Ver el contenido (JSON serializado por Jackson):
  docker exec -it redis-payments redis-cli get "payment:1fc4a3c8-211e-4168-88f9-4994be2bf1bd"