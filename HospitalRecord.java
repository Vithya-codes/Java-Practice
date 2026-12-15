class Patient{
    String patientName;
    int patientAge;
}
class InPatient extends Patient{
    int roomNumber;
}
interface Doctor{
    void displayDoctor();
}
interface Bill{
    void displayBill();
}
class HospitalRecord extends InPatient implements Doctor,Bill{
    String doctorName="Dr.Meena";
    double HospitalBill=15000;

    public void displayDoctor(){
    System.out.println("Doctor Name:"+doctorName);
    }
    public void displayBill(){
    System.out.println("Bill Amoutnt:"+HospitalBill);
}
public static void main(String args[]){
    HospitalRecord h=new HospitalRecord();
    h.patientName="Priya";
    h.patientAge=56;
    h.roomNumber=205;
    System.out.println("Patient Name:"+h.patientName);
    System.out.println("Patient Age:"+h.patientAge);
    System.out.println("Room Number:"+h.roomNumber);
    h.displayDoctor();
    h.displayBill();
}
}