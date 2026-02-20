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
            function updateUrls(){
                var username = window.localStorage.getItem('username')
                var role = window.localStorage.getItem('role')
                if(username!=null){
                    var alist = document.getElementsByTagName('a')
                    for(var i=0;i<alist.length;i++)
                    {
                        var par = '?username=' + username + '&role=' + role
                        alist[i].href += par
                    }
                }
            }
            function storeLocal(){
                var username = document.getElementById('username').value;
                var role = '';
                if (document.getElementById('studentRole').checked) {
                    role = 'student';
                } else if (document.getElementById('adminRole').checked) {
                    role = 'admin';
                }
                window.localStorage.setItem("username", username);
                window.localStorage.setItem("role", role);
            }
        </script>
    </head>
    <body onload="updateUrls()">
        <nav>
            <a href="home">Home</a>
            <a href="login">Login</a>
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
            function updateUrls(){
                var username = window.localStorage.getItem('username')
                var role = window.localStorage.getItem('role')
                if(username!=null){
                    var alist = document.getElementsByTagName('a')
                    for(var i=0;i<alist.length;i++)
                    {
                        var par = '?username=' + username + '&role=' + role
                        alist[i].href += par
                    }
                }
            }
            function storeLocal(){
                var username = document.getElementById('username').value;
                var role = '';
                if (document.getElementById('studentRole').checked) {
                    role = 'student';
                } else if (document.getElementById('adminRole').checked) {
                    role = 'admin';
                }
                window.localStorage.setItem("username", username);
                window.localStorage.setItem("role", role);
            }
        </script>
    </head>
    <body>
        <nav>
            <a href="home">Home</a>
            <a href="login">Login</a>
        </nav>
        <form onsubmit="storeLocal()">
            Username: <input type="text" name="username" id="username"><br>
            User type: 
            <input type="radio" name="usertype" checked value="student" id="studentRole"> Student
            <input type="radio" name="usertype" value="admin" id="adminRole"> Admin <br>
            <input type="submit"> 
        </form>
    </body>
</html>
        `)
    }
}).listen(8080)