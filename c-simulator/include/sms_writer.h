#ifndef SMS_WRITER_H
#define SMS_WRITER_H

#include "sms.h"


const char* sms_status_to_string(SmsStatus status);

void init_sms_file();

void write_sms_to_file(Sms sms);

#endif
