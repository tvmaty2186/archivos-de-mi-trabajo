package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u27 {
    public static final r27 a;
    public static final r27 b;

    static {
        ib8 ib8Var = ib8.c;
        r27 r27Var = null;
        try {
            r27Var = (r27) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = r27Var;
        b = new r27();
    }
}
