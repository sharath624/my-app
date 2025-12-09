pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }

    stages {

        stage('Clone Repository') {
            steps {
                echo "Cloning GitHub Repository..."
                git branch: 'main',
                    url: 'https://github.com/sharath624/my-app.git'
            }
        }

        stage('Build Maven Project') {
            steps {
                echo "Running Maven clean install..."
                sh 'mvn clean install -DskipTests'
            }
        }

        stage('Run Tests') {
            steps {
                echo "Running Maven tests..."
                sh 'mvn test'
            }
        }

        stage('Package Application') {
            steps {
                echo "Packaging into WAR/JAR..."
                sh 'mvn package'
            }
        }

        stage('Deploy to Tomcat (Amazon Linux 2023)') {
            steps {
                echo "Deploying to Tomcat..."
                sh '''
                    sudo rm -rf /opt/tomcat9/webapps/myapp*
                    sudo cp target/*.war /opt/tomcat9/webapps/myapp.war
                    sudo /opt/tomcat9/bin/shutdown.sh
                    sudo /opt/tomcat9/bin/startup.sh
                '''
            }
        }
    }
}
