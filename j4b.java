package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.SystemClock;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class j4b {
    public final sc6 a;
    public final p4b b;
    public final long c;
    public boolean d;
    public long g;
    public boolean j;
    public boolean m;
    public boolean n;
    public int e = 0;
    public long f = C.TIME_UNSET;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3364h = C.TIME_UNSET;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3365i = C.TIME_UNSET;
    public float k = 1.0f;
    public h5a l = h5a.a;

    public j4b(Context context, sc6 sc6Var, long j) {
        this.a = sc6Var;
        this.c = j;
        this.b = new p4b(context, 0);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:59:0x012b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final int a(long j, long j2, long j3, long j4, boolean z, boolean z2, mr0 mr0Var) {
        long j5;
        long j6;
        boolean z3;
        int i2;
        long j7;
        int i3;
        int i4;
        long j8;
        long j9;
        int i5;
        mr0Var.a = C.TIME_UNSET;
        mr0Var.b = C.TIME_UNSET;
        if (this.f == C.TIME_UNSET) {
            this.f = j2;
        }
        if (this.f3364h != j) {
            p4b p4bVar = this.b;
            j5 = 1000;
            long j10 = p4bVar.l;
            if (j10 != -1) {
                p4bVar.n = j10;
                p4bVar.o = p4bVar.m;
            }
            p4bVar.k++;
            gp3 gp3Var = (gp3) p4bVar.p;
            long j11 = j * 1000;
            ((fp3) gp3Var.d).b(j11);
            if (((fp3) gp3Var.d).a()) {
                gp3Var.a = false;
            } else {
                if (gp3Var.b != C.TIME_UNSET) {
                    if (gp3Var.a) {
                        fp3 fp3Var = (fp3) gp3Var.e;
                        j6 = 0;
                        long j12 = fp3Var.e;
                        if (j12 == 0 ? false : fp3Var.f2782h[(int) ((j12 - 1) % 15)]) {
                        }
                        gp3Var.a = true;
                        ((fp3) gp3Var.e).b(j11);
                    } else {
                        j6 = 0;
                    }
                    ((fp3) gp3Var.e).c();
                    ((fp3) gp3Var.e).b(gp3Var.b);
                    gp3Var.a = true;
                    ((fp3) gp3Var.e).b(j11);
                }
                if (gp3Var.a && ((fp3) gp3Var.e).a()) {
                    fp3 fp3Var2 = (fp3) gp3Var.d;
                    gp3Var.d = (fp3) gp3Var.e;
                    gp3Var.e = fp3Var2;
                    gp3Var.a = false;
                }
                gp3Var.b = j11;
                if (((fp3) gp3Var.d).a()) {
                    i5 = 0;
                } else {
                    i5 = gp3Var.c + 1;
                }
                gp3Var.c = i5;
                p4bVar.c();
                this.f3364h = j;
            }
            j6 = 0;
            if (gp3Var.a) {
                fp3 fp3Var3 = (fp3) gp3Var.d;
                gp3Var.d = (fp3) gp3Var.e;
                gp3Var.e = fp3Var3;
                gp3Var.a = false;
            }
            gp3Var.b = j11;
            if (((fp3) gp3Var.d).a()) {
                i5 = 0;
            } else {
                i5 = gp3Var.c + 1;
            }
            gp3Var.c = i5;
            p4bVar.c();
            this.f3364h = j;
        } else {
            j5 = 1000;
            j6 = 0;
        }
        long jO = (long) ((j - j2) / ((double) this.k));
        if (this.d) {
            this.l.getClass();
            jO -= jya.O(SystemClock.elapsedRealtime()) - j3;
        }
        long j13 = jO;
        mr0Var.a = j13;
        if (!z || z2) {
            if (this.m) {
                if (this.f3365i == C.TIME_UNSET || this.j) {
                    int i6 = this.e;
                    if (i6 != 0) {
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 != 3) {
                                    g0.e();
                                    return 0;
                                }
                                this.l.getClass();
                                long jO2 = jya.O(SystemClock.elapsedRealtime()) - this.g;
                                if (!this.d || j13 >= -30000 || jO2 <= 100000) {
                                    z3 = false;
                                }
                            } else if (j2 < j4) {
                                z3 = false;
                            }
                        }
                        z3 = true;
                    } else {
                        z3 = this.d;
                    }
                } else {
                    z3 = false;
                }
                if (z3) {
                    return 0;
                }
                if (!this.d || j2 == this.f) {
                    return 5;
                }
                this.l.getClass();
                long jNanoTime = System.nanoTime();
                p4b p4bVar2 = this.b;
                long j14 = (mr0Var.a * j5) + jNanoTime;
                if (p4bVar2.n == -1 || !((fp3) ((gp3) p4bVar2.p).d).a()) {
                    i2 = 3;
                    j7 = -30000;
                    i3 = 2;
                    i4 = 1;
                } else {
                    gp3 gp3Var2 = (gp3) p4bVar2.p;
                    if (((fp3) gp3Var2.d).a()) {
                        fp3 fp3Var4 = (fp3) gp3Var2.d;
                        long j15 = fp3Var4.f;
                        i2 = 3;
                        j7 = -30000;
                        j9 = j15 == j6 ? j6 : fp3Var4.g / j15;
                    } else {
                        i2 = 3;
                        j7 = -30000;
                        j9 = -9223372036854775807L;
                    }
                    i3 = 2;
                    i4 = 1;
                    long j16 = p4bVar2.o + ((long) (((p4bVar2.k - p4bVar2.n) * j9) / p4bVar2.g));
                    if (Math.abs(j14 - j16) <= 20000000) {
                        j14 = j16;
                    } else {
                        p4bVar2.k = j6;
                        p4bVar2.n = -1L;
                        p4bVar2.l = -1L;
                    }
                }
                p4bVar2.l = p4bVar2.k;
                p4bVar2.m = j14;
                n4b n4bVar = (n4b) p4bVar2.r;
                if (n4bVar != null && p4bVar2.f3856i != C.TIME_UNSET) {
                    long j17 = n4bVar.a;
                    if (j17 != C.TIME_UNSET) {
                        long j18 = p4bVar2.f3856i;
                        long j19 = (((j14 - j17) / j18) * j18) + j17;
                        if (j14 <= j19) {
                            j8 = j19 - j18;
                        } else {
                            j8 = j19;
                            j19 = j18 + j19;
                        }
                        if (j19 - j14 >= j14 - j8) {
                            j19 = j8;
                        }
                        j14 = j19 - p4bVar2.j;
                    }
                }
                mr0Var.b = j14;
                long j20 = (j14 - jNanoTime) / j5;
                mr0Var.a = j20;
                boolean z4 = (this.f3365i == C.TIME_UNSET || this.j) ? 0 : i4;
                if (this.a.D0(j20, j2, z2, z4)) {
                    return 4;
                }
                long j21 = mr0Var.a;
                if (j21 < j7 && !z2) {
                    return z4 != 0 ? i2 : i3;
                }
                if (j21 > 50000) {
                    return 5;
                }
                return i4;
            }
            this.n = true;
            if (this.a.D0(j13, j2, z2, true)) {
                return 4;
            }
            if (!this.d || mr0Var.a >= 30000) {
                return 5;
            }
        }
        return 3;
    }

    public final boolean b(boolean z) {
        if (z && (this.e == 3 || (!this.m && this.n))) {
            this.f3365i = C.TIME_UNSET;
            return true;
        }
        if (this.f3365i == C.TIME_UNSET) {
            return false;
        }
        this.l.getClass();
        if (SystemClock.elapsedRealtime() < this.f3365i) {
            return true;
        }
        this.f3365i = C.TIME_UNSET;
        return false;
    }

    public final void c(boolean z) {
        long jElapsedRealtime;
        this.j = z;
        long j = this.c;
        if (j > 0) {
            this.l.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        } else {
            jElapsedRealtime = C.TIME_UNSET;
        }
        this.f3365i = jElapsedRealtime;
    }

    public final void d(int i2) {
        this.e = Math.min(this.e, i2);
    }

    public final void e() {
        this.d = true;
        this.l.getClass();
        this.g = jya.O(SystemClock.elapsedRealtime());
        p4b p4bVar = this.b;
        p4bVar.b = true;
        p4bVar.k = 0L;
        p4bVar.n = -1L;
        p4bVar.l = -1L;
        l4b l4bVar = (l4b) p4bVar.q;
        if (l4bVar != null) {
            DisplayManager displayManager = l4bVar.b;
            n4b n4bVar = (n4b) p4bVar.r;
            n4bVar.getClass();
            n4bVar.b.sendEmptyMessage(2);
            displayManager.registerDisplayListener(l4bVar, jya.o(null));
            p4b.a((p4b) l4bVar.c, displayManager.getDisplay(0));
        }
        p4bVar.d(false);
    }

    public final void f() {
        this.d = false;
        this.f3365i = C.TIME_UNSET;
        p4b p4bVar = this.b;
        p4bVar.b = false;
        l4b l4bVar = (l4b) p4bVar.q;
        if (l4bVar != null) {
            l4bVar.b.unregisterDisplayListener(l4bVar);
            n4b n4bVar = (n4b) p4bVar.r;
            n4bVar.getClass();
            n4bVar.b.sendEmptyMessage(3);
        }
        p4bVar.b();
    }

    public final void g(float f) {
        bxb.h(f > 0.0f);
        if (f == this.k) {
            return;
        }
        this.k = f;
        p4b p4bVar = this.b;
        p4bVar.g = f;
        p4bVar.k = 0L;
        p4bVar.n = -1L;
        p4bVar.l = -1L;
        p4bVar.d(false);
    }
}
