public class Main {
    public static void main(String[] args) {
        HospitalManagementSystem hospital=new HospitalManagementSystem();
        hospital.Login();

        while(true){

            System.out.println("\n MENU: ");
            System.out.println("1. Add Patient(First)");
            System.out.println("2. Add Patient (Last)");
            System.out.println("3. View Patients");
            System.out.println("4. Add Doctor");
            System.out.println("5. View Doctors");
            System.out.println("6. Sort Doctors");
            System.out.println("7. Search Doctor(Linear Search)");
            System.out.println("8. Managing appointments");
            System.out.println("9. Check Room Availability");
            System.out.println("10. Admit Patient");
            System.out.println("11. Discharge Patient");
            System.out.println("12. Generate Bill");
            System.out.println("13. Make Payment ");
            System.out.println("14. Emergency Patient");
            System.out.println("15. Sort Patient by Age(Counting sort)");
            System.out.println("16. Remove Patient");
            System.out.println("17. Remove Appointment(QUEUE)");
            System.out.println("18. Exit");

            int choice=Integer.parseInt(hospital.scan.nextLine());
            switch(choice) {
                case 1 -> hospital.addPatientFirst();
                case 2 -> hospital.addPatientLast();
                case 3 -> hospital.displayPatients();
                case 4 -> hospital.AddDoctors();
                case 5 -> hospital.ViewDoctors();
                case 6 -> hospital.sortDoctors();
                case 7 -> {

                    System.out.println("Enter Doctor Name to search: ");
                    String name = hospital.scan.nextLine();
                    hospital.binarySearchDoctor(name);
                }
                case 8 -> {
                    System.out.println("1. Add Appointment");
                    System.out.println("2. view Appointment ");
                    System.out.println("Choose Any one option: ");
                    int Choice=Integer.parseInt(hospital.scan.nextLine());
                    if(Choice==1){
                        System.out.println("Enter Patient Name: ");
                        String name= hospital.scan.nextLine();
                        System.out.println("Enter Appointment Date: ");
                        String date= hospital.scan.nextLine();
                        hospital.AddAppointments(name,date);
                    } else if(Choice==2){
                        hospital.ViewAppointments();
                    } else {
                        System.out.println("Invalid Option");
                    }
                }
                case 9->
                    hospital.CheckRoomAvailability();
                case 10 -> hospital.admitPatient();
                case 11->
                        hospital.dischargePatient();

                case 12 -> {
                    System.out.println("Enter Patient Name: ");
                    String name = hospital.scan.nextLine();
                    System.out.println("Enter Number of days patient admitted: ");
                    int days = Integer.parseInt(hospital.scan.nextLine());
                    System.out.println("Enter Room Charge Per Day: ");
                    double roomCharge = Double.parseDouble(hospital.scan.nextLine());
                    hospital.generateBill(name, days, roomCharge);
                }
                case 13 -> {
                    System.out.println("Enter Total Amount of Bill: ");
                    double TotalBill = Double.parseDouble(hospital.scan.nextLine());
                    hospital.makePayment(TotalBill);
                }

                case 14 -> hospital.emergency();
                case 15 -> hospital.sortPatientByAge();
                case 16 -> hospital.removePatient();
                case 17 -> hospital.RemoveAppointment();


                case 18 -> {

                    System.out.println("Exiting from the system.......GoodBye!");
                    return;
                }
                default -> System.out.println("Invalid option! Please Try Again");
            }
        }

    }
}