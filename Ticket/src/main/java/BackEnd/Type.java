package BackEnd;

public enum Type {
    INCIDENT,
    REQUEST;

	public static Type forceEnum(String type) {
		String format = type.toUpperCase();
		if (format.equals("INCIDENT")) {
			return Type.INCIDENT;
		} else {
			return Type.REQUEST;
		}
	}
}
