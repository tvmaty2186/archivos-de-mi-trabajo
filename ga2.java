package defpackage;

import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ga2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final da2 f2846h = new da2(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Random f2847i = new Random();
    public fe6 d;
    public String f;
    public final ida a = new ida();
    public final gda b = new gda();
    public final HashMap c = new HashMap();
    public lda e = lda.a;
    public long g = -1;

    public final void a(ea2 ea2Var) {
        long j = ea2Var.c;
        if (j != -1) {
            this.g = j;
        }
        this.f = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final ea2 b(int i2, xe6 xe6Var) {
        long j;
        long j2;
        long j3;
        HashMap map = this.c;
        ea2 ea2Var = null;
        long j4 = Long.MAX_VALUE;
        for (ea2 ea2Var2 : map.values()) {
            long j5 = ea2Var2.c;
            xe6 xe6Var2 = ea2Var2.d;
            if (j5 == -1 && i2 == ea2Var2.b && xe6Var != null) {
                long j6 = xe6Var.d;
                ga2 ga2Var = ea2Var2.g;
                j = -1;
                ea2 ea2Var3 = (ea2) ga2Var.c.get(ga2Var.f);
                if (ea2Var3 != null) {
                    j3 = ea2Var3.c;
                    if (j3 == -1) {
                        j3 = ga2Var.g + 1;
                    }
                } else {
                    j3 = ga2Var.g + 1;
                }
                if (j6 >= j3) {
                    ea2Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (xe6Var != null) {
                long j7 = xe6Var.d;
                if (xe6Var2 == null) {
                    if (!xe6Var.b() && j7 == ea2Var2.c) {
                        j2 = ea2Var2.c;
                        if (j2 != j) {
                        }
                        ea2Var = ea2Var2;
                        j4 = j2;
                    }
                } else if (j7 == xe6Var2.d && xe6Var.b == xe6Var2.b && xe6Var.c == xe6Var2.c) {
                    j2 = ea2Var2.c;
                    if (j2 != j) {
                    }
                    ea2Var = ea2Var2;
                    j4 = j2;
                }
            } else if (i2 == ea2Var2.b) {
                j2 = ea2Var2.c;
                if (j2 != j || j2 < j4) {
                    ea2Var = ea2Var2;
                    j4 = j2;
                } else if (j2 == j4) {
                    int i3 = jya.a;
                    if (ea2Var.d != null && xe6Var2 != null) {
                        ea2Var = ea2Var2;
                    }
                }
            }
        }
        if (ea2Var != null) {
            return ea2Var;
        }
        String str = (String) f2846h.get();
        ea2 ea2Var4 = new ea2(this, str, i2, xe6Var);
        map.put(str, ea2Var4);
        return ea2Var4;
    }

    public final synchronized String c(lda ldaVar, xe6 xe6Var) {
        return b(ldaVar.g(xe6Var.a, this.b).c, xe6Var).a;
    }

    public final void d(ak akVar) {
        xe6 xe6Var;
        lda ldaVar = akVar.b;
        int i2 = akVar.c;
        xe6 xe6Var2 = akVar.d;
        boolean zP = ldaVar.p();
        String str = this.f;
        HashMap map = this.c;
        if (zP) {
            if (str != null) {
                ea2 ea2Var = (ea2) map.get(str);
                ea2Var.getClass();
                a(ea2Var);
                return;
            }
            return;
        }
        ea2 ea2Var2 = (ea2) map.get(str);
        this.f = b(i2, xe6Var2).a;
        e(akVar);
        if (xe6Var2 != null) {
            long j = xe6Var2.d;
            if (xe6Var2.b()) {
                if (ea2Var2 != null && ea2Var2.c == j && (xe6Var = ea2Var2.d) != null && xe6Var.b == xe6Var2.b && xe6Var.c == xe6Var2.c) {
                    return;
                }
                b(i2, new xe6(xe6Var2.a, j));
                this.d.getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0014, B:11:0x0024, B:20:0x0036, B:22:0x0042, B:24:0x0048, B:14:0x002b, B:30:0x0053, B:32:0x005f, B:33:0x0063, B:35:0x0068, B:37:0x006e, B:39:0x0085, B:40:0x00b2, B:42:0x00b6, B:43:0x00bd, B:45:0x00c7, B:47:0x00cb), top: B:52:0x0001 }] */
    public final synchronized void e(ak akVar) {
        long j;
        this.d.getClass();
        if (akVar.b.p()) {
            return;
        }
        xe6 xe6Var = akVar.d;
        if (xe6Var != null) {
            long j2 = xe6Var.d;
            ea2 ea2Var = (ea2) this.c.get(this.f);
            if (ea2Var != null) {
                j = ea2Var.c;
                if (j == -1) {
                    j = this.g + 1;
                }
            } else {
                j = this.g + 1;
            }
            if (j2 < j) {
                return;
            }
            ea2 ea2Var2 = (ea2) this.c.get(this.f);
            if (ea2Var2 != null && ea2Var2.c == -1 && ea2Var2.b != akVar.c) {
                return;
            }
        }
        ea2 ea2VarB = b(akVar.c, akVar.d);
        if (this.f == null) {
            this.f = ea2VarB.a;
        }
        xe6 xe6Var2 = akVar.d;
        if (xe6Var2 != null && xe6Var2.b()) {
            xe6 xe6Var3 = akVar.d;
            ea2 ea2VarB2 = b(akVar.c, new xe6(xe6Var3.a, xe6Var3.d, xe6Var3.b));
            if (!ea2VarB2.e) {
                ea2VarB2.e = true;
                akVar.b.g(akVar.d.a, this.b);
                this.b.d(akVar.d.b);
                Math.max(0L, jya.b0(0L) + jya.b0(this.b.e));
                this.d.getClass();
            }
        }
        if (!ea2VarB.e) {
            ea2VarB.e = true;
            this.d.getClass();
        }
        if (ea2VarB.a.equals(this.f) && !ea2VarB.f) {
            ea2VarB.f = true;
            this.d.l(akVar, ea2VarB.a);
        }
    }
}
