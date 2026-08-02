// var text = document.getElementById("text");
    var formMessage = document.getElementById("cashierinfo");
    let cashier = document.getElementById("cashier");


    //get data from DB
    async function getData() {
        try {
            const res = await fetch("http://localhost:8080/cashier");
            const respone = await res.json();

            if(!respone.data || respone.data.length === 0){
                cashier.innerHTML = `<li class="empty-note" style="border-left:none; box-shadow:none; background:transparent;">No cashiers yet — add one to get started.</li>`;
                return;
            }

            cashier.innerHTML = respone.data.map((v) => 
                `
                    <li>
                        <div class="row-info">
                            <strong>${v.fullname}</strong>
                            <span style="font-size:13px; color:var(--ink-soft);">${v.phone} &middot; @${v.username}</span>
                        </div>

                        <button class="btnEdit"
                            data-id="${v.cashier_id}"
                            data-fullname="${v.fullname}"
                            data-phone="${v.phone}"
                            data-username="${v.username}"
                        >🖋️</button>

                        <button class="btnDel" 
                            data-id="${v.cashier_id}">🗑️</button>
                    </li>
                `
            ).join("");
            
            //delete btn
            document.querySelectorAll(".btnDel").forEach(btn =>{
                btn.addEventListener("click", function(){
                    console.error(this.dataset.id);
                    
                    deleteCashier(this.dataset.id);
                });
            });

            //edit btn
            document.querySelectorAll(".btnEdit").forEach(btn => {
                btn.onclick = function(){
                    document.getElementById("cashierId").value = this.dataset.id;
                    document.getElementById("fullname").value = this.dataset.fullname;
                    document.getElementById("phone").value = this.dataset.phone;
                    document.getElementById("username").value = this.dataset.username;

                    document.getElementById("title").innerText = "UpdateCashier";
                    document.getElementById("btnSubmit").innerText = "Update";
                    document.getElementById("btnSubmit").style.background="var(--accent)";

                };
            });


        } catch (error) {
            console.error(error);
        }
    }

    //delete
    async function deleteCashier(id) {
                                //template lecteral
        const res = await fetch(`http://localhost:8080/cashier/${id}`, {
            method:"DELETE"
        });
        const respone = await res.json();
        console.error(respone);
        getData();
    }
    

    //create 
    async function createCashier(fullname, phone, username) {
        try {
            const res = await fetch("http://localhost:8080/cashier", {
                method: "POST",
                headers: { "Content-Type": "Application/json" },
                body: JSON.stringify({ fullname, phone, username }),
            });

            const data = await res.json();

            getData();
            // formMessage.innerHTML = data.message;    
        } catch (error) {
            console.error(error);
        }
    }

    async function update(fullname, phone, username, id) {
        try {
            const res = await fetch(`http://localhost:8080/cashier/${id}`, {
                method:"PUT",
                headers:{
                    "Content-Type" : "application/json"
                },
                body: JSON.stringify({
                    fullname, phone, username
                })
            });
            const respone = await res.json();

            getData();
            formMessage.innerText = respone.message;
            document.getElementById("cashierinfo").reset();
        } catch (error) {
            console.error(error);
        }

    }

    document.getElementById("cashierinfo").addEventListener("submit", function(e){
        e.preventDefault();

        const fullname = document.getElementById("fullname").value;
        const phone = document.getElementById("phone").value;
        const username = document.getElementById("username").value;
        const id = document.getElementById("cashierId").value;

        if(fullname === "" || phone === "" || username === ""){
                alert("Invalid information");
                return;
            }


        if(id){
            update(fullname, phone, username, id);
        }
        else{
            createCashier(fullname, phone, username);
        }
    });
    getData();