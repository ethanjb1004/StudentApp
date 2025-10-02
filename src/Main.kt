fun main(){
    var quit = false
    while(quit == false){
        print("Enter your name: ")
        var name = readln()
        if(name != "quit"){
            println("Please enter student id number:")
            val id = readln()
            println("PLease enter the students course:")
            val course = readln()
            println("Please enter students mark:")
            val mark = readln().toDouble()
            val student = Student(id, name, course, mark)
            println(student)

        } else {
            quit = true
        }
    }
}