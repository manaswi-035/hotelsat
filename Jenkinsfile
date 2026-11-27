pipeline {
 agent any
 tools { maven 'Maven'; jdk 'JDK21' }
 environment { IMAGE_NAME = 'juniper-house' }
 stages {
  stage('Checkout') { steps { checkout scm } }
  stage('Build & Test') { steps { sh 'mvn clean package' } }
  stage('Build Docker Image') { steps { sh 'docker build -t juniper-house:${BUILD_NUMBER} -t juniper-house:latest .' } }
  stage('Deploy to Kubernetes') { steps { sh 'kubectl apply -f k8s/' ; sh 'kubectl rollout status deployment/juniper-house' } }
 }
 post { success { echo 'Juniper House pipeline completed.' } failure { echo 'Pipeline failed. Check stage logs.' } }
}