#ifndef CDR_H
#define CDR_H

#include "call.h"

typedef struct {
    char caller[15];
    char callee[15];
    long startTime;
    int duration;
    double cost;   // ostavljeno za budućnost
    CallStatus status;
} CDR;

#endif