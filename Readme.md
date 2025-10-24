



## Using DB via Docker
1. Install Docker Desktop https://www.docker.com/products/docker-desktop/
2. Get DB: 
> docker run --name mysql_bbc_gramm -e MYSQL_ROOT_PASSWORD=1234 -e MYSQL_DATABASE=db_bbc_gramm -p3306:3306 -d mysql:8.0.33
