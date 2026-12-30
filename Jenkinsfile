pipeline {
  agent any
  environment {
    IMAGE = 'mamoucha/meriemattia-4fintech3-gestionprojets'
    IMAGE_FRONT = 'mamoucha/meriemattia-4fintech3-gestionprojets-frontend'
  }
  stages {
    stage('Checkout') {
      steps { checkout scm }
    }
    stage('Maven Clean') {
      steps { dir('backend') { sh './mvnw clean' } }
    }
    stage('Maven Compile') {
      steps { dir('backend') { sh './mvnw compile' } }
    }
    stage('Tests JUnit') {
      steps { dir('backend') { sh './mvnw test' } }
      post { always { junit 'backend/target/surefire-reports/*.xml' } }
    }
    stage('SonarQube') {
      steps {
        dir('backend') {
          withSonarQubeEnv('sonarqube') {
            sh './mvnw org.sonarsource.scanner.maven:sonar-maven-plugin:3.11.0.3922:sonar -Dsonar.projectKey=4FINTECH3-MeriemAttia'
          }
        }
      }
    }
    stage('Maven Package') {
      steps { dir('backend') { sh './mvnw package -DskipTests' } }
      post { success { archiveArtifacts 'backend/target/*.jar' } }
    }
    stage('Docker Build') {
      steps {
        dir('backend') {
          sh 'docker build -t $IMAGE:$BUILD_NUMBER -t $IMAGE:latest .'
        }
        dir('frontend') {
          sh 'docker build -t $IMAGE_FRONT:$BUILD_NUMBER -t $IMAGE_FRONT:latest .'
        }
      }
    }
    stage('Docker Push') {
      steps {
        withCredentials([usernamePassword(credentialsId: 'docker-hub', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
          sh '''set +x; echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin'''
          sh 'docker push $IMAGE:$BUILD_NUMBER'
          sh 'docker push $IMAGE:latest'
          sh 'docker push $IMAGE_FRONT:$BUILD_NUMBER'
          sh 'docker push $IMAGE_FRONT:latest'
        }
      }
    }
    stage('Deploy Docker Compose') {
      steps { sh 'docker compose up -d --force-recreate' }
    }
    stage('Deploy Kubernetes') {
      steps {
        sh 'cat k8s/*.yaml | sed "s/:latest/:$BUILD_NUMBER/" | kubectl apply -f -'
        sh 'kubectl rollout status deployment/mysql -n gestion-projets --timeout=300s'
        sh 'kubectl rollout status deployment/backend -n gestion-projets --timeout=400s'
        sh 'kubectl rollout status deployment/frontend -n gestion-projets --timeout=200s'
        sh 'kubectl get pods,svc -n gestion-projets'
      }
    }
  }
}
