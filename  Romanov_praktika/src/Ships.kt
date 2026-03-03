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

    fun Battle(ShipArray: Array<Ships>)
    {
        var result = 0
     for (i in 1..3)
     {
         if (ShipArray[i - 1].amountOfPeople == 0 || ShipArray[i].amountOfPeople == 0 )
         {

         }
         else if (ShipArray[i - 1].amountOfPeople > ShipArray[i].amountOfPeople)
         {
             result = ShipArray[i - 1].amountOfPeople - ShipArray[i].amountOfPeople

             ShipArray[i - 1].amountOfPeople = result
             ShipArray[i].amountOfPeople = 0

             println("Утонул корабль ${ShipArray[i].name} в битве с ${ShipArray[i - 1].name}")


         }
         else if (ShipArray[i - 1].amountOfPeople < ShipArray[i].amountOfPeople)
         {
             result = ShipArray[i].amountOfPeople - ShipArray[i - 1].amountOfPeople

             ShipArray[i].amountOfPeople = result
             ShipArray[i - 1].amountOfPeople = 0

             println("Утонул корабль ${ShipArray[i - 1].name} в битве с ${ShipArray[i].name}")


         }
         else if (ShipArray[i - 1].amountOfPeople == ShipArray[i].amountOfPeople)
         {

             ShipArray[i].amountOfPeople = 0
             ShipArray[i - 1].amountOfPeople = 0

             println("Утонули корабли ${ShipArray[i - 1].name} и ${ShipArray[i].name} в битве с друг другом")

         }
        }
    }

    fun FillInfo(ShipArray : Array<Ships>): Array<Ships> {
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
        return ShipArray
    }
}