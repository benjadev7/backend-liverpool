# Liverpool - Sistema de Pedidos


| Programa | ¿Para qué sirve? | Dirección (cuando está corriendo) |
|---|---|---|
| `clientes-api` | Guardar y consultar los datos de los clientes | http://localhost:8080 |
| `pedidos-api` | Consultar los pedidos de un cliente y buscarlos por texto | http://localhost:8082 |
| `entregas-api` | Registrar y consultar las direcciones de entrega | http://localhost:8081 |

---


## Pasos para levantar la aplicación

1. Ejecuta:

```bash
docker compose up --build
```


## Datos de conexión a la base de datos


- **Host**: `localhost`
- **Puerto**: `27017`
- **Usuario**: `benjaother`
- **Contraseña**: `ch4ng3it2026`
- **Base de datos**: `pedidos_db`
- **Cadena de conexión completa**:
  ```
  mongodb://benjaother:ch4ng3it2026@localhost:27017/pedidos_db?authSource=admin
  ```

---

## Documentación interactiva de cada servicio (Swagger)

- Clientes: http://localhost:8080/swagger-ui.html
- Pedidos: http://localhost:8082/swagger-ui.html
- Entregas: http://localhost:8081/swagger-ui.html

---

d