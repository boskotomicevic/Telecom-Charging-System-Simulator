#ifndef DATA_H
#define DATA_H

typedef enum{
    DATA_CONNECTION_ESTABLISHED,
    DATA_CONNECTION_NOT_ESTABLISHED
} DataStatus;


typedef struct{
    // Phone Number Of Customer
    char customer[16];

    long startTime;
    
    double dataUsage;

    DataStatus status;

} Data;

#endif