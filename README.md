# Juniper House Hotel Booking — DevOps Project

Screenshot-inspired hotel booking demo built with **Java 21, Spring Boot, Maven, H2, Docker, Jenkins, Kubernetes and Git/GitHub**.

## Features
- Colorful responsive hotel landing page
- 24 rooms, room styles, price and amenity filters
- Reservation flow and simulated payment
- Booking lookup by email
- Receipt downloads
- Cancellation and simulated 50% refund
- Extend stay and calculate additional demo charge

## Run locally with Maven
Prerequisites: Java 21 and Maven.
```bash
mvn clean package
java -jar target/juniper-house-1.0.0.jar --server.port=9093
```
Open http://localhost:9093

## Docker
```bash
docker build -t juniper-house:latest .
docker run --rm -e PORT=9093 -p 9093:9093 juniper-house:latest
```
Or:
```bash
docker compose up --build
```

## Render
The root `render.yaml` configures a Docker web service in Singapore to listen on port 9093. The app reads Render's `PORT` environment variable and defaults to 9093 for local runs.

1. In Render, choose **New → Blueprint** and connect this GitHub repository on the `main` branch.
2. Select the repository's `render.yaml` and create the `juniper-house` service.
3. After the deploy succeeds, open the public `onrender.com` URL shown in the Render dashboard. The public URL is not `localhost:9093`; Render forwards requests to the app's configured port.

Render's free service filesystem is ephemeral, so demo bookings stored in the local H2 file may be lost when the service restarts or redeploys.

## Jenkins
1. Install Jenkins, Docker, Kubernetes CLI (`kubectl`), Java 21 and Maven.
2. Configure Jenkins tools named **Maven** and **JDK21** to match the Jenkinsfile.
3. Ensure Jenkins agent can access Docker and your Kubernetes cluster.
4. Add this Git repository as a Jenkins Pipeline job (Pipeline from SCM).
5. Run the pipeline: checkout → Maven package → Docker image → Kubernetes apply/rollout.

The pipeline uses local image tags. For a remote cluster, add a container registry, push the image, and update the Kubernetes manifest image to the registry image.

## Kubernetes (Minikube)
```bash
minikube start
# Build image into Minikube's image environment
minikube image build -t juniper-house:latest .
kubectl apply -f k8s/
kubectl get deployments,pods,services
minikube service juniper-house
```

## GitHub
```bash
git init
git add .
git commit -m "Initial Juniper House hotel booking application"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/juniper-house-devops.git
git push -u origin main
```
Then configure Jenkins to build this GitHub repository. For webhook-triggered builds, configure a Jenkins webhook endpoint in GitHub (requires Jenkins reachable from GitHub).

## Demo notice
Payment, refund and receipt functions are simulated. This project is educational. SQLite/H2 file persistence is not configured for reliable multi-replica Kubernetes production deployment.
