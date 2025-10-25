package com.example.bookexamplesapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class Student(
    val name: String,
    val grade: Float
)

class MainViewModel : ViewModel() {

    var students by mutableStateOf<List<Student>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var newStudentName by mutableStateOf("")
        private set

    var newStudentGrade by mutableStateOf("")
        private set

    fun addStudent(name: String, grade: String) {
        val gradeFloat = grade.toFloatOrNull() ?: return
        val student = Student(name, gradeFloat)
        students = students + student
        newStudentName = ""
        newStudentGrade = ""
    }

    fun removeStudent(student: Student) {
        students = students - student
    }

    fun calculateGPA(): Float {
        if (students.isEmpty()) return 0f
        return students.map { it.grade }.average().toFloat()
    }

    fun loadSampleData() {
        viewModelScope.launch {
            isLoading = true
            delay(1500)
            students = listOf(
                Student("Alice Johnson", 95f),
                Student("Bob Smith", 87f),
                Student("Carol Davis", 92f)
            )
            isLoading = false
        }
    }

    fun updateNewStudentName(name: String) {
        newStudentName = name
    }

    fun updateNewStudentGrade(grade: String) {
        newStudentGrade = grade
    }
}
