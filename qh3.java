package defpackage;

import com.google.protobuf.h0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class qh3 {
    public static final h0 a = new h0();
    public static final mh3 b;

    static {
        mh3 mh3Var = null;
        try {
            mh3Var = (mh3) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = mh3Var;
    }

    public static mh3 a() {
        mh3 mh3Var = b;
        if (mh3Var != null) {
            return mh3Var;
        }
        j2b.h("Protobuf runtime is not correctly loaded.");
        return null;
    }
}
