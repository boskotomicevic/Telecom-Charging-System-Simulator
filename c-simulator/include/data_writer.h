#ifndef DATA_WRITER_H
#define DATA_WRITER_H

#include "data.h"

void init_data_file();


void write_data_to_file(Data data);

const char* data_status_to_string(DataStatus status);

#endif