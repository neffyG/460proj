package SDS;

public enum CampusLocation {
    Tempe,
    Polytechnic,
    West,
    Downtown,
    Phoenix,
    None;

    public static CampusLocation fromString(String s) {
        if (s == null || s.isBlank()) return None;
        switch (s.trim().toLowerCase()) {
            case "tempe": return Tempe;
            case "polytechnic": return Polytechnic;
            case "west": return West;
            case "downtown": return Downtown;
            case "phoenix": return Phoenix;
            default: return None;
        }
    }
}
