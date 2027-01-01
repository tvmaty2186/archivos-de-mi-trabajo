package defpackage;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ch implements r53 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public cha f441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public cha f442i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public cha v;
    public long w;
    public final b31 b = new b31(new byte[7], 7, 2, (byte) 0);
    public final gl7 c = new gl7(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = C.TIME_UNSET;
    public long u = C.TIME_UNSET;
    public int j = 0;
    public int k = 0;
    public int l = 256;

    public ch(boolean z, String str, int i2, String str2) {
        this.a = z;
        this.d = str;
        this.e = i2;
        this.f = str2;
    }

    @Override // defpackage.r53, defpackage.s53
    public final void b(int i2, long j) {
        this.u = j;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01fd  */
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
    @Override // defpackage.r53
    public final void i(gl7 gl7Var) throws ParserException {
        byte b;
        int i2;
        int i3;
        char c;
        int i4;
        char c2;
        int i5;
        int i6;
        int i7;
        this.f441h.getClass();
        int i8 = jya.a;
        while (gl7Var.a() > 0) {
            int i9 = this.j;
            byte b2 = -1;
            gl7 gl7Var2 = this.c;
            int i10 = 3;
            b31 b31Var = this.b;
            int i11 = 4;
            int i12 = 0;
            int i13 = 1;
            if (i9 == 0) {
                byte[] bArr = gl7Var.a;
                int i14 = gl7Var.b;
                int i15 = gl7Var.c;
                while (true) {
                    if (i14 < i15) {
                        int i16 = i14 + 1;
                        int i17 = i10;
                        byte b3 = bArr[i14];
                        int i18 = b3 & 255;
                        if (this.l == 512 && ((65280 | (((byte) i18) & 255 ? 1 : 0) ? 1 : 0) & 65526) == 65520) {
                            if (!this.n) {
                                int i19 = i14 - 1;
                                gl7Var.F(i14);
                                byte[] bArr2 = b31Var.d;
                                if (gl7Var.a() < i13) {
                                    b = -1;
                                } else {
                                    gl7Var.e(bArr2, i12, i13);
                                    b31Var.q(i11);
                                    int i20 = b31Var.i(i13);
                                    int i21 = this.o;
                                    if (i21 == -1 || i20 == i21) {
                                        if (this.p != -1) {
                                            byte[] bArr3 = b31Var.d;
                                            if (gl7Var.a() >= i13) {
                                                gl7Var.e(bArr3, i12, i13);
                                                b31Var.q(2);
                                                i5 = 4;
                                                if (b31Var.i(4) != this.p) {
                                                    b = -1;
                                                } else {
                                                    gl7Var.F(i16);
                                                }
                                            }
                                        } else {
                                            i5 = 4;
                                        }
                                        byte[] bArr4 = b31Var.d;
                                        if (gl7Var.a() >= i5) {
                                            gl7Var.e(bArr4, i12, i5);
                                            b31Var.q(14);
                                            int i22 = b31Var.i(13);
                                            if (i22 < 7) {
                                                b = -1;
                                            } else {
                                                byte[] bArr5 = gl7Var.a;
                                                int i23 = gl7Var.c;
                                                int i24 = i19 + i22;
                                                if (i24 < i23) {
                                                    byte b4 = bArr5[i24];
                                                    b = -1;
                                                    if (b4 == -1) {
                                                        int i25 = i24 + 1;
                                                        if (i25 != i23) {
                                                            byte b5 = bArr5[i25];
                                                            if (((65280 | (b5 & 255 ? 1 : 0) ? 1 : 0) & 65526) == 65520 && ((b5 & 8) >> 3) == i20) {
                                                            }
                                                        }
                                                    } else if (b4 == 73 && ((i6 = i24 + 1) == i23 || (bArr5[i6] == 68 && ((i7 = i24 + 2) == i23 || bArr5[i7] == 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b = -1;
                                    }
                                }
                                i2 = 1;
                            }
                            this.q = (b3 & 8) >> 3;
                            this.m = (b3 & 1) == 0;
                            if (this.n) {
                                this.j = i17;
                                this.k = 0;
                            } else {
                                this.j = 1;
                                this.k = 0;
                            }
                            gl7Var.F(i16);
                        } else {
                            b = b2;
                            i2 = i13;
                        }
                        int i26 = this.l;
                        int i27 = i18 | i26;
                        if (i27 == 329) {
                            i3 = 3;
                            c = 256;
                            i4 = 0;
                            c2 = 2;
                            this.l = 768;
                        } else if (i27 == 511) {
                            i3 = 3;
                            c = 256;
                            i4 = 0;
                            c2 = 2;
                            this.l = 512;
                        } else if (i27 == 836) {
                            i3 = 3;
                            c = 256;
                            i4 = 0;
                            c2 = 2;
                            this.l = 1024;
                        } else if (i27 != 1075) {
                            c = 256;
                            if (i26 != 256) {
                                this.l = 256;
                                i3 = 3;
                                i4 = 0;
                                c2 = 2;
                            } else {
                                i3 = 3;
                                i4 = 0;
                                c2 = 2;
                            }
                            i13 = i2;
                            b2 = b;
                            i11 = 4;
                            i12 = i4;
                            i10 = i3;
                        } else {
                            this.j = 2;
                            this.k = 3;
                            this.t = 0;
                            gl7Var2.F(0);
                            gl7Var.F(i16);
                        }
                        i14 = i16;
                        i13 = i2;
                        b2 = b;
                        i11 = 4;
                        i12 = i4;
                        i10 = i3;
                    } else {
                        gl7Var.F(i14);
                    }
                }
            } else if (i9 != 1) {
                if (i9 == 2) {
                    byte[] bArr6 = gl7Var2.a;
                    int iMin = Math.min(gl7Var.a(), 10 - this.k);
                    gl7Var.e(bArr6, this.k, iMin);
                    int i28 = this.k + iMin;
                    this.k = i28;
                    if (i28 == 10) {
                        this.f442i.a(gl7Var2, 10, 0);
                        gl7Var2.F(6);
                        cha chaVar = this.f442i;
                        int iS = gl7Var2.s() + 10;
                        this.j = 4;
                        this.k = 10;
                        this.v = chaVar;
                        this.w = 0L;
                        this.t = iS;
                    }
                } else if (i9 == 3) {
                    int i29 = this.m ? 7 : 5;
                    byte[] bArr7 = b31Var.d;
                    int iMin2 = Math.min(gl7Var.a(), i29 - this.k);
                    gl7Var.e(bArr7, this.k, iMin2);
                    int i30 = this.k + iMin2;
                    this.k = i30;
                    if (i30 == i29) {
                        b31Var.q(0);
                        if (this.r) {
                            b31Var.t(10);
                        } else {
                            int i31 = b31Var.i(2) + 1;
                            if (i31 != 2) {
                                te6.J0("Detected audio object type: " + i31 + ", but assuming AAC LC.");
                                i31 = 2;
                            }
                            b31Var.t(5);
                            int i32 = b31Var.i(3);
                            int i33 = this.p;
                            byte[] bArr8 = {(byte) (((i31 << 3) & 248) | ((i33 >> 1) & 7)), (byte) (((i32 << 3) & 120) | ((i33 << 7) & 128))};
                            x xVarE0 = hya.e0(new b31(bArr8, 2, 2, (byte) 0), false);
                            mx3 mx3Var = new mx3();
                            mx3Var.a = this.g;
                            mx3Var.l = rk6.p(this.f);
                            mx3Var.m = rk6.p(MimeTypes.AUDIO_AAC);
                            mx3Var.j = xVarE0.c;
                            mx3Var.C = xVarE0.b;
                            mx3Var.D = xVarE0.a;
                            mx3Var.p = Collections.singletonList(bArr8);
                            mx3Var.d = this.d;
                            mx3Var.f = this.e;
                            b bVar = new b(mx3Var);
                            this.s = 1024000000 / ((long) bVar.E);
                            this.f441h.d(bVar);
                            this.r = true;
                        }
                        b31Var.t(4);
                        int i34 = b31Var.i(13);
                        int i35 = i34 - 7;
                        if (this.m) {
                            i35 = i34 - 9;
                        }
                        cha chaVar2 = this.f441h;
                        long j = this.s;
                        this.j = 4;
                        this.k = 0;
                        this.v = chaVar2;
                        this.w = j;
                        this.t = i35;
                    }
                } else {
                    if (i9 != 4) {
                        g0.e();
                        return;
                    }
                    int iMin3 = Math.min(gl7Var.a(), this.t - this.k);
                    this.v.a(gl7Var, iMin3, 0);
                    int i36 = this.k + iMin3;
                    this.k = i36;
                    if (i36 == this.t) {
                        bxb.m(this.u != C.TIME_UNSET);
                        this.v.c(this.u, 1, this.t, 0, null);
                        this.u += this.w;
                        this.j = 0;
                        this.k = 0;
                        this.l = 256;
                    }
                }
            } else if (gl7Var.a() != 0) {
                b31Var.d[0] = gl7Var.a[gl7Var.b];
                b31Var.q(2);
                int i37 = b31Var.i(4);
                int i38 = this.p;
                if (i38 == -1 || i37 == i38) {
                    if (!this.n) {
                        this.n = true;
                        this.o = this.q;
                        this.p = i37;
                    }
                    this.j = 3;
                    this.k = 0;
                } else {
                    this.n = false;
                    this.j = 0;
                    this.k = 0;
                    this.l = 256;
                }
            }
        }
    }

    @Override // defpackage.r53
    public final void j(fi3 fi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.g = (String) flaVar.f;
        flaVar.e();
        cha chaVarTrack = fi3Var.track(flaVar.e, 1);
        this.f441h = chaVarTrack;
        this.v = chaVarTrack;
        if (!this.a) {
            this.f442i = new yn2();
            return;
        }
        flaVar.d();
        flaVar.e();
        cha chaVarTrack2 = fi3Var.track(flaVar.e, 5);
        this.f442i = chaVarTrack2;
        mx3 mx3Var = new mx3();
        flaVar.e();
        mx3Var.a = (String) flaVar.f;
        mx3Var.l = rk6.p(this.f);
        mx3Var.m = rk6.p(MimeTypes.APPLICATION_ID3);
        dv9.t(mx3Var, chaVarTrack2);
    }

    @Override // defpackage.r53, defpackage.s53
    public final void seek() {
        this.u = C.TIME_UNSET;
        this.n = false;
        this.j = 0;
        this.k = 0;
        this.l = 256;
    }

    @Override // defpackage.r53
    public final void k(boolean z) {
    }
}
