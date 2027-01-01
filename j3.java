package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class j3 implements s53 {
    public final /* synthetic */ int a;
    public final b31 b;
    public final hl7 c;
    public final String d;
    public String e;
    public dha f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3361i;
    public long j;
    public ox3 k;
    public int l;
    public long m;

    public j3(String str, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                byte[] bArr = new byte[16];
                this.b = new b31(bArr, 16, 3, (byte) 0);
                this.c = new hl7(bArr);
                this.g = 0;
                this.f3360h = 0;
                this.f3361i = false;
                this.m = C.TIME_UNSET;
                this.d = str;
                break;
            default:
                byte[] bArr2 = new byte[128];
                this.b = new b31(bArr2, 128, 3, (byte) 0);
                this.c = new hl7(bArr2);
                this.g = 0;
                this.m = C.TIME_UNSET;
                this.d = str;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:181:0x0328  */
    /* JADX WARN: Code duplicated, block: B:203:0x036a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s53
    public final void a(hl7 hl7Var) {
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = this.a;
        String str2 = this.d;
        b31 b31Var = this.b;
        long j = C.TIME_UNSET;
        int i20 = 0;
        int i21 = 1;
        int i22 = 2;
        hl7 hl7Var2 = this.c;
        int i23 = 16;
        switch (i19) {
            case 0:
                jna.i(this.f);
                while (hl7Var.a() > 0) {
                    int i24 = this.g;
                    if (i24 == 0) {
                        while (true) {
                            if (hl7Var.a() <= 0) {
                                j = C.TIME_UNSET;
                                i20 = 0;
                                i21 = 1;
                                i22 = 2;
                                break;
                            }
                            if (this.f3361i) {
                                int iQ = hl7Var.q();
                                if (iQ == 119) {
                                    this.f3361i = false;
                                    this.g = 1;
                                    byte[] bArr = hl7Var2.a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.f3360h = 2;
                                    i21 = 1;
                                    i22 = 2;
                                    i20 = 0;
                                    j = C.TIME_UNSET;
                                    break;
                                }
                                this.f3361i = iQ == 11;
                            } else {
                                this.f3361i = hl7Var.q() == 11;
                            }
                        }
                    } else if (i24 == i21) {
                        byte[] bArr2 = hl7Var2.a;
                        int iMin = Math.min(hl7Var.a(), 128 - this.f3360h);
                        hl7Var.c(bArr2, this.f3360h, iMin);
                        int i25 = this.f3360h + iMin;
                        this.f3360h = i25;
                        if (i25 == 128) {
                            b31Var.q(i20);
                            int[] iArr = lu0.d;
                            int[] iArr2 = lu0.b;
                            int iG = b31Var.g();
                            b31Var.t(40);
                            int i26 = b31Var.i(5) > 10 ? i21 : i20;
                            b31Var.q(iG);
                            if (i26 != 0) {
                                b31Var.t(i23);
                                int i27 = b31Var.i(i22);
                                if (i27 == 0) {
                                    i7 = 0;
                                } else if (i27 != i21) {
                                    i7 = i27 != i22 ? -1 : i22;
                                } else {
                                    i7 = i21;
                                }
                                b31Var.t(3);
                                i5 = (b31Var.i(11) + i21) * i22;
                                int i28 = b31Var.i(i22);
                                if (i28 == 3) {
                                    i6 = lu0.c[b31Var.i(i22)];
                                    i8 = 3;
                                    i9 = 6;
                                } else {
                                    int i29 = b31Var.i(i22);
                                    int i30 = lu0.a[i29];
                                    i6 = iArr2[i28];
                                    i8 = i29;
                                    i9 = i30;
                                }
                                i4 = i9 * 256;
                                int i31 = b31Var.i(3);
                                boolean zH = b31Var.h();
                                i3 = iArr[i31] + (zH ? 1 : 0);
                                b31Var.t(10);
                                if (b31Var.h()) {
                                    b31Var.t(8);
                                }
                                if (i31 == 0) {
                                    b31Var.t(5);
                                    if (b31Var.h()) {
                                        b31Var.t(8);
                                    }
                                }
                                if (i7 == 1 && b31Var.h()) {
                                    b31Var.t(16);
                                }
                                if (b31Var.h()) {
                                    if (i31 > 2) {
                                        b31Var.t(2);
                                    }
                                    if ((i31 & 1) == 0 || i31 <= 2) {
                                        i14 = 6;
                                    } else {
                                        i14 = 6;
                                        b31Var.t(6);
                                    }
                                    if ((i31 & 4) != 0) {
                                        b31Var.t(i14);
                                    }
                                    if (zH && b31Var.h()) {
                                        b31Var.t(5);
                                    }
                                    if (i7 != 0) {
                                        i10 = i8;
                                    } else {
                                        if (b31Var.h()) {
                                            i15 = 6;
                                            b31Var.t(6);
                                        } else {
                                            i15 = 6;
                                        }
                                        if (i31 == 0 && b31Var.h()) {
                                            b31Var.t(i15);
                                        }
                                        if (b31Var.h()) {
                                            b31Var.t(i15);
                                        }
                                        int i32 = b31Var.i(2);
                                        if (i32 == 1) {
                                            b31Var.t(5);
                                            i17 = 2;
                                        } else {
                                            if (i32 == 2) {
                                                b31Var.t(12);
                                            } else if (i32 == 3) {
                                                int i33 = b31Var.i(5);
                                                if (b31Var.h()) {
                                                    b31Var.t(5);
                                                    if (b31Var.h()) {
                                                        i18 = 4;
                                                        b31Var.t(4);
                                                    } else {
                                                        i18 = 4;
                                                    }
                                                    if (b31Var.h()) {
                                                        b31Var.t(i18);
                                                    }
                                                    if (b31Var.h()) {
                                                        b31Var.t(i18);
                                                    }
                                                    if (b31Var.h()) {
                                                        b31Var.t(i18);
                                                    }
                                                    if (b31Var.h()) {
                                                        b31Var.t(i18);
                                                    }
                                                    if (b31Var.h()) {
                                                        b31Var.t(i18);
                                                    }
                                                    if (b31Var.h()) {
                                                        b31Var.t(i18);
                                                    }
                                                    if (b31Var.h()) {
                                                        if (b31Var.h()) {
                                                            b31Var.t(i18);
                                                        }
                                                        if (b31Var.h()) {
                                                            b31Var.t(i18);
                                                        }
                                                    }
                                                }
                                                if (b31Var.h()) {
                                                    b31Var.t(5);
                                                    if (b31Var.h()) {
                                                        b31Var.t(7);
                                                        if (b31Var.h()) {
                                                            i16 = 8;
                                                            b31Var.t(8);
                                                        } else {
                                                            i16 = 8;
                                                        }
                                                    } else {
                                                        i16 = 8;
                                                    }
                                                } else {
                                                    i16 = 8;
                                                }
                                                i17 = 2;
                                                b31Var.t((i33 + 2) * i16);
                                                b31Var.c();
                                            }
                                            i17 = 2;
                                        }
                                        if (i31 < i17) {
                                            if (b31Var.h()) {
                                                b31Var.t(14);
                                            }
                                            if (i31 == 0 && b31Var.h()) {
                                                b31Var.t(14);
                                            }
                                        }
                                        if (b31Var.h()) {
                                            i10 = i8;
                                            if (i10 == 0) {
                                                b31Var.t(5);
                                            } else {
                                                for (int i34 = 0; i34 < i9; i34++) {
                                                    if (b31Var.h()) {
                                                        b31Var.t(5);
                                                    }
                                                }
                                            }
                                        } else {
                                            i10 = i8;
                                        }
                                    }
                                } else {
                                    i10 = i8;
                                }
                                if (b31Var.h()) {
                                    b31Var.t(5);
                                    if (i31 == 2) {
                                        b31Var.t(4);
                                    }
                                    if (i31 >= 6) {
                                        b31Var.t(2);
                                    }
                                    if (b31Var.h()) {
                                        i13 = 8;
                                        b31Var.t(8);
                                    } else {
                                        i13 = 8;
                                    }
                                    if (i31 == 0 && b31Var.h()) {
                                        b31Var.t(i13);
                                    }
                                    i11 = 3;
                                    if (i28 < 3) {
                                        b31Var.s();
                                    }
                                } else {
                                    i11 = 3;
                                }
                                if (i7 == 0 && i10 != i11) {
                                    b31Var.s();
                                }
                                if (i7 == 2 && (i10 == i11 || b31Var.h())) {
                                    i12 = 6;
                                    b31Var.t(6);
                                } else {
                                    i12 = 6;
                                }
                                str = (b31Var.h() && b31Var.i(i12) == 1 && b31Var.i(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
                            } else {
                                b31Var.t(32);
                                int i35 = b31Var.i(2);
                                str = i35 == 3 ? null : MimeTypes.AUDIO_AC3;
                                int iC = lu0.C(i35, b31Var.i(6));
                                b31Var.t(8);
                                int i36 = b31Var.i(3);
                                if ((i36 & 1) == 0 || i36 == 1) {
                                    i2 = 2;
                                } else {
                                    i2 = 2;
                                    b31Var.t(2);
                                }
                                if ((i36 & 4) != 0) {
                                    b31Var.t(i2);
                                }
                                if (i36 == i2) {
                                    b31Var.t(i2);
                                }
                                int i37 = i35 < 3 ? iArr2[i35] : -1;
                                i3 = iArr[i36] + (b31Var.h() ? 1 : 0);
                                i4 = 1536;
                                i5 = iC;
                                i6 = i37;
                            }
                            ox3 ox3Var = this.k;
                            if (ox3Var == null || i3 != ox3Var.y || i6 != ox3Var.z || !iya.a(str, ox3Var.l)) {
                                nx3 nx3Var = new nx3();
                                nx3Var.a = this.e;
                                nx3Var.k = str;
                                nx3Var.x = i3;
                                nx3Var.y = i6;
                                nx3Var.c = str2;
                                ox3 ox3Var2 = new ox3(nx3Var);
                                this.k = ox3Var2;
                                this.f.b(ox3Var2);
                            }
                            this.l = i5;
                            this.j = (((long) i4) * 1000000) / ((long) this.k.z);
                            hl7Var2.A(0);
                            this.f.d(128, hl7Var2);
                            this.g = 2;
                            i22 = 2;
                            j = C.TIME_UNSET;
                            i20 = 0;
                            i21 = 1;
                        }
                    } else if (i24 == i22) {
                        int iMin2 = Math.min(hl7Var.a(), this.l - this.f3360h);
                        this.f.d(iMin2, hl7Var);
                        int i38 = this.f3360h + iMin2;
                        this.f3360h = i38;
                        int i39 = this.l;
                        if (i38 == i39) {
                            long j2 = this.m;
                            if (j2 != j) {
                                this.f.c(j2, 1, i39, 0, null);
                                this.m += this.j;
                            }
                            this.g = i20;
                        }
                    }
                    i23 = 16;
                }
                break;
            default:
                jna.i(this.f);
                while (hl7Var.a() > 0) {
                    int i40 = this.g;
                    if (i40 == 0) {
                        while (hl7Var.a() > 0) {
                            if (this.f3361i) {
                                int iQ2 = hl7Var.q();
                                this.f3361i = iQ2 == 172;
                                if (iQ2 == 64 || iQ2 == 65) {
                                    Object[] objArr = iQ2 == 65;
                                    this.g = 1;
                                    byte[] bArr3 = hl7Var2.a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr == true ? 65 : 64);
                                    this.f3360h = 2;
                                    break;
                                }
                            } else {
                                this.f3361i = hl7Var.q() == 172;
                            }
                        }
                    } else if (i40 == 1) {
                        byte[] bArr4 = hl7Var2.a;
                        int iMin3 = Math.min(hl7Var.a(), 16 - this.f3360h);
                        hl7Var.c(bArr4, this.f3360h, iMin3);
                        int i41 = this.f3360h + iMin3;
                        this.f3360h = i41;
                        if (i41 == 16) {
                            b31Var.q(0);
                            n3 n3VarN = d12.N(b31Var);
                            int i42 = n3VarN.b;
                            ox3 ox3Var3 = this.k;
                            if (ox3Var3 == null || 2 != ox3Var3.y || i42 != ox3Var3.z || !"audio/ac4".equals(ox3Var3.l)) {
                                nx3 nx3Var2 = new nx3();
                                nx3Var2.a = this.e;
                                nx3Var2.k = "audio/ac4";
                                nx3Var2.x = 2;
                                nx3Var2.y = i42;
                                nx3Var2.c = str2;
                                ox3 ox3Var4 = new ox3(nx3Var2);
                                this.k = ox3Var4;
                                this.f.b(ox3Var4);
                            }
                            this.l = n3VarN.c;
                            this.j = (((long) n3VarN.d) * 1000000) / ((long) this.k.z);
                            hl7Var2.A(0);
                            this.f.d(16, hl7Var2);
                            this.g = 2;
                        }
                    } else if (i40 == 2) {
                        int iMin4 = Math.min(hl7Var.a(), this.l - this.f3360h);
                        this.f.d(iMin4, hl7Var);
                        int i43 = this.f3360h + iMin4;
                        this.f3360h = i43;
                        int i44 = this.l;
                        if (i43 == i44) {
                            long j3 = this.m;
                            if (j3 != C.TIME_UNSET) {
                                this.f.c(j3, 1, i44, 0, null);
                                this.m += this.j;
                            }
                            this.g = 0;
                        }
                    }
                }
                break;
        }
    }

    @Override // defpackage.s53
    public final void b(int i2, long j) {
        switch (this.a) {
            case 0:
                if (j != C.TIME_UNSET) {
                    this.m = j;
                }
                break;
            default:
                if (j != C.TIME_UNSET) {
                    this.m = j;
                }
                break;
        }
    }

    @Override // defpackage.s53
    public final void c(gi3 gi3Var, fla flaVar) {
        switch (this.a) {
            case 0:
                flaVar.d();
                flaVar.e();
                this.e = (String) flaVar.f;
                flaVar.e();
                this.f = gi3Var.mo564track(flaVar.e, 1);
                break;
            default:
                flaVar.d();
                flaVar.e();
                this.e = (String) flaVar.f;
                flaVar.e();
                this.f = gi3Var.mo564track(flaVar.e, 1);
                break;
        }
    }

    @Override // defpackage.s53
    public final void packetFinished() {
        int i2 = this.a;
    }

    @Override // defpackage.s53
    public final void seek() {
        switch (this.a) {
            case 0:
                this.g = 0;
                this.f3360h = 0;
                this.f3361i = false;
                this.m = C.TIME_UNSET;
                break;
            default:
                this.g = 0;
                this.f3360h = 0;
                this.f3361i = false;
                this.m = C.TIME_UNSET;
                break;
        }
    }

    private final void d() {
    }

    private final void e() {
    }
}
