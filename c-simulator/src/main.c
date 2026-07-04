#include <stdio.h>
#include <stdlib.h>
#include <time.h>

#include "subscriber_pool.h"
#include "call_generator.h"
#include "base_station.h"
//#include "cdr_writer.h"

#define TOTAL_CALLS 10

int main()
{
    subscriber_pool_init();

    srand((unsigned int)time(NULL));

    printf("Starting Telecom Simulation v1...\n");

    for (int i = 0; i < TOTAL_CALLS; i++)
    {
        Call call = generate_call();
        CDR cdr = process_call(call);

        write_cdr_to_file(cdr);

        if (i % 1000 == 0)
            printf("Processed %d calls...\n", i);
    }

    printf("Simulation finished. Generated %d CDR records.\n", TOTAL_CALLS);

    return 0;
}