def call() {
    env.DEV_TAG_BACKEND = "${env.BACKEND_VERSION}-dev.${env.GIT_SHA}"
    env.DEV_TAG_FRONTEND = "${env.FRONTEND_VERSION}-dev.${env.GIT_SHA}"

    withCredentials([usernamePassword(
        credentialsId: "0b3a3b67-bd80-4d37-ad3a-4b2018b53d7a",
        usernameVariable: "USER",
        passwordVariable: "PASS"
    )]) {

        sh "echo ${PASS} | docker login -u ${USER} --password-stdin"

        

        dir('backend') {
            sh "docker build -t chumbaj13/backend_app:${DEV_TAG_BACKEND} ."

            sh "docker images"      
            sh "docker push chumbaj13/backend_app:${DEV_TAG_BACKEND}"           
        }

        dir('frontend') {
         sh """
            docker build \
                --build-arg BUILD_API_URL=http://3.127.40.112:5000 \
                -t chumbaj13/frontend_app:${env.DEV_TAG_FRONTEND} \
                .
            """

            sh "docker push chumbaj13/frontend_app:${DEV_TAG_FRONTEND}"
        }
        
    }
}