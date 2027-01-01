package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i66 {
    public static final f66 a;
    public static final f66 b;

    static {
        f66 f66Var = null;
        try {
            f66Var = (f66) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = f66Var;
        b = new f66();
    }
}
