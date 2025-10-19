
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
</head>
<body>
<h1 class="text-center mb-5">Employee Management System</h1>
<div class="inputDetails d-flex justify-content-center">
    <form class="col-6">
        <div class="searchSec d-flex mb-2 gap-2">
            <input type="number" class="form-control " id="txtId" placeholder="Id">
            <button class="btn btn-outline-warning" onclick="searchEmployee()" type="button">Search</button>
        </div>

        <input type="text" class="form-control mb-2" id="txtName" placeholder="Name">
        <input type="text" class="form-control mb-2" id="txtAddress" placeholder="Address">
        <input type="text" class="form-control mb-2" id="txtPosition" placeholder="Position">

    </form>

</div>
<div class="buttons d-flex justify-content-center mt-3 gap-2 ">
    <button class="btn btn-outline-success" onclick="saveEmployee()" type="button">Save</button>
    <button class="btn btn-outline-primary" onclick="updateEmployee()" type="button">Update</button>
    <button class="btn btn-outline-danger" onclick="deleteEmployee()" type="button">Delete</button>
    <button class="btn btn-outline-info" onclick="getAllEmployee()" type="button">Get All</button>
</div>

<div class="tableSection mt-5 px-5">
    <table class="table table-hover">
        <thead>
        <tr>
            <th>Id</th>
            <th>Name</th>
            <th>Address</th>
            <th>Position</th>
        </tr>
        </thead>
        <tbody id="tblB">

        </tbody>
    </table>
</div>

<script>

    function saveEmployee() {
        const id=document.getElementById('txtId').value;
        const name=document.getElementById('txtName').value;
        const address=document.getElementById('txtAddress').value;
        const position=document.getElementById('txtPosition').value;

        fetch('http://localhost:8080/demo_ee_war_exploded/employee', {
            method: 'POST',
            body: JSON.stringify({
                idNo: id,
                name: name,
                address: address,
                position:position
            }),
            headers: {
                'Content-type': 'application/json; charset=UTF-8',
            },
        })
            .then((response) => response.json())
            .then((json) => {
                if (json===true)
                {
                    alert('Employee added successfully');
                    clearFields();
                }

                else
                {
                    alert('Employee added failed');
                }
            });

    }


    function searchEmployee() {
        const id=document.getElementById('txtId').value;
        fetch("http://localhost:8080/demo_ee_war_exploded/employee?idNo="+id, {
            method: 'GET',
            headers: {
                'Content-type': 'application/json; charset=UTF-8',
            },
        })
            .then((response) => response.json())
            .then((json) => {
                if (json!=null)
                {
                    document.getElementById('txtName').value=json.name;
                    document.getElementById('txtAddress').value=json.address;
                    document.getElementById('txtPosition').value=json.position;
                }

                else
                {
                    alert('Employee cannot find!');
                }
            });


    }

    function updateEmployee() {

        const id=document.getElementById('txtId').value;
        const name=document.getElementById('txtName').value;
        const address=document.getElementById('txtAddress').value;
        const position=document.getElementById('txtPosition').value;

        fetch('http://localhost:8080/demo_ee_war_exploded/employee', {
            method: 'PUT',
            body: JSON.stringify({
                idNo: id,
                name: name,
                address: address,
                position:position
            }),
            headers: {
                'Content-type': 'application/json; charset=UTF-8',
            },
        })
            .then((response) => response.json())
            .then((json) => {
                if (json===true)
                {
                    alert('Employee updated successfully');
                    clearFields();
                }

                else
                {
                    alert('Employee update failed!');
                }
            });


    }

    function deleteEmployee() {
        const id=document.getElementById('txtId').value;


        fetch("http://localhost:8080/demo_ee_war_exploded/employee?idNo="+id, {
            method: 'DELETE',
            headers: {
                'Content-type': 'application/json; charset=UTF-8',
            },
        })
            .then((response) => response.json())
            .then((json) => {
                if (json===true)
                {
                    alert('Employee deleted successfully');
                    clearFields();
                }

                else
                {
                    alert('Employee delete failed!');
                }
            });

    }

    function getAllEmployee() {

        document.getElementById('tblB').innerHTML='';

            fetch("http://localhost:8080/demo_ee_war_exploded/getall", {
                method: 'GET',
                headers: {
                    'Content-type': 'application/json; charset=UTF-8',
                },
            })
                .then((response) => response.json())
                .then((json) => {
                    if (json && json.length > 0)
                    {
                        json.forEach(element => {

                            <%--    document.getElementById('tblB').innerHTML+=`--%>
                            <%--<tr>--%>
                            <%--    <td>${element.idNo}</td>--%>
                            <%--    <td>${element.name}</td>--%>
                            <%--    <td>${element.address}</td>--%>
                            <%--    <td>${element.position}</td>--%>
                            <%--</tr>--%>
                            <%--`--%>

                            document.getElementById('tblB').innerHTML+="<tr><td>"+  element.idNo +"</td> <td>"+  element.name +"</td> <td>"+  element.address +"</td> <td>"+  element.position+"</td></tr>";
                            clearFields();
                            setupRowSelection();
                        });
                    }

                    else
                    {
                        alert('Error load employee details!');
                    }
                });








    }

    function clearFields()
    {
        document.getElementById('txtId').value='';
        document.getElementById('txtName').value='';
        document.getElementById('txtAddress').value='';
        document.getElementById('txtPosition').value='';
    }

    function setupRowSelection() {
        const tableBody = document.getElementById('tblB');
        const rows = tableBody.getElementsByTagName('tr');

        for (let row of rows) {
            row.addEventListener('click', function() {
                // Get all cells in the clicked row
                const cells = this.getElementsByTagName('td');

                // Set values to text fields
                document.getElementById('txtId').value = cells[0].textContent;
                document.getElementById('txtName').value = cells[1].textContent;
                document.getElementById('txtAddress').value = cells[2].textContent;
                document.getElementById('txtPosition').value = cells[3].textContent;

            });
        }
    }


</script>



</body>
</html>
