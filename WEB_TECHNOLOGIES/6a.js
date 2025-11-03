// Importing required modules
const fs = require('fs');
// Simple synchronous function
function greet() {
  console.log('Hello from Node.js!');
}
// Asynchronous function using setTimeout
function asyncFunction() {
  setTimeout(() => {
    console.log('Asynchronous function executed after 2 seconds.');
  }, 2000);
}
// Asynchronous function using a promise
function promiseFunction() {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      resolve('Promise resolved successfully.');
    }, 1000);
  });
}

// Main function to execute all the above functions
async function main() {
  // Calling the synchronous function
  greet();

  // Calling the asynchronous function
  asyncFunction();

  // Calling the promise function and handling the result
  const promiseResult = await promiseFunction();
  console.log(promiseResult);

  
}

// Executing the main function
main();
