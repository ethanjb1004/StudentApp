class University (val studentList: MutableList<Student>) {
    fun enrolStudent(student: Student) {
        studentList.add(student)
    }

    fun findStudentById(id: String): Student? {
        for (student in studentList) {
            if (student.id == id) {
                return student
            }
        }
        return null
    }

    fun findStudentsByName(name: String): MutableList<Student> {
        val searchedStudentList = mutableListOf<Student>()
        for (student in studentList) {
            if (student.name == name) {
                searchedStudentList.add(student)
                return searchedStudentList

            }
        }
        return searchedStudentList
    }
}