class Person1{//Hospital management system
    String name;
    int age;
    void displayPerson(){
        System.out.println("Patient name:"+name);
        System.out.println("Age:"+age);
    }
}
class Patient extends Person1{
    int patientId;
    void displayPatient(){
        System.out.println("Patient ID:"+patientId);
    }
}
class Treatment extends Patient{
    String doctorName;
    double treatmentCost;
    void displayTreatment(){
        displayPerson();
        displayPatient();
        System.out.println("Doctor name:"+doctorName);
        System.out.println("Treatment Cost:"+treatmentCost);
    }
public static void main(String args[]){
    Treatment t=new Treatment();
    t.name="Arun";
    t.age=25;
    t.patientId=501;
    t.doctorName="Dr.Kumar";
    t.treatmentCost=5000;
    t.displayTreatment();
}
}