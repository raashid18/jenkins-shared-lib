def call(String url, String branch){
  // git url: "https://github.com/LondheShubham153/django-notes-app.git", branch: "main"  this is constant
  git url: "${url}", branch: "${branch}" // and this is varibale, we can change the url and branch in pipeline
}
