var http = require('http')
var url = require('url')

http.createServer(function(req, res){
    res.writeHead(200, {'Content-Type':'text/html'})
    if(req.url.includes('home')){
        var parsedUrl = url.parse(req.url, true)
        var query = parsedUrl.query
        var username = query.username
        var role = query.role
        var welcomeMsg = ""
        if (username!=null && role!=null){
            welcomeMsg = "Welcome " + role + "!"
        } else {
            welcomeMsg = "Welcome!"
        }
        res.end(`
<!DOCTYPE html>
<html>
    <head>
        <script>
            function storeLocal(){
                var username = document.getElementById('username').value;
                var role = '';
                if (document.getElementById('consumerRole').checked) {
                    role = 'consumer';
                } else if (document.getElementById('producerRole').checked) {
                    role = 'producer';
                }
                window.localStorage.setItem("username", username);
                window.localStorage.setItem("role", role);
            }
            function updateUrls(url){
                var username = window.localStorage.getItem('username')
                var role = window.localStorage.getItem('role')
                if(username!=null && role!=null){
                    var par = '?username=' + username + '&role=' + role
                    url += par
                }
                fetch(url)
                .then(function(res){
                    return res.text()
                })
                .then(function(text){
                    document.open()
                    document.write(text)
                    document.close()
                })
                .catch(function(err){
                    console.log(err)
                })
            }
        </script>
    </head>
    <body onload="updateUrls()">
        <nav>
            <a onclick="updateUrls('home')">Home</a>
            <a onclick="updateUrls('login')">Login</a>
        </nav>
        <h1 id="welcome">${welcomeMsg}</h1>
    </body>
</html>
        `)    
    } else if(req.url.includes('login')){
        res.end(`
<!DOCTYPE html>
<html>
    <head>
        <script>
            function storeLocal(){
                var username = document.getElementById('username').value;
                var role = '';
                if (document.getElementById('consumerRole').checked) {
                    role = 'consumer';
                } else if (document.getElementById('producerRole').checked) {
                    role = 'producer';
                }
                window.localStorage.setItem("username", username);
                window.localStorage.setItem("role", role);
            }
            function updateUrls(url){
                var username = window.localStorage.getItem('username')
                var role = window.localStorage.getItem('role')
                if(username!=null && role!=null){
                    var par = '?username=' + username + '&role=' + role
                    url += par
                }
                fetch(url)
                .then(function(res){
                    return res.text()
                })
                .then(function(text){
                    document.open()
                    document.write(text)
                    document.close()
                })
                .catch(function(err){
                    console.log(err)
                })
            }
        </script>
    </head>
    <body>
        <nav>
            <a onclick="updateUrls('home')">Home</a>
            <a onclick="updateUrls('login')">Login</a>
        </nav>
        <form onsubmit="storeLocal()">
            Username: <input type="text" name="username" id="username"><br>
            User type: 
            <input type="radio" name="usertype" checked value="consumer" id="consumerRole"> Consumer
            <input type="radio" name="usertype" value="producer" id="producerRole"> Producer <br>
            <input type="submit"> 
        </form>
    </body>
</html>
        `)
    }
}).listen(8080)