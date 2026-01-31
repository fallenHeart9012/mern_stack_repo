const fs = require('fs');
fs.writeFile('example.txt','Hello, World!' , function(e) {
    if (e) console.log("AAya mera error")
        console.log('File created and data written!');
});

const fs = require('fs');
fs.copyFile('example.txt','Hello, World!' , function(e) {
    if (e) console.log("AAya mera error")
        console.log('File created and data written!');
});
const fs = require('fs');
fs.writeFile('example.txt','Hello, World!' , function(e) {
    if (e) console.log("AAya mera error")
        console.log('File created and data written!');
});


const fs = require('fs');
fs.unlink('messi.txt' , function(e) {
    if (e) console.log("AAya mera error")
        console.log('File created and data written!');
});
