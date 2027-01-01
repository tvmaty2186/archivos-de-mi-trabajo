package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j66 {
    public static final g66 a;
    public static final g66 b;

    static {
        ib8 ib8Var = ib8.c;
        g66 g66Var = null;
        try {
            g66Var = (g66) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = g66Var;
        b = new g66();
    }
}
