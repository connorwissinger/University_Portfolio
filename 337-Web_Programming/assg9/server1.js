var express = require('express')
var app = express()
var path = require('path')

var rootFolder = path.join(__dirname, '/')

app.get('/', function(req, res){
    res.sendFile(path.join(rootFolder, 'home.html'))
})
app.get('/home', function(req, res){
    res.sendFile(path.join(rootFolder, 'home.html'))
})
app.get('/about', function(req, res){
    res.sendFile(path.join(rootFolder, 'about.html'))
})
app.listen(3000)