#!/bin/bash
# Rend le frontend (30090) et le backend (30089) accessibles depuis Windows
pkill -f "port-forward --address" 2>/dev/null
ouvrir() {
  nohup bash -c "while true; do kubectl port-forward --address 0.0.0.0 svc/$1 $2 -n gestion-projets; sleep 2; done" > /dev/null 2>&1 &
}
ouvrir frontend-service 30090:80
ouvrir backend-service 30089:8089
sleep 4
echo "Frontend : http://192.168.33.10:30090"
echo "Backend  : http://192.168.33.10:30089/entreprise/all"
