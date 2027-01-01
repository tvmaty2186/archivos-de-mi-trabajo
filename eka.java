package defpackage;

import android.content.Context;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class eka {
    public static volatile yz1 e;
    public final ra1 a;
    public final ra1 b;
    public final qa2 c;
    public final lwa d;

    public eka(ra1 ra1Var, ra1 ra1Var2, qa2 qa2Var, lwa lwaVar, pq pqVar) {
        this.a = ra1Var;
        this.b = ra1Var2;
        this.c = qa2Var;
        this.d = lwaVar;
        ((Executor) pqVar.a).execute(new iub(pqVar, 1));
    }

    public static eka a() {
        yz1 yz1Var = e;
        if (yz1Var != null) {
            return (eka) yz1Var.g.get();
        }
        j2b.h("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (eka.class) {
                try {
                    if (e == null) {
                        xz1 xz1Var = new xz1();
                        context.getClass();
                        xz1Var.a = context;
                        e = xz1Var.b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final dka c(lw0 lw0Var) {
        byte[] bytes;
        Set setUnmodifiableSet = lw0Var instanceof lw0 ? Collections.unmodifiableSet(lw0.d) : Collections.singleton(new y83("proto"));
        jw jwVarA = y90.a();
        lw0Var.getClass();
        jwVarA.b = "cct";
        String str = lw0Var.a;
        String str2 = lw0Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = do3.j("1$", str, "\\", str2).getBytes(Charset.forName(C.UTF8_NAME));
        }
        jwVarA.c = bytes;
        return new dka(setUnmodifiableSet, jwVarA.c(), this);
    }
}
