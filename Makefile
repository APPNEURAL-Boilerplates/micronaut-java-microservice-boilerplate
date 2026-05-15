.PHONY: build test run clean docker-build docker-run

APP_NAME=micronaut-java-microservice-boilerplate
VERSION=1.0.0

build:
	./mvnw clean package -DskipTests

test:
	./mvnw test

run:
	./mvnw mn:run

clean:
	./mvnw clean

docker-build:
	docker build -t $(APP_NAME):$(VERSION) .

docker-run:
	docker-compose up --build
