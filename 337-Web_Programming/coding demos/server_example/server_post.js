var http = require('http')
var url = require('url')
var qs = require('querystring')

var userList = []

function checkLogin(username, password){
    for(var i=0;i<userList.length;i++)
    {
        var user = userList[i]
        if((user.username==username)&&(user.password==password)){
            return true
        }
    }
    return false
}

function checkAdmin(username){
    for(var i=0;i<userList.length;i++){
        var user = userList[i]
        if((user.username==username)&&(user.usertype=='admin'))
        {
            return true
        }
    }
    return false
}

var nav_student_str = `
<nav>
<a onclick="sendReq('home')">Home</a>
<a onclick="sendReq('create_user')">Create user</a>
<a onclick="sendReq('login')">Login</a>
</nav>
`

var nav_admin_str = `
<nav>
<a onclick="sendReq('home')">Home</a>
<a onclick="sendReq('create_user')">Create user</a>
<a onclick="sendReq('login')">Login</a>
<a onclick="sendReq('manage')">Manage courses</a>
</nav>
`

var head_str =`
    <head>
        <script>
            function storeUser(){
                var username = document.getElementById('username').value
                window.localStorage.setItem('username', username)
            }
            function updateUrls()
            {
                var username = window.localStorage.getItem('username')
                if(username!=null){
                    var alist = document.getElementsByTagName('a')
                    for(var i=0;i<alist.length;i++)
                    {
                        var par = '?username=' + username
                        alist[i].href += par
                    }
                }
            }
            function sendReq(url){
                var username = window.localStorage.getItem('username')
                var body = {}
                if(username!=null){
                    body = {'username':username}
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
`

http.createServer(function(req, res){
    res.writeHead(200, {'Content-Type':'text/html'})

    var nav_str = nav_student_str
    
    if(req.url.includes('home')){
        var databody = ''
        req.on('data', function(s){
            databody += s
        })
        req.on('end', function(){

            if(databody==''){
                databody = '{}'
            }
            var query = JSON.parse(databody)
            if(checkAdmin(query.username)){
                nav_str = nav_admin_str
            }
            res.end(`
                <!DOCTYPE html>
                <html>
                    ${head_str}
                    <body>
                        ${nav_str}
                        <body>
                            <p>This is the homepage</p>
                        </body>
                    </body>
                </html>
                            `)

        })
        
    }
    else if(req.url.includes('create_user')){
        res.end(`
<!DOCTYPE html>
<html>
    ${head_str}
    <body>
        ${nav_str}
        <body>
            <form method="POST" action="create_action">
                Username: <input type="text" name="username"><br>
                Password: <input type="password" name="password"><br>
                User type: <input type="radio" name="usertype" checked value="student"> Student
                <input type="radio" name="usertype" value="admin"> Admin <br>
                <input type="submit"> 
            </form>
        </body>
    </body>
</html>
            `)
    }
    else if(req.url.includes('create_action')){
        var body = ''
        req.on('data', function(s){
            body += s
        })
        req.on('end', function(){
            var query = qs.parse(body)

            userList.push({'username':query.username, 'password':query.password, 'usertype':query.usertype})
            console.log('Number of users:', userList.length)

            res.end(`
<!DOCTYPE html>
<html>
    ${head_str}
    <body>
        ${nav_str}
        <body>
            <p>User created successfully!</p>
        </body>
    </body>
</html>
                `)
        })
    }
    else if(req.url.includes('login')){
        res.end(`
<!DOCTYPE html>
<html>
    ${head_str}
    <body>
        ${nav_str}
        <body>
            <form method="POST" action="lgn_action">
                Username: <input type="text" name="username" id="username"><br>
                Password: <input type="password" name="password"><br>
                <input type="submit" onclick="storeUser()"> 
            </form>
        </body>
    </body>
</html>
            `)
    }
    else if(req.url.includes('lgn_action')){
        var body = ''
        req.on('data', function(s){
            body += s
        })
        req.on('end', function(){
            var query = qs.parse(body)

            var msg = ''
            if(checkLogin(query.username, query.password)){
                msg = 'Welcome ' + query.username + '!'
            }
            else{
                msg = 'Username or password is incorrect!'
            }
            res.end(`
<!DOCTYPE html>
<html>
    ${head_str}
    <body>
        ${nav_str}
        <body>
            <p>${msg}</p>
        </body>
    </body>
</html>
                `)
        })
    }
}).listen(8080)