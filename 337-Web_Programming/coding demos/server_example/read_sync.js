var fs = require('fs')

try{
    var content = fs.readFileSync('fruits.txt', {'encoding':'utf8'})
    console.log('Reading successful!\n', content)
}catch(err){
    console.log(err)
}