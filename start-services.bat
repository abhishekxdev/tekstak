@echo off
echo Starting TT Organic Farm Company Microservices...
echo.

echo Starting Registry Service (Eureka Server)...
start "Registry" cmd /k "cd Registry && mvn spring-boot:run"
timeout /t 30

echo Starting Product Service...
start "Product Service" cmd /k "cd OrganicProductAppService && mvn spring-boot:run"
timeout /t 20

echo Starting Product Greeting Service...
start "Product Greeting" cmd /k "cd OrganicProductAppGreeting && mvn spring-boot:run"
timeout /t 20

echo Starting Product Application...
start "Product Application" cmd /k "cd OrganicProductAppApplication && mvn spring-boot:run"
timeout /t 20

echo Starting Gateway Service...
start "Gateway" cmd /k "cd Gateway && mvn spring-boot:run"

echo.
echo All services are starting...
echo Registry Dashboard: http://localhost:8761
echo Gateway: http://localhost:8777
echo.
pause