package Ships
class Ships(var name : String, var type : String, var amountOfPeople : Int ) {
    fun PrintType()
    {
        println("тип корабля: $type")
    }

    fun PrintName()
    {
        println("имя корабля: $name")
    }

    fun PrintAmountOfPeople()
    {
        println("Количество людей на борту: $amountOfPeople")
    }
}