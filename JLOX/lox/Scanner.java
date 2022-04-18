package com.craftinginterpreters.lox;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.craftinginterpreters.lox.Tokentype.*;

// implementing scanner class 
class Scanner {
    private final String source;
    private final List<Token> tokens = new ArrayList<>();
    // provides us with dynamic arrays in Java. Though, it may be slower than
    // standard arrays but can be helpful in programs where lots of manipulation in
    // the array is needed.
    private int start = 0;
    private int current = 0;
    private int line = 1;
    // The start field points to the first character in the lexeme being scanned,
    // and current points at the character currently being considered. The line
    // field tracks what source line current is on so we can produce tokens that
    // know their location.

    Scanner(String source) {
        this.source = source;
    }

    // We store the raw source code as a simple string, and we have a list ready to
    // fill with tokens we’re going to generate. The aforementioned loop that does
    // that looks like this:
    List<Token> scanTokens() {
        while (!isAtEnd()) {
            start = current;
            scanToken();
        }
        // appends one final “end of file” token. That isn’t strictly needed, but it
        // makes our parser a little cleaner.
        tokens.add(new Token(EOF, "", nul, line));
        return tokens;
    }

    // In each turn of the loop, we scan a single token. This is the real heart of
    // the scanner.
    private void scanToken() {
        char c = advance();
        switch (c) {
            // single character lexeme
            case '(':
                addToken(LEFT_PAREN);
                break;
            case ')':
                addToken(RIGHT_PAREN);
                break;
            case '{':
                addToken(LEFT_BRACE);
                break;
            case '}':
                addToken(RIGHT_BRACE);
                break;
            case ',':
                addToken(COMMA);
                break;
            case '.':
                addToken(DOT);
                break;
            case '-':
                addToken(MINUS);
                break;
            case '+':
                addToken(PLUS);
                break;
            case ';':
                addToken(SEMICOLON);
                break;
            case '*':
                addToken(STAR);
                break;
            // operators
            case '!':
                addToken(match('=') ? BANG_EQUAL : BANG);
                break;
            case '=':
                addToken(match('=') ? EQUAL_EQUAL : EQUAL);
                break;
            case '<':
                addToken(match('=') ? LESS_EQUAL : LESS);
                break;
            case '>':
                addToken(match('=') ? GREATER_EQUAL : GREATER);
                break;
            // longer lexems
            case '/':
                if (match('/')) {
                    // A comment goes until the end of the line.
                    while (peek() != '\n' && !isAtEnd())
                        advance();
                } else {
                    addToken(SLASH);
                }
                break;

            // meaningless characters: newlines and whitespace.
            case ' ':
            case '\r':
            case '\t':
                // Ignore whitespace.
                break;

            case '\n':
                line++;
                break;

            // lexical errors
            default:
                Lox.error(line, "Unexpected charector.");
                break;
        }
    }

    // Using match(), we recognize these lexemes in two stages. When we reach, for
    // example, !, we jump to its switch case. That means we know the lexeme starts
    // with !. Then we look at the next character to determine if we’re on a != or
    // merely a !.
    private boolean match(char expected) {
        if (isAtEnd())
            return false;
        if (source.charAt(Current) != expected)
            return false;
        current++;
        return true;

    }

    // This is called lookahead.
    private char peek() {
        if (isAtEnd())
            return '\0';
        return source.charAt(current);
    }

    // helper functions
    private boolian isAtEnd() {
        return current >= source.length();
    }

    // The advance() method consumes the next character in the source file and
    // returns it.
    private char advanced() {
        return source.CharAt(Current++);
    }

    // is for output. It grabs the text of the current lexeme and creates a new
    // token for it.
    private void addToken(Tokentype type) {
        addToken(type, null);
    }

    private void addToken(TokenType type, Object literal) {
        String text = source.substring(start, current);
        tokens.add(new token(type, text, litteral, line));
    }

}