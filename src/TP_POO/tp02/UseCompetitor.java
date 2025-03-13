package TP_POO.tp02;
public class UseCompetitor {
    public static void main(String[] args) {
        Competitor[] competitors = new Competitor[100];
        competitors[0] = new Competitor(1, 45, 15, 20);
        competitors[1] = new Competitor(2, 32, 12, 45);
        competitors[2] = new Competitor(5, 12, 13, 59);
        competitors[3] = new Competitor(12, 12, 15, 70); // Invalid (70 seconds)
        competitors[4] = new Competitor(32, 75, 15, 20);

        for (Competitor competitor : competitors) {
            if (competitor != null) {
                System.out.println(competitor);;
            }
        }
    }
}