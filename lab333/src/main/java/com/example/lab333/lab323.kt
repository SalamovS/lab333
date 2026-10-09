package com.example.lab333

fun main() {
    println("Задание1")
    val s1 = Sensor("TEMP-01", 22.5)
    val s2 = Sensor("HUM-01", 60.0)
    s1.update(24.0)
    println(s1)
    println(s2)

    println("\nЗадание2")
    val counter = Counter()
    counter.inc(2)
    println("Значение счетчика: ${counter.value()}")

    println("\nЗадание3")
    val car = Car("Mercedes", 4)
    val bike = Bike("BMW", 18)
    println(car.info() + " | Макс. скорость: " + car.maxSpeedKmh())
    println(bike.info() + " | Макс. скорость: " + bike.maxSpeedKmh())

    println("\nЗадание4")
    val employees = listOf(
        Employee("Аброр", 30000),
        Accountant("Зика", 40000, 15),
        Intern("Ибрахим", 20000, "Аброр")
    )
    var totalPay = 0
    for (e in employees) {
        println(e.describe())
        totalPay += e.pay()
    }
    println("Общая сумма выплат: $totalPay")

    println("\nЗадание5")
    val parcels = listOf(
        Parcel("s1", 5.0),
        ExpressParcel("s2", 5.0),
        EconomyParcel("s3", 5.0)
    )
    println("Общая стоимость доставки: ${totalShipping(parcels)}")

    println("\nЗадание6")
    val v: Vehicle = Car("Volvo", 4)
    println("Инфо вызова через Vehicle: ${v.info()}")

    val fleet = listOf(
        Car("Volvo", 4),
        Bike("Trek", 18)
    )
    printFleet(fleet)

    println("\nЗадание7")
    val carObj: Vehicle = Car("Audi", 2)
    val bikeObj: Vehicle = Bike("Giant", 21)

    println("Дверей у Audi: ${doorsOrZero(carObj)}")
    println("Дверей у Bike: ${doorsOrZero(bikeObj)}")

    val safeCar = bikeObj as? Car
    println("Результат безопасного приведения (bikeObj as? Car): $safeCar")


    println("\nЗадание8")
    val raw = 110
    val assessments = listOf(
        Assessment("Экзамен", 100),
        Quiz("Тест", 100, 0.20),
        Project("Проект", 100, 0.15)
    )
    for (a in assessments) {
        println("${a.title}: ${a.scoreTowardGrade(raw)}")
    }

    println("\nЗадание9")
    val notifications = listOf(
        EmailNotification("Успешный вход в систему", "user@test.ru"),
        SmsNotification("Код подтверждения: 1234", "+79990001122")
    )
    sendAll(notifications)

    println("\nЗадание10")
    val zooTickets = listOf(
        AdultTicket("A1", 100),
        ChildTicket("C1", 100, "G-1"),
        ChildTicket("C2", 100, "G-9"),
        VipTicket("V1", 100, true)
    )
    println("total=${checkout(zooTickets)}")
    println("guardians=${childGuardianCodes(zooTickets).joinToString(", ")}")
}
class Sensor(val id: String, var reading: Double) {
    init {
        require(id.isNotBlank()) { "ID не должен быть пустым" }
        require(!reading.isNaN() && !reading.isInfinite()) { "Некорректное значение датчика" }
    }
    fun update(newReading: Double) {
        require(!newReading.isNaN() && !newReading.isInfinite()) { "Некорректное новое значение" }
        reading = newReading
    }
    override fun toString(): String {
        return "Sensor(id=$id, reading=$reading)"
    }
}
class Counter(start: Int = 0) {
    private var count = start

    fun value(): Int = count

