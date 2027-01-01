package javax.validation.constraints;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum Pattern$Flag {
    UNIX_LINES(1),
    CASE_INSENSITIVE(2),
    COMMENTS(4),
    MULTILINE(8),
    DOTALL(32),
    UNICODE_CASE(64),
    CANON_EQ(128);

    private final int value;

    Pattern$Flag(int i2) {
        this.value = i2;
    }

    public int getValue() {
        return this.value;
    }
}
