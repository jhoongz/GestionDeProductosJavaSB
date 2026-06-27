const PRODUCT_URL = "http://localhost:8080/product";
const CUSTOMER_URL = "http://localhost:8080/customer";

function showSection(sectionId, element){

    // ocultar todas las secciones
    document.getElementById("productsSection").style.display = "none";
    document.getElementById("customersSection").style.display = "none";
    document.getElementById("ordersSection").style.display = "none";

    // mostrar la seleccionada
    document.getElementById(sectionId).style.display = "block";

    // remover active de todos
    document.querySelectorAll(".nav-link").forEach(btn => {
        btn.classList.remove("active");
    });

    // marcar el actual
    element.classList.add("active");
}

/////////////////////////////////////
// PRODUCTS
/////////////////////////////////////

async function getAllProducts(){

    try{

        const response = await fetch(PRODUCT_URL);

        const products = await response.json();

        renderProducts(products);

    }catch(error){
        console.error(error);
        showMessage("Error listando productos");
    }
}

async function getProductById(){

    const id = document.getElementById("productIdSearch").value;

    try{

        const response = await fetch(`${PRODUCT_URL}/${id}`);

        const product = await handleResponse(response);

        renderProducts([product]);

    }catch(error){
        showMessage(error.message, "danger");
    }
}

async function addProduct(){

    const product = {

        name: document.getElementById("productName").value,
        category: document.getElementById("productCategory").value,
        stock: parseInt(document.getElementById("productStock").value),
        price: parseFloat(document.getElementById("productPrice").value)
    };

    try{

        const response = await fetch(PRODUCT_URL,{

            method: "POST",

            headers:{
                "Content-Type":"application/json"
            },

            body: JSON.stringify(product)
        });

        await handleResponse(response);

        showMessage("Producto agregado correctamente");

        getAllProducts();

    }catch(error){
        showMessage(error.message, "danger");
    }
}

async function deleteAllProducts(){

    try{

        const response = await fetch(PRODUCT_URL,{
            method:"DELETE"
        });

        await handleResponse(response);

        showMessage("Todos los productos fueron eliminados");

        getAllProducts();

    }catch(error){

        showMessage(error.message, "danger");
    }
}

async function deleteProductById(){

    const id = document.getElementById("deleteProductId").value;

    try{

        const response = await fetch(`${PRODUCT_URL}/${id}`,{
            method:"DELETE"
        });

        await handleResponse(response);

        showMessage("Producto eliminado correctamente");

        getAllProducts();

    }catch(error){

        showMessage(error.message, "danger");
    }
}

function renderProducts(products){

    let html = `

    <table class="table table-bordered table-striped">

        <thead>

            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Categoria</th>
                <th>Stock</th>
                <th>Precio</th>
            </tr>

        </thead>

        <tbody>
    `;

    products.forEach(product => {

        html += `
            <tr>
                <td>${product.id}</td>
                <td>${product.name}</td>
                <td>${product.category}</td>
                <td>${product.stock}</td>
                <td>${product.price}</td>
            </tr>
        `;
    });

    html += `
        </tbody>
    </table>
    `;

    document.getElementById("productsResult").innerHTML = html;
}

/////////////////////////////////////
// CUSTOMERS
/////////////////////////////////////

async function getAllCustomers(){

    try{

        const response = await fetch(CUSTOMER_URL);

        const customers = await response.json();

        renderCustomers(customers);

    }catch(error){
        console.error(error);
        showMessage(error.message, "danger");
    }
}

async function getCustomerById(){

    const id = document.getElementById("customerIdSearch").value;

    try{

        const response = await fetch(`${CUSTOMER_URL}/${id}`);

        const customer = await handleResponse(response);
        renderCustomers([customer]);

    }catch(error){
        console.error(error);
        showMessage(error.message, "danger");
    }
}

async function addCustomer(){

    const customer = {

        firstName: document.getElementById("customerFirstName").value,
        lastName: document.getElementById("customerLastName").value,
        email: document.getElementById("customerEmail").value,
        address: document.getElementById("customerAddress").value,
        phone: document.getElementById("customerPhone").value
    };

    try{

        const response = await fetch(CUSTOMER_URL,{

            method:"POST",

            headers:{
                "Content-Type":"application/json"
            },

            body: JSON.stringify(customer)
        });

        if(response.ok){

            showMessage("Cliente agregado");
            getAllCustomers();
        }

    }catch(error){
        console.error(error);
        showMessage(error.message, "danger");
    }
}

