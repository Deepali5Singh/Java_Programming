public class Hospital {

    void display(String PName,int PatientId, int age, float ConsFee){
          System.out.println(PName);
        System.out.println(PatientId);
      
        System.out.println(age);
        System.out.println(ConsFee);
        int medicine = 1500; 
        float total = ConsFee + medicine;
          System.out.println(total);

    }
     public static void main(String[] args){
        Hospital patient = new Hospital();
        patient.display("Megha", 112, 42, 500.0f);
    }
}