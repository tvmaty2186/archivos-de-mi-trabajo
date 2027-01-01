package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.g0;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class mo6 implements bi3, m99 {
    public ko6[] A;
    public long[][] B;
    public int C;
    public long D;
    public int E;
    public tn6 F;
    public final x1a a;
    public final int b;
    public final gl7 c;
    public final gl7 d;
    public final gl7 e;
    public final gl7 f;
    public final ArrayDeque g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y99 f3661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f3662i;
    public ImmutableList j = ImmutableList.of();
    public int k;
    public int l;
    public long m;
    public int n;
    public gl7 o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public long w;
    public boolean x;
    public long y;
    public fi3 z;

    public mo6(x1a x1aVar, int i2) {
        this.a = x1aVar;
        this.b = i2;
        this.k = (i2 & 4) != 0 ? 3 : 0;
        this.f3661h = new y99();
        this.f3662i = new ArrayList();
        this.f = new gl7(16);
        this.g = new ArrayDeque();
        this.c = new gl7(ofa.b);
        this.d = new gl7(6);
        this.e = new gl7();
        this.p = -1;
        this.z = fi3.b9;
        this.A = new ko6[0];
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        if ((this.b & 16) == 0) {
            fi3Var = new h20(fi3Var, this.a);
        }
        this.z = fi3Var;
    }

    @Override // defpackage.bi3
    public final ImmutableList c() {
        return this.j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:261:0x051e  */
    /* JADX WARN: Code duplicated, block: B:262:0x052b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        char c;
        int i2;
        int i3;
        int i4;
        int i5;
        int iE;
        int i6;
        int i7;
        char c2;
        boolean z;
        int i8;
        boolean z2;
        io6 io6Var;
        while (true) {
            int i9 = this.k;
            ArrayDeque arrayDeque = this.g;
            int i10 = this.b;
            gl7 gl7Var = this.e;
            int i11 = 4;
            int i12 = 0;
            int i13 = 2;
            if (i9 == 0) {
                int i14 = this.n;
                gl7 gl7Var2 = this.f;
                if (i14 == 0) {
                    if (!di3Var.readFully(gl7Var2.a, 0, 8, true)) {
                        if (this.E != 2 || (i10 & 2) == 0) {
                            return -1;
                        }
                        cha chaVarTrack = this.z.track(0, 4);
                        tn6 tn6Var = this.F;
                        uj6 uj6Var = tn6Var == null ? null : new uj6(tn6Var);
                        mx3 mx3Var = new mx3();
                        mx3Var.k = uj6Var;
                        dv9.t(mx3Var, chaVarTrack);
                        this.z.endTracks();
                        this.z.f(new na0(C.TIME_UNSET));
                        return -1;
                    }
                    this.n = 8;
                    gl7Var2.F(0);
                    this.m = gl7Var2.v();
                    this.l = gl7Var2.g();
                }
                long j = this.m;
                if (j == 1) {
                    di3Var.readFully(gl7Var2.a, 8, 8);
                    this.n += 8;
                    this.m = gl7Var2.y();
                } else if (j == 0) {
                    long length = di3Var.getLength();
                    if (length == -1 && (io6Var = (io6) arrayDeque.peek()) != null) {
                        length = io6Var.c;
                    }
                    if (length != -1) {
                        this.m = (length - di3Var.getPosition()) + ((long) this.n);
                    }
                }
                long j2 = this.m;
                int i15 = this.n;
                if (j2 < i15) {
                    throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                }
                int i16 = this.l;
                if (i16 == 1836019574 || i16 == 1953653099 || i16 == 1835297121 || i16 == 1835626086 || i16 == 1937007212 || i16 == 1701082227 || i16 == 1835365473 || i16 == 1635284069) {
                    long position = di3Var.getPosition();
                    long j3 = this.m;
                    long j4 = this.n;
                    long j5 = (position + j3) - j4;
                    if (j3 != j4 && this.l == 1835365473) {
                        gl7Var.C(8);
                        di3Var.peekFully(gl7Var.a, 0, 8);
                        byte[] bArr = or0.a;
                        int i17 = gl7Var.b;
                        gl7Var.G(4);
                        if (gl7Var.g() != 1751411826) {
                            i17 += 4;
                        }
                        gl7Var.F(i17);
                        di3Var.skipFully(gl7Var.b);
                        di3Var.resetPeekPosition();
                    }
                    arrayDeque.push(new io6(this.l, j5));
                    if (this.m == this.n) {
                        g(j5);
                    } else {
                        this.k = 0;
                        this.n = 0;
                    }
                } else if (i16 == 1835296868 || i16 == 1836476516 || i16 == 1751411826 || i16 == 1937011556 || i16 == 1937011827 || i16 == 1937011571 || i16 == 1668576371 || i16 == 1701606260 || i16 == 1937011555 || i16 == 1937011578 || i16 == 1937013298 || i16 == 1937007471 || i16 == 1668232756 || i16 == 1953196132 || i16 == 1718909296 || i16 == 1969517665 || i16 == 1801812339 || i16 == 1768715124) {
                    bxb.m(i15 == 8);
                    bxb.m(this.m <= 2147483647L);
                    gl7 gl7Var3 = new gl7((int) this.m);
                    System.arraycopy(gl7Var2.a, 0, gl7Var3.a, 0, 8);
                    this.o = gl7Var3;
                    this.k = 1;
                } else {
                    long position2 = di3Var.getPosition();
                    long j6 = this.n;
                    long j7 = position2 - j6;
                    if (this.l == 1836086884) {
                        this.F = new tn6(0L, j7, C.TIME_UNSET, j7 + j6, this.m - j6);
                    }
                    this.o = null;
                    this.k = 1;
                }
            } else {
                if (i9 != 1) {
                    if (i9 == 2) {
                        long position3 = di3Var.getPosition();
                        if (this.p == -1) {
                            int i18 = 0;
                            int i19 = -1;
                            int i20 = -1;
                            boolean z3 = true;
                            boolean z4 = true;
                            long j8 = Long.MAX_VALUE;
                            long j9 = Long.MAX_VALUE;
                            long j10 = Long.MAX_VALUE;
                            while (true) {
                                ko6[] ko6VarArr = this.A;
                                if (i18 >= ko6VarArr.length) {
                                    break;
                                }
                                ko6 ko6Var = ko6VarArr[i18];
                                int i21 = ko6Var.e;
                                eha ehaVar = ko6Var.b;
                                if (i21 != ehaVar.b) {
                                    long j11 = ehaVar.c[i21];
                                    long[][] jArr = this.B;
                                    int i22 = jya.a;
                                    long j12 = jArr[i18][i21];
                                    long j13 = j11 - position3;
                                    boolean z5 = j13 < 0 || j13 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                    if ((!z5 && z4) || (z5 == z4 && j13 < j10)) {
                                        i20 = i18;
                                        z4 = z5;
                                        j10 = j13;
                                        j9 = j12;
                                    }
                                    if (j12 < j8) {
                                        i19 = i18;
                                        z3 = z5;
                                        j8 = j12;
                                    }
                                }
                                i18++;
                            }
                            if (j8 == Long.MAX_VALUE || !z3 || j9 < j8 + 10485760) {
                                i19 = i20;
                            }
                            this.p = i19;
                            if (i19 == -1) {
                                return -1;
                            }
                        }
                        ko6 ko6Var2 = this.A[this.p];
                        cha chaVar = ko6Var2.c;
                        eha ehaVar2 = ko6Var2.b;
                        oga ogaVar = ko6Var2.a;
                        int i23 = ko6Var2.e;
                        long[] jArr2 = ehaVar2.c;
                        int[] iArr = ehaVar2.d;
                        long j14 = jArr2[i23] + this.y;
                        int i24 = iArr[i23];
                        zka zkaVar = ko6Var2.d;
                        long j15 = (j14 - position3) + ((long) this.q);
                        if (j15 < 0 || j15 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                            sp3Var.b = j14;
                            return 1;
                        }
                        int i25 = ogaVar.f3809h;
                        int i26 = ogaVar.k;
                        b bVar = ogaVar.g;
                        if (i25 == 1) {
                            j15 += 8;
                            i24 -= 8;
                        }
                        int i27 = i24;
                        di3Var.skipFully((int) j15);
                        String str = bVar.n;
                        String str2 = bVar.n;
                        if (!Objects.equals(str, "video/avc") ? !Objects.equals(str2, "video/hevc") || (i10 & 128) == 0 : (i10 & 32) == 0) {
                            c = 1;
                            this.t = true;
                        } else {
                            c = 1;
                        }
                        if (i26 != 0) {
                            gl7 gl7Var4 = this.d;
                            byte[] bArr2 = gl7Var4.a;
                            bArr2[0] = 0;
                            bArr2[c] = 0;
                            bArr2[2] = 0;
                            int i28 = 4 - i26;
                            int i29 = i27 + i28;
                            while (true) {
                                if (this.r >= i29) {
                                    i2 = i29;
                                    break;
                                }
                                int i30 = this.s;
                                if (i30 == 0) {
                                    if (this.t || ofa.E(bVar) + i26 > iArr[i23] - this.q) {
                                        i5 = i26;
                                        iE = 0;
                                    } else {
                                        iE = ofa.E(bVar);
                                        i5 = i26 + iE;
                                    }
                                    di3Var.readFully(bArr2, i28, i5);
                                    i3 = i29;
                                    this.q += i5;
                                    gl7Var4.F(0);
                                    int iG = gl7Var4.g();
                                    if (iG < 0) {
                                        throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                                    }
                                    this.s = iG - iE;
                                    gl7 gl7Var5 = this.c;
                                    gl7Var5.F(0);
                                    i4 = i28;
                                    chaVar.a(gl7Var5, 4, 0);
                                    this.r += 4;
                                    if (iE > 0) {
                                        chaVar.a(gl7Var4, iE, 0);
                                        int i31 = iE;
                                        this.r += i31;
                                        if (ofa.z(bArr2, i31, bVar)) {
                                            this.t = true;
                                        }
                                    }
                                } else {
                                    i3 = i29;
                                    i4 = i28;
                                    int iB = chaVar.b(di3Var, i30, false);
                                    this.q += iB;
                                    this.r += iB;
                                    this.s -= iB;
                                }
                                i29 = i3;
                                i28 = i4;
                            }
                        } else {
                            if ("audio/ac4".equals(str2)) {
                                if (this.r == 0) {
                                    ju1.v(i27, gl7Var);
                                    chaVar.a(gl7Var, 7, 0);
                                    this.r += 7;
                                }
                                i27 += 7;
                            } else if (zkaVar != null) {
                                zkaVar.e(di3Var);
                            }
                            while (true) {
                                int i32 = this.r;
                                if (i32 >= i27) {
                                    break;
                                }
                                int iB2 = chaVar.b(di3Var, i27 - i32, false);
                                this.q += iB2;
                                this.r += iB2;
                                this.s -= iB2;
                            }
                            i2 = i27;
                        }
                        long j16 = ehaVar2.f[i23];
                        int i33 = ehaVar2.g[i23];
                        if (!this.t) {
                            i33 |= 67108864;
                        }
                        int i34 = i33;
                        if (zkaVar != null) {
                            zkaVar.c(chaVar, j16, i34, i2, 0, null);
                            if (i23 + 1 == ehaVar2.b) {
                                zkaVar.a(chaVar, null);
                            }
                        } else {
                            chaVar.c(j16, i34, i2, 0, null);
                        }
                        ko6Var2.e++;
                        this.p = -1;
                        this.q = 0;
                        this.r = 0;
                        this.s = 0;
                        this.t = false;
                        return 0;
                    }
                    if (i9 != 3) {
                        g0.e();
                        return 0;
                    }
                    y99 y99Var = this.f3661h;
                    ArrayList arrayList = y99Var.a;
                    int i35 = y99Var.b;
                    if (i35 != 0) {
                        if (i35 != 1) {
                            short s = 2817;
                            int i36 = 8;
                            short s2 = 2192;
                            if (i35 == 2) {
                                long length2 = di3Var.getLength();
                                int i37 = y99Var.c - 20;
                                gl7 gl7Var6 = new gl7(i37);
                                di3Var.readFully(gl7Var6.a, 0, i37);
                                int i38 = 0;
                                while (i38 < i37 / 12) {
                                    gl7Var6.G(i13);
                                    byte[] bArr3 = gl7Var6.a;
                                    int i39 = gl7Var6.b;
                                    int i40 = i13;
                                    int i41 = i39 + 1;
                                    gl7Var6.b = i41;
                                    int i42 = bArr3[i39] & 255;
                                    gl7Var6.b = i39 + 2;
                                    short s3 = (short) (i42 | ((bArr3[i41] & 255) << 8));
                                    if (s3 != s2 && s3 != 2816 && s3 != s) {
                                        if (s3 != 2819 && s3 != 2820) {
                                            gl7Var6.G(i36);
                                        }
                                        i38++;
                                        i37 = i37;
                                        i13 = i40;
                                        s2 = 2192;
                                        s = 2817;
                                        i36 = 8;
                                    }
                                    arrayList.add(new w99((length2 - ((long) y99Var.c)) - ((long) gl7Var6.i()), gl7Var6.i()));
                                    i38++;
                                    i37 = i37;
                                    i13 = i40;
                                    s2 = 2192;
                                    s = 2817;
                                    i36 = 8;
                                }
                                if (arrayList.isEmpty()) {
                                    sp3Var.b = 0L;
                                } else {
                                    y99Var.b = 3;
                                    sp3Var.b = ((w99) arrayList.get(0)).a;
                                }
                            } else {
                                if (i35 != 3) {
                                    g0.e();
                                    return 0;
                                }
                                long position4 = di3Var.getPosition();
                                int length3 = (int) ((di3Var.getLength() - di3Var.getPosition()) - ((long) y99Var.c));
                                gl7 gl7Var7 = new gl7(length3);
                                di3Var.readFully(gl7Var7.a, 0, length3);
                                int i43 = 0;
                                while (true) {
                                    if (i43 >= arrayList.size()) {
                                        sp3Var.b = 0L;
                                        break;
                                    }
                                    w99 w99Var = (w99) arrayList.get(i43);
                                    int i44 = i12;
                                    gl7Var7.F((int) (w99Var.a - position4));
                                    gl7Var7.G(i11);
                                    int i45 = gl7Var7.i();
                                    Charset charset = StandardCharsets.UTF_8;
                                    int i46 = i44;
                                    String strR = gl7Var7.r(i45, charset);
                                    switch (strR.hashCode()) {
                                        case -1711564334:
                                            if (!strR.equals("SlowMotion_Data")) {
                                                i7 = -1;
                                            } else {
                                                i7 = i46;
                                            }
                                            break;
                                        case -1332107749:
                                            if (!strR.equals("Super_SlowMotion_Edit_Data")) {
                                                i7 = -1;
                                            } else {
                                                i7 = 1;
                                            }
                                            break;
                                        case -1251387154:
                                            if (!strR.equals("Super_SlowMotion_Data")) {
                                                i7 = -1;
                                            } else {
                                                i7 = 2;
                                            }
                                            break;
                                        case -830665521:
                                            if (!strR.equals("Super_SlowMotion_Deflickering_On")) {
                                                i7 = -1;
                                            } else {
                                                i7 = 3;
                                            }
                                            break;
                                        case 1760745220:
                                            if (!strR.equals("Super_SlowMotion_BGM")) {
                                                i7 = -1;
                                            } else {
                                                i7 = 4;
                                            }
                                            break;
                                        default:
                                            i7 = -1;
                                            break;
                                    }
                                    switch (i7) {
                                        case 0:
                                            c2 = 2192;
                                            break;
                                        case 1:
                                            c2 = 2819;
                                            break;
                                        case 2:
                                            c2 = 2816;
                                            break;
                                        case 3:
                                            c2 = 2820;
                                            break;
                                        case 4:
                                            c2 = 2817;
                                            break;
                                        default:
                                            throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                    }
                                    int i47 = w99Var.b - (i45 + 8);
                                    if (c2 == 2192) {
                                        ArrayList arrayList2 = new ArrayList();
                                        List listR = y99.e.r(gl7Var7.r(i47, charset));
                                        int i48 = i46;
                                        while (i48 < listR.size()) {
                                            List listR2 = y99.d.r((CharSequence) listR.get(i48));
                                            if (listR2.size() != 3) {
                                                throw ParserException.createForMalformedContainer(null, null);
                                            }
                                            try {
                                                arrayList2.add(new pn9(Long.parseLong((String) listR2.get(i46)), Long.parseLong((String) listR2.get(1)), 1 << (Integer.parseInt((String) listR2.get(2)) - 1)));
                                                i48++;
                                                i46 = 0;
                                            } catch (NumberFormatException e) {
                                                throw ParserException.createForMalformedContainer(null, e);
                                            }
                                        }
                                        this.f3662i.add(new qn9(arrayList2));
                                    } else if (c2 != 2816 && c2 != 2817 && c2 != 2819 && c2 != 2820) {
                                        g0.e();
                                        return i46;
                                    }
                                    i43++;
                                    i12 = 0;
                                    i11 = 4;
                                }
                            }
                        } else {
                            gl7 gl7Var8 = new gl7(8);
                            di3Var.readFully(gl7Var8.a, 0, 8);
                            y99Var.c = gl7Var8.i() + 8;
                            if (gl7Var8.g() != 1397048916) {
                                sp3Var.b = 0L;
                            } else {
                                sp3Var.b = di3Var.getPosition() - ((long) (y99Var.c - 12));
                                y99Var.b = 2;
                            }
                        }
                        i6 = 1;
                    } else {
                        long length4 = di3Var.getLength();
                        sp3Var.b = (length4 == -1 || length4 < 8) ? 0L : length4 - 8;
                        i6 = 1;
                        y99Var.b = 1;
                    }
                    if (sp3Var.b != 0) {
                        return i6;
                    }
                    this.k = 0;
                    this.n = 0;
                    return i6;
                }
                long j17 = this.m - ((long) this.n);
                long position5 = di3Var.getPosition() + j17;
                gl7 gl7Var9 = this.o;
                if (gl7Var9 != null) {
                    di3Var.readFully(gl7Var9.a, this.n, (int) j17);
                    if (this.l == 1718909296) {
                        this.u = true;
                        gl7Var9.F(8);
                        int iG2 = gl7Var9.g();
                        int i49 = iG2 != 1751476579 ? iG2 != 1903435808 ? 0 : 1 : 2;
                        if (i49 == 0) {
                            gl7Var9.G(4);
                            do {
                                if (gl7Var9.a() <= 0) {
                                    i49 = 0;
                                    break;
                                }
                                int iG3 = gl7Var9.g();
                                i49 = iG3 != 1751476579 ? iG3 != 1903435808 ? 0 : 1 : 2;
                            } while (i49 == 0);
                        }
                        this.E = i49;
                    } else if (!arrayDeque.isEmpty()) {
                        ((io6) arrayDeque.peek()).d.add(new jo6(this.l, gl7Var9));
                    }
                } else {
                    if (!this.u && this.l == 1835295092) {
                        this.E = 1;
                    }
                    if (j17 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        di3Var.skipFully((int) j17);
                    } else {
                        sp3Var.b = di3Var.getPosition() + j17;
                        z = true;
                    }
                    g(position5);
                    if (this.v) {
                        i8 = 1;
                        this.x = true;
                        sp3Var.b = this.w;
                        this.v = false;
                        z2 = true;
                    } else {
                        i8 = 1;
                        z2 = z;
                    }
                    if (z2 && this.k != 2) {
                        return i8;
                    }
                }
                z = false;
                g(position5);
                if (this.v) {
                    i8 = 1;
                    this.x = true;
                    sp3Var.b = this.w;
                    this.v = false;
                    z2 = true;
                } else {
                    i8 = 1;
                    z2 = z;
                }
                if (z2) {
                    continue;
                }
            }
        }
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        mp9 mp9VarF = jx6.F(di3Var, false, (this.b & 2) != 0);
        this.j = mp9VarF != null ? ImmutableList.of(mp9VarF) : ImmutableList.of();
        return mp9VarF == null;
    }

    /* JADX WARN: Code duplicated, block: B:289:0x0574 A[EDGE_INSN: B:289:0x0574->B:292:0x0598 BREAK  A[LOOP:9: B:248:0x04ed->B:290:0x0587]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0104  */
    /* JADX WARN: Code duplicated, block: B:425:0x085c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:431:0x0002 A[SYNTHETIC] */
    public final void g(long j) {
        ArrayList arrayList;
        uj6 uj6Var;
        ArrayDeque arrayDeque;
        boolean z;
        uj6 uj6Var2;
        uj6 uj6Var3;
        String str;
        uj6 uj6Var4;
        uj6 uj6Var5;
        ArrayList arrayList2;
        int i2;
        int i3;
        ArrayDeque arrayDeque2;
        boolean z2;
        uj6 uj6Var6;
        uj6 uj6VarB;
        uj6 uj6Var7;
        int iU;
        uj6 uj6Var8;
        uj6 uj6Var9;
        Object obj;
        Object objA;
        Object obj2;
        baa baaVar;
        ga6 ga6VarK;
        int i4;
        ga6 ga6Var;
        while (true) {
            ArrayDeque arrayDeque3 = this.g;
            if (arrayDeque3.isEmpty() || ((io6) arrayDeque3.peek()).c != j) {
                break;
            }
            io6 io6Var = (io6) arrayDeque3.pop();
            if (io6Var.b == 1836019574) {
                io6 io6VarG = io6Var.g(1835365473);
                ArrayList arrayList3 = new ArrayList();
                boolean z3 = true;
                int i5 = 4;
                int i6 = 1684108385;
                int i7 = this.b;
                int i8 = 8;
                if (io6VarG != null) {
                    byte[] bArr = or0.a;
                    jo6 jo6VarH = io6VarG.h(1751411826);
                    jo6 jo6VarH2 = io6VarG.h(1801812339);
                    jo6 jo6VarH3 = io6VarG.h(1768715124);
                    if (jo6VarH == null || jo6VarH2 == null || jo6VarH3 == null) {
                        uj6Var = null;
                    } else {
                        gl7 gl7Var = jo6VarH.c;
                        gl7Var.F(16);
                        if (gl7Var.g() != 1835299937) {
                            uj6Var = null;
                        } else {
                            gl7 gl7Var2 = jo6VarH2.c;
                            gl7Var2.F(12);
                            int iG = gl7Var2.g();
                            String[] strArr = new String[iG];
                            int i9 = 0;
                            while (i9 < iG) {
                                int iG2 = gl7Var2.g();
                                gl7Var2.G(i5);
                                strArr[i9] = gl7Var2.r(iG2 - 8, StandardCharsets.UTF_8);
                                i9++;
                                i5 = 4;
                            }
                            gl7 gl7Var3 = jo6VarH3.c;
                            gl7Var3.F(8);
                            ArrayList arrayList4 = new ArrayList();
                            while (gl7Var3.a() > i8) {
                                int i10 = gl7Var3.b;
                                int iG3 = gl7Var3.g();
                                int iG4 = gl7Var3.g() - 1;
                                if (iG4 < 0 || iG4 >= iG) {
                                    ij6.t(iG4, "Skipped metadata with unknown key index: ");
                                } else {
                                    String str2 = strArr[iG4];
                                    int i11 = i10 + iG3;
                                    while (true) {
                                        int i12 = gl7Var3.b;
                                        if (i12 >= i11) {
                                            ga6Var = null;
                                            break;
                                        }
                                        int iG5 = gl7Var3.g();
                                        if (gl7Var3.g() == i6) {
                                            int iG6 = gl7Var3.g();
                                            int iG7 = gl7Var3.g();
                                            int i13 = iG5 - 16;
                                            byte[] bArr2 = new byte[i13];
                                            gl7Var3.e(bArr2, 0, i13);
                                            ga6Var = new ga6(str2, bArr2, iG7, iG6);
                                            break;
                                        }
                                        gl7Var3.F(i12 + iG5);
                                        i6 = 1684108385;
                                    }
                                    if (ga6Var != null) {
                                        arrayList4.add(ga6Var);
                                    }
                                }
                                gl7Var3.F(i10 + iG3);
                                i8 = 8;
                                i6 = 1684108385;
                            }
                            if (arrayList4.isEmpty()) {
                                uj6Var = null;
                            } else {
                                uj6Var = new uj6(arrayList4);
                            }
                        }
                    }
                    if (this.x) {
                        bxb.n(uj6Var);
                        ga6 ga6VarK2 = n39.k(uj6Var, "auxiliary.tracks.interleaved");
                        if (ga6VarK2 != null && ga6VarK2.b[0] == 0) {
                            this.y = this.w + 16;
                        }
                        ga6 ga6VarK3 = n39.k(uj6Var, "auxiliary.tracks.map");
                        bxb.n(ga6VarK3);
                        ArrayList arrayListB = ga6VarK3.b();
                        ArrayList arrayList5 = new ArrayList(arrayListB.size());
                        for (int i14 = 0; i14 < arrayListB.size(); i14++) {
                            int iIntValue = ((Integer) arrayListB.get(i14)).intValue();
                            if (iIntValue == 0) {
                                i4 = 1;
                            } else if (iIntValue == 1) {
                                i4 = 2;
                            } else if (iIntValue != 2) {
                                i4 = iIntValue != 3 ? 0 : 4;
                            } else {
                                i4 = 3;
                            }
                            arrayList5.add(Integer.valueOf(i4));
                        }
                        arrayList = arrayList5;
                    } else {
                        if (uj6Var != null && (i7 & 64) != 0 && (ga6VarK = n39.k(uj6Var, "auxiliary.tracks.offset")) != null) {
                            long jY = new gl7(ga6VarK.b).y();
                            if (jY > 0) {
                                this.w = jY;
                                this.v = true;
                                arrayDeque = arrayDeque3;
                            }
                            arrayDeque.clear();
                            if (!this.v) {
                                this.k = 2;
                            }
                        }
                        arrayList = arrayList3;
                    }
                } else {
                    arrayList = arrayList3;
                    uj6Var = null;
                }
                ArrayList arrayList6 = new ArrayList();
                boolean z4 = this.E == 1;
                l64 l64Var = new l64();
                jo6 jo6VarH4 = io6Var.h(1969517665);
                if (jo6VarH4 != null) {
                    byte[] bArr3 = or0.a;
                    gl7 gl7Var4 = jo6VarH4.c;
                    int i15 = 8;
                    gl7Var4.F(8);
                    uj6 uj6Var10 = new uj6(new tj6[0]);
                    while (gl7Var4.a() >= i15) {
                        int i16 = gl7Var4.b;
                        int iG8 = gl7Var4.g();
                        int iG9 = gl7Var4.g();
                        if (iG9 == 1835365473) {
                            gl7Var4.F(i16);
                            int i17 = i16 + iG8;
                            gl7Var4.G(i15);
                            int i18 = gl7Var4.b;
                            gl7Var4.G(4);
                            if (gl7Var4.g() != 1751411826) {
                                i18 += 4;
                            }
                            gl7Var4.F(i18);
                            while (true) {
                                int i19 = gl7Var4.b;
                                if (i19 < i17) {
                                    int iG10 = gl7Var4.g();
                                    boolean z5 = z3;
                                    if (gl7Var4.g() == 1768715124) {
                                        gl7Var4.F(i19);
                                        int i20 = i19 + iG10;
                                        gl7Var4.G(8);
                                        ArrayList arrayList7 = new ArrayList();
                                        while (true) {
                                            int i21 = gl7Var4.b;
                                            if (i21 >= i20) {
                                                break;
                                            }
                                            int iG11 = gl7Var4.g() + i21;
                                            int iG12 = gl7Var4.g();
                                            ArrayDeque arrayDeque4 = arrayDeque3;
                                            int i22 = (iG12 >> 24) & 255;
                                            int i23 = i20;
                                            boolean z6 = z4;
                                            if (i22 == 169 || i22 == 253) {
                                                obj = null;
                                                int i24 = 16777215 & iG12;
                                                if (i24 == 6516084) {
                                                    int iG13 = gl7Var4.g();
                                                    if (gl7Var4.g() == 1684108385) {
                                                        gl7Var4.G(8);
                                                        String strP = gl7Var4.p(iG13 - 16);
                                                        objA = new ph1(C.LANGUAGE_UNDETERMINED, strP, strP);
                                                    } else {
                                                        te6.J0("Failed to parse comment attribute: ".concat(p10.d(iG12)));
                                                        objA = null;
                                                    }
                                                    gl7Var4.F(iG11);
                                                } else {
                                                    if (i24 == 7233901 || i24 == 7631467) {
                                                        objA = n39.A(iG12, gl7Var4, "TIT2");
                                                    } else if (i24 == 6516589 || i24 == 7828084) {
                                                        objA = n39.A(iG12, gl7Var4, "TCOM");
                                                    } else if (i24 == 6578553) {
                                                        objA = n39.A(iG12, gl7Var4, "TDRC");
                                                    } else if (i24 == 4280916) {
                                                        objA = n39.A(iG12, gl7Var4, "TPE1");
                                                    } else if (i24 == 7630703) {
                                                        objA = n39.A(iG12, gl7Var4, "TSSE");
                                                    } else if (i24 == 6384738) {
                                                        objA = n39.A(iG12, gl7Var4, "TALB");
                                                    } else if (i24 == 7108978) {
                                                        objA = n39.A(iG12, gl7Var4, "USLT");
                                                    } else if (i24 == 6776174) {
                                                        objA = n39.A(iG12, gl7Var4, "TCON");
                                                    } else if (i24 == 6779504) {
                                                        objA = n39.A(iG12, gl7Var4, "TIT1");
                                                    } else {
                                                        te6.W("Skipped unknown metadata entry: ".concat(p10.d(iG12)));
                                                        gl7Var4.F(iG11);
                                                        objA = obj;
                                                    }
                                                    gl7Var4.F(iG11);
                                                }
                                            } else if (iG12 == 1735291493) {
                                                try {
                                                    String strA = sr4.a(n39.x(gl7Var4) - 1);
                                                    if (strA != null) {
                                                        obj2 = null;
                                                        baaVar = new baa("TCON", null, ImmutableList.of(strA));
                                                    } else {
                                                        obj2 = null;
                                                        te6.J0("Failed to parse standard genre code");
                                                        baaVar = null;
                                                    }
                                                    gl7Var4.F(iG11);
                                                    objA = baaVar;
                                                } catch (Throwable th) {
                                                    gl7Var4.F(iG11);
                                                    throw th;
                                                }
                                            } else {
                                                obj = null;
                                                if (iG12 == 1684632427) {
                                                    objA = n39.w(iG12, gl7Var4, "TPOS");
                                                } else if (iG12 == 1953655662) {
                                                    objA = n39.w(iG12, gl7Var4, "TRCK");
                                                } else if (iG12 == 1953329263) {
                                                    objA = n39.y(iG12, "TBPM", gl7Var4, z5, false);
                                                } else if (iG12 == 1668311404) {
                                                    objA = n39.y(iG12, "TCMP", gl7Var4, true, true);
                                                } else if (iG12 == 1668249202) {
                                                    objA = n39.v(gl7Var4);
                                                } else if (iG12 == 1631670868) {
                                                    objA = n39.A(iG12, gl7Var4, "TPE2");
                                                } else if (iG12 == 1936682605) {
                                                    objA = n39.A(iG12, gl7Var4, "TSOT");
                                                } else if (iG12 == 1936679276) {
                                                    objA = n39.A(iG12, gl7Var4, "TSOA");
                                                } else if (iG12 == 1936679282) {
                                                    objA = n39.A(iG12, gl7Var4, "TSOP");
                                                } else if (iG12 == 1936679265) {
                                                    objA = n39.A(iG12, gl7Var4, "TSO2");
                                                } else if (iG12 == 1936679791) {
                                                    objA = n39.A(iG12, gl7Var4, "TSOC");
                                                } else if (iG12 == 1920233063) {
                                                    objA = n39.y(iG12, "ITUNESADVISORY", gl7Var4, false, false);
                                                } else if (iG12 == 1885823344) {
                                                    objA = n39.y(iG12, "ITUNESGAPLESS", gl7Var4, false, true);
                                                } else if (iG12 == 1936683886) {
                                                    objA = n39.A(iG12, gl7Var4, "TVSHOWSORT");
                                                } else if (iG12 == 1953919848) {
                                                    objA = n39.A(iG12, gl7Var4, "TVSHOW");
                                                } else if (iG12 == 757935405) {
                                                    String strP2 = null;
                                                    String strP3 = null;
                                                    int i25 = -1;
                                                    int i26 = -1;
                                                    while (true) {
                                                        int i27 = gl7Var4.b;
                                                        if (i27 >= iG11) {
                                                            break;
                                                        }
                                                        int iG14 = gl7Var4.g();
                                                        int i28 = i26;
                                                        int iG15 = gl7Var4.g();
                                                        gl7Var4.G(4);
                                                        if (iG15 == 1835360622) {
                                                            strP3 = gl7Var4.p(iG14 - 12);
                                                        } else if (iG15 == 1851878757) {
                                                            strP2 = gl7Var4.p(iG14 - 12);
                                                        } else {
                                                            if (iG15 == 1684108385) {
                                                                i26 = iG14;
                                                                i25 = i27;
                                                            } else {
                                                                i26 = i28;
                                                            }
                                                            gl7Var4.G(iG14 - 12);
                                                        }
                                                        i26 = i28;
                                                    }
                                                    int i29 = i26;
                                                    if (strP3 == null || strP2 == null || i25 == -1) {
                                                        objA = null;
                                                    } else {
                                                        gl7Var4.F(i25);
                                                        gl7Var4.G(16);
                                                        objA = new m45(strP3, strP2, gl7Var4.p(i29 - 16));
                                                    }
                                                } else {
                                                    te6.W("Skipped unknown metadata entry: ".concat(p10.d(iG12)));
                                                    gl7Var4.F(iG11);
                                                    objA = obj;
                                                }
                                                gl7Var4.F(iG11);
                                            }
                                            if (objA != null) {
                                                arrayList7.add(objA);
                                            }
                                            arrayDeque3 = arrayDeque4;
                                            i20 = i23;
                                            z4 = z6;
                                            z5 = true;
                                        }
                                        arrayDeque2 = arrayDeque3;
                                        z2 = z4;
                                        uj6Var8 = null;
                                        if (!arrayList7.isEmpty()) {
                                            uj6Var9 = new uj6(arrayList7);
                                            break;
                                        }
                                        break;
                                    }
                                    gl7Var4.F(i19 + iG10);
                                    z3 = true;
                                } else {
                                    arrayDeque2 = arrayDeque3;
                                    z2 = z4;
                                    uj6Var8 = null;
                                }
                                uj6Var9 = uj6Var8;
                                break;
                            }
                            uj6Var10 = uj6Var10.b(uj6Var9);
                        } else {
                            arrayDeque2 = arrayDeque3;
                            z2 = z4;
                            if (iG9 == 1936553057) {
                                gl7Var4.F(i16);
                                int i30 = i16 + iG8;
                                gl7Var4.G(12);
                                while (true) {
                                    int i31 = gl7Var4.b;
                                    if (i31 < i30) {
                                        int iG16 = gl7Var4.g();
                                        if (gl7Var4.g() == 1935766900) {
                                            if (iG16 >= 16) {
                                                gl7Var4.G(4);
                                                int i32 = -1;
                                                int i33 = 0;
                                                for (int i34 = 0; i34 < 2; i34++) {
                                                    int iT = gl7Var4.t();
                                                    int iT2 = gl7Var4.t();
                                                    if (iT == 0) {
                                                        i32 = iT2;
                                                    } else if (iT == 1) {
                                                        i33 = iT2;
                                                    }
                                                }
                                                if (i32 != 12) {
                                                    if (i32 != 13) {
                                                        if (i32 != 21) {
                                                            iU = -2147483647;
                                                        } else {
                                                            if (gl7Var4.a() >= 8 && gl7Var4.b + 8 <= i30) {
                                                                int iG17 = gl7Var4.g();
                                                                int iG18 = gl7Var4.g();
                                                                if (iG17 >= 12 && iG18 == 1936877170) {
                                                                    iU = gl7Var4.u();
                                                                }
                                                            }
                                                            iU = -2147483647;
                                                        }
                                                        if (iU == -2147483647) {
                                                            uj6Var7 = new uj6(new oo9(iU, i33));
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                    iU = 120;
                                                } else {
                                                    iU = PsExtractor.VIDEO_STREAM_MASK;
                                                }
                                                if (iU == -2147483647) {
                                                    uj6Var7 = new uj6(new oo9(iU, i33));
                                                    break;
                                                }
                                                break;
                                            }
                                            uj6Var7 = null;
                                            break;
                                        }
                                        gl7Var4.F(i31 + iG16);
                                    }
                                    uj6Var7 = null;
                                    break;
                                }
                                uj6VarB = uj6Var10.b(uj6Var7);
                            } else if (iG9 == -1451722374) {
                                short sQ = gl7Var4.q();
                                gl7Var4.G(2);
                                String strR = gl7Var4.r(sQ, StandardCharsets.UTF_8);
                                int iMax = Math.max(strR.lastIndexOf(43), strR.lastIndexOf(45));
                                try {
                                    uj6Var6 = new uj6(new oo6(Float.parseFloat(strR.substring(0, iMax)), Float.parseFloat(strR.substring(iMax, strR.length() - 1))));
                                } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                    uj6Var6 = null;
                                }
                                uj6VarB = uj6Var10.b(uj6Var6);
                            }
                            uj6Var10 = uj6VarB;
                        }
                        gl7Var4.F(i16 + iG8);
                        arrayDeque3 = arrayDeque2;
                        z4 = z2;
                        i15 = 8;
                        z3 = true;
                    }
                    arrayDeque = arrayDeque3;
                    z = z4;
                    uj6Var2 = null;
                    l64Var.b(uj6Var10);
                    uj6Var3 = uj6Var10;
                } else {
                    arrayDeque = arrayDeque3;
                    z = z4;
                    uj6Var2 = null;
                    uj6Var3 = null;
                }
                jo6 jo6VarH5 = io6Var.h(1836476516);
                jo6VarH5.getClass();
                uj6 uj6Var11 = new uj6(or0.d(jo6VarH5.c));
                ArrayList arrayListG = or0.g(io6Var, l64Var, C.TIME_UNSET, null, (i7 & 1) != 0, z, new ed6(11));
                if (this.x) {
                    boolean z7 = arrayList.size() == arrayListG.size();
                    Locale locale = Locale.US;
                    bxb.l(ij6.j(arrayList.size(), arrayListG.size(), "The number of auxiliary track types from metadata (", ") is not same as the number of auxiliary tracks (", ")"), z7);
                }
                String strO = ofa.o(arrayListG);
                long jMax = C.TIME_UNSET;
                int i35 = 0;
                int size = -1;
                int i36 = 0;
                while (i35 < arrayListG.size()) {
                    eha ehaVar = (eha) arrayListG.get(i35);
                    if (ehaVar.b == 0) {
                        uj6Var3 = uj6Var3;
                        uj6Var5 = uj6Var;
                        uj6Var4 = uj6Var11;
                        str = strO;
                        arrayList2 = arrayList6;
                    } else {
                        oga ogaVar = ehaVar.a;
                        str = strO;
                        fi3 fi3Var = this.z;
                        int i37 = i36 + 1;
                        ArrayList arrayList8 = arrayList6;
                        int i38 = ogaVar.b;
                        uj6 uj6Var12 = uj6Var;
                        b bVar = ogaVar.g;
                        cha chaVarTrack = fi3Var.track(i36, i38);
                        ko6 ko6Var = new ko6(ogaVar, ehaVar, chaVarTrack);
                        long j2 = ogaVar.e;
                        if (j2 == C.TIME_UNSET) {
                            j2 = ehaVar.f2684h;
                        }
                        chaVarTrack.getClass();
                        jMax = Math.max(jMax, j2);
                        boolean zEquals = MimeTypes.AUDIO_TRUEHD.equals(bVar.n);
                        int i39 = ehaVar.e;
                        int i40 = zEquals ? i39 * 16 : i39 + 30;
                        mx3 mx3VarA = bVar.a();
                        mx3VarA.n = i40;
                        if (i38 == 2) {
                            int i41 = bVar.f;
                            if ((i7 & 8) != 0) {
                                i41 |= size == -1 ? 1 : 2;
                            }
                            if (this.x) {
                                i41 |= 32768;
                                mx3VarA.g = ((Integer) arrayList.get(i35)).intValue();
                            }
                            mx3VarA.f = i41;
                        }
                        if (i38 == 1 && (i2 = l64Var.a) != -1 && (i3 = l64Var.b) != -1) {
                            mx3VarA.F = i2;
                            mx3VarA.G = i3;
                        }
                        uj6 uj6VarB2 = bVar.l;
                        ArrayList arrayList9 = this.f3662i;
                        uj6[] uj6VarArr = {arrayList9.isEmpty() ? uj6Var2 : new uj6(arrayList9), uj6Var3, uj6Var11};
                        if (uj6VarB2 == null) {
                            uj6VarB2 = new uj6(new tj6[0]);
                        }
                        if (uj6Var12 != null) {
                            uj6Var5 = uj6Var12;
                            int i42 = 0;
                            while (true) {
                                tj6[] tj6VarArr = uj6Var5.a;
                                uj6Var4 = uj6Var11;
                                if (i42 >= tj6VarArr.length) {
                                    break;
                                }
                                tj6 tj6Var = tj6VarArr[i42];
                                if (tj6Var instanceof ga6) {
                                    ga6 ga6Var2 = (ga6) tj6Var;
                                    if (!ga6Var2.a.equals(MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS)) {
                                        uj6VarB2 = uj6VarB2.a(ga6Var2);
                                    } else if (i38 == 2) {
                                        uj6VarB2 = uj6VarB2.a(ga6Var2);
                                    }
                                }
                                i42++;
                                uj6Var11 = uj6Var4;
                            }
                        } else {
                            uj6Var4 = uj6Var11;
                            uj6Var5 = uj6Var12;
                        }
                        for (int i43 = 0; i43 < 3; i43++) {
                            uj6VarB2 = uj6VarB2.b(uj6VarArr[i43]);
                        }
                        if (uj6VarB2.a.length > 0) {
                            mx3VarA.k = uj6VarB2;
                        }
                        mx3VarA.l = rk6.p(str);
                        dv9.t(mx3VarA, ko6Var.c);
                        if (i38 == 2 && size == -1) {
                            size = arrayList8.size();
                        }
                        arrayList2 = arrayList8;
                        arrayList2.add(ko6Var);
                        i36 = i37;
                    }
                    i35++;
                    arrayList6 = arrayList2;
                    uj6Var = uj6Var5;
                    arrayListG = arrayListG;
                    strO = str;
                    uj6Var3 = uj6Var3;
                    uj6Var11 = uj6Var4;
                }
                this.C = size;
                this.D = jMax;
                ko6[] ko6VarArr = (ko6[]) arrayList6.toArray(new ko6[0]);
                this.A = ko6VarArr;
                long[][] jArr = new long[ko6VarArr.length][];
                int[] iArr = new int[ko6VarArr.length];
                long[] jArr2 = new long[ko6VarArr.length];
                boolean[] zArr = new boolean[ko6VarArr.length];
                for (int i44 = 0; i44 < ko6VarArr.length; i44++) {
                    jArr[i44] = new long[ko6VarArr[i44].b.b];
                    jArr2[i44] = ko6VarArr[i44].b.f[0];
                }
                long j3 = 0;
                int i45 = 0;
                while (i45 < ko6VarArr.length) {
                    long j4 = Long.MAX_VALUE;
                    int i46 = -1;
                    for (int i47 = 0; i47 < ko6VarArr.length; i47++) {
                        if (!zArr[i47]) {
                            long j5 = jArr2[i47];
                            if (j5 <= j4) {
                                i46 = i47;
                                j4 = j5;
                            }
                        }
                    }
                    int i48 = iArr[i46];
                    long[] jArr3 = jArr[i46];
                    jArr3[i48] = j3;
                    eha ehaVar2 = ko6VarArr[i46].b;
                    j3 += (long) ehaVar2.d[i48];
                    int i49 = i48 + 1;
                    iArr[i46] = i49;
                    if (i49 < jArr3.length) {
                        jArr2[i46] = ehaVar2.f[i49];
                    } else {
                        zArr[i46] = true;
                        i45++;
                    }
                }
                this.B = jArr;
                this.z.endTracks();
                this.z.f(this);
                arrayDeque.clear();
                if (!this.v) {
                    this.k = 2;
                }
            } else if (!arrayDeque3.isEmpty()) {
                ((io6) arrayDeque3.peek()).e.add(io6Var);
            }
        }
        if (this.k != 2) {
            this.k = 0;
            this.n = 0;
        }
    }

    @Override // defpackage.m99
    public final long getDurationUs() {
        return this.D;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092 A[LOOP:2: B:37:0x0087->B:41:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc A[LOOP:3: B:51:0x00b2->B:55:0x00bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e4 A[EDGE_INSN: B:73:0x00e4->B:65:0x00e4 BREAK  A[LOOP:1: B:32:0x006b->B:64:0x00e0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ba A[EDGE_INSN: B:81:0x00ba->B:54:0x00ba BREAK  A[LOOP:3: B:51:0x00b2->B:55:0x00bc], SYNTHETIC] */
    @Override // defpackage.m99
    public final k99 getSeekPoints(long j) {
        long j2;
        long j3;
        long j4;
        int i2;
        long jMin;
        ko6[] ko6VarArr;
        int i3;
        eha ehaVar;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int iE;
        int iA;
        int iE2;
        int iA2;
        ko6[] ko6VarArr2 = this.A;
        int length = ko6VarArr2.length;
        q99 q99Var = q99.c;
        if (length == 0) {
            return new k99(q99Var, q99Var);
        }
        int i4 = this.C;
        boolean z = false;
        int i5 = -1;
        long jMin2 = -1;
        if (i4 != -1) {
            eha ehaVar2 = ko6VarArr2[i4].b;
            long[] jArr3 = ehaVar2.f;
            int iE3 = jya.e(jArr3, j, false);
            while (true) {
                if (iE3 < 0) {
                    iE3 = -1;
                    break;
                }
                if ((ehaVar2.g[iE3] & 1) != 0) {
                    break;
                }
                iE3--;
            }
            if (iE3 == -1) {
                iE3 = ehaVar2.a(j);
            }
            long[] jArr4 = ehaVar2.c;
            if (iE3 == -1) {
                return new k99(q99Var, q99Var);
            }
            j3 = jArr3[iE3];
            j2 = jArr4[iE3];
            if (j3 < j && iE3 < ehaVar2.b - 1 && (iA2 = ehaVar2.a(j)) != -1 && iA2 != iE3) {
                j4 = jArr3[iA2];
                jMin2 = jArr4[iA2];
            }
            i2 = 0;
            jMin = j2;
            while (true) {
                ko6VarArr = this.A;
                if (i2 < ko6VarArr.length) {
                    break;
                }
                if (i2 != this.C) {
                    ehaVar = ko6VarArr[i2].b;
                    jArr = ehaVar.c;
                    iArr = ehaVar.g;
                    jArr2 = ehaVar.f;
                    iE = jya.e(jArr2, j3, z);
                    while (true) {
                        if (iE >= 0) {
                            iA = i5;
                            break;
                        }
                        if ((iArr[iE] & 1) != 0) {
                            iA = iE;
                            break;
                        }
                        iE--;
                    }
                    if (iA == i5) {
                        iA = ehaVar.a(j3);
                    }
                    if (iA == i5) {
                        jMin = Math.min(jArr[iA], jMin);
                    }
                    if (j4 != C.TIME_UNSET) {
                        z = false;
                        iE2 = jya.e(jArr2, j4, false);
                        while (true) {
                            if (iE2 >= 0) {
                                iE2 = -1;
                                break;
                            }
                            if ((iArr[iE2] & 1) != 0) {
                                break;
                            }
                            iE2--;
                        }
                        i3 = -1;
                        if (iE2 == -1) {
                            iE2 = ehaVar.a(j4);
                        }
                        if (iE2 == -1) {
                            jMin2 = jMin2;
                        } else {
                            jMin2 = Math.min(jArr[iE2], jMin2);
                        }
                    } else {
                        jMin2 = jMin2;
                        z = false;
                        i3 = -1;
                    }
                } else {
                    i3 = i5;
                }
                i2++;
                i5 = i3;
            }
            q99 q99Var2 = new q99(j3, jMin);
            return j4 == C.TIME_UNSET ? new k99(q99Var2, q99Var2) : new k99(q99Var2, new q99(j4, jMin2));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        j4 = C.TIME_UNSET;
        i2 = 0;
        jMin = j2;
        while (true) {
            ko6VarArr = this.A;
            if (i2 < ko6VarArr.length) {
                break;
                break;
            }
            if (i2 != this.C) {
                ehaVar = ko6VarArr[i2].b;
                jArr = ehaVar.c;
                iArr = ehaVar.g;
                jArr2 = ehaVar.f;
                iE = jya.e(jArr2, j3, z);
                while (true) {
                    if (iE >= 0) {
                        iA = i5;
                        break;
                    }
                    if ((iArr[iE] & 1) != 0) {
                        iA = iE;
                        break;
                    }
                    iE--;
                }
                if (iA == i5) {
                    iA = ehaVar.a(j3);
                }
                if (iA == i5) {
                    jMin = Math.min(jArr[iA], jMin);
                }
                if (j4 != C.TIME_UNSET) {
                    z = false;
                    iE2 = jya.e(jArr2, j4, false);
                    while (true) {
                        if (iE2 >= 0) {
                            iE2 = -1;
                            break;
                        }
                        if ((iArr[iE2] & 1) != 0) {
                            break;
                            break;
                        }
                        iE2--;
                    }
                    i3 = -1;
                    if (iE2 == -1) {
                        iE2 = ehaVar.a(j4);
                    }
                    if (iE2 == -1) {
                        jMin2 = jMin2;
                    } else {
                        jMin2 = Math.min(jArr[iE2], jMin2);
                    }
                } else {
                    jMin2 = jMin2;
                    z = false;
                    i3 = -1;
                }
            } else {
                i3 = i5;
            }
            i2++;
            i5 = i3;
        }
        q99 q99Var3 = new q99(j3, jMin);
        if (j4 == C.TIME_UNSET) {
        }
    }

    @Override // defpackage.m99
    public final boolean isSeekable() {
        return true;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        this.g.clear();
        this.n = 0;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = false;
        if (j == 0) {
            if (this.k != 3) {
                this.k = 0;
                this.n = 0;
                return;
            } else {
                y99 y99Var = this.f3661h;
                y99Var.a.clear();
                y99Var.b = 0;
                this.f3662i.clear();
                return;
            }
        }
        for (ko6 ko6Var : this.A) {
            eha ehaVar = ko6Var.b;
            int iE = jya.e(ehaVar.f, j2, false);
            while (true) {
                if (iE < 0) {
                    iE = -1;
                    break;
                } else if ((ehaVar.g[iE] & 1) != 0) {
                    break;
                } else {
                    iE--;
                }
            }
            if (iE == -1) {
                iE = ehaVar.a(j2);
            }
            ko6Var.e = iE;
            zka zkaVar = ko6Var.d;
            if (zkaVar != null) {
                zkaVar.b = false;
                zkaVar.c = 0;
            }
        }
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
