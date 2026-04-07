import commands.*
import models.Person

class PhoneBook {
    private val contacts = mutableMapOf<String, Person>()

    fun addPhone(name: String, phone: String): Boolean {
        val person = contacts.getOrPut(name) { Person(name) }
        return person.addPhone(phone)
    }

    fun addEmail(name: String, email: String): Boolean {
        val person = contacts.getOrPut(name) { Person(name) }
        return person.addEmail(email)
    }

    fun showPerson(name: String): Person? {
        return contacts[name]
    }

    fun findByPhone(phone: String): List<Person> {
        return contacts.values.filter { it.hasPhone(phone) }
    }

    fun findByEmail(email: String): List<Person> {
        return contacts.values.filter { it.hasEmail(email) }
    }

    fun findByValue(value: String): List<Person> {
        val phoneResults = findByPhone(value)
        val emailResults = findByEmail(value)
        return (phoneResults + emailResults).distinct()
    }

    fun getAllContacts(): List<Person> {
        return contacts.values.toList()
    }
}