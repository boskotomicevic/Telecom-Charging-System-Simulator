#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

#include "data.h"
#include "data_usage_generator.h"
#include "subscriber_pool.h"

DataStatus status_generation()
{
    int r = rand() % 100;

    if (r < 95)
        return DATA_CONNECTION_ESTABLISHED;
    else
        return DATA_CONNECTION_NOT_ESTABLISHED;
}

double data_usage_generation()
{
    int r = rand() % 100;
    double usageMb;

    if (r < 40) {
        usageMb = 50 + rand() % 251;
    }
    else if (r < 75) {
        usageMb = 300 + rand() % 701;
    }
    else if (r < 95) {
        usageMb = 1000 + rand() % 2001;
    }
    else {
        usageMb = 3000 + rand() % 5001;
    }

    return usageMb;
}

Data generate_data_usage()
{
    Data data;

    char* customer = subscriber_pool_get_random();

    strcpy(data.customer, customer);        

    data.startTime = (long)time(NULL);       
    
    data.dataUsage = data_usage_generation();
    
    data.status = status_generation();

    return data;                              
}