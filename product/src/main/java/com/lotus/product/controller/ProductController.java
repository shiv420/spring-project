package com.lotus.product.controller;

import com.lotus.product.Product;
import com.lotus.product.ServerDetails;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping(value = "/product")
public class ProductController {
    private static final List<Product> prdList
            = Arrays.asList(new Product("P1000","Samsung TV","$2000"),
              new Product("P10020", "SUV7700","$5000"));


    @RequestMapping("/get-all")
    public List<Product> getAllProducts(){
        return Collections.unmodifiableList(prdList);
    }

    @RequestMapping("/host")
    public ServerDetails hostName() throws UnknownHostException {
        InetAddress inetAddress = InetAddress.getLocalHost();
        return new ServerDetails(
                inetAddress.getHostName(),
                inetAddress.getHostAddress());
    }


}
