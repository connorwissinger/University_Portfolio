var http = require('http')
var fs = require('fs')

http.createServer(function(req, res){
    res.writeHead(200, {'Content-Type':'text/html'})
    if(req.url=='/'){
        try{
            var htmlContent = fs.readFileSync('index.html', {'encoding':'utf8'})
            res.end(htmlContent)
        }catch(err){
            console.log(err)
        }
    } else if(req.url.includes('about')){
        try{
            var content = fs.readFileSync('about.html', {'encoding':'utf8'})
            res.end(content)
        }catch(err){
            console.log(err)
        }
    }
}).listen(8080)