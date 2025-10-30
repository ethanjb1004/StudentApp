fun main() {
    val studentList = mutableListOf<String>()
    var quit = false
    while(quit == false){
        print("Enter your name: ")
        val name = readln()
        if(name != "quit"){
            println("Please enter student id number:")
            val id = readln()

            println("PLease enter the students course:")
            val course = readln()

            println("Please enter students mark:")
            val mark = readln().toDouble()

            val student = Student(id, name, course)
            studentList.add(student.toString())
            student.mark = mark
            val grade = student.getGrade()
            println(grade)
            println(if(student.didPass()) "Pass" else "Fail")
            // set the mark
            // print the grade

            for (student in studentList) {
                print(student)
            }
        } else {
            quit = true
        }


    }
}