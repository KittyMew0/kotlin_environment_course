import java.util.Scanner
import Commands.*
import MainMenuShow.*

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    val phoneBook = PhoneBook()
    val commandParser = CommandParser()
    val jsonExporter = JsonExporter()

    println("Добро пожаловать в телефонную книгу! Введите help для списка команд.")

    while (true) {
        print("> ")
        val input = scanner.nextLine().trim()

        if (input.isEmpty()) continue

        val command = commandParser.readCommand(input)
        println("Получена команда: $command")

        if (!command.isValid()) {
            println("Ошибка: неверный формат команды или аргументов.")
            HelpPrinter.showHelp()
            continue
        }

        when (command) {
            is ExitCommand -> {
                println("До свидания!")
                break
            }

            is HelpCommand -> {
                HelpPrinter.showHelp()
            }

            is AddPhoneCommand -> {
                val added = phoneBook.addPhone(command.name, command.phone)
                if (added) {
                    println("Для контакта '${command.name}' добавлен телефон: ${command.phone}")
                } else {
                    println("Телефон ${command.phone} уже существует для контакта '${command.name}'")
                }
            }

            is AddEmailCommand -> {
                val added = phoneBook.addEmail(command.name, command.email)
                if (added) {
                    println("Для контакта '${command.name}' добавлен email: ${command.email}")
                } else {
                    println("Email ${command.email} уже существует для контакта '${command.name}'")
                }
            }

            is ShowCommand -> {
                val person = phoneBook.showPerson(command.name)
                if (person == null) {
                    println("Контакт '${command.name}' не найден")
                } else {
                    println(person)
                }
            }

            is FindCommand -> {
                val results = phoneBook.findByValue(command.searchValue)
                if (results.isEmpty()) {
                    println("Ничего не найдено для '${command.searchValue}'")
                } else {
                    println("Найдено ${results.size} контакт(ов):")
                    results.forEachIndexed { index, person ->
                        println("${index + 1}. $person")
                        println()
                    }
                }
            }

            is ExportCommand -> {
                println("Экспорт данных в файл: ${command.filePath}")
                val success = jsonExporter.exportToFile(phoneBook, command.filePath)
                if (success) {
                    println("Данные успешно экспортированы в ${command.filePath}")
                } else {
                    println("Не удалось экспортировать данные")
                }
            }
        }
    }
}