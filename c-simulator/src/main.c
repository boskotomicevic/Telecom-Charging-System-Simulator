#include <stdio.h>
#include <stdlib.h>
#include <time.h>

#include "subscriber_pool.h"

#include "call_generator.h"
#include "sms_generator.h"
#include "data_usage_generator.h"



#include "base_station.h"


#include "cdr_writer.h"
#include "sms_writer.h"
#include "data_writer.h"


#define TOTAL_EVENTS 10

int main()
{
    srand((unsigned int)time(NULL));
    subscriber_pool_init();

    init_cdr_file();
    init_sms_file();
    init_data_file();

    printf("Starting Telecom Simulation v1...\n");

    for (int i = 0; i < TOTAL_EVENTS; i++)
    {
        Call call = generate_call();
        Sms sms = sms_generator();
        Data data = generate_data_usage();

        CDR cdr = process_call(call);
        // sms = process_sms(sms);   // opciono, ako dodaš validaciju
        // data = process_data(data); // opciono

        write_cdr_to_file(cdr);
        write_sms_to_file(sms);
        write_data_to_file(data);

        printf("Processed %d/%d events...\n", i + 1, TOTAL_EVENTS);
    }

    printf("Simulation finished. Generated %d calls, %d SMS, %d data sessions.\n",
           TOTAL_EVENTS, TOTAL_EVENTS, TOTAL_EVENTS);

    return 0;
}