#!/bin/bash

echo "Building and starting Docker containers..."
docker-compose down
docker-compose up --build

echo ""
read -p "Press any key to continue..." -n1 -s
echo ""