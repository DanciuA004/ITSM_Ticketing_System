package BackEnd;

public enum Type {
    INCIDENT,
    REQUEST;

	public static Type forceEnum(Type type) {
		String format = type.toString().toUpperCase();
		if (format.equals("INCIDENT")) {
			return Type.INCIDENT;
		} else if (format.equals("REQUEST")) {
			return Type.REQUEST;
		} else {
			return type;
		}
	}
}
