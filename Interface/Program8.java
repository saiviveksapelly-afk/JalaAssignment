package Interface;
public class Program8 {
    public interface PublicInfo {
        String ORGANIZATION = "Open Learning";
        int ESTABLISHED_YEAR = 2020;
        void printDetails();
    }

    static class PublicInfoPrinter implements PublicInfo {
        public void printDetails() {
            System.out.println("Organization: " + ORGANIZATION);
            System.out.println("Established: " + ESTABLISHED_YEAR);
        }
    }

    public static void main(String[] args) {
        System.out.println(PublicInfo.ORGANIZATION);
        System.out.println(PublicInfo.ESTABLISHED_YEAR);
        new PublicInfoPrinter().printDetails();
    }
}
