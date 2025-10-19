package lk.pasitech.demoee.controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.pasitech.demoee.dto.EmployeeDto;
import lk.pasitech.demoee.service.EmployeeService;
import lk.pasitech.demoee.service.impl.EmployeeServiceImpl;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.stream.Collectors;



@WebServlet("/employee")
public class EmployeeServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        EmployeeDto employeeDto = gson.fromJson(new BufferedReader(new InputStreamReader(request.getInputStream())), EmployeeDto.class);

        EmployeeService service=new EmployeeServiceImpl();
        boolean isSaved = service.saveEmployee(employeeDto);

        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(isSaved));



    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        String idParam = request.getParameter("idNo");
        EmployeeService service=new EmployeeServiceImpl();

        EmployeeDto employeeDto = service.searchEmployee(Integer.parseInt(idParam));
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(employeeDto));


    }

    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("update");
        Gson gson = new Gson();
        EmployeeDto employeeDto = gson.fromJson(new BufferedReader(new InputStreamReader(request.getInputStream())), EmployeeDto.class);

        EmployeeService service=new EmployeeServiceImpl();
        boolean isUpdated = service.updateEmployee(employeeDto);

        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(isUpdated));

    }

    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        String idParam = request.getParameter("idNo");
        EmployeeService service=new EmployeeServiceImpl();

        boolean isDeleted = service.deleteEmployee(Integer.parseInt(idParam));
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(isDeleted));
    }

}
