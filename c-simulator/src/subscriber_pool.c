#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

#include "subscriber_pool.h"

#define MAX_SUBSCRIBERS 10

static char subscribers[MAX_SUBSCRIBERS][15];
static int subscriber_count = 0;

void subscriber_pool_init()
{
    subscriber_count = MAX_SUBSCRIBERS;

    int random_prefix = rand() % 8;

    for (int i = 0; i < subscriber_count; i++)
    {
        sprintf(subscribers[i], "3816%d%06d", random_prefix, i);
    }
}

char* subscriber_pool_get_random()
{
    int index = rand() % subscriber_count;
    return subscribers[index];
}

int subscriber_exists(const char *phoneNumber)
{
    for (int i = 0; i < subscriber_count; i++)
    {
        if (strcmp(subscribers[i], phoneNumber) == 0)
            return 1;
    }
    return 0;
}