
import java.util.Arrays;
import java.util.Comparator;
import java.util.Queue;
import java.util.Scanner;

public class HospitalManagementSystem {
    public Scanner scan= new Scanner(System.in);
    public Patient patients = new Patient();
    public RoomManager room=new RoomManager(25);
    public Doctor doctors = new Doctor();
    public Appointments appointments = new Appointments();
    public Stack actions = new Stack();
    public Filing file = new Filing();


    public void Login()
    {
        while(true)
        {
            System.out.println("Enter UserName: ");
            String username=scan.nextLine();
            System.out.println("Password: ");
            String password=scan.nextLine();

            if(username.equals("admin") && password.equals("12345")){
                System.out.println("Login Successfully ");
                break;
            } else {
                System.out.println("Invalid Username or Password");
            }
        }
    }

    public void addPatientFirst(){
        try{
            System.out.println("Enter ID: ");
            String id=scan.nextLine();
            System.out.println("Enter Patient Name: ");
            String name=scan.nextLine();
            System.out.println("Enter Patient Age: ");
            String age=scan.nextLine();
            System.out.println("Enter diagnosis: ");
            String diagnosis=scan.nextLine();
            String PatientData= "Patient: " + name + ", ID: " + id + ", Age: " + age + ", Diagnosis: " + diagnosis;
            patients.AddFirst(PatientData);
            actions.push("Added Patient to the first: " + name);
            file.WriteToFile(PatientData);
            System.out.println("Patient Added SuccessFully");
        }catch (Exception e) {
            System.out.println("Error while adding patient: " + e.getMessage());
        }
    }
    public void addPatientLast(){
        try{
            System.out.println("Enter ID: ");
            String id=scan.nextLine();
            System.out.println("Enter Patient Name: ");
            String name=scan.nextLine();
            System.out.println("Enter Patient Age: ");
            String age=scan.nextLine();
            System.out.println("Enter diagnosis: ");
            String diagnosis=scan.nextLine();
            String PatientData= "Patient: " + name + ", ID: " + id + ", Age: " + age + ", Diagnosis: " + diagnosis;
            patients.AddLast(PatientData);
            actions.push("Added Patient to the last: " + name);
            file.WriteToFile(PatientData);

            System.out.println("Patient Added SuccessFully");
        }catch(Exception e){
            System.out.println("Error while add0ing patient: " + e.getMessage());
        }
    }

    public void displayPatients()
    {
        System.out.println("Patient List: ");
        patients.display();
    }

    public void removePatient(){
        System.out.println("Enter Patient ID to remove: ");
        String id= scan.nextLine();
        patients.removePatient(id);
    }
    public void AddAppointments(String name,String date){
        try{
            System.out.println("enter Patient Name: ");
            name=scan.nextLine();
            System.out.println("Enter Doctor Name: ");
            String DoctorName=scan.nextLine();
            System.out.println("Appointment Date: ");
             date = scan.nextLine();
            appointments.enqueue("Appointment: Patient - " + name + " Doctor: " + DoctorName + "Date: " + date);
            file.WriteToFile("Appointment: Patient - " + name + " Doctor: " + DoctorName + "Date: " + date);
            actions.push("Scheduled Appointment: " + name + " with " + DoctorName + "Date: " + date );
            System.out.println("appointment Scheduled SuccessFully ");

        }catch(Exception e){
            System.out.println("Error while scheduling appointment: " + e.getMessage());
        }
    }

    public void ViewAppointments() {
        System.out.println("Appointments List:");
        Appointments tempQueue = new Appointments();
        while (!appointments.isEmpty()) {
            String appointment = appointments.dequeue();
            System.out.println(appointment);
            tempQueue.enqueue(appointment);
        }
        while (!tempQueue.isEmpty()) {
            appointments.enqueue(tempQueue.dequeue());
        }
    }
    public void RemoveAppointment(){
        try{
            if(appointments.isEmpty()){
                System.out.println("No appointments to remove");
                return;
            }
            String remove=appointments.dequeue();
            actions.push(("Removed " + remove));
            System.out.println("Remove Appointment: " + remove);
        } catch(Exception e) {
            System.out.println("Error while removing appointment " + e.getMessage());
        }

    }
    public void emergency(){
        try{
            System.out.println("Enter Patient Name: ");
            String name=scan.nextLine();
            System.out.println("Enter Patient ID: ");
            String id=scan.nextLine();
            System.out.println("Enter Patient Age: ");
            String age=scan.nextLine();
            System.out.println("Enter diagnosis: ");
            String diagnosis=scan.nextLine();

            String EmergencyPatientData="Emergency Patient: " + name + ", ID: " + id + ", Age: " + age + " ,Diagnosis: " + diagnosis;
            patients.AddFirst(EmergencyPatientData);
            actions.push("Emergency Patient Added: " + name);
            file.WriteToFile(EmergencyPatientData);
            System.out.println("Emergency Patient Added SuccessFully. ");
        } catch(Exception e){
            System.out.println("Error while adding.");
        }
    }

