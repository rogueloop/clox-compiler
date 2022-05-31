gcc -Wall -g -c chunk.c
gcc -Wall -g -c debug.c
gcc -Wall -g -c debug.c
gcc -Wall -g -c memory.c
gcc -Wall -g -c value.c
gcc -Wall -g -c vm.c
gcc -Wall -g -c main.c
gcc -o helloworld chunk.o debug.o memory.o value.o vm.o main.o -lm 
./helloworld  