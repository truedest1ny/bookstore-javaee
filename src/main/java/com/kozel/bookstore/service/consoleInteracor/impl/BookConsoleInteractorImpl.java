package com.kozel.bookstore.service.consoleInteracor.impl;


import com.kozel.bookstore.service.BookService;
import com.kozel.bookstore.service.consoleInteracor.ConsoleInteractor;
import com.kozel.bookstore.service.dto.BookDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.EnumUtils;


import java.util.Scanner;

@Log4j2
@RequiredArgsConstructor
public class BookConsoleInteractorImpl implements ConsoleInteractor {


    private final BookService service;


    @Override
    public void initialization() {
        printCommands();
        commandHandler();
    }

    @Override
    public void printCommands() {
        System.out.println("Available commands:\n" +
                "all - get shorted information of all books\n" +
                "get {id} - get information of book, where {id} - book id in database \n" +
                "delete {id} - delete book from database, where {id} - book id in database\n" +
                "exit - close program \n");
    }

    @Override
    public void commandHandler() {

        while (true) {

            Scanner scanner = new Scanner(System.in);

            System.out.println("\nEnter a command:");
            String[] str = scanner.nextLine().trim().toUpperCase().split(" ");


            if (EnumUtils.isValidEnum(ConsoleInteractor.commands.class, str[0])) {
                switch (ConsoleInteractor.commands.valueOf(str[0])) {
                    case ALL: {
                        commandAll();
                        break;
                    }
                    case GET: {
                        commandGet(str);
                        break;
                    }
                    case DELETE: {
                        commandDelete(str);
                        break;
                    }
                    case EXIT: {
                        System.exit(0);
                    }
                }
            } else {
                System.out.println("Please enter a valid command");
            }
        }

    }

    @Override
    public void commandAll() {
            System.out.println(service.getBooksDtoShort());
        }

    @Override
    public void commandGet(String[] str) {

        try {
            BookDto bookDto = service.getById(Long.decode(str[1]));
            System.out.println(bookDto);
        } catch (NumberFormatException exception) {
            System.out.println("Inputted invalid value!");
        } catch (RuntimeException ex){
            log.error(ex.getMessage(), ex);
        }
    }

    @Override
    public void commandDelete(String[] str) {

        try {
            service.delete(Long.decode(str[1]));

        } catch (NumberFormatException exception) {
            System.out.println("Inputted invalid value!");
        } catch (RuntimeException ex){
            log.error(ex.getMessage(), ex);
        }
    }
}
