#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

#include "sms.h"
#include "sms_generator.h"
#include "subscriber_pool.h"

long generate_send_time()
{
    return (long)time(NULL);
}

SmsStatus generate_sms_status(){   
    int r = rand() % 100;

    if (r < 90)
        return SMS_SENT;
    else
        return SMS_NOT_SENT;      
}

Sms sms_generator()
{
    Sms sms;

    char* sender = subscriber_pool_get_random();
    char* reciever;

    do {
        reciever = subscriber_pool_get_random();
    } while (strcmp(sender, reciever) == 0);

    strcpy(sms.sender, sender);
    strcpy(sms.reciever, reciever);

    sms.sendTime = generate_send_time();
    sms.status = generate_sms_status();   

    return sms;
}