#ifndef CDR_WRITER_H
#define CDR_WRITER_H

#include "cdr.h"


void init_cdr_file();
void write_cdr_to_file(CDR cdr);


const char* status_to_string(CallStatus status);

#endif