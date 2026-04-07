import dsl.*
import java.io.File

class JsonExporter {

    fun exportToFile(phoneBook: PhoneBook, filePath: String): Boolean {
        return try {
            val jsonString = exportToJson(phoneBook)
            File(filePath).writeText(jsonString)
            true
        } catch (e: Exception) {
            println("Ошибка при экспорте: ${e.message}")
            false
        }
    }

    fun exportToJson(phoneBook: PhoneBook): String {
        val contactsList = phoneBook.getAllContacts()

        // Используем DSL для построения JSON
        val jsonArray = jsonArray {
            contactsList.forEach { person ->
                add(
                    jsonObject {
                        add("name", person.name)
                        add("phones", person.phones)
                        add("emails", person.emails)
                    }
                )
            }
        }

        return jsonArray.toJsonString()
    }
}