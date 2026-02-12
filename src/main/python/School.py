"""
Python School Class
Demonstrates inheritance in Python
School class inherits from Student class
"""

from Student import Student


class School(Student):
    """
    School Class that inherits from Student class
    Extends Student with school-specific functionality
    """
    
    def __init__(self, name, grade, age, school_name, school_id):
        """
        Constructor to initialize School object
        
        Args:
            name (str): Name of the student
            grade (str): Grade/Class of the student
            age (int): Age of the student
            school_name (str): Name of the school
            school_id (str): School identification number
        """
        super().__init__(name, grade, age)
        self.school_name = school_name
        self.school_id = school_id
    
    def schoolStudentDisplay(self):
        """
        School student display method
        Displays all student and school information
        """
        print("\n" + "=" * 50)
        print("      SCHOOL STUDENT DETAILS")
        print("=" * 50)
        print(f"Name:        {self.name}")
        print(f"Grade:       {self.grade}")
        print(f"Age:         {self.age}")
        print(f"School Name: {self.school_name}")
        print(f"School ID:   {self.school_id}")
        print("=" * 50)
    
    def getSchoolStudentInfo(self):
        """
        Get school student information as a string
        
        Returns:
            str: School student information
        """
        return f"Student: {self.name}, Grade: {self.grade}, Age: {self.age}, School: {self.school_name}, ID: {self.school_id}"


if __name__ == "__main__":
    print("=" * 50)
    print("   PYTHON INHERITANCE - STUDENT & SCHOOL")
    print("=" * 50)
    
    # Create a School object (which inherits from Student)
    school_student = School("Bob Smith", "9th Grade", 15, "Lincoln High School", "SCH001")
    
    # Display school student details
    school_student.schoolStudentDisplay()
    
    print("\nSchool Student Info:", school_student.getSchoolStudentInfo())
    
    # Also demonstrate the parent class method
    print("\nUsing parent class display method:")
    school_student.display()
