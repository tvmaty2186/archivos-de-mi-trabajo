package defpackage;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ad4 implements s53 {
    public static final double[] q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public dha b;
    public final na9 c;
    public final hl7 d;
    public final eu6 e;
    public final boolean[] f = new boolean[4];
    public final yc4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f52h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f53i;
    public boolean j;
    public long k;
    public long l;
    public long m;
    public long n;
    public boolean o;
    public boolean p;

    public ad4(na9 na9Var) {
        this.c = na9Var;
        yc4 yc4Var = new yc4(1);
        yc4Var.e = new byte[128];
        this.g = yc4Var;
        if (na9Var != null) {
            this.e = new eu6(178, 1);
            this.d = new hl7();
        } else {
            this.e = null;
            this.d = null;
        }
        this.l = C.TIME_UNSET;
        this.n = C.TIME_UNSET;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0117  */
    /* JADX WARN: Code duplicated, block: B:64:0x0189  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c2  */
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
    @Override // defpackage.s53
    public final void a(hl7 hl7Var) {
        yc4 yc4Var;
        eu6 eu6Var;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        float f;
        int i4;
        float f2;
        int i5;
        long j;
        jna.i(this.b);
        int i6 = hl7Var.b;
        int i7 = hl7Var.c;
        byte[] bArr = hl7Var.a;
        this.f52h += (long) hl7Var.a();
        this.b.d(hl7Var.a(), hl7Var);
        while (true) {
            int iR = jna.r(bArr, i6, i7, this.f);
            yc4Var = this.g;
            eu6Var = this.e;
            if (iR == i7) {
                break;
            }
            int i8 = iR + 3;
            int i9 = hl7Var.a[i8] & 255;
            int i10 = iR - i6;
            if (this.j) {
                i2 = i7;
            } else {
                if (i10 > 0) {
                    yc4Var.a(bArr, i6, iR);
                }
                int i11 = i10 < 0 ? -i10 : 0;
                if (yc4Var.b) {
                    int i12 = yc4Var.c - i11;
                    yc4Var.c = i12;
                    if (yc4Var.d == 0 && i9 == 181) {
                        yc4Var.d = i12;
                        i2 = i7;
                    } else {
                        yc4Var.b = false;
                        String str = this.a;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(yc4Var.e, yc4Var.c);
                        int i13 = bArrCopyOf[4] & 255;
                        byte b = bArrCopyOf[5];
                        i2 = i7;
                        int i14 = ((b & 255) >> 4) | (i13 << 4);
                        int i15 = (bArrCopyOf[6] & 255) | ((b & 15) << 8);
                        int i16 = (bArrCopyOf[7] & 240) >> 4;
                        if (i16 == 2) {
                            f = i15 * 4;
                            i4 = i14 * 3;
                        } else if (i16 != 3) {
                            if (i16 != 4) {
                                f2 = 1.0f;
                            } else {
                                f = i15 * Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
                                i4 = i14 * 100;
                            }
                            nx3 nx3Var = new nx3();
                            nx3Var.a = str;
                            nx3Var.k = MimeTypes.VIDEO_MPEG2;
                            nx3Var.p = i14;
                            nx3Var.q = i15;
                            nx3Var.t = f2;
                            nx3Var.m = Collections.singletonList(bArrCopyOf);
                            ox3 ox3Var = new ox3(nx3Var);
                            i5 = (bArrCopyOf[7] & 15) - 1;
                            if (i5 >= 0 || i5 >= 8) {
                                j = 0;
                            } else {
                                double d = q[i5];
                                byte b2 = bArrCopyOf[yc4Var.d + 9];
                                int i17 = (b2 & 96) >> 5;
                                int i18 = b2 & 31;
                                if (i17 != i18) {
                                    d = ((((double) i17) + 1.0d) / ((double) (i18 + 1))) * d;
                                }
                                j = (long) (1000000.0d / d);
                            }
                            Pair pairCreate = Pair.create(ox3Var, Long.valueOf(j));
                            this.b.b((ox3) pairCreate.first);
                            this.k = ((Long) pairCreate.second).longValue();
                            this.j = true;
                        } else {
                            f = i15 * 16;
                            i4 = i14 * 9;
                        }
                        f2 = f / i4;
                        nx3 nx3Var2 = new nx3();
                        nx3Var2.a = str;
                        nx3Var2.k = MimeTypes.VIDEO_MPEG2;
                        nx3Var2.p = i14;
                        nx3Var2.q = i15;
                        nx3Var2.t = f2;
                        nx3Var2.m = Collections.singletonList(bArrCopyOf);
                        ox3 ox3Var2 = new ox3(nx3Var2);
                        i5 = (bArrCopyOf[7] & 15) - 1;
                        if (i5 >= 0) {
                            j = 0;
                        } else {
                            j = 0;
                        }
                        Pair pairCreate2 = Pair.create(ox3Var2, Long.valueOf(j));
                        this.b.b((ox3) pairCreate2.first);
                        this.k = ((Long) pairCreate2.second).longValue();
                        this.j = true;
                    }
                } else {
                    i2 = i7;
                    if (i9 == 179) {
                        yc4Var.b = true;
                    }
                }
                yc4Var.a(yc4.g, 0, 3);
            }
            if (eu6Var == null) {
                z = true;
            } else {
                if (i10 > 0) {
                    eu6Var.a(bArr, i6, iR);
                    i3 = 0;
                } else {
                    i3 = -i10;
                }
                if (eu6Var.b(i3)) {
                    int iF0 = jna.f0((byte[]) eu6Var.e, eu6Var.f);
                    int i19 = iya.a;
                    byte[] bArr2 = (byte[]) eu6Var.e;
                    hl7 hl7Var2 = this.d;
                    hl7Var2.y(bArr2, iF0);
                    this.c.a(this.n, hl7Var2);
                }
                if (i9 == 178) {
                    z = true;
                    if (hl7Var.a[iR + 2] == 1) {
                        eu6Var.e(i9);
                    }
                } else {
                    z = true;
                }
            }
            if (i9 == 0 || i9 == 179) {
                int i20 = i2 - iR;
                if (this.p && this.j) {
                    long j2 = this.n;
                    if (j2 != C.TIME_UNSET) {
                        this.b.c(j2, this.o ? 1 : 0, ((int) (this.f52h - this.m)) - i20, i20, null);
                    }
                }
                if (!this.f53i || this.p) {
                    this.m = this.f52h - ((long) i20);
                    long j3 = this.l;
                    if (j3 == -9223372036854775807) {
                        long j4 = this.n;
                        j3 = j4 != -9223372036854775807 ? j4 + this.k : -9223372036854775807L;
                    }
                    this.n = j3;
                    z2 = false;
                    this.o = false;
                    this.l = C.TIME_UNSET;
                    z3 = true;
                    this.f53i = true;
                } else {
                    z3 = true;
                    z2 = false;
                }
                this.p = i9 == 0 ? z3 : z2;
            } else if (i9 == 184) {
                this.o = z;
            }
            i6 = i8;
            i7 = i2;
        }
        if (!this.j) {
            yc4Var.a(bArr, i6, i7);
        }
        if (eu6Var != null) {
            eu6Var.a(bArr, i6, i7);
        }
    }

    @Override // defpackage.s53
    public final void b(int i2, long j) {
        this.l = j;
    }

    @Override // defpackage.s53
    public final void c(gi3 gi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.a = (String) flaVar.f;
        flaVar.e();
        this.b = gi3Var.mo564track(flaVar.e, 2);
        na9 na9Var = this.c;
        if (na9Var != null) {
            na9Var.b(gi3Var, flaVar);
        }
    }

    @Override // defpackage.s53
    public final void seek() {
        jna.m(this.f);
        yc4 yc4Var = this.g;
        yc4Var.b = false;
        yc4Var.c = 0;
        yc4Var.d = 0;
        eu6 eu6Var = this.e;
        if (eu6Var != null) {
            eu6Var.d();
        }
        this.f52h = 0L;
        this.f53i = false;
        this.l = C.TIME_UNSET;
        this.n = C.TIME_UNSET;
    }

    @Override // defpackage.s53
    public final void packetFinished() {
    }
}
