

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val geteResource=readLine()?:""
    val count= IntArray(10)
    for(ch in geteResource){
        if (ch in '0'..'9'){
            count[ch - '0']++
        }
    }
    val  digitcounter=(0..9).map{it to count[it]}
    val sortDigit=digitcounter.sortedWith (compareByDescending<Pair<Int, Int>> { it.second }
        .thenByDescending { it.first} )

    val code=sortDigit.take(4).joinToString(""){it.first.toString()}
    println(code)

}

