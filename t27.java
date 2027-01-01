package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t27 {
    public static final q27 a;
    public static final q27 b;

    static {
        q27 q27Var = null;
        try {
            q27Var = (q27) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = q27Var;
        b = new q27();
    }
}
