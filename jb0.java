package defpackage;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jb0 extends ve implements f03 {
    public final kd1 c;
    public final ss0 d;
    public final float e;
    public final zg9 f;
    public mm9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public jx6 f3389h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb0(kd1 kd1Var, ys5 ys5Var, zg9 zg9Var, Function1 function1, int i2) {
        super(function1);
        kd1Var = (i2 & 1) != 0 ? null : kd1Var;
        ys5Var = (i2 & 2) != 0 ? null : ys5Var;
        this.c = kd1Var;
        this.d = ys5Var;
        this.e = 1.0f;
        this.f = zg9Var;
    }

    public final boolean equals(Object obj) {
        jb0 jb0Var = obj instanceof jb0 ? (jb0) obj : null;
        return jb0Var != null && Intrinsics.b(this.c, jb0Var.c) && Intrinsics.b(this.d, jb0Var.d) && this.e == jb0Var.e && Intrinsics.b(this.f, jb0Var.f);
    }

    public final int hashCode() {
        int iHashCode;
        kd1 kd1Var = this.c;
        if (kd1Var != null) {
            long j = kd1Var.a;
            ipa ipaVar = jpa.b;
            iHashCode = Long.hashCode(j);
        } else {
            iHashCode = 0;
        }
        int i2 = iHashCode * 31;
        ss0 ss0Var = this.d;
        return this.f.hashCode() + js1.a(this.e, (i2 + (ss0Var != null ? ss0Var.hashCode() : 0)) * 31, 31);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:38:0x0112  */
    /* JADX WARN: Code duplicated, block: B:40:0x011a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0121  */
    /* JADX WARN: Code duplicated, block: B:43:0x0125  */
    /* JADX WARN: Code duplicated, block: B:44:0x014e  */
    @Override // defpackage.f03
    public final void q(ep5 ep5Var) {
        jx6 jx6VarL;
        jx6 jx6Var;
        wm3 wm3Var;
        f01 f01Var;
        boolean z;
        float f;
        wm3 wm3Var2;
        zh7 zh7Var;
        cm cmVar;
        long j;
        zh7 zh7Var2;
        cm cmVar2;
        f01 f01Var2 = ep5Var.a;
        ol4 ol4Var = sa2.f4106h;
        ss0 ss0Var = this.d;
        kd1 kd1Var = this.c;
        zg9 zg9Var = this.f;
        if (zg9Var == ol4Var) {
            if (kd1Var != null) {
                h03.k(ep5Var, kd1Var.a, 0L, 0.0f, null, 126);
            }
            if (ss0Var != null) {
                h03.D(ep5Var, ss0Var, 0L, 0L, this.e, null, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
            }
        } else {
            long jC = f01Var2.c();
            mm9 mm9Var = this.g;
            if (mm9Var == null) {
                int i2 = mm9.d;
            } else {
                if (jC == mm9Var.a && ep5Var.getLayoutDirection() == null) {
                    jx6VarL = this.f3389h;
                    jx6VarL.getClass();
                }
                jx6Var = jx6VarL;
                wm3Var = wm3.a;
                if (kd1Var != null) {
                    j = kd1Var.a;
                    if (jx6Var instanceof yh7) {
                        bp8 bp8Var = ((yh7) jx6Var).e;
                        ep5Var.a.r(j, lu0.c(bp8Var.a, bp8Var.b), bxb.b(bp8Var.d(), bp8Var.c()), 1.0f, wm3Var, null, 3);
                        f01Var = f01Var2;
                    } else {
                        if (jx6Var instanceof zh7) {
                            l2c.g();
                            return;
                        }
                        zh7Var2 = (zh7) jx6Var;
                        cmVar2 = zh7Var2.f;
                        if (cmVar2 != null) {
                            f01Var2.getClass();
                            f01Var = f01Var2;
                            f01Var2.a.c.h(cmVar2, f01.a(f01Var2, j, wm3Var, 1.0f, null, 3));
                        } else {
                            f01Var = f01Var2;
                            o09 o09Var = zh7Var2.e;
                            float fB = gs1.b(o09Var.f3772h);
                            ep5Var.a.z(j, lu0.c(o09Var.a, o09Var.b), bxb.b(o09Var.b(), o09Var.a()), e94.b(fB, fB), wm3Var);
                        }
                    }
                } else {
                    f01Var = f01Var2;
                }
                if (ss0Var != null) {
                    wm3Var = wm3Var;
                    z = jx6Var instanceof yh7;
                    f = this.e;
                    if (z) {
                        bp8 bp8Var2 = ((yh7) jx6Var).e;
                        ep5Var.b(ss0Var, lu0.c(bp8Var2.a, bp8Var2.b), bxb.b(bp8Var2.d(), bp8Var2.c()), f, wm3Var);
                    } else {
                        wm3Var2 = wm3Var;
                        if (jx6Var instanceof zh7) {
                            l2c.g();
                            return;
                        }
                        zh7Var = (zh7) jx6Var;
                        cmVar = zh7Var.f;
                        if (cmVar != null) {
                            ep5Var.y(cmVar, ss0Var, f, wm3Var2);
                        } else {
                            o09 o09Var2 = zh7Var.e;
                            float fB2 = gs1.b(o09Var2.f3772h);
                            ep5Var.d(ss0Var, lu0.c(o09Var2.a, o09Var2.b), bxb.b(o09Var2.b(), o09Var2.a()), e94.b(fB2, fB2), f, wm3Var2);
                        }
                    }
                }
                wm3Var = wm3Var;
                this.f3389h = jx6Var;
                this.g = new mm9(f01Var.c());
            }
            jx6VarL = zg9Var.l(f01Var2.c(), ep5Var.getLayoutDirection(), ep5Var);
            jx6Var = jx6VarL;
            wm3Var = wm3.a;
            if (kd1Var != null) {
                j = kd1Var.a;
                if (jx6Var instanceof yh7) {
                    bp8 bp8Var3 = ((yh7) jx6Var).e;
                    ep5Var.a.r(j, lu0.c(bp8Var3.a, bp8Var3.b), bxb.b(bp8Var3.d(), bp8Var3.c()), 1.0f, wm3Var, null, 3);
                    f01Var = f01Var2;
                } else {
                    if (jx6Var instanceof zh7) {
                        l2c.g();
                        return;
                    }
                    zh7Var2 = (zh7) jx6Var;
                    cmVar2 = zh7Var2.f;
                    if (cmVar2 != null) {
                        f01Var2.getClass();
                        f01Var = f01Var2;
                        f01Var2.a.c.h(cmVar2, f01.a(f01Var2, j, wm3Var, 1.0f, null, 3));
                    } else {
                        f01Var = f01Var2;
                        o09 o09Var3 = zh7Var2.e;
                        float fB3 = gs1.b(o09Var3.f3772h);
                        ep5Var.a.z(j, lu0.c(o09Var3.a, o09Var3.b), bxb.b(o09Var3.b(), o09Var3.a()), e94.b(fB3, fB3), wm3Var);
                    }
                }
            } else {
                f01Var = f01Var2;
            }
            if (ss0Var != null) {
                wm3Var = wm3Var;
                z = jx6Var instanceof yh7;
                f = this.e;
                if (z) {
                    bp8 bp8Var4 = ((yh7) jx6Var).e;
                    ep5Var.b(ss0Var, lu0.c(bp8Var4.a, bp8Var4.b), bxb.b(bp8Var4.d(), bp8Var4.c()), f, wm3Var);
                } else {
                    wm3Var2 = wm3Var;
                    if (jx6Var instanceof zh7) {
                        l2c.g();
                        return;
                    }
                    zh7Var = (zh7) jx6Var;
                    cmVar = zh7Var.f;
                    if (cmVar != null) {
                        ep5Var.y(cmVar, ss0Var, f, wm3Var2);
                    } else {
                        o09 o09Var4 = zh7Var.e;
                        float fB4 = gs1.b(o09Var4.f3772h);
                        ep5Var.d(ss0Var, lu0.c(o09Var4.a, o09Var4.b), bxb.b(o09Var4.b(), o09Var4.a()), e94.b(fB4, fB4), f, wm3Var2);
                    }
                }
            }
            wm3Var = wm3Var;
            this.f3389h = jx6Var;
            this.g = new mm9(f01Var.c());
        }
        ep5Var.a();
    }

    @Override // defpackage.ve
    public final String toString() {
        return "Background(color=" + this.c + ", brush=" + this.d + ", alpha = " + this.e + ", shape=" + this.f + ')';
    }
}
