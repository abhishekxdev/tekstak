#!/bin/bash

echo "Starting TT Organic Farm Company Microservices..."
echo

echo "Starting Registry Service (Eureka Server)..."
cd Registry
mvn spring-boot:run &
REGISTRY_PID=$!
cd ..
sleep 30

echo "Starting Product Service..."
cd OrganicProductAppService
mvn spring-boot:run &
PRODUCT_SERVICE_PID=$!
cd ..
sleep 20

echo "Starting Product Greeting Service..."
cd OrganicProductAppGreeting
mvn spring-boot:run &
GREETING_PID=$!
cd ..
sleep 20

echo "Starting Product Application..."
cd OrganicProductAppApplication
mvn spring-boot:run &
APP_PID=$!
cd ..
sleep 20

echo "Starting Gateway Service..."
cd Gateway
mvn spring-boot:run &
GATEWAY_PID=$!
cd ..

echo
echo "All services are starting..."
echo "Registry Dashboard: http://localhost:8761"
echo "Gateway: http://localhost:8777"
echo
echo "To stop all services, run: kill $REGISTRY_PID $PRODUCT_SERVICE_PID $GREETING_PID $APP_PID $GATEWAY_PID"