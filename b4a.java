package defpackage;

import android.content.Context;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b4a implements ta1, ra1, zzb, ic3, o43, q43 {
    @Override // defpackage.i1c
    public /* synthetic */ Object a() {
        return new s6c("IntegrityService");
    }

    @Override // defpackage.o43
    public int b(Context context, String str, boolean z) {
        return r43.d(context, str, z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b A[DONT_INVERT, PHI: r3
      0x001b: PHI (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // defpackage.q43
    public p43 d(Context context, String str, o43 o43Var) {
        p43 p43Var = new p43();
        p43Var.a = o43Var.a(context, str);
        int i2 = 1;
        int iB = o43Var.b(context, str, true);
        p43Var.b = iB;
        int i3 = p43Var.a;
        if (i3 == 0) {
            i3 = 0;
            if (iB == 0) {
                i2 = 0;
            } else if (i3 >= iB) {
                i2 = -1;
            }
        } else if (i3 >= iB) {
            i2 = -1;
        }
        p43Var.c = i2;
        return p43Var;
    }

    @Override // defpackage.ra1
    public long getTime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.o43
    public int a(Context context, String str) {
        return r43.a(context, str);
    }
}
