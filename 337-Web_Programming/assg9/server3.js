var express = require('express')
var app = express()
var path = require('path')
var fs = require('fs')
var url = require('url')

var rootFolder = path.join(__dirname, '/')

app.get('/', function(req, res){
    res.sendFile(path.join(rootFolder, 'form.html'))
})
app.get('/form', function(req, res){
    res.sendFile(path.join(rootFolder, 'form.html'))
})
app.get('/fSub', function(req, res){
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
})
app.listen(3000)