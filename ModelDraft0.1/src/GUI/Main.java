package GUI;

import ModelLogic.*;

import java.util.ArrayList;
import javafx.scene.image.Image;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {


  @Override
  public void start(Stage primaryStage) throws Exception {
      // HUSK: Stien skal starte med et skråstreg og navnet på pakken (/gui/)
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/GUI/ChooseUserView.fxml"));
      Parent root = loader.load();

      primaryStage.setTitle("SEP3 Test version 0.1");
      primaryStage.setScene(new Scene(root, 400, 300));

      Image logo = new Image(getClass().getResourceAsStream("/GUI/logo.png"));

      // 2. Tilføj det til vinduets ikoner
      primaryStage.getIcons().add(logo);

      primaryStage.show();
  }

  public static void main(String[] args) {
    // DUMMY KALD START
    // 1. Opret CareTakers
    CareTaker nurseAnna = new CareTaker("Anna", "Hansen", "123456-7890", 1);
    CareTaker doctorLars = new CareTaker("Lars", "Jensen", "098765-4321", 2);
    ChooseUserController.careTakersList.add(nurseAnna);
    ChooseUserController.careTakersList.add(doctorLars);

    // 2. Opret Departments
    Department cardiology = new Department("Cardiology", 101);
    Department neurology = new Department("Neurology", 102);

    // 3. Tilføj rum til afdelingerne
    Room room201 = new Room(2, 201);
    cardiology.addRoom(room201);
    cardiology.addRoom(3, 202);
    neurology.addRoom(2, 301);

    // 4. Opret Journaler (Brug her ModelLogic.Record for at undgå navnekonflikt)
    ModelLogic.Record record1 = new ModelLogic.Record();
    record1.addEntry("Patienten klager over brystsmerter.", nurseAnna);

    ModelLogic.Record record2 = new ModelLogic.Record();
    record2.addEntry("Rutineundersøgelse foretaget uden anmærkninger.", doctorLars);

    // 5. Opret Patienter og tildel til rum
    Patient patientPeter = new Patient("Peter", "Olsen", "111111-1111", record1);
    Patient patientSofie = new Patient("Sofie", "Madsen", "222222-2222", record2);

    patientPeter.assignToRoom(room201);
    Room neuroRoom = neurology.getRooms().get(0);
    patientSofie.assignToRoom(neuroRoom);

    // 6. Udskriv test
    System.out.println(cardiology.toString());
    System.out.println(patientPeter.toString() + " tildelt rum: " + patientPeter.getRoom().getRoomNumber());
    // DUMMY KALD SLUT

    launch(args);
  }
}