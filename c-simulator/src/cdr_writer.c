#include <stdio.h>
#include <stdlib.h>
#include <time.h>

#include "cdr.h"

const char* status_to_string(CallStatus status)
{
    switch(status)
    {
        case CALL_ACTIVE:  return "ACTIVE";
        case CALL_SUCCESS:  return "SUCCESS";
        case CALL_FAILED:   return "FAILED";
        case CALL_DROPPED:  return "DROPPED";
        default:            return "UNKNOWN";
    }
}

void write_cdr_to_file(CDR cdr)
{
    time_t now = time(NULL);
    struct tm *t = localtime(&now);

    char filename[128];

    snprintf(filename, sizeof(filename),
             "bin/cdr_%04d_%02d_%02d.log",
             t->tm_year + 1900,
             t->tm_mon + 1,
             t->tm_mday);

    FILE *file = fopen(filename, "a");

    if (!file) {
        perror("Error opening CDR file");
        return;
    }

    fprintf(file,
        "CALL RECORD\n"
        "Caller: %s\n"
        "Callee: %s\n"
        "StartTime: %ld\n"
        "Duration: %d\n"
        "Status: %s\n"
        "-------------------------\n",
        cdr.caller,
        cdr.callee,
        cdr.startTime,
        cdr.duration,
        status_to_string(cdr.status)
    );

    fclose(file);
}