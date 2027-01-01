package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class z91 {
    public static final /* synthetic */ int e = 0;
    public final bda a;
    public final List b;
    public final da4 c;
    public final String d;

    static {
        Collections.unmodifiableList(new ArrayList());
    }

    public z91(bda bdaVar, List list, da4 da4Var, String str) {
        this.a = bdaVar;
        this.b = list;
        this.c = da4Var;
        this.d = str;
    }

    public final byte[] a() {
        rl7 rl7Var = bb8.a;
        rl7Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            rl7Var.W(this, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
