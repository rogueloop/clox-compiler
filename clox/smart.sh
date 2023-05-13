gcc -Wall -g -c chunk.c debug.c memory.c value.c vm.c main.c compiler.c scanner.c object.c table.c
echo "CLOX" | figlet
gcc -o helloworld *.o -lm
./helloworld $1
