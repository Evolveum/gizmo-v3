[![Build Status](https://travis-ci.org/1azyman/gizmo-v3.svg?branch=master)](https://travis-ci.org/1azyman/gizmo-v3)

Gizmo v3
========

Very simple work log tool and CRM.


## Building and Deploying
The entire build and deployment process is performed by the docker compose. You'll need to fill out [.env](.env), for development, DB_HOST has to be postgres, but for the rest any values should do, ex:
```
# .env.example
DB_HOST=postgres
DB_PORT=5432
DB_NAME=postgres
DB_USER=postgres
DB_PASSWORD=postgres
SERVER_PORT=8080
```

Then assuming you have docker:
```
docker compose up
```

build and deploys the project on your computer.

To test success you may go to http://localhost:8080/gizmo