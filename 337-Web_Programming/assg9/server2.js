var express = require('express')
var app = express()
var path = require('path')

var rootFolder = path.join(__dirname, '/')

app.get('/', function(req, res){
    res.sendFile(path.join(rootFolder, 'product.html'))
})
app.get('/product', function(req, res){
    res.sendFile(path.join(rootFolder, 'product.html'))
})
app.get('/contact', function(req, res){
    res.sendFile(path.join(rootFolder, 'contact.html'))
})
app.listen(3000)