    fun inc(step: Int = 1) {
        require(step > 0) { "Шаг должен быть больше 0" }
        count += step
    }
    fun reset() {
        count = 0
    }
}
open class Vehicle(val brand: String) {
    init {
        require(brand.isNotBlank()) { "Марка не должна быть пустой" }
    }
    open fun info(): String = "Транспорт: $brand"
    open fun maxSpeedKmh(): Int = 0
}
class Car(brand: String, val doors: Int) : Vehicle(brand) {
    init {
        require(doors >= 2) { "У машины должно быть минимум 2 двери" }
    }
    override fun info(): String = "Car $brand, doors=$doors"
    override fun maxSpeedKmh(): Int = 200
}
class Bike(brand: String, val gears: Int) : Vehicle(brand) {
    init {
        require(gears >= 1) { "У велосипеда должна быть хотя бы 1 передача" }
    }
    override fun info(): String = "Bike $brand, gears=$gears"
    override fun maxSpeedKmh(): Int = 30
}
open class Employee(val name: String, val baseSalary: Int) {
    init {
        require(name.isNotBlank()) { "Имя не должно быть пустым" }
        require(baseSalary >= 0) { "Зарплата не может быть отрицательной" }
    }
    open fun pay(): Int = baseSalary
    open fun describe(): String = "$name: ${pay()}"
}
class Accountant(name: String, baseSalary: Int, val bonusPercent: Int) : Employee(name, baseSalary) {
    init {
        require(bonusPercent in 0..100) { "Бонус должен быть от 0 до 100%" }
    }
    override fun pay(): Int = super.pay() + (super.pay() * bonusPercent / 100)
    override fun describe(): String = "Accountant " + super.describe()
}
class Intern(name: String, baseSalary: Int, val mentor: String) : Employee(name, baseSalary) {
    init {
        require(mentor.isNotBlank()) { "Имя ментора не должно быть пустым" }
    }
    override fun pay(): Int = super.pay() / 2
    override fun describe(): String = "Intern " + super.describe() + " (ментор: $mentor)"
}
open class Parcel(val id: String, val weightKg: Double) {
    init {
        require(id.isNotBlank()) { "ID не должен быть пустым" }
        require(weightKg > 0) { "Вес должен быть больше 0" }
    }
    open fun shippingCost(): Double = weightKg * 2.0
}
class ExpressParcel(id: String, weightKg: Double) : Parcel(id, weightKg) {
    override fun shippingCost(): Double = super.shippingCost() + 15.0
}
class EconomyParcel(id: String, weightKg: Double) : Parcel(id, weightKg) {
    override fun shippingCost(): Double = super.shippingCost() * 0.8
}
fun totalShipping(parcels: List<Parcel>): Double {
    var total = 0.0
    for (p in parcels) {
        total += p.shippingCost()
    }
    return total
}
fun printFleet(fleet: List<Vehicle>) {
    for (v in fleet) {
        println(v.info())
    }
}
fun doorsOrZero(v: Vehicle): Int {
    if (v is Car) {
        return v.doors
    }
    return 0
}
open class Assessment(val title: String, val maxPoints: Int) {
    init {
        require(title.isNotBlank()) { "Название не должно быть пустым" }
        require(maxPoints > 0) { "Макс. баллы должны быть > 0" }
    }
    open fun scoreTowardGrade(raw: Int): Double {
        var clamped = raw
        if (clamped < 0) clamped = 0
        if (clamped > maxPoints) clamped = maxPoints
        return clamped.toDouble() / maxPoints
    }
}
class Quiz(title: String, maxPoints: Int, val penaltyIfLate: Double) : Assessment(title, maxPoints) {
    init {
        require(penaltyIfLate >= 0.0 && penaltyIfLate <= 0.5) { "Штраф должен быть от 0.0 до 0.5" }
    }

    override fun scoreTowardGrade(raw: Int): Double {
        val base = super.scoreTowardGrade(raw)
        return base * (1.0 - penaltyIfLate)
    }
}
class Project(title: String, maxPoints: Int, val bonusCap: Double) : Assessment(title, maxPoints) {
    init {
        require(bonusCap >= 0.0) { "Бонус должен быть неотрицательным" }
    }
    override fun scoreTowardGrade(raw: Int): Double {
        val baseScore = super.scoreTowardGrade(raw)
        if (raw <= maxPoints) return baseScore
        val extraPoints = raw - maxPoints
        val maxBonusPoints = maxPoints * bonusCap
        var allowedBonus = extraPoints.toDouble()
        if (allowedBonus > maxBonusPoints) {
            allowedBonus = maxBonusPoints
        }
        return baseScore + (allowedBonus / maxPoints)
    }
}
open class Notification(private val payload: String) {
    init {
        require(payload.isNotBlank()) { "Текст не должен быть пустым" }
    }
    protected fun body(): String = payload
    open fun render(): String = body()
}
class EmailNotification(payload: String, val to: String) : Notification(payload) {
    init {
        require(to.contains("@")) { "Некорректный email" }
    }
    override fun render(): String = "[Email to $to] ${body()}"
}
class SmsNotification(payload: String, val phone: String) : Notification(payload) {
    init {
        require(phone.isNotBlank()) { "Номер телефона не должен быть пустым" }
    }
    override fun render(): String = "[SMS to $phone] ${body()}"
}
fun sendAll(items: List<Notification>) {
    for (item in items) {
        println(item.render())
    }
}
open class Ticket(val code: String, val basePrice: Int) {
    init {
        require(code.isNotBlank()) { "Код билета не должен быть пустым" }
        require(basePrice >= 0) { "Цена не может быть отрицательной" }
    }
    open fun price(): Int = basePrice
}
class AdultTicket(code: String, basePrice: Int) : Ticket(code, basePrice)

class ChildTicket(code: String, basePrice: Int, val guardianCode: String) : Ticket(code, basePrice) {
    init {
        require(guardianCode.isNotBlank()) { "Код опекуна не должен быть пустым" }
    }
    override fun price(): Int = super.price() / 2
}
class VipTicket(code: String, basePrice: Int, val loungeAccess: Boolean) : Ticket(code, basePrice) {
    override fun price(): Int {
        var extra = 20
        if (loungeAccess) {
            extra = 50
        }
        return super.price() + extra
    }
}
fun checkout(tickets: List<Ticket>): Int {
    var sum = 0
    for (t in tickets) {
        sum += t.price()
    }
    return sum
}
fun childGuardianCodes(tickets: List<Ticket>): List<String> {
    val result = mutableListOf<String>()
    for (t in tickets) {
        if (t is ChildTicket) {
            result.add(t.guardianCode)
        }
    }
    return result
}