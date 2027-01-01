package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rh3 {
    public static final oh3 a = new oh3();
    public static final oh3 b;

    static {
        ib8 ib8Var = ib8.c;
        oh3 oh3Var = null;
        try {
            oh3Var = (oh3) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = oh3Var;
    }
}
