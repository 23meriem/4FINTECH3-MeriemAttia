pipeline {
  agent any
  environment {
    IMAGE = 'mamoucha/meriemattia-4fintech3-gestionprojets'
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
      }
    }
    stage('Docker Push') {
      steps {
        withCredentials([usernamePassword(credentialsId: 'docker-hub', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
          sh '''set +x; echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin'''
          sh 'docker push $IMAGE:$BUILD_NUMBER'
          sh 'docker push $IMAGE:latest'
        }
      }
    }
    stage('Deploy Docker Compose') {
      steps { sh 'docker compose up -d --force-recreate' }
    }
  }
}
