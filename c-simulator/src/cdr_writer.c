#include <stdio.h>
#include <stdlib.h>
#include <time.h>

#include "cdr.h"

static char filename[128];

const char* status_to_string(CallStatus status)
{
    switch(status)
    {
        case CALL_ACTIVE:  return "ACTIVE";
        case CALL_SUCCESS: return "SUCCESS";
        case CALL_FAILED:  return "FAILED";
        case CALL_DROPPED: return "DROPPED";
        default:           return "UNKNOWN";
    }
}


// pravi ime fajla jednom po pokretanju programa
void init_cdr_file()
{
    time_t now = time(NULL);
    struct tm *t = localtime(&now);

    snprintf(filename, sizeof(filename),
             "bin/cdr_%04d_%02d_%02d_%02d_%02d_%02d.bin",
             t->tm_year + 1900,
             t->tm_mon + 1,
             t->tm_mday,
             t->tm_hour,
             t->tm_min,
             t->tm_sec);
}


void write_cdr_to_file(CDR cdr)
{
    FILE *file = fopen(filename, "ab");

    if (!file) {
        perror("Error opening CDR file");
        return;
    }

    fwrite(cdr.caller, sizeof(cdr.caller), 1, file);
    fwrite(cdr.callee, sizeof(cdr.callee), 1, file);
    fwrite(&cdr.startTime, sizeof(cdr.startTime), 1, file);
    fwrite(&cdr.duration, sizeof(cdr.duration), 1, file);
    fwrite(&cdr.cost, sizeof(cdr.cost), 1, file);
    fwrite(&cdr.status, sizeof(cdr.status), 1, file);

    fclose(file);
}