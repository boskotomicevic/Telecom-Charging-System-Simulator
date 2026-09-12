#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

#include "call.h"
#include "call_generator.h"
#include "subscriber_pool.h"

long generate_start_time()
{
    return (long)time(NULL);
}

CallStatus generate_status()
{
    int r = rand() % 100;

    if (r < 80)
        return CALL_SUCCESS;
    else if (r < 90)
        return CALL_FAILED;
    else
        return CALL_DROPPED;
}

Call generate_call()
{
    Call call;

    char *caller = subscriber_pool_get_random();
    char *callee;

    do {
        callee = subscriber_pool_get_random();
    } while (strcmp(caller, callee) == 0);

    strcpy(call.caller, caller);
    strcpy(call.callee, callee);

    call.startTime = generate_start_time();
    call.duration = rand() % 600;
    call.status = generate_status();

    return call;
}