package defpackage;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.media3.common.b;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class zc4 implements r53 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public cha b;
    public final ee6 c;
    public final String d;
    public final gl7 e;
    public final eu6 f;
    public final boolean[] g = new boolean[4];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final yc4 f4715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4716i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public zc4(ee6 ee6Var, String str) {
        this.c = ee6Var;
        this.d = str;
        yc4 yc4Var = new yc4(0);
        yc4Var.e = new byte[128];
        this.f4715h = yc4Var;
        if (ee6Var != null) {
            this.f = new eu6(178, 0);
            this.e = new gl7();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = C.TIME_UNSET;
        this.o = C.TIME_UNSET;
    }

    @Override // defpackage.r53, defpackage.s53
    public final void b(int i2, long j) {
        this.m = j;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x011d  */
    /* JADX WARN: Code duplicated, block: B:63:0x018f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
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
    @Override // defpackage.r53
    public final void i(gl7 gl7Var) {
        yc4 yc4Var;
        eu6 eu6Var;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        float f;
        int i4;
        float f2;
        int i5;
        long j;
        bxb.n(this.b);
        int i6 = gl7Var.b;
        int i7 = gl7Var.c;
        byte[] bArr = gl7Var.a;
        this.f4716i += (long) gl7Var.a();
        boolean z3 = false;
        this.b.a(gl7Var, gl7Var.a(), 0);
        while (true) {
            int iL = ofa.l(bArr, i6, i7, this.g);
            yc4Var = this.f4715h;
            eu6Var = this.f;
            if (iL == i7) {
                break;
            }
            int i8 = iL + 3;
            int i9 = gl7Var.a[i8] & 255;
            int i10 = iL - i6;
            if (this.k) {
                i2 = i7;
            } else {
                if (i10 > 0) {
                    yc4Var.a(bArr, i6, iL);
                }
                ?? r12 = i10 < 0 ? -i10 : z3;
                if (yc4Var.b) {
                    ?? r15 = yc4Var.c - r12;
                    yc4Var.c = r15;
                    if (yc4Var.d == 0 && i9 == 181) {
                        yc4Var.d = r15;
                        i2 = i7;
                    } else {
                        yc4Var.b = z3;
                        String str = this.a;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(yc4Var.e, yc4Var.c);
                        int i11 = bArrCopyOf[4] & 255;
                        byte b = bArrCopyOf[5];
                        i2 = i7;
                        int i12 = ((b & 255) >> 4) | (i11 << 4);
                        int i13 = (bArrCopyOf[6] & 255) | ((b & 15) << 8);
                        int i14 = (bArrCopyOf[7] & 240) >> 4;
                        if (i14 == 2) {
                            f = i13 * 4;
                            i4 = i12 * 3;
                        } else if (i14 != 3) {
                            if (i14 != 4) {
                                f2 = 1.0f;
                            } else {
                                f = i13 * Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
                                i4 = i12 * 100;
                            }
                            mx3 mx3Var = new mx3();
                            mx3Var.a = str;
                            mx3Var.l = rk6.p(this.d);
                            mx3Var.m = rk6.p(MimeTypes.VIDEO_MPEG2);
                            mx3Var.t = i12;
                            mx3Var.u = i13;
                            mx3Var.x = f2;
                            mx3Var.p = Collections.singletonList(bArrCopyOf);
                            b bVar = new b(mx3Var);
                            i5 = (bArrCopyOf[7] & 15) - 1;
                            if (i5 >= 0 || i5 >= 8) {
                                j = 0;
                            } else {
                                double d = r[i5];
                                byte b2 = bArrCopyOf[yc4Var.d + 9];
                                int i15 = (b2 & 96) >> 5;
                                int i16 = b2 & 31;
                                if (i15 != i16) {
                                    d *= (((double) i15) + 1.0d) / ((double) (i16 + 1));
                                }
                                j = (long) (1000000.0d / d);
                            }
                            Pair pairCreate = Pair.create(bVar, Long.valueOf(j));
                            this.b.d((b) pairCreate.first);
                            this.l = ((Long) pairCreate.second).longValue();
                            this.k = true;
                        } else {
                            f = i13 * 16;
                            i4 = i12 * 9;
                        }
                        f2 = f / i4;
                        mx3 mx3Var2 = new mx3();
                        mx3Var2.a = str;
                        mx3Var2.l = rk6.p(this.d);
                        mx3Var2.m = rk6.p(MimeTypes.VIDEO_MPEG2);
                        mx3Var2.t = i12;
                        mx3Var2.u = i13;
                        mx3Var2.x = f2;
                        mx3Var2.p = Collections.singletonList(bArrCopyOf);
                        b bVar2 = new b(mx3Var2);
                        i5 = (bArrCopyOf[7] & 15) - 1;
                        if (i5 >= 0) {
                            j = 0;
                        } else {
                            j = 0;
                        }
                        Pair pairCreate2 = Pair.create(bVar2, Long.valueOf(j));
                        this.b.d((b) pairCreate2.first);
                        this.l = ((Long) pairCreate2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i2 = i7;
                    if (i9 == 179) {
                        yc4Var.b = true;
                    }
                }
                yc4Var.a(yc4.f, 0, 3);
            }
            if (eu6Var == null) {
                z = true;
            } else {
                if (i10 > 0) {
                    eu6Var.a(bArr, i6, iL);
                    i3 = 0;
                } else {
                    i3 = -i10;
                }
                if (eu6Var.b(i3)) {
                    int iF0 = ofa.f0((byte[]) eu6Var.e, eu6Var.f);
                    int i17 = jya.a;
                    byte[] bArr2 = (byte[]) eu6Var.e;
                    gl7 gl7Var2 = this.e;
                    gl7Var2.D(bArr2, iF0);
                    this.c.o(this.o, gl7Var2);
                }
                if (i9 == 178) {
                    z = true;
                    if (gl7Var.a[iL + 2] == 1) {
                        eu6Var.e(i9);
                    }
                } else {
                    z = true;
                }
            }
            if (i9 == 0 || i9 == 179) {
                int i18 = i2 - iL;
                if (this.q && this.k) {
                    long j2 = this.o;
                    if (j2 != C.TIME_UNSET) {
                        this.b.c(j2, this.p ? 1 : 0, ((int) (this.f4716i - this.n)) - i18, i18, null);
                    }
                }
                if (!this.j || this.q) {
                    this.n = this.f4716i - ((long) i18);
                    long j3 = this.m;
                    if (j3 == C.TIME_UNSET) {
                        long j4 = this.o;
                        j3 = j4 != C.TIME_UNSET ? j4 + this.l : -9223372036854775807L;
                    }
                    this.o = j3;
                    z3 = false;
                    this.p = false;
                    this.m = C.TIME_UNSET;
                    z2 = true;
                    this.j = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                this.q = i9 == 0 ? z2 : z3;
            } else {
                if (i9 == 184) {
                    this.p = z;
                }
                z3 = false;
            }
            i6 = i8;
            i7 = i2;
        }
        if (!this.k) {
            yc4Var.a(bArr, i6, i7);
        }
        if (eu6Var != null) {
            eu6Var.a(bArr, i6, i7);
        }
    }

    @Override // defpackage.r53
    public final void j(fi3 fi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.a = (String) flaVar.f;
        flaVar.e();
        this.b = fi3Var.track(flaVar.e, 2);
        ee6 ee6Var = this.c;
        if (ee6Var != null) {
            ee6Var.p(fi3Var, flaVar);
        }
    }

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
    @Override // defpackage.r53
    public final void k(boolean z) {
        bxb.n(this.b);
        if (z) {
            boolean z2 = this.p;
            this.b.c(this.o, z2 ? 1 : 0, (int) (this.f4716i - this.n), 0, null);
        }
    }

    @Override // defpackage.r53, defpackage.s53
    public final void seek() {
        ofa.c(this.g);
        yc4 yc4Var = this.f4715h;
        yc4Var.b = false;
        yc4Var.c = 0;
        yc4Var.d = 0;
        eu6 eu6Var = this.f;
        if (eu6Var != null) {
            eu6Var.d();
        }
        this.f4716i = 0L;
        this.j = false;
        this.m = C.TIME_UNSET;
        this.o = C.TIME_UNSET;
    }
}
