import Ships.*

fun main()
{
    try {


    var ShipArray : Array<Ships> = Array(4) {Ships("","",0)}

   ShipArray = ShipArray[0].FillInfo(ShipArray)

    for (i in 0..3)
    {
        ShipArray[i].PrintName()
        ShipArray[i].PrintType()
        ShipArray[i].PrintAmountOfPeople()

        println()
    }

        ShipArray[0].Battle(ShipArray)
        println()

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