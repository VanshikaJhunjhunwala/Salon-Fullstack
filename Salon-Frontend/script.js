const baseUrl="http://localhost:8080";
function addSalon(){
    const name=document.getElementById("salonName").value
    const location=document.getElementById("location").value
    const owner=document.getElementById("ownerName").value
    fetch(baseUrl+"/admin/salons",{
        method : "POST",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify({
            name:name,
            location:location,
            ownerName:owner
        })
    })
    .then(res=>res.json())
    .then(data=>{
        alert("Salon Added: "+data.name+ " (ID: " + data.id + ")");
    })
    .catch(err => alert("Error adding salon: " + err));
}
function addCustomer(){
    let salonId=document.getElementById("salonId").value
    let name=document.getElementById("customerName").value
    fetch(baseUrl+"/admin/salons/"+salonId+"/customers?name="+encodeURIComponent(name),{
        method:"POST"
    })
    .then(function(response){
        return response.json()
    })
    .then(function(data){

        console.log(data) 

        alert("Customer Added: "+data.name+" (ID: "+data.id+")")

    })
}
function getQueue(){
    let salonId=document.getElementById("queueSalonId").value
    fetch(baseUrl+"/admin/salons/"+salonId+"/queue")
    .then(res=>res.json())
    .then(data=>{
        console.log(data)
        const list=document.getElementById("queueList")
        list.innerHTML=""
        data.forEach(c=>{
            const li=document.createElement("li")
            li.innerText=c.name+" (ID: " + c.id + ")";
            list.appendChild(li)
        })
    })
    .catch(err => alert("Error fetching queue: " + err));
}
function bestSalon(){
    fetch(baseUrl+"/user/best-salon")
    .then(res=>res.json())
    .then(data=>{
        document.getElementById("bestSalonResult").innerText=
        "Best Salon: "+data.name+ " (ID: " + data.id + ")";
    })
    .catch(err => alert("Error fetching best salon: " + err));
}