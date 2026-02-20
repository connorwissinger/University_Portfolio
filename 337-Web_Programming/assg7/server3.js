var http = require('http')

http.createServer(function(req, res){
    res.writeHead(200, {'Content-Type':'text/html'})
    if(req.url.includes('home')){
        res.end(`
<!DOCTYPE html>
<html>
    <head>
        <script>
            function storeLocal(){
                var username = document.getElementById('username').value;
                var role = '';
                if (document.getElementById('customerRole').checked) {
                    role = 'customer';
                } else if (document.getElementById('bankerRole').checked) {
                    role = 'banker';
                }
                window.localStorage.setItem("username", username);
                window.localStorage.setItem("role", role);
            }
            function getLocal(){
                var username = window.localStorage.getItem('username')
                var role = window.localStorage.getItem('role')
                var welcomeStr = ""
                if (username!=null && role!=null) {
                    welcomeStr = "Welcome " + role + "!"
                    document.getElementById('welcome').innerText = welcomeStr
                }
            }
            function updateUrls(url){
                var username = window.localStorage.getItem('username')
                var role = window.localStorage.getItem('role')
                var body = {}
                if(username!=null){
                    body = {'username':username, 'role':role}
                }
                fetch(url, {
                    'headers': {'Content-Type': 'application/json'},
                    'method': 'POST',
                    'body': JSON.stringify(body)
                })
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
    <body onload="getLocal()">
        <nav>
            <a onclick="updateUrls('home')">Home</a>
            <a onclick="updateUrls('login')">Login</a>
        </nav>
        <h1 id="welcome">Welcome!</h1>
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
                if (document.getElementById('customerRole').checked) {
                    role = 'customer';
                } else if (document.getElementById('bankerRole').checked) {
                    role = 'banker';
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
        <form method="POST" onsubmit="storeLocal()">
            Username: <input type="text" name="username" id="username"><br>
            Password: <input type="text" name="password" id="password"><br>
            User type: 
            <input type="radio" name="usertype" checked value="customer" id="customerRole"> Customer
            <input type="radio" name="usertype" value="banker" id="bankerRole"> Banker <br>
            <input type="submit"> 
        </form>
    </body>
</html>
        `)
    }
}).listen(8080)