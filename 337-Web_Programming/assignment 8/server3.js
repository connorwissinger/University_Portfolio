var http = require('http')
var url = require('url')
var fs = require('fs')

http.createServer(function(req, res){
    res.writeHead(200, {'Content-Type':'text/html'})
    if(req.url=='/' || req.url.includes('form')){
        try{
            var htmlContent = fs.readFileSync('form.html', {'encoding':'utf8'})
            res.end(htmlContent)
        }catch(err){
            console.log(err)
        }
    } else if(req.url.includes('fSub')){
        var query = url.parse(req.url,true).query
        try{
            var user = `${query.name},${query.age},${query.email},${query.checkbox}\n`
            fs.appendFileSync('form_data.txt', user, {'encoding':'utf8'})
        }catch(err){
            console.log(err)
        }
        res.end(`
<!DOCTYPE html>
<html>
    <body>
        <h1>Form Submission Successful</h1>
        <p>Thank you for your submission!</p>
        <h2>Entered Data:</h2>
        <p>Name: ${query.name}</p>
        <p>Age: ${query.age}</p>
        <p>Email: ${query.email}</p>
        <p>Subscribe: ${query.checkbox}</p>
    </body>
</html>
       `)
    }
}).listen(8080)