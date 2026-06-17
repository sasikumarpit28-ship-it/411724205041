Console.log("A")
setTimeout(()=>{
    console.log("D")
},2000)
setTimeout(()=>{
    console.log("B")
},0)
console.log("C")




function example(){


}
const example1 =()=>{
    console.log("Hello")
}
    const promise = new Promise((resolve, reject)=>{
        const success =true;
        if(success){
            console.log("Done")
        }
        else{
            console.log("Fail")
        }
    })
    