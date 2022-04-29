package craftinginterpreters.lox;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static craftinginterpreters.lox.TokenType.* ;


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
    private static final Map<String, TokenType> keywords;
    static {
        keywords = new HashMap<>();
        keywords.put("and",    AND);
        keywords.put("class",  CLASS);
        keywords.put("else",   ELSE);
        keywords.put("false",  FALSE);
        keywords.put("for",    FOR);
        keywords.put("fun",    FUN);
        keywords.put("if",     IF);
        keywords.put("nil",    NIL);
        keywords.put("or",     OR);
        keywords.put("print",  PRINT);
        keywords.put("return", RETURN);
        keywords.put("super",  SUPER);
        keywords.put("this",   THIS);
        keywords.put("true",   TRUE);
        keywords.put("var",    VAR);
        keywords.put("while",  WHILE);
      }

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
        tokens.add(new Token(EOF, "", null, line));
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
            case '"': string(); break;
            // case 'o':
            //     if (match('r')) {
            //         addToken(OR);
            //     }this will return true for anu word with or 
            default:
            if (isDigit(c)) {
                number();
              }else if (isAlpha(c)) {
                identifier();} 
              else {
                Lox.error(line, "Unexpected character.");
              }
                break;
        }
    }

    private void identifier() {
        while (isAlphaNumeric(peek())) advance();
        String text = source.substring(start, current);
        TokenType type = keywords.get(text);
        if (type == null) type = IDENTIFIER;
        addToken(type);
      }
    

    private void number() {
        while (isDigit(peek())) advance();
    
        // Look for a fractional part.
        if (peek() == '.' && isDigit(peekNext())) {
          // Consume the "."
          advance();
    
          while (isDigit(peek())) advance();
        }
    
        addToken(NUMBER,
            Double.parseDouble(source.substring(start, current)));
      }



    //consume characters until we hit the " that ends the string. We also gracefully handle running out of input before the string is closed and report an error for that
    private void string() {
        while (peek() != '"' && !isAtEnd()) {
          if (peek() == '\n') line++;
          advance();
        }
    
        if (isAtEnd()) {
          Lox.error(line, "Unterminated string.");
          return;
        }
    
        // The closing ".
        advance();
    
        // Trim the surrounding quotes.
        String value = source.substring(start + 1, current - 1);
        addToken(STRING, value);
      }


    // Using match(), we recognize these lexemes in two stages. When we reach, for
    // example, !, we jump to its switch case. That means we know the lexeme starts
    // with !. Then we look at the next character to determine if we’re on a != or
    // merely a !.
    private boolean match(char expected) {
        if (isAtEnd())
            return false;
        if (source.charAt(current) != expected)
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

    private char peekNext() {
        if (current + 1 >= source.length()) return '\0';
        return source.charAt(current + 1);
      } 

    private boolean isAlpha(char c) {
        return (c >= 'a' && c <= 'z') ||
               (c >= 'A' && c <= 'Z') ||
                c == '_';
      }
    
    private boolean isAlphaNumeric(char c) {
        return isAlpha(c) || isDigit(c);
      }
   
    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
      } 


    // helper functions
    private boolean isAtEnd() {
        return current >= source.length();
    }

    // The advance() method consumes the next character in the source file and
    // returns it.
    private char advance() {
        return source.charAt(current++);
    }

    // is for output. It grabs the text of the current lexeme and creates a new
    // token for it.
    private void addToken(TokenType type) {
        addToken(type, null);
    }

    private void addToken(TokenType type, Object literal) {
        String text = source.substring(start, current);
        tokens.add(new Token(type, text, literal, line));
    }

}