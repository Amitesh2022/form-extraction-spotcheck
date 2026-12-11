package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Supplier header field sample","Quality reviewer west","Supplier form","Draft","FORM-17",LocalDate.now().plusDays(2),"One contract reference lost a leading zero during field extraction.",1,3));
  repo.insert("2",new DeskRecord.Input("Asset register date mismatch","Quality reviewer desk","Asset return","Comparing","FORM-18",LocalDate.now().plusDays(6),"The extraction proposal shows two date values that differ from the source.",2,4));
  repo.insert("3",new DeskRecord.Input("Facilities request reference check","Quality reviewer north","Facilities request","Cleared","FORM-19",LocalDate.now().plusDays(10),"The three sampled facilities references were compared and matched.",0,3));
  repo.insert("4",new DeskRecord.Input("Vendor form quantity review","Quality reviewer west","Supplier form","Draft","FORM-21",LocalDate.now().plusDays(14),"The source form lists a different pack count than the extracted output.",1,2));
  repo.insert("5",new DeskRecord.Input("Equipment return field review","Quality reviewer desk","Asset return","Comparing","FORM-22",LocalDate.now().plusDays(18),"The reviewer found two mismatches while comparing sample asset fields.",2,3));
  repo.insert("6",new DeskRecord.Input("Facilities ticket field comparison","Quality reviewer north","Facilities request","Cleared","FORM-23",LocalDate.now().plusDays(22),"All four checked values agree with the fictional facilities ticket.",0,4));
  }};
 }
}
