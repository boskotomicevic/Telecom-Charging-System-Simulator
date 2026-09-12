#ifndef SMS_H
#define SMS_H

typedef enum {
    SMS_SENT,
    SMS_NOT_SENT,
    UNKNOWN
} SmsStatus;

typedef struct{
    char sender[16];
    char reciever[16];
    long sendTime;
    SmsStatus status;
} Sms;

#endif