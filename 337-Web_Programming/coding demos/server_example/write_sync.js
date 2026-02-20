var fs = require('fs')

var content = `apple
banana`

try{
    fs.writeFileSync('fruits.txt', content, {'encoding':'utf8'})
    console.log('Writing successful!')
}catch(err){
    console.log(err)
}