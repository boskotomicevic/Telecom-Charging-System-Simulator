#include <stdio.h>
#include <stdlib.h>
#include <time.h>

#include "sms.h"
#include "sms_writer.h"

static char smsFilename[128];

const char* sms_status_to_string(SmsStatus status)
{
    switch(status)
    {
        case SMS_SENT:      return "SENT";
        case SMS_NOT_SENT:  return "NOT_SENT";
        default:            return "UNKNOWN";
    }
}

void init_sms_file()
{
    time_t now = time(NULL);
    struct tm *t = localtime(&now);

    snprintf(smsFilename, sizeof(smsFilename),
        "bin/sms_%04d_%02d_%02d_%02d_%02d_%02d.bin",
        t->tm_year + 1900,
        t->tm_mon + 1,
        t->tm_mday,
        t->tm_hour,
        t->tm_min,
        t->tm_sec);
}

void write_sms_to_file(Sms sms)
{
    FILE *file = fopen(smsFilename, "ab");

    if (!file) {
        perror("Error opening SMS file");
        return;
    }

    fwrite(sms.sender, sizeof(sms.sender), 1, file);
    fwrite(sms.reciever, sizeof(sms.reciever), 1, file);
    fwrite(&sms.sendTime, sizeof(sms.sendTime), 1, file);
    fwrite(&sms.status, sizeof(sms.status), 1, file);

    fclose(file);
}