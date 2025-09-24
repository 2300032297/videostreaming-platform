#!/bin/bash
echo "Starting StreamingHub Backend..."
echo ""
echo "Backend will be available at: http://localhost:8080"
echo "API Test endpoint: http://localhost:8080/api/test/hello"
echo "H2 Console: http://localhost:8080/h2-console"
echo ""
echo "Press Ctrl+C to stop the server"
echo ""
./mvnw spring-boot:run

