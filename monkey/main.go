package main

import (
	"monkey/repl"

	"syscall/js"
	// "os/user"
)

func main() {
	// user, err := user.Current()
	// if err != nil {
	// 	panic(err)
	// }
	// fmt.Printf("Hello %s! This is the Monkey programming language!\n",
	// 	user.Username)
	// fmt.Printf("Feel free to type in commands\n")
	// repl.Start(os.Stdin, os.Stdout)
	js.Global().Set("monkeyCall", js.FuncOf(monkeyPush))
	select {}
}

func monkeyPush(this js.Value, args []js.Value) interface{} {
	response := repl.Start(args[0].String())
	return response
}
