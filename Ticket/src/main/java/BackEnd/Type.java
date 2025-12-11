package BackEnd;

/**
 * Enum class outlining types of tickets.
 */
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
