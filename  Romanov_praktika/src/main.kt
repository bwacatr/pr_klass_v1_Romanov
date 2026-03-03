import Ships.*

fun main()
{
    try {


    var ShipArray : Array<Ships> = Array(4) {Ships("","",0)}

    for (i in 0..3)
    {
        println("Введите название корабля")
        ShipArray[i].name = readln()
        println("Введите тип корабля")
        ShipArray[i].type = readln()
        println("Введите кол-во людей на борту корабля")
        do
        {
            ShipArray[i].amountOfPeople = readln().toInt()
        }
            while (ShipArray[i].amountOfPeople < 0)
    }

    for (i in 0..3)
    {
        ShipArray[i].PrintName()
        ShipArray[i].PrintType()
        ShipArray[i].PrintAmountOfPeople()

        println()
    }
    }
    catch (e: NumberFormatException)
    {
        println("Неверный тип данных")
    }
}