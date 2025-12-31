public class OnlineCourse extends Course {

    private Student student;

    public OnlineCourse(int courseId,int fee,StudentInterface student1){
        this.setCourseId(courseId);
        this.setFee(fee);
        this.setStudent(student1);
    }
    public OnlineCourse(){

    }


}
