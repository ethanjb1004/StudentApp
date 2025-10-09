class Student  (var id: String, var name: String, var course: String) {
    var mark = 0.0
        set(newMark) {
            if(newMark >=0 && newMark <=100){
                field = newMark
            }
        }
    /*
    init {
        mark = markIn
    }

     */
    fun markSet() : Boolean{
        if(mark != 0.0){
            return true
        }
        return false
    }
    fun getGrade(): String {
        val grade = when(mark){
            in 70.0..100.0 -> "First"
            in 60.0..69.0 -> "2/1"
            in 50.0..59.0 -> "2/2"
            in 40.0..49.0 -> "Third"
            in 0.0..39.0 -> "Fail"
            else -> "Invalid"
        }
        return grade
    }

    fun didPass(): Boolean {
        /*
        if(mark >=40){
            return true
        }
        return false

         */
        return mark >= 40
    }


    override fun toString(): String {
        return "$name $course $mark"
    }
}
