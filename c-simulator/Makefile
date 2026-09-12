CC = gcc
CFLAGS = -Wall -Wextra -std=c11 -Iinclude

SRC = src/main.c \
      src/subscriber_pool.c \
      src/call_generator.c \
      src/base_station.c \
      src/cdr_writer.c \
      src/sms_writer.c \
      src/data_writer.c \
      src/sms_generator.c \
      src/data_usage_generator.c

OBJ = $(SRC:src/%.c=build/%.o)

OUT = telecom_sim

# default
all: $(OUT)

# link
$(OUT): $(OBJ)
	$(CC) $(OBJ) -o $(OUT)

# compile rule
build/%.o: src/%.c
	mkdir -p build
	$(CC) $(CFLAGS) -c $< -o $@

# run
run: $(OUT)
	mkdir -p bin
	./$(OUT)

# clean
clean:
	rm -rf build $(OUT)
	rm -rf bin/*.log

# debug build
debug: CFLAGS += -g
debug: clean all