var express = require('express')
var app = express()
var path = require('path')
var fs = require('fs')
var qs = require('querystring')

var dataList = []

var rootFolder = path.join(__dirname, '/')

app.get('/', function(req, res){
    res.sendFile(path.join(rootFolder, 'post_form.html'))
})
app.get('/post_form', function(req, res){
    res.sendFile(path.join(rootFolder, 'post_form.html'))
})
app.post('/fSub', function(req, res){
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
})
app.listen(3000)