gcc -Wall -g -c chunk.c
gcc -Wall -g -c debug.c
gcc -Wall -g -c debug.c
gcc -Wall -g -c memory.c
gcc -Wall -g -c value.c
gcc -Wall -g -c vm.c
gcc -Wall -g -c main.c
gcc -Wall -g -c compiler.c
gcc -Wall -g -c scanner.c 
gcc -Wall -g -c object.c
gcc -Wall -g -c table.c
echo "CLOX" | figlet
gcc -o helloworld chunk.o debug.o memory.o value.o vm.o main.o compiler.o scanner.o object.o table.o -lm
./helloworld $1