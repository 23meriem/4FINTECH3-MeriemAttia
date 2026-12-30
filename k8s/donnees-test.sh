#!/bin/bash
# Ajoute 3 entreprises en passant par le frontend (Frontend -> Backend -> MySQL)
URL=http://localhost:30090/api/entreprise
ajouter() { curl -s -X POST "$URL/add" -H "Content-Type: application/json" -d "{\"nom\":\"$1\",\"adresse\":\"$2\"}"; echo; }
ajouter Esprit Ariana
ajouter Vermeg Tunis
ajouter Sofrecom Tunis
echo "--- Liste :"; curl -s "$URL/all"; echo
