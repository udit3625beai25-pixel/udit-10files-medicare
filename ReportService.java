package medicare;
public class ReportService {
 private final PatientService patients; private final DoctorService doctors; private final AppointmentService appointments; private final BillingService billing;
 public ReportService(PatientService p,DoctorService d,AppointmentService a,BillingService b){patients=p;doctors=d;appointments=a;billing=b;}
 public void printDashboard(){ConsolePrinter.title("HOSPITAL DASHBOARD");System.out.println("Total patients      : "+patients.count());System.out.println("Total doctors       : "+doctors.count());System.out.println("Total appointments  : "+appointments.all().size());System.out.println("Total bills         : "+billing.all().size());}
}