    public void generateBill(String patientName,int numOfDays,double roomCharge){
        double billAmount=calculateBill(numOfDays,roomCharge);
        System.out.println("Generating bill for patient: " + patientName);
        System.out.println("Number of Days admitted: " + numOfDays);
        System.out.println("Room Charge Per day: " + roomCharge);
        System.out.println("Total bill amount is: " + billAmount);
    }

    public double calculateBill(int days,double roomCharge){
        if(days==1){
            return roomCharge;
        }
        return roomCharge+calculateBill(days-1,roomCharge);
    }

    public void makePayment(double totalBill){
        try{
            System.out.println("Enter Amount: ");
            double payment=Double.parseDouble(scan.nextLine());
            if(payment<totalBill){
                throw new IllegalArgumentException("Payment is insufficient than the total bill");
            } System.out.println("Payment Successful Changed return: " +(payment-totalBill));

        }catch(NumberFormatException e) {
            System.out.println("Invalid Payment AMount.Please enter valid payment amount ");
        }catch (IllegalArgumentException e){
            System.out.println("Payment error: " + e.getMessage());
        }
    }
    private Node removePatientRecursion(Node current, String name) {
        if (current == null) return null;

        if (current.data.contains(name)) {
            return current.next;
        }
        current.next = removePatientRecursion(current.next, name);
        return current;
    }

    public void AddDoctors(){
        try{
            System.out.println("Enter Doctor id: ");
            String id=scan.nextLine();
            System.out.println("Enter Doctor name: ");
            String name=scan.nextLine();
            System.out.println("Enter Doctor Specialization: ");
            String specialization=scan.nextLine();
            doctors.insert(" ID: " + id + " Doctor: " + name + " Specialization: " + specialization);
            actions.push("Added Doctor: " + name);
            file.WriteToFile("ID: " + id + " Doctor: " + name + " Specialization: " + specialization);
            System.out.println("Doctor Added SuccessFully.");
        } catch(Exception e){
            System.out.println("Error while adding doctor: " + e.getMessage());
        }
    }

    public void ViewDoctors(){
        System.out.println("Doctors List: ");
        for(int i=0;i<doctors.size();i++){
            System.out.println(doctors.get(i));
        }

    }
    public void sortDoctors(){
        try{
            String[] SortedDoctors=new String[doctors.size()];
            for(int i=0;i<doctors.size();i++){
                SortedDoctors[i]=doctors.get(i);
            }
            Arrays.sort(SortedDoctors);
            System.out.println("Sorted Doctors List: ");
            for(String doctor: SortedDoctors){
                System.out.println(doctor);
            }

        }catch(Exception e){
            System.out.println("Error while sorting: " + e.getMessage());
        }
    }
    public void binarySearchDoctor(String doctorName) {
        try {
            sortDoctors();
            int result = binarySearch(doctorName, 0, doctors.size() - 1);
            if (result != -1) {
                System.out.println("Doctor found: " + doctors.get(result));
            } else {
                System.out.println("Doctor not found.");
            }
        } catch (Exception e) {
            System.out.println("Error during search: " + e.getMessage());
        }
    }
    private int binarySearch(String doctorName, int low, int high) {
        if (low > high) {
            return -1;
        }

        int mid = low + (high - low) / 2;
        String midDoctor = doctors.get(mid);
        if (midDoctor.contains(doctorName)) {
            return mid;
        } else if (midDoctor.compareTo(doctorName) < 0) {
            return binarySearch(doctorName, mid + 1, high);
        } else {
            return binarySearch(doctorName, low, mid - 1);
        }
    }

    public void sortPatientByAge(){

        patients.CountingSortByAge();
    }

    public void CheckRoomAvailability(){

        room.DisplayRoomStatus();
    }

    public void admitPatient() {
        try {
            System.out.print("Enter patient name: ");
            String name = scan.nextLine();

            int roomNumber = room.AssignRoom();
            if (roomNumber == -1) {
                System.out.println("No rooms available. Admission failed.");
                return;
            }

            file.WriteToFile("Admitted Patient: " + name + ", Room: " + roomNumber);
            actions.push("Admitted Patient: " + name + ", Room: " + roomNumber);
            System.out.println("Patient admitted successfully. Room assigned: " + roomNumber);
        } catch (Exception e) {
            System.out.println("Error while admitting patient: " + e.getMessage());
        }
    }


    public void dischargePatient(){
        try{
            System.out.println("Enter Patient Name: ");
            String name=scan.nextLine();
            System.out.println("Enter Room Number: ");
            String roomNumber=scan.nextLine();

            if(room.ReleaseRoom(roomNumber)){
        file.WriteToFile("Patient Discharged: " + name);
        actions.push("Patient Discharged: " + name);
            System.out.println("Patient discharged successfully");
            } else {
                System.out.println("Invalid Room Number!");
            }
        }catch(Exception e){
            System.out.println("Error while discharging patient");
        }
    }

}




