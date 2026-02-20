var fs = require('fs')

var content = `
cherry`

try{
    fs.appendFileSync('fruits.txt', content, {'encoding':'utf8'})
    console.log('Appending successful!')
}catch(err){
    console.log(err)
}