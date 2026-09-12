#ifndef CALL_H
#define CALL_H

typedef enum {
    CALL_ACTIVE,
    CALL_SUCCESS,
    CALL_FAILED,
    CALL_DROPPED
} CallStatus;

typedef struct {
    char caller[16];
    char callee[16];
    long startTime;
    int duration;
    CallStatus status;
} Call;

#endif