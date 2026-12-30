#!/bin/bash
# Demarre Minikube et donne a Jenkins l'acces au cluster
set -e
minikube start --driver=docker
sudo mkdir -p /var/lib/jenkins/.kube
kubectl config view --minify --flatten \
  | sed "s#server: .*#server: https://$(minikube ip):8443#" \
  | sudo tee /var/lib/jenkins/.kube/config > /dev/null
sudo chown -R jenkins:jenkins /var/lib/jenkins/.kube
sudo chmod 600 /var/lib/jenkins/.kube/config
echo "--- Test : Jenkins voit-il le cluster ?"
sudo -u jenkins -H kubectl --kubeconfig /var/lib/jenkins/.kube/config get nodes
