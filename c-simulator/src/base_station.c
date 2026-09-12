#include <string.h>
#include "base_station.h"
#include "subscriber_pool.h"

static CallStatus map_status(CallStatus status)
{
    switch (status)
    {
        case CALL_SUCCESS: return CALL_SUCCESS;
        case CALL_FAILED:  return CALL_FAILED;
        case CALL_DROPPED: return CALL_DROPPED;
        default:           return CALL_FAILED;
    }
}

CDR process_call(Call call)
{
    CDR cdr;

    strcpy(cdr.caller, call.caller);
    strcpy(cdr.callee, call.callee);

    cdr.startTime = call.startTime;
    cdr.duration  = call.duration;
    cdr.cost      = 0.0;

    if (!subscriber_exists(call.caller) ||
        !subscriber_exists(call.callee) ||
        strcmp(call.caller, call.callee) == 0)
    {
        cdr.status = CALL_FAILED;
    }
    else
    {
        cdr.status = map_status(call.status);
    }

    return cdr;
}