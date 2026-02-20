var http = require('http')
var url = require('url')
var qs = require('querystring')
var fs = require('fs')
var crypto = require('crypto')

function loadUsers(){
    try{
        var users = fs.readFileSync('users.txt', {'encoding':'utf8'})
        var userList2 = users.split('\n')
        var result = []
        for(var i=0;i<userList2.length-1;i++)
        {
            var user = userList2[i]
            user = user.split(',')
            var obj = {'username':user[0], 'password':user[1], 'usertype':user[2]}
            result.push(obj)
        }
        return result
    }catch(err){
        console.log(err)
        return []
    }
}

var userList = loadUsers()

function checkLogin(username, password){
    for(var i=0;i<userList.length;i++)
    {
        var user = userList[i]
        var hashedPass = crypto.createHash('sha256').update(password).digest('hex')
        if((user.username==username)&&(user.password==hashedPass)){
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



http.createServer(function(req, res){
    res.writeHead(200, {'Content-Type':'text/html'})

    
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
                
                try{
                    var htmlContent = fs.readFileSync('home_admin.html', {'encoding':'utf8'})
                }catch(err)
                {
                    console.log(err)
                }
            }
            else{
                
                try{
                    var htmlContent = fs.readFileSync('home.html', {'encoding':'utf8'})
                }catch(err)
                {
                    console.log(err)
                }
            }
            res.end(htmlContent)

        })
        
    }
    else if(req.url.includes('source.js')){
        try{
            var content = fs.readFileSync('source.js', {'encoding':'utf8'})
            res.end(content)
        }catch(err)
        {
            console.log(err)
        }
    }
    else if(req.url.includes('create_user')){
        try{
            var content = fs.readFileSync('create_user.html', {'encoding':'utf8'})
            res.end(content)
        }catch(err)
        {
            console.log(err)
        }
    }
    else if(req.url.includes('create_action')){
        var body = ''
        req.on('data', function(s){
            body += s
        })
        req.on('end', function(){
            var query = qs.parse(body)
            var hashedPass = crypto.createHash('sha256').update(query.password).digest('hex')

            userList.push({'username':query.username, 'password':hashedPass, 'usertype':query.usertype})
            console.log('Number of users:', userList.length)

            try{
                var user = `${query.username},${hashedPass},${query.usertype}\n`
                fs.appendFileSync('users.txt', user, {'encoding':'utf8'})
            }catch(err){
                console.log(err)
            }

            try{
                var htmlContent = fs.readFileSync('create_action.html', {'encoding':'utf8'})
                res.end(htmlContent)
            }catch(err){
                console.log(err)
            }

            
        })
    }
    else if(req.url.includes('login')){

        

        try{
            var htmlContent = fs.readFileSync('login.html', {'encoding':'utf8'})
            res.end(htmlContent)
        }catch(err){
            console.log(err)
        }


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
                try{
                    var htmlContent = fs.readFileSync('lgn_action.html', {'encoding':'utf8'})
                    res.end(htmlContent)
                }catch(err){
                    console.log(err)
                }
            }
            else{
                try{
                    var htmlContent = fs.readFileSync('lgn_action_failure.html', {'encoding':'utf8'})
                    res.end(htmlContent)
                }catch(err){
                    console.log(err)
                }
            }
        })
    }
}).listen(8080)