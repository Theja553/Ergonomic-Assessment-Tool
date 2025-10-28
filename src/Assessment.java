import org.bson.Document;

public class Assessment {
    private String empId;
    private String name;
    private String department;
    private int postureScore;
    private int screenDistance; // in cm
    private String chairType;
    private String riskLevel;
    private String recommendations;

    public Assessment(String empId, String name, String department,
                      int postureScore, int screenDistance, String chairType,
                      String riskLevel, String recommendations) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.postureScore = postureScore;
        this.screenDistance = screenDistance;
        this.chairType = chairType;
        this.riskLevel = riskLevel;
        this.recommendations = recommendations;
    }

    public Document toDocument() {
        return new Document("empId", empId)
                .append("name", name)
                .append("department", department)
                .append("postureScore", postureScore)
                .append("screenDistance", screenDistance)
                .append("chairType", chairType)
                .append("riskLevel", riskLevel)
                .append("recommendations", recommendations);
    }

    @Override
    public String toString() {
        return "\n--- Ergonomic Assessment ---" +
                "\nEmployee ID: " + empId +
                "\nName: " + name +
                "\nDepartment: " + department +
                "\nPosture Score: " + postureScore +
                "\nScreen Distance: " + screenDistance + " cm" +
                "\nChair Type: " + chairType +
                "\nRisk Level: " + riskLevel +
                "\nRecommendations: " + recommendations;
    }
}
