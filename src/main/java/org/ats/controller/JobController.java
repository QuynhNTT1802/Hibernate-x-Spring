package org.ats.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping("/jobs") //dinh huong lien quan domain
public class JobController {

    @RequestMapping(method = RequestMethod.POST) //vs duong dan jobs post thi vao day
    public String createJob(){
        return null;
    }

    @GetMapping //vs duong dan jobs get thi vao day
    public  String listAll(){
        return null;
    }

    @GetMapping(path = "/{id}") //de ko chay nham vao listall thi phai truyen id vao path
    public String getById() {
        return null;
    }
}
