package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class oh1 implements vd3 {
    public static final String f = vy5.e("CommandHandler");
    public final Context a;
    public final HashMap b = new HashMap();
    public final Object c = new Object();
    public final ta1 d;
    public final py5 e;

    public oh1(Context context, b4a b4aVar, py5 py5Var) {
        this.a = context;
        this.d = b4aVar;
        this.e = py5Var;
    }

    public static tub b(Intent intent) {
        return new tub(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void d(Intent intent, tub tubVar) {
        intent.putExtra("KEY_WORKSPEC_ID", tubVar.a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", tubVar.b);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x02cd */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.content.Intent r12, int r13, defpackage.c5a r14) {
        /*
            Method dump skipped, instruction units count: 809
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh1.a(android.content.Intent, int, c5a):void");
    }

    @Override // defpackage.vd3
    public final void c(tub tubVar, boolean z) {
        synchronized (this.c) {
            try {
                vc2 vc2Var = (vc2) this.b.remove(tubVar);
                this.e.I(tubVar);
                if (vc2Var != null) {
                    vc2Var.f(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
