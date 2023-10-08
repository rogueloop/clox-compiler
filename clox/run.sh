gcc -w -Wall -g -c chunk.c debug.c memory.c value.c vm.c main.c compiler.c scanner.c object.c table.c
echo "CLOX" | figlet
gcc -o clox *.o -lm
./clox $1
