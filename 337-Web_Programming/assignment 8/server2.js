var http = require('http')
var fs = require('fs')

http.createServer(function(req, res){
    res.writeHead(200, {'Content-Type':'text/html'})
    if(req.url=='/' || req.url.includes('product')){
        try{
            var htmlContent = fs.readFileSync('product.html', {'encoding':'utf8'})
            res.end(htmlContent)
        }catch(err){
            console.log(err)
        }
    } else if(req.url.includes('contact')){
        try{
            var content = fs.readFileSync('contact.html', {'encoding':'utf8'})
            res.end(content)
        }catch(err){
            console.log(err)
        }
    }
}).listen(8080)