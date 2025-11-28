class Student {
    int roll;

    Student(int roll) {
        this.roll = roll;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;

        Student s = (Student) o;
        return this.roll == s.roll;
    }

    @Override
    public int hashCode() {
        return roll;    
    }
}
