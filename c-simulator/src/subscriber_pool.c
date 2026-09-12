// STARA VERZIJA PROGRAMA

/*#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

#include "subscriber_pool.h"

#define MAX_SUBSCRIBERS 10
#define PHONE_SIZE 16

static char subscribers[MAX_SUBSCRIBERS][PHONE_SIZE];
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
}*/

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#include "subscriber_pool.h"

#define MAX_SUBSCRIBERS 10000
#define PHONE_SIZE 16

static char subscribers[MAX_SUBSCRIBERS][PHONE_SIZE];
static int subscriber_count = 0;

void subscriber_pool_init()
{
    FILE *file = fopen("subscribers.txt", "r");

    if (!file) {
        perror("Error opening subscribers.txt");
        exit(EXIT_FAILURE);
    }

    subscriber_count = 0;

    while (subscriber_count < MAX_SUBSCRIBERS &&
           fgets(subscribers[subscriber_count], PHONE_SIZE, file))
    {
        subscribers[subscriber_count][strcspn(
            subscribers[subscriber_count], "\r\n"
        )] = '\0';

        if (strlen(subscribers[subscriber_count]) == 0) {
            continue;
        }

        subscriber_count++;
    }

    fclose(file);

    if (subscriber_count == 0) {
        fprintf(stderr, "No subscribers loaded.\n");
        exit(EXIT_FAILURE);
    }

    printf("Loaded %d subscribers.\n", subscriber_count);
}

char* subscriber_pool_get_random()
{
    if (subscriber_count == 0) {
        return NULL;
    }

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