var http = require('http')
var qs = require('querystring')
var fs = require('fs')

var dataList = []

http.createServer(function(req, res){
    res.writeHead(200, {'Content-Type':'text/html'})
    if(req.url=='/' || req.url.includes('form')){
        try{
            var htmlContent = fs.readFileSync('post_form.html', {'encoding':'utf8'})
            res.end(htmlContent)
        }catch(err){
            console.log(err)
        }
    } else if(req.url.includes('fSub')){
        var body = ''
        req.on('data', function(s){
            body += s
        })
        req.on('end', function(){
            var query = qs.parse(body)
            dataList.push({'Name':query.name, 'Age':query.age, 'Email':query.email, 'Subscribe':query.checkbox})
            try{
                fs.writeFileSync('user_data.json', JSON.stringify(dataList), {'encoding':'utf8'})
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
        <p>Previous Data: ${dataList}</p>
    </body>
</html>
           `)
        })
    }
}).listen(8080)