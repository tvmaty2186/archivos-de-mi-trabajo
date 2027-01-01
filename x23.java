package defpackage;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class x23 implements s53 {
    public final String b;
    public String c;
    public dha d;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ox3 f4539i;
    public int j;
    public final hl7 a = new hl7(new byte[18]);
    public int e = 0;
    public long k = C.TIME_UNSET;

    public x23(String str) {
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0240  */
    /* JADX WARN: Code duplicated, block: B:70:0x0248  */
    /* JADX WARN: Code duplicated, block: B:72:0x024b  */
    /* JADX WARN: Code duplicated, block: B:74:0x024f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0265  */
    /* JADX WARN: Code duplicated, block: B:78:0x0276  */
    /* JADX WARN: Code duplicated, block: B:79:0x0282  */
    @Override // defpackage.s53
    public final void a(hl7 hl7Var) {
        int i2;
        int i3;
        int i4;
        byte b;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b2;
        int i9;
        byte b3;
        int i10;
        b31 b31Var;
        byte[] bArr;
        jna.i(this.d);
        while (hl7Var.a() > 0) {
            int i11 = this.e;
            char c = 3;
            int i12 = 8;
            int i13 = 2;
            hl7 hl7Var2 = this.a;
            int i14 = 0;
            if (i11 == 0) {
                while (hl7Var.a() > 0) {
                    int i15 = this.g << 8;
                    this.g = i15;
                    int iQ = i15 | hl7Var.q();
                    this.g = iQ;
                    if (iQ == 2147385345 || iQ == -25230976 || iQ == 536864768 || iQ == -14745368) {
                        byte[] bArr2 = hl7Var2.a;
                        bArr2[0] = (byte) ((iQ >> 24) & 255);
                        bArr2[1] = (byte) ((iQ >> 16) & 255);
                        bArr2[2] = (byte) ((iQ >> 8) & 255);
                        bArr2[3] = (byte) (iQ & 255);
                        this.f = 4;
                        this.g = 0;
                        this.e = 1;
                        break;
                    }
                }
            } else if (i11 == 1) {
                byte[] bArr3 = hl7Var2.a;
                int iMin = Math.min(hl7Var.a(), 18 - this.f);
                hl7Var.c(bArr3, this.f, iMin);
                int i16 = this.f + iMin;
                this.f = i16;
                if (i16 == 18) {
                    byte[] bArr4 = hl7Var2.a;
                    if (this.f4539i == null) {
                        String str = this.c;
                        if (bArr4[0] == 127) {
                            b31Var = new b31(bArr4, bArr4.length, 3, (byte) 0);
                            i2 = 8;
                            i10 = 2;
                            i3 = 0;
                        } else {
                            byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length);
                            byte b4 = bArrCopyOf[0];
                            if (b4 == -2 || b4 == -1) {
                                for (int i17 = 0; i17 < bArrCopyOf.length - 1; i17 += 2) {
                                    byte b5 = bArrCopyOf[i17];
                                    int i18 = i17 + 1;
                                    bArrCopyOf[i17] = bArrCopyOf[i18];
                                    bArrCopyOf[i18] = b5;
                                }
                            }
                            b31 b31Var2 = new b31(bArrCopyOf, bArrCopyOf.length, 3, (byte) 0);
                            if (bArrCopyOf[0] == 31) {
                                b31 b31Var3 = new b31(bArrCopyOf, bArrCopyOf.length, 3, (byte) 0);
                                while (true) {
                                    char c2 = c;
                                    if (b31Var3.b() < 16) {
                                        break;
                                    }
                                    b31Var3.t(i13);
                                    int i19 = b31Var3.i(14) & 16383;
                                    int iMin2 = Math.min(8 - b31Var2.c, 14);
                                    int i20 = i14;
                                    int i21 = b31Var2.c;
                                    int i22 = (8 - i21) - iMin2;
                                    byte[] bArr5 = b31Var2.d;
                                    int i23 = i13;
                                    int i24 = b31Var2.b;
                                    byte b6 = (byte) (bArr5[i24] & ((65280 >> i21) | ((1 << i22) - 1)));
                                    bArr5[i24] = b6;
                                    int i25 = 14 - iMin2;
                                    bArr5[i24] = (byte) (b6 | ((i19 >>> i25) << i22));
                                    int i26 = i24 + 1;
                                    while (true) {
                                        bArr = b31Var2.d;
                                        if (i25 > i12) {
                                            bArr[i26] = (byte) (i19 >>> (i25 - 8));
                                            i25 -= 8;
                                            i26++;
                                            i12 = i12;
                                        }
                                    }
                                    int i27 = i12;
                                    int i28 = 8 - i25;
                                    byte b7 = (byte) (bArr[i26] & ((1 << i28) - 1));
                                    bArr[i26] = b7;
                                    bArr[i26] = (byte) (((i19 & ((1 << i25) - 1)) << i28) | b7);
                                    b31Var2.t(14);
                                    b31Var2.a();
                                    c = c2;
                                    i14 = i20;
                                    i13 = i23;
                                    i12 = i27;
                                }
                            }
                            i2 = i12;
                            i10 = i13;
                            i3 = i14;
                            b31Var2.p(bArrCopyOf, bArrCopyOf.length);
                            b31Var = b31Var2;
                        }
                        b31Var.t(60);
                        int i29 = f6c.b[b31Var.i(6)];
                        int i30 = f6c.c[b31Var.i(4)];
                        int i31 = b31Var.i(5);
                        int i32 = i31 >= 29 ? -1 : (f6c.d[i31] * 1000) / 2;
                        b31Var.t(10);
                        int i33 = i29 + (b31Var.i(i10) > 0 ? 1 : i3);
                        nx3 nx3Var = new nx3();
                        nx3Var.a = str;
                        nx3Var.k = MimeTypes.AUDIO_DTS;
                        nx3Var.f = i32;
                        nx3Var.x = i33;
                        nx3Var.y = i30;
                        nx3Var.n = null;
                        nx3Var.c = this.b;
                        ox3 ox3Var = new ox3(nx3Var);
                        this.f4539i = ox3Var;
                        this.d.b(ox3Var);
                    } else {
                        i2 = 8;
                        i3 = 0;
                    }
                    byte b8 = bArr4[i3];
                    if (b8 != -2) {
                        if (b8 == -1) {
                            i9 = ((bArr4[7] & 3) << 12) | ((bArr4[6] & 255) << 4);
                            b3 = bArr4[9];
                        } else if (b8 != 31) {
                            i4 = ((bArr4[5] & 3) << 12) | ((bArr4[6] & 255) << 4);
                            b = bArr4[7];
                        } else {
                            i9 = ((bArr4[6] & 3) << 12) | ((bArr4[7] & 255) << 4);
                            b3 = bArr4[i2];
                        }
                        i6 = (i9 | ((b3 & 60) >> 2)) + 1;
                        i5 = 1;
                        if (i5 != 0) {
                            i6 = (i6 * 16) / 14;
                        }
                        this.j = i6;
                        if (b8 != -2) {
                            if (b8 != -1) {
                                i7 = (bArr4[4] & 7) << 4;
                                b2 = bArr4[7];
                            } else if (b8 != 31) {
                                i7 = (bArr4[4] & 1) << 6;
                                i8 = bArr4[5] & 252;
                            } else {
                                i7 = (bArr4[5] & 7) << 4;
                                b2 = bArr4[6];
                            }
                            i8 = b2 & 60;
                        } else {
                            i7 = (bArr4[5] & 1) << 6;
                            i8 = bArr4[4] & 252;
                        }
                        this.f4538h = (int) ((((long) ((((i8 >> 2) | i7) + 1) * 32)) * 1000000) / ((long) this.f4539i.z));
                        hl7Var2.A(i3);
                        this.d.d(18, hl7Var2);
                        this.e = 2;
                    } else {
                        i4 = ((bArr4[4] & 3) << 12) | ((bArr4[7] & 255) << 4);
                        b = bArr4[6];
                    }
                    i6 = (i4 | ((b & 240) >> 4)) + 1;
                    i5 = i3;
                    if (i5 != 0) {
                        i6 = (i6 * 16) / 14;
                    }
                    this.j = i6;
                    if (b8 != -2) {
                        if (b8 != -1) {
                            i7 = (bArr4[4] & 7) << 4;
                            b2 = bArr4[7];
                        } else if (b8 != 31) {
                            i7 = (bArr4[4] & 1) << 6;
                            i8 = bArr4[5] & 252;
                        } else {
                            i7 = (bArr4[5] & 7) << 4;
                            b2 = bArr4[6];
                        }
                        i8 = b2 & 60;
                    } else {
                        i7 = (bArr4[5] & 1) << 6;
                        i8 = bArr4[4] & 252;
                    }
                    this.f4538h = (int) ((((long) ((((i8 >> 2) | i7) + 1) * 32)) * 1000000) / ((long) this.f4539i.z));
                    hl7Var2.A(i3);
                    this.d.d(18, hl7Var2);
                    this.e = 2;
                }
            } else {
                if (i11 != 2) {
                    g0.e();
                    return;
                }
                int iMin3 = Math.min(hl7Var.a(), this.j - this.f);
                this.d.d(iMin3, hl7Var);
                int i34 = this.f + iMin3;
                this.f = i34;
                int i35 = this.j;
                if (i34 == i35) {
                    long j = this.k;
                    if (j != C.TIME_UNSET) {
                        this.d.c(j, 1, i35, 0, null);
                        this.k += this.f4538h;
                    }
                    this.e = 0;
                }
            }
        }
    }

    @Override // defpackage.s53
    public final void b(int i2, long j) {
        if (j != C.TIME_UNSET) {
            this.k = j;
        }
    }

    @Override // defpackage.s53
    public final void c(gi3 gi3Var, fla flaVar) {
        flaVar.d();
        flaVar.e();
        this.c = (String) flaVar.f;
        flaVar.e();
        this.d = gi3Var.mo564track(flaVar.e, 1);
    }

    @Override // defpackage.s53
    public final void seek() {
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.k = C.TIME_UNSET;
    }

    @Override // defpackage.s53
    public final void packetFinished() {
    }
}
