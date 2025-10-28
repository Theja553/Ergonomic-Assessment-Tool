import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import java.util.*;

public class App {
    private static final String DB_NAME = "ergonomicDB";
    private static final String COLLECTION_NAME = "assessments";

    public static void main(String[] args) {
        try (MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017")) {
            MongoDatabase database = mongoClient.getDatabase(DB_NAME);
            MongoCollection<Document> collection = database.getCollection(COLLECTION_NAME);

            Scanner sc = new Scanner(System.in);
            int choice = -1;

            while (choice != 0) {
                System.out.println("\n===== Ergonomic Assessment Tool =====");
                System.out.println("1. Add New Assessment");
                System.out.println("2. View Assessment by Employee ID");
                System.out.println("3. Update Assessment");
                System.out.println("4. Delete Assessment");
                System.out.println("5. View All Assessments");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                switch (choice) {
                    case 1 -> addAssessment(collection, sc);
                    case 2 -> viewAssessment(collection, sc);
                    case 3 -> updateAssessment(collection, sc);
                    case 4 -> deleteAssessment(collection, sc);
                    case 5 -> viewAllAssessments(collection);
                    case 0 -> System.out.println("Exiting... Goodbye!");
                    default -> System.out.println("Invalid choice! Try again.");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addAssessment(MongoCollection<Document> collection, Scanner sc) {
        System.out.print("Enter Employee ID: ");
        String empId = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Posture Score (1-10): ");
        int posture = sc.nextInt();
        System.out.print("Enter Screen Distance (cm): ");
        int distance = sc.nextInt();
        sc.nextLine(); // clear buffer
        System.out.print("Enter Chair Type: ");
        String chair = sc.nextLine();
        System.out.print("Enter Risk Level (Low/Medium/High): ");
        String risk = sc.nextLine();
        System.out.print("Enter Recommendations: ");
        String rec = sc.nextLine();

        Assessment a = new Assessment(empId, name, dept, posture, distance, chair, risk, rec);
        collection.insertOne(a.toDocument());
        System.out.println("✅ Assessment added successfully!");
    }

    private static void viewAssessment(MongoCollection<Document> collection, Scanner sc) {
        System.out.print("Enter Employee ID to view details: ");
        String empId = sc.nextLine();
        Document doc = collection.find(Filters.eq("empId", empId)).first();
        if (doc != null) {
            System.out.println("\n--- Ergonomic Assessment Details ---");
            for (String key : doc.keySet()) {
                if (!key.equals("_id")) {
                    System.out.println(key + ": " + doc.get(key));
                }
            }
        } else {
            System.out.println("❌ No assessment found for Employee ID: " + empId);
        }
    }

    private static void updateAssessment(MongoCollection<Document> collection, Scanner sc) {
        System.out.print("Enter Employee ID to update: ");
        String empId = sc.nextLine();
        Document existing = collection.find(Filters.eq("empId", empId)).first();
        if (existing == null) {
            System.out.println("❌ Assessment not found.");
            return;
        }

        System.out.println("Enter new values (leave blank to keep current):");
        System.out.print("New Posture Score (" + existing.getInteger("postureScore") + "): ");
        String posture = sc.nextLine();
        System.out.print("New Screen Distance (" + existing.getInteger("screenDistance") + "): ");
        String distance = sc.nextLine();
        System.out.print("New Chair Type (" + existing.getString("chairType") + "): ");
        String chair = sc.nextLine();
        System.out.print("New Risk Level (" + existing.getString("riskLevel") + "): ");
        String risk = sc.nextLine();
        System.out.print("New Recommendations (" + existing.getString("recommendations") + "): ");
        String rec = sc.nextLine();

        Document updated = new Document();
        if (!posture.isEmpty()) updated.append("postureScore", Integer.parseInt(posture));
        if (!distance.isEmpty()) updated.append("screenDistance", Integer.parseInt(distance));
        if (!chair.isEmpty()) updated.append("chairType", chair);
        if (!risk.isEmpty()) updated.append("riskLevel", risk);
        if (!rec.isEmpty()) updated.append("recommendations", rec);

        if (!updated.isEmpty()) {
            collection.updateOne(Filters.eq("empId", empId), new Document("$set", updated));
            System.out.println("✅ Assessment updated successfully!");
        } else {
            System.out.println("No changes made.");
        }
    }

    private static void deleteAssessment(MongoCollection<Document> collection, Scanner sc) {
        System.out.print("Enter Employee ID to delete: ");
        String empId = sc.nextLine();
        collection.deleteOne(Filters.eq("empId", empId));
        System.out.println("🗑️ Assessment deleted successfully (if existed).");
    }

    private static void viewAllAssessments(MongoCollection<Document> collection) {
        System.out.println("\n--- All Ergonomic Assessments ---");
        for (Document doc : collection.find()) {
            System.out.println("ID: " + doc.getString("empId") +
                    " | Name: " + doc.getString("name") +
                    " | Department: " + doc.getString("department") +
                    " | Risk Level: " + doc.getString("riskLevel"));
        }
    }
}
