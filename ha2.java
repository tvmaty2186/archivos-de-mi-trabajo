package defpackage;

import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ha2 {
    public static final da2 g = new da2(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Random f2925h = new Random();
    public ge6 d;
    public String f;
    public final jda a = new jda();
    public final hda b = new hda();
    public final HashMap c = new HashMap();
    public kda e = kda.a;

    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:45:0x0071 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final fa2 a(int i2, ye6 ye6Var) {
        long j;
        HashMap map = this.c;
        fa2 fa2Var = null;
        long j2 = Long.MAX_VALUE;
        for (fa2 fa2Var2 : map.values()) {
            long j3 = fa2Var2.c;
            ye6 ye6Var2 = fa2Var2.d;
            if (j3 == -1 && i2 == fa2Var2.b && ye6Var != null) {
                fa2Var2.c = ye6Var.d;
            }
            if (ye6Var != null) {
                long j4 = ye6Var.d;
                if (ye6Var2 == null) {
                    if (!ye6Var.a() && j4 == fa2Var2.c) {
                        j = fa2Var2.c;
                        if (j != -1) {
                        }
                        fa2Var = fa2Var2;
                        j2 = j;
                    }
                } else if (j4 == ye6Var2.d && ye6Var.b == ye6Var2.b && ye6Var.c == ye6Var2.c) {
                    j = fa2Var2.c;
                    if (j != -1) {
                    }
                    fa2Var = fa2Var2;
                    j2 = j;
                }
            } else if (i2 == fa2Var2.b) {
                j = fa2Var2.c;
                if (j != -1 || j < j2) {
                    fa2Var = fa2Var2;
                    j2 = j;
                } else if (j == j2) {
                    int i3 = iya.a;
                    if (fa2Var.d != null && ye6Var2 != null) {
                        fa2Var = fa2Var2;
                    }
                }
            }
        }
        if (fa2Var != null) {
            return fa2Var;
        }
        String str = (String) g.get();
        fa2 fa2Var3 = new fa2(this, str, i2, ye6Var);
        map.put(str, fa2Var3);
        return fa2Var3;
    }

    public final synchronized String b(kda kdaVar, ye6 ye6Var) {
        return a(kdaVar.g(ye6Var.a, this.b).c, ye6Var).a;
    }

    public final void c(bk bkVar) {
        ye6 ye6Var;
        kda kdaVar = bkVar.b;
        int i2 = bkVar.c;
        ye6 ye6Var2 = bkVar.d;
        if (kdaVar.p()) {
            this.f = null;
            return;
        }
        fa2 fa2Var = (fa2) this.c.get(this.f);
        this.f = a(i2, ye6Var2).a;
        d(bkVar);
        if (ye6Var2 != null) {
            long j = ye6Var2.d;
            if (ye6Var2.a()) {
                if (fa2Var != null && fa2Var.c == j && (ye6Var = fa2Var.d) != null && ye6Var.b == ye6Var2.b && ye6Var.c == ye6Var2.c) {
                    return;
                }
                a(i2, new ye6(ye6Var2.a, j));
                this.d.getClass();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        if (r1.d < r2) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void d(defpackage.bk r8) {
        /*
            r7 = this;
            monitor-enter(r7)
            ge6 r0 = r7.d     // Catch: java.lang.Throwable -> L2f
            r0.getClass()     // Catch: java.lang.Throwable -> L2f
            kda r0 = r8.b     // Catch: java.lang.Throwable -> L2f
            boolean r0 = r0.p()     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L10
            monitor-exit(r7)
            return
        L10:
            java.util.HashMap r0 = r7.c     // Catch: java.lang.Throwable -> L2f
            java.lang.String r1 = r7.f     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L2f
            fa2 r0 = (defpackage.fa2) r0     // Catch: java.lang.Throwable -> L2f
            ye6 r1 = r8.d     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L3a
            if (r0 == 0) goto L3a
            long r2 = r0.c     // Catch: java.lang.Throwable -> L2f
            r4 = -1
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L32
            int r0 = r0.b     // Catch: java.lang.Throwable -> L2f
            int r2 = r8.c     // Catch: java.lang.Throwable -> L2f
            if (r0 == r2) goto L3a
            goto L38
        L2f:
            r8 = move-exception
            goto Lbc
        L32:
            long r4 = r1.d     // Catch: java.lang.Throwable -> L2f
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 >= 0) goto L3a
        L38:
            monitor-exit(r7)
            return
        L3a:
            int r0 = r8.c     // Catch: java.lang.Throwable -> L2f
            fa2 r0 = r7.a(r0, r1)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r1 = r7.f     // Catch: java.lang.Throwable -> L2f
            if (r1 != 0) goto L48
            java.lang.String r1 = r0.a     // Catch: java.lang.Throwable -> L2f
            r7.f = r1     // Catch: java.lang.Throwable -> L2f
        L48:
            ye6 r1 = r8.d     // Catch: java.lang.Throwable -> L2f
            r2 = 1
            if (r1 == 0) goto L98
            boolean r1 = r1.a()     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L98
            ye6 r1 = new ye6     // Catch: java.lang.Throwable -> L2f
            ye6 r3 = r8.d     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r4 = r3.a     // Catch: java.lang.Throwable -> L2f
            long r5 = r3.d     // Catch: java.lang.Throwable -> L2f
            int r3 = r3.b     // Catch: java.lang.Throwable -> L2f
            r1.<init>(r4, r5, r3)     // Catch: java.lang.Throwable -> L2f
            int r3 = r8.c     // Catch: java.lang.Throwable -> L2f
            fa2 r1 = r7.a(r3, r1)     // Catch: java.lang.Throwable -> L2f
            boolean r3 = r1.e     // Catch: java.lang.Throwable -> L2f
            if (r3 != 0) goto L98
            r1.e = r2     // Catch: java.lang.Throwable -> L2f
            kda r1 = r8.b     // Catch: java.lang.Throwable -> L2f
            ye6 r3 = r8.d     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r3 = r3.a     // Catch: java.lang.Throwable -> L2f
            hda r4 = r7.b     // Catch: java.lang.Throwable -> L2f
            r1.g(r3, r4)     // Catch: java.lang.Throwable -> L2f
            hda r1 = r7.b     // Catch: java.lang.Throwable -> L2f
            ye6 r3 = r8.d     // Catch: java.lang.Throwable -> L2f
            int r3 = r3.b     // Catch: java.lang.Throwable -> L2f
            long r3 = r1.d(r3)     // Catch: java.lang.Throwable -> L2f
            long r3 = defpackage.iya.G(r3)     // Catch: java.lang.Throwable -> L2f
            hda r1 = r7.b     // Catch: java.lang.Throwable -> L2f
            long r5 = r1.e     // Catch: java.lang.Throwable -> L2f
            long r5 = defpackage.iya.G(r5)     // Catch: java.lang.Throwable -> L2f
            long r3 = r3 + r5
            r5 = 0
            java.lang.Math.max(r5, r3)     // Catch: java.lang.Throwable -> L2f
            ge6 r1 = r7.d     // Catch: java.lang.Throwable -> L2f
            r1.getClass()     // Catch: java.lang.Throwable -> L2f
        L98:
            boolean r1 = r0.e     // Catch: java.lang.Throwable -> L2f
            if (r1 != 0) goto La3
            r0.e = r2     // Catch: java.lang.Throwable -> L2f
            ge6 r1 = r7.d     // Catch: java.lang.Throwable -> L2f
            r1.getClass()     // Catch: java.lang.Throwable -> L2f
        La3:
            java.lang.String r1 = r0.a     // Catch: java.lang.Throwable -> L2f
            java.lang.String r3 = r7.f     // Catch: java.lang.Throwable -> L2f
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto Lba
            boolean r1 = r0.f     // Catch: java.lang.Throwable -> L2f
            if (r1 != 0) goto Lba
            r0.f = r2     // Catch: java.lang.Throwable -> L2f
            ge6 r1 = r7.d     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = r0.a     // Catch: java.lang.Throwable -> L2f
            r1.e(r8, r0)     // Catch: java.lang.Throwable -> L2f
        Lba:
            monitor-exit(r7)
            return
        Lbc:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L2f
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha2.d(bk):void");
    }
}
