package com.telecom.system.RepoTests;


import com.telecom.system.model.MediationModels.Subscriber;
import com.telecom.system.repo.MediationRepo.SubscriberRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class SubscriberRepoTest {
    @Autowired
    private SubscriberRepo repo;


    @Test
    public void testForfindAllMethod(){
        List<Subscriber> list = repo.findAll();
        Subscriber sub = repo.findSubscriberByMsisdn("381601234573");

        for(Subscriber subscriber : list){
            System.out.println(subscriber.toString());

        }
        System.out.println("Pronadjen je :\n"+sub.toString());

    }
}
