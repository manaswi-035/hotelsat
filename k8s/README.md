# Kubernetes deployment

For local Minikube:
```bash
minikube start
eval $(minikube docker-env) # Windows PowerShell: use `minikube docker-env` instructions for your shell
docker build -t juniper-house:latest .
kubectl apply -f k8s/
kubectl get pods
kubectl get svc
minikube service juniper-house
```
For Docker Desktop Kubernetes, build the image locally and apply the manifests:
```bash
docker build -t juniper-house:latest .
kubectl apply -f k8s/
kubectl rollout status deployment/juniper-house
kubectl get svc
```
NodePort is 30080. SQLite file persistence is not configured for multi-pod production use: this is a learning/demo deployment. For durable production storage, use an external database and persistent storage.
