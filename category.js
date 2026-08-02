const API = "http://localhost:8080/category";

const tableBody = document.getElementById("tableBody");
const categoryId = document.getElementById("categoryId");
const categoryName = document.getElementById("categoryName");
const saveBtn = document.getElementById("saveBtn");
const clearBtn = document.getElementById("clearBtn");

loadCategory();

saveBtn.addEventListener("click", saveCategory);
clearBtn.addEventListener("click", clearForm);

async function loadCategory(){

    const res = await fetch(API);

    const result = await res.json();

    tableBody.innerHTML = "";

    result.data.forEach(category=>{

        tableBody.innerHTML += `
        <tr>

            <td>${category.category_id}</td>
            <td>${category.category_name}</td>

            <td>

                <button
                    class="edit"
                    onclick="editCategory(${category.category_id},'${category.category_name}')">

                    Edit

                </button>

                <button
                    class="delete"
                    onclick="deleteCategory(${category.category_id})">

                    Delete

                </button>

            </td>

        </tr>
        `;

    });

}

async function saveCategory(){

    const name = categoryName.value.trim();

    if(name==""){

        alert("Enter Category Name");
        return;

    }

    const body = {
        category_name:name
    };

    if(categoryId.value==""){

        await fetch(API,{
            method:"POST",
            headers:{
                "Content-Type":"application/json"
            },
            body:JSON.stringify(body)
        });

    }else{

        await fetch(API+"/"+categoryId.value,{
            method:"PUT",
            headers:{
                "Content-Type":"application/json"
            },
            body:JSON.stringify(body)
        });

    }

    clearForm();
    loadCategory();

}

function editCategory(id,name){

    categoryId.value=id;
    categoryName.value=name;

}

async function deleteCategory(id){

    if(!confirm("Delete this category?"))
        return;

    await fetch(API+"/"+id,{
        method:"DELETE"
    });

    loadCategory();

}

function clearForm(){

    categoryId.value="";
    categoryName.value="";

}