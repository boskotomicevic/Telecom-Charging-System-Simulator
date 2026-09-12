#include <stdio.h>
#include <stdlib.h>
#include <time.h>

#include "data_writer.h"
#include "data.h"

static char dataFilename[128];

const char* data_status_to_string(DataStatus status)
{
    switch(status)
    {
        case DATA_CONNECTION_ESTABLISHED:      return "ESTABLISHED";
        case DATA_CONNECTION_NOT_ESTABLISHED:  return "NOT_ESTABLISHED";
        default:                               return "UNKNOWN";
    }
}

void init_data_file()
{
    time_t now = time(NULL);
    struct tm *t = localtime(&now);

    snprintf(dataFilename, sizeof(dataFilename),
        "bin/data_%04d_%02d_%02d_%02d_%02d_%02d.bin",
        t->tm_year + 1900,
        t->tm_mon + 1,
        t->tm_mday,
        t->tm_hour,
        t->tm_min,
        t->tm_sec);
}

void write_data_to_file(Data data)
{
    FILE *file = fopen(dataFilename, "ab");

    if (!file) {
        perror("Error opening Data file");
        return;
    }

    fwrite(data.customer, sizeof(data.customer), 1, file);
    fwrite(&data.startTime, sizeof(data.startTime), 1, file);
    fwrite(&data.dataUsage, sizeof(data.dataUsage), 1, file);
    fwrite(&data.status, sizeof(data.status), 1, file);

    fclose(file);
}