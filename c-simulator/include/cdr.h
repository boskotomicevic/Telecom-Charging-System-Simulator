#ifndef CDR_H
#define CDR_H
#pragma pack(push,1)
#include "call.h"

typedef struct {
    char caller[16];
    char callee[16];
    long startTime;
    int duration;
    double cost;   // ostavljeno za budućnost
    CallStatus status;
} CDR;
#pragma pack(pop)
#endif
