//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
val hasInternetconnection=false
    if(hasInternetconnection) {
        getData("https://mesfin.com/")
    }
    else{
        messege("sorry!")
    }



//this the use of  send _messege function
    messege(101,)


    // below is use the  sum function

    println(sum(12,24,7,8,23,46,0))
    println(forsum(12,24,7,8,23,46,0))
}
fun getData(data: String){
    println("some data $data")

}
fun messege(input : String){
    println ("there is no data to transfer $input")
//# app of overloding
    var call=whatIF(5.7,9.6)
    println(call)
}


//RETURN FUNCTION
fun whatIf(a:Int,b:Int):Int{
    val max=if(a>b) a else b
    return max // after the return the function sleep look below stetment is not work anything
    println("the ruslt is nothng because the function is now sleeping ")
}
//!!! WE CAN RERITE THE ABOVE CODE SIMPLIY LIKE BELOW



//FUNCTION OVERRIDING(we can use the same function with diffrent parametar
fun whatIF(c: Double, d: Double): Double=if(c>d) c else d



// about the call other function as value of varible in function declaretion
fun messege(p:Int,s:String=send_messege("")):String {
    return "$p+$s"

}

fun send_messege(msg:String):String{
    return "hello surafel what are you ding her do what want do the time is going "
}


//# ABOUT VAR ARG FUNCTION
fun sum (vararg numbers:Int):Int{
    var result=0
    for(number in numbers){
        result=number// her i want to cheak it will return each number  like for each loop
    }                  // ok but it onely print the last number
    return result
}
// application of abo in a for loop
fun forsum(vararg num:Int){
    num.forEach(){
        println(it)
    }
}