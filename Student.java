public class Student implements StudentInterface {
    private int duration;
    private String courseType;
    private CourseInterface oc;
    private CourseInterface fc;

   public  Student(int duration,String courseType){
        this.duration=duration;
        this.courseType=courseType;
    }
    public Student (){

    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getCourseType() {
        return courseType;
    }

    public void setCourseType(String courseType) {
        this.courseType = courseType;
    }


    public CourseInterface getOc() {
        return oc;
    }

    public void setOc(CourseInterface oc) {
        this.oc = oc;
    }

    public CourseInterface getFc() {
        return fc;
    }

    public void setFc(CourseInterface fc) {
        this.fc = fc;
    }
}
