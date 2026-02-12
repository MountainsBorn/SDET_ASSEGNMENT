"""
Python Student Class
Demonstrates OOP concepts in Python - Class definition and methods
"""

class Student:
    """
    Student Class with Name, Grade, and Age attributes
    """
    
    def __init__(self, name, grade, age):
        """
        Constructor to initialize student object
        
        Args:
            name (str): Name of the student
            grade (str): Grade/Class of the student
            age (int): Age of the student
        """
        self.name = name
        self.grade = grade
        self.age = age
    
    def display(self):
        """
        Display method to print student details
        """
        print("=" * 40)
        print("      STUDENT DETAILS")
        print("=" * 40)
        print(f"Name:  {self.name}")
        print(f"Grade: {self.grade}")
        print(f"Age:   {self.age}")
        print("=" * 40)
    
    def getStudentInfo(self):
        """
        Get student information as a string
        
        Returns:
            str: Student information
        """
        return f"Student: {self.name}, Grade: {self.grade}, Age: {self.age}"


if __name__ == "__main__":
    # Create a student object
    student = Student("Alice Johnson", "10th Grade", 16)
    student.display()
    print("\nStudent Info:", student.getStudentInfo())
