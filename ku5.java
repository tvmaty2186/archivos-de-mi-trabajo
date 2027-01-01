package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ku5 {
    public static final ju5 a;
    public static final ju5 b;

    static {
        ib8 ib8Var = ib8.c;
        ju5 ju5Var = null;
        try {
            ju5Var = (ju5) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ju5Var;
        b = new ju5();
    }
}
