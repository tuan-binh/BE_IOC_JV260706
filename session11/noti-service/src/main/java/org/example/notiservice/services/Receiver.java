package org.example.notiservice.services;

import org.springframework.stereotype.Service;

@Service
public class Receiver {

    public void receiveMessage(String message) {
        System.out.println("---------------- MESSAGE ----------------");
        System.out.println("Message: "+message);
        System.out.println("-----------------------------------------");
    }

}
