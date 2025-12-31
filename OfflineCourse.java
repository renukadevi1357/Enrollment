public class OfflineCourse extends Course  {


    public OfflineCourse(int courseId, int fee,StudentInterface student2) {
        this.setCourseId (courseId);
        this.setFee (fee);
        this.setStudent(student2);
    }

    public OfflineCourse() {

    }


}