async function deleteAllCustomers(){

    try{

        await fetch(CUSTOMER_URL,{
            method:"DELETE"
        });

        getAllCustomers();

    }catch(error){
        console.error(error);
    }
}

async function deleteCustomerById(){

    const id = document.getElementById("deleteCustomerId").value;

    try{

        await fetch(`${CUSTOMER_URL}/${id}`,{
            method:"DELETE"
        });

        getAllCustomers();

    }catch(error){
        console.error(error);
    }
}

function renderCustomers(customers){

    let html = `

    <table class="table table-bordered table-striped">

        <thead>

            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Apellido</th>
                <th>Email</th>
                <th>Direccion</th>
                <th>Telefono</th>
            </tr>

        </thead>

        <tbody>
    `;

    customers.forEach(customer => {

        html += `
            <tr>
                <td>${customer.id}</td>
                <td>${customer.firstName}</td>
                <td>${customer.lastName}</td>
                <td>${customer.email}</td>
                <td>${customer.address}</td>
                <td>${customer.phone}</td>
            </tr>
        `;
    });

    html += `
        </tbody>
    </table>
    `;

    document.getElementById("customersResult").innerHTML = html;
}

/////////////////////////////////////
// ORDERS
/////////////////////////////////////

const ORDER_URL = "http://localhost:8080/orders";

async function getAllOrders(){

    try{

        const response = await fetch(ORDER_URL);

        const orders = await handleResponse(response);
        renderOrders(orders);

    }catch(error){
        console.error(error);
        showMessage(error.message, "danger");
    }
}

async function getOrderById(){

    const id = document.getElementById("orderIdSearch").value;

    try{

        const response = await fetch(`${ORDER_URL}/${id}`);

        const order = await handleResponse(response);
        renderOrders([order]);

    }catch(error){
        console.error(error);
        showMessage(error.message, "danger");
    }
}

async function deleteAllOrders(){

    try{

        await fetch(ORDER_URL,{method:"DELETE"});
        getAllOrders();

    }catch(error){
        console.error(error);
    }
}

async function deleteOrderById(){

    const id = document.getElementById("deleteOrderId").value;

    try{

        await fetch(`${ORDER_URL}/${id}`,{method:"DELETE"});

        getAllOrders();

    }catch(error){
        console.error(error);
    }
}

function renderOrders(orders){

    let html = `

    <table class="table table-bordered table-striped">

        <thead>

            <tr>
                <th>ID</th>
                <th>Fecha</th>
                <th>Estado</th>
                <th>Total</th>
                <th>Cliente</th>
                <th>Items</th>
            </tr>

        </thead>

        <tbody>
    `;

    orders.forEach(order => {

        let itemsHtml = order.items.map(item => `
            <div>
        ${item.product.name} - 
        Cant: ${item.quantity} - 
        $${item.subtotal}
            </div>
        `).join("");

        html += `
            <tr>
                <td>${order.id}</td>
                <td>${order.orderDate}</td>
                <td>${order.status}</td>
                <td>$${order.total}</td>
                <td>${order.customer ? order.customer.firstName + " " + order.customer.lastName : "-"}</td>
                <td>${itemsHtml}</td>
            </tr>
        `;
    });

    html += `
        </tbody>
    </table>
    `;

    document.getElementById("ordersResult").innerHTML = html;
}

/////////////////////////////////////
// Alertas
/////////////////////////////////////

function showMessage(message, type = "success") {

    const container = document.getElementById("messageContainer");

    container.innerHTML = `
        <div class="alert alert-${type} alert-dismissible fade show mt-3">
            ${message}
            <button type="button"
                    class="btn-close"
                    data-bs-dismiss="alert">
            </button>
        </div>
    `;

    setTimeout(() => {
        container.innerHTML = "";
    }, 4000);
}

async function handleResponse(response){

    if(response.ok){

        const contentType = response.headers.get("content-type");

        if(contentType && contentType.includes("application/json")){
            return await response.json();
        }

        return null;
    }

    let errorMessage = "Error inesperado";

    try{

        const error = await response.json();

        if(error.message){
            errorMessage = error.message;
        }

    }catch(e){}

    throw new Error(errorMessage);
}