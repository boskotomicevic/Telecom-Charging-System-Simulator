CC = gcc
CFLAGS = -Wall -Wextra -std=c11 -Iinclude

SRC = src/main.c \
      src/subscriber_pool.c \
      src/call_generator.c \
      src/base_station.c \
      src/cdr_writer.c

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
	./$(OUT)

# clean
clean:
	rm -rf build $(OUT) cdr_*.log bin/*.log

# debug build
debug: CFLAGS += -g
debug: clean all