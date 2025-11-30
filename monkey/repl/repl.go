package repl

import (
	"bufio"
	"bytes"
	"fmt"
	"io"
	"monkey/evaluator"
	"monkey/lexer"
	"monkey/object"
	"monkey/parser"
	"strings"
)

const PROMPT = ">> "

func Start(in string) string {
	r := strings.NewReader(in)
	var output bytes.Buffer
	scanner := bufio.NewScanner(r)
	env := object.NewEnvironment()
	for {
		fmt.Printf(PROMPT)
		scanned := scanner.Scan()

		if !scanned {
			break
		}
		line := scanner.Text()
		l := lexer.New(line)
		p := parser.New(l)
		program := p.ParseProgram()
		if len(p.Errors()) != 0 {
			printParserErrors(&output, p.Errors())
			continue
		}
		evaluated := evaluator.Eval(program, env)
		if evaluated != nil {
			output.WriteString(evaluated.Inspect())
			output.WriteString("\n")
		}
	}
	return output.String()
}

const MONKEY_FACE = `
 /~\
C oo
_( ^)
/   ~\
Monkey  
`

func printParserErrors(out io.Writer, errors []string) {
	io.WriteString(out, MONKEY_FACE)
	io.WriteString(out, "Woops! We ran into some monkey business here!\n")
	io.WriteString(out, " parser errors:\n")
	for _, msg := range errors {
		io.WriteString(out, "\t"+msg+"\n")
	}
}
