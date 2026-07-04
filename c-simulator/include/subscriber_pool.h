#ifndef SUBSCRIBER_POOL_H
#define SUBSCRIBER_POOL_H

void subscriber_pool_init();
char* subscriber_pool_get_random();
int subscriber_exists(const char *phoneNumber);

#endif