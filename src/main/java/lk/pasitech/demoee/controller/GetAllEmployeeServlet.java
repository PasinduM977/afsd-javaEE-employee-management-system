package lk.pasitech.demoee.controller;

import com.google.gson.Gson;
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
import java.util.ArrayList;

@WebServlet("/getall")
public class GetAllEmployeeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Gson gson = new Gson();
        EmployeeService service=new EmployeeServiceImpl();
        ArrayList<EmployeeDto> allEmployee = service.getAllEmployee();

        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson(allEmployee));
    }
}
