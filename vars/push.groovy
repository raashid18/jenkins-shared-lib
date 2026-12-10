def call(String ProjectName, String ImageTag, String DockerHubUser, String CredentialsId = "dockerhubCred") {
    withCredentials([usernamePassword(
        credentialsId: CredentialsId,
        passwordVariable: "dockerHubPass",
        usernameVariable: "dockerHubUser"
    )]) {
        sh """
            echo "\$dockerHubPass" | docker login -u "\$dockerHubUser" --password-stdin
            docker image tag ${ProjectName}:${ImageTag} ${DockerHubUser}/${ProjectName}:${ImageTag}
            docker push ${DockerHubUser}/${ProjectName}:${ImageTag}
        """
    }
}
