package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y24 implements bi3 {
    public static final byte[] L = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final b M;
    public w24 B;
    public int C;
    public int D;
    public int E;
    public boolean F;
    public boolean G;
    public boolean K;
    public final x1a a;
    public final int b;
    public final List c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f4606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final gl7 f4607i;
    public final sda j;
    public final cha p;
    public int r;
    public int s;
    public long t;
    public int u;
    public gl7 v;
    public long w;
    public int x;
    public final b72 k = new b72(9);
    public final gl7 l = new gl7(16);
    public final gl7 e = new gl7(ofa.b);
    public final gl7 f = new gl7(6);
    public final gl7 g = new gl7();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();
    public ImmutableList q = ImmutableList.of();
    public long z = C.TIME_UNSET;
    public long y = C.TIME_UNSET;
    public long A = C.TIME_UNSET;
    public fi3 H = fi3.b9;
    public cha[] I = new cha[0];
    public cha[] J = new cha[0];
    public final cy0 o = new cy0(new kw3(this, 1));

    static {
        mx3 mx3Var = new mx3();
        mx3Var.m = rk6.p(MimeTypes.APPLICATION_EMSG);
        M = new b(mx3Var);
    }

    public y24(x1a x1aVar, int i2, sda sdaVar, List list, qx7 qx7Var) {
        this.a = x1aVar;
        this.b = i2;
        this.j = sdaVar;
        this.c = Collections.unmodifiableList(list);
        this.p = qx7Var;
        byte[] bArr = new byte[16];
        this.f4606h = bArr;
        this.f4607i = new gl7(bArr);
    }

    public static DrmInitData a(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            jo6 jo6Var = (jo6) list.get(i2);
            if (jo6Var.b == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = jo6Var.c.a;
                si5 si5VarT = ju1.T(bArr);
                UUID uuid = si5VarT == null ? null : (UUID) si5VarT.b;
                if (uuid == null) {
                    te6.J0("Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuid, MimeTypes.VIDEO_MP4, bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    public static void f(gl7 gl7Var, int i2, tga tgaVar) throws ParserException {
        gl7Var.F(i2 + 8);
        int iG = gl7Var.g();
        byte[] bArr = or0.a;
        if ((iG & 1) != 0) {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iG & 2) != 0;
        int iX = gl7Var.x();
        if (iX == 0) {
            Arrays.fill(tgaVar.k, 0, tgaVar.d, false);
            return;
        }
        int i3 = tgaVar.d;
        gl7 gl7Var2 = (gl7) tgaVar.q;
        if (iX != i3) {
            StringBuilder sbM = js1.m(iX, "Senc sample count ", " is different from fragment sample count");
            sbM.append(tgaVar.d);
            throw ParserException.createForMalformedContainer(sbM.toString(), null);
        }
        Arrays.fill(tgaVar.k, 0, iX, z);
        gl7Var2.C(gl7Var.a());
        tgaVar.j = true;
        tgaVar.l = true;
        gl7Var.e(gl7Var2.a, 0, gl7Var2.c);
        gl7Var2.F(0);
        tgaVar.l = false;
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        int i2;
        int i3 = this.b;
        if ((i3 & 32) == 0) {
            fi3Var = new h20(fi3Var, this.a);
        }
        this.H = fi3Var;
        int i4 = 0;
        this.r = 0;
        this.u = 0;
        cha[] chaVarArr = new cha[2];
        this.I = chaVarArr;
        cha chaVar = this.p;
        if (chaVar != null) {
            chaVarArr[0] = chaVar;
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i5 = 100;
        if ((i3 & 4) != 0) {
            chaVarArr[i2] = fi3Var.track(100, 5);
            i5 = 101;
            i2++;
        }
        cha[] chaVarArr2 = (cha[]) jya.Q(this.I, i2);
        this.I = chaVarArr2;
        for (cha chaVar2 : chaVarArr2) {
            chaVar2.d(M);
        }
        List list = this.c;
        this.J = new cha[list.size()];
        while (i4 < this.J.length) {
            cha chaVarTrack = this.H.track(i5, 3);
            chaVarTrack.d((b) list.get(i4));
            this.J[i4] = chaVarTrack;
            i4++;
            i5++;
        }
    }

    @Override // defpackage.bi3
    public final ImmutableList c() {
        return this.q;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:132:0x0274  */
    /* JADX WARN: Code duplicated, block: B:475:0x0281 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        cy0 cy0Var;
        ArrayDeque arrayDeque;
        sda sdaVar;
        w24 w24Var;
        boolean z;
        int i2;
        w24 w24Var2;
        ArrayDeque arrayDeque2;
        String str;
        int i3;
        ArrayDeque arrayDeque3;
        int iB;
        int i4;
        String strO;
        String strO2;
        long jW;
        long jW2;
        long jV;
        long jA;
        long jY;
        long jY2;
        while (true) {
            int i5 = this.r;
            ArrayDeque arrayDeque4 = this.m;
            cy0Var = this.o;
            SparseArray sparseArray = this.d;
            boolean z2 = true;
            if (i5 != 0) {
                arrayDeque = this.n;
                sdaVar = this.j;
                if (i5 == 1) {
                    int i6 = (int) (this.t - ((long) this.u));
                    gl7 gl7Var = this.v;
                    if (gl7Var != null) {
                        di3Var.readFully(gl7Var.a, 8, i6);
                        int i7 = this.s;
                        jo6 jo6Var = new jo6(i7, gl7Var);
                        long position = di3Var.getPosition();
                        if (!arrayDeque4.isEmpty()) {
                            ((io6) arrayDeque4.peek()).d.add(jo6Var);
                        } else if (i7 == 1936286840) {
                            gl7Var.F(8);
                            int iC = or0.c(gl7Var.g());
                            gl7Var.G(4);
                            long jV2 = gl7Var.v();
                            if (iC == 0) {
                                jY = gl7Var.v();
                                jY2 = gl7Var.v();
                            } else {
                                jY = gl7Var.y();
                                jY2 = gl7Var.y();
                            }
                            long j = jY2 + position;
                            long j2 = jY;
                            int i8 = jya.a;
                            long jW3 = jya.W(j2, 1000000L, jV2, RoundingMode.DOWN);
                            gl7Var.G(2);
                            int iZ = gl7Var.z();
                            int[] iArr = new int[iZ];
                            long[] jArr = new long[iZ];
                            long[] jArr2 = new long[iZ];
                            long[] jArr3 = new long[iZ];
                            long jW4 = jW3;
                            int i9 = 0;
                            while (i9 < iZ) {
                                int iG = gl7Var.g();
                                if ((iG & Integer.MIN_VALUE) != 0) {
                                    throw ParserException.createForMalformedContainer("Unhandled indirect reference", null);
                                }
                                long jV3 = gl7Var.v();
                                iArr[i9] = iG & Integer.MAX_VALUE;
                                jArr[i9] = j;
                                jArr3[i9] = jW4;
                                j2 += jV3;
                                jW4 = jya.W(j2, 1000000L, jV2, RoundingMode.DOWN);
                                jArr2[i9] = jW4 - jArr3[i9];
                                gl7Var.G(4);
                                j += (long) iArr[i9];
                                i9++;
                                jW3 = jW3;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jW3), new t61(iArr, jArr, jArr2, jArr3));
                            this.A = ((Long) pairCreate.first).longValue();
                            this.H.f((m99) pairCreate.second);
                            this.K = true;
                        } else if (i7 == 1701671783 && this.I.length != 0) {
                            gl7Var.F(8);
                            int iC2 = or0.c(gl7Var.g());
                            if (iC2 == 0) {
                                strO = gl7Var.o();
                                strO.getClass();
                                strO2 = gl7Var.o();
                                strO2.getClass();
                                long jV4 = gl7Var.v();
                                long jV5 = gl7Var.v();
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                jW = jya.W(jV5, 1000000L, jV4, roundingMode);
                                long j3 = this.A;
                                long j4 = j3 != C.TIME_UNSET ? j3 + jW : -9223372036854775807L;
                                jW2 = jya.W(gl7Var.v(), 1000L, jV4, roundingMode);
                                jV = gl7Var.v();
                                jA = j4;
                            } else if (iC2 != 1) {
                                ij6.t(iC2, "Skipping unsupported emsg version: ");
                            } else {
                                long jV6 = gl7Var.v();
                                long jY3 = gl7Var.y();
                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                jA = jya.W(jY3, 1000000L, jV6, roundingMode2);
                                long jW5 = jya.W(gl7Var.v(), 1000L, jV6, roundingMode2);
                                long jV7 = gl7Var.v();
                                strO = gl7Var.o();
                                strO.getClass();
                                strO2 = gl7Var.o();
                                strO2.getClass();
                                jW2 = jW5;
                                jV = jV7;
                                jW = -9223372036854775807L;
                            }
                            String str2 = strO;
                            String str3 = strO2;
                            byte[] bArr = new byte[gl7Var.a()];
                            gl7Var.e(bArr, 0, gl7Var.a());
                            gl7 gl7Var2 = new gl7(this.k.z(new vc3(str2, str3, jW2, jV, bArr)));
                            int iA = gl7Var2.a();
                            for (cha chaVar : this.I) {
                                gl7Var2.F(0);
                                chaVar.a(gl7Var2, iA, 0);
                            }
                            if (jA == C.TIME_UNSET) {
                                arrayDeque.addLast(new u24(jW, true, iA));
                                this.x += iA;
                            } else if (!arrayDeque.isEmpty()) {
                                arrayDeque.addLast(new u24(jA, false, iA));
                                this.x += iA;
                            } else if (sdaVar == null || sdaVar.e()) {
                                if (sdaVar != null) {
                                    jA = sdaVar.a(jA);
                                }
                                long j5 = jA;
                                for (cha chaVar2 : this.I) {
                                    chaVar2.c(j5, 1, iA, 0, null);
                                }
                            } else {
                                arrayDeque.addLast(new u24(jA, false, iA));
                                this.x += iA;
                            }
                        }
                    } else {
                        di3Var.skipFully(i6);
                    }
                    g(di3Var.getPosition());
                } else if (i5 != 2) {
                    w24Var = this.B;
                    if (w24Var != null) {
                        z = true;
                        i2 = 8;
                        break;
                    }
                    int size = sparseArray.size();
                    w24 w24Var3 = null;
                    int i10 = 0;
                    long j6 = Long.MAX_VALUE;
                    while (i10 < size) {
                        w24 w24Var4 = (w24) sparseArray.valueAt(i10);
                        boolean z3 = w24Var4.m;
                        tga tgaVar = w24Var4.b;
                        boolean z4 = z2;
                        if ((z3 || w24Var4.f != w24Var4.d.b) && (!z3 || w24Var4.f4441h != tgaVar.c)) {
                            long j7 = !z3 ? w24Var4.d.c[w24Var4.f] : tgaVar.e[w24Var4.f4441h];
                            if (j7 < j6) {
                                w24Var3 = w24Var4;
                                j6 = j7;
                            }
                        }
                        i10++;
                        z2 = z4;
                    }
                    z = z2;
                    i2 = 8;
                    if (w24Var3 != null) {
                        int position2 = (int) ((!w24Var3.m ? w24Var3.d.c[w24Var3.f] : w24Var3.b.e[w24Var3.f4441h]) - di3Var.getPosition());
                        if (position2 < 0) {
                            te6.J0("Ignoring negative offset to sample data.");
                            position2 = 0;
                        }
                        di3Var.skipFully(position2);
                        this.B = w24Var3;
                        w24Var = w24Var3;
                        break;
                    }
                    int position3 = (int) (this.w - di3Var.getPosition());
                    if (position3 < 0) {
                        throw ParserException.createForMalformedContainer("Offset to end of mdat was negative.", null);
                    }
                    di3Var.skipFully(position3);
                    this.r = 0;
                    this.u = 0;
                } else {
                    int size2 = sparseArray.size();
                    w24 w24Var5 = null;
                    long j8 = Long.MAX_VALUE;
                    for (int i11 = 0; i11 < size2; i11++) {
                        tga tgaVar2 = ((w24) sparseArray.valueAt(i11)).b;
                        if (tgaVar2.l) {
                            long j9 = tgaVar2.b;
                            if (j9 < j8) {
                                w24Var5 = (w24) sparseArray.valueAt(i11);
                                j8 = j9;
                            }
                        }
                    }
                    if (w24Var5 == null) {
                        this.r = 3;
                    } else {
                        int position4 = (int) (j8 - di3Var.getPosition());
                        if (position4 < 0) {
                            throw ParserException.createForMalformedContainer("Offset to encryption data was negative.", null);
                        }
                        di3Var.skipFully(position4);
                        tga tgaVar3 = w24Var5.b;
                        gl7 gl7Var3 = (gl7) tgaVar3.q;
                        di3Var.readFully(gl7Var3.a, 0, gl7Var3.c);
                        gl7Var3.F(0);
                        tgaVar3.l = false;
                    }
                }
            } else {
                int i12 = this.u;
                gl7 gl7Var4 = this.l;
                if (i12 == 0) {
                    if (!di3Var.readFully(gl7Var4.a, 0, 8, true)) {
                        cy0Var.c(0);
                        return -1;
                    }
                    this.u = 8;
                    gl7Var4.F(0);
                    this.t = gl7Var4.v();
                    this.s = gl7Var4.g();
                }
                long j10 = this.t;
                if (j10 == 1) {
                    di3Var.readFully(gl7Var4.a, 8, 8);
                    this.u += 8;
                    this.t = gl7Var4.y();
                } else if (j10 == 0) {
                    long length = di3Var.getLength();
                    if (length == -1 && !arrayDeque4.isEmpty()) {
                        length = ((io6) arrayDeque4.peek()).c;
                    }
                    if (length != -1) {
                        this.t = (length - di3Var.getPosition()) + ((long) this.u);
                    }
                }
                if (this.t < this.u) {
                    throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                }
                long position5 = di3Var.getPosition() - ((long) this.u);
                int i13 = this.s;
                if ((i13 == 1836019558 || i13 == 1835295092) && !this.K) {
                    this.H.f(new na0(this.z, position5));
                    this.K = true;
                }
                if (this.s == 1836019558) {
                    int size3 = sparseArray.size();
                    for (int i14 = 0; i14 < size3; i14++) {
                        tga tgaVar4 = ((w24) sparseArray.valueAt(i14)).b;
                        tgaVar4.getClass();
                        tgaVar4.b = position5;
                        tgaVar4.a = position5;
                    }
                }
                int i15 = this.s;
                if (i15 == 1835295092) {
                    this.B = null;
                    this.w = position5 + this.t;
                    this.r = 2;
                } else if (i15 == 1836019574 || i15 == 1953653099 || i15 == 1835297121 || i15 == 1835626086 || i15 == 1937007212 || i15 == 1836019558 || i15 == 1953653094 || i15 == 1836475768 || i15 == 1701082227) {
                    long position6 = (di3Var.getPosition() + this.t) - 8;
                    arrayDeque4.push(new io6(this.s, position6));
                    if (this.t == this.u) {
                        g(position6);
                    } else {
                        this.r = 0;
                        this.u = 0;
                    }
                } else if (i15 == 1751411826 || i15 == 1835296868 || i15 == 1836476516 || i15 == 1936286840 || i15 == 1937011556 || i15 == 1937011827 || i15 == 1668576371 || i15 == 1937011555 || i15 == 1937011578 || i15 == 1937013298 || i15 == 1937007471 || i15 == 1668232756 || i15 == 1937011571 || i15 == 1952867444 || i15 == 1952868452 || i15 == 1953196132 || i15 == 1953654136 || i15 == 1953658222 || i15 == 1886614376 || i15 == 1935763834 || i15 == 1935763823 || i15 == 1936027235 || i15 == 1970628964 || i15 == 1935828848 || i15 == 1936158820 || i15 == 1701606260 || i15 == 1835362404 || i15 == 1701671783) {
                    if (this.u != 8) {
                        throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
                    }
                    if (this.t > 2147483647L) {
                        throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
                    }
                    gl7 gl7Var5 = new gl7((int) this.t);
                    System.arraycopy(gl7Var4.a, 0, gl7Var5.a, 0, 8);
                    this.v = gl7Var5;
                    this.r = 1;
                } else {
                    if (this.t > 2147483647L) {
                        throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
                    }
                    this.v = null;
                    this.r = 1;
                }
            }
        }
        cha chaVar3 = w24Var.a;
        tga tgaVar5 = w24Var.b;
        String str4 = "video/avc";
        if (this.r == 3) {
            this.C = !w24Var.m ? w24Var.d.d[w24Var.f] : tgaVar5.g[w24Var.f];
            b bVar = w24Var.d.a.g;
            boolean zEquals = Objects.equals(bVar.n, "video/avc");
            int i16 = this.b;
            this.F = !((!zEquals ? !(!Objects.equals(bVar.n, "video/hevc") || (i16 & 128) == 0) : (i16 & 64) != 0) ? false : z);
            if (w24Var.f < w24Var.f4442i) {
                di3Var.skipFully(this.C);
                qga qgaVarB = w24Var.b();
                if (qgaVarB != null) {
                    gl7 gl7Var6 = (gl7) tgaVar5.q;
                    int i17 = qgaVarB.d;
                    if (i17 != 0) {
                        gl7Var6.G(i17);
                    }
                    int i18 = w24Var.f;
                    if (tgaVar5.j && tgaVar5.k[i18]) {
                        gl7Var6.G(gl7Var6.z() * 6);
                    }
                }
                if (!w24Var.c()) {
                    this.B = null;
                }
                this.r = 3;
                return 0;
            }
            if (w24Var.d.a.f3809h == z) {
                this.C -= 8;
                di3Var.skipFully(i2);
            }
            boolean zEquals2 = "audio/ac4".equals(w24Var.d.a.g.n);
            int i19 = this.C;
            if (zEquals2) {
                this.D = w24Var.d(i19, 7);
                int i20 = this.C;
                gl7 gl7Var7 = this.f4607i;
                ju1.v(i20, gl7Var7);
                chaVar3.a(gl7Var7, 7, 0);
                this.D += 7;
            } else {
                this.D = w24Var.d(i19, 0);
            }
            this.C += this.D;
            this.r = 4;
            this.E = 0;
        }
        eha ehaVar = w24Var.d;
        oga ogaVar = ehaVar.a;
        long jA2 = w24Var.m ? tgaVar5.f4199h[w24Var.f] : ehaVar.f[w24Var.f];
        if (sdaVar != null) {
            jA2 = sdaVar.a(jA2);
        }
        int i21 = ogaVar.k;
        b bVar2 = ogaVar.g;
        if (i21 == 0) {
            w24Var2 = w24Var;
            arrayDeque2 = arrayDeque;
            while (true) {
                int i22 = this.D;
                int i23 = this.C;
                if (i22 >= i23) {
                    break;
                }
                this.D += chaVar3.b(di3Var, i23 - i22, false);
            }
        } else {
            gl7 gl7Var8 = this.f;
            byte[] bArr2 = gl7Var8.a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[2] = 0;
            int i24 = 4 - i21;
            w24Var2 = w24Var;
            while (true) {
                int i25 = i21;
                if (this.D >= this.C) {
                    arrayDeque2 = arrayDeque;
                    break;
                }
                int i26 = this.E;
                if (i26 == 0) {
                    if (this.J.length > 0 || !this.F) {
                        int iE = ofa.E(bVar2);
                        if (i25 + iE <= this.C - this.D) {
                            i4 = iE;
                        } else {
                            i4 = 0;
                        }
                    } else {
                        i4 = 0;
                    }
                    di3Var.readFully(bArr2, i24, i25 + i4);
                    gl7Var8.F(0);
                    int iG2 = gl7Var8.g();
                    if (iG2 < 0) {
                        throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                    }
                    this.E = iG2 - i4;
                    gl7 gl7Var9 = this.e;
                    i3 = i24;
                    gl7Var9.F(0);
                    arrayDeque3 = arrayDeque;
                    chaVar3.a(gl7Var9, 4, 0);
                    this.D += 4;
                    this.C += i3;
                    if (this.J.length <= 0 || i4 <= 0) {
                        str = str4;
                    } else {
                        byte b = bArr2[4];
                        String str5 = bVar2.n;
                        String str6 = bVar2.k;
                        if (Objects.equals(str5, str4) || rk6.c(str6, str4) != null) {
                            str = str4;
                            if ((b & 31) != 6) {
                            }
                            this.G = z;
                            chaVar3.a(gl7Var8, i4, 0);
                            this.D += i4;
                            if (i4 <= 0 && !this.F && ofa.z(bArr2, i4, bVar2)) {
                                this.F = true;
                            }
                        } else {
                            str = str4;
                        }
                        boolean z5 = (Objects.equals(bVar2.n, "video/hevc") || rk6.c(str6, "video/hevc") != null) && ((b & 126) >> 1) == 39;
                        this.G = z5;
                        chaVar3.a(gl7Var8, i4, 0);
                        this.D += i4;
                        if (i4 <= 0) {
                        }
                    }
                    this.G = z5;
                    chaVar3.a(gl7Var8, i4, 0);
                    this.D += i4;
                    if (i4 <= 0) {
                    }
                } else {
                    str = str4;
                    i3 = i24;
                    arrayDeque3 = arrayDeque;
                    if (this.G) {
                        gl7 gl7Var10 = this.g;
                        gl7Var10.C(i26);
                        di3Var.readFully(gl7Var10.a, 0, this.E);
                        chaVar3.a(gl7Var10, this.E, 0);
                        iB = this.E;
                        int iF0 = ofa.f0(gl7Var10.a, gl7Var10.c);
                        gl7Var10.F(0);
                        gl7Var10.E(iF0);
                        int i27 = bVar2.p;
                        if (i27 == -1) {
                            if (cy0Var.a != 0) {
                                cy0Var.a = 0;
                                cy0Var.c(0);
                            }
                        } else if (cy0Var.a != i27) {
                            bxb.m(i27 >= 0);
                            cy0Var.a = i27;
                            cy0Var.c(i27);
                        }
                        cy0Var.a(jA2, gl7Var10);
                        if ((w24Var2.a() & 4) != 0) {
                            cy0Var.c(0);
                        }
                    } else {
                        iB = chaVar3.b(di3Var, i26, false);
                    }
                    this.D += iB;
                    this.E -= iB;
                }
                i24 = i3;
                i21 = i25;
                str4 = str;
                arrayDeque = arrayDeque3;
            }
        }
        int iA2 = w24Var2.a();
        if (!this.F) {
            iA2 |= 67108864;
        }
        int i28 = iA2;
        qga qgaVarB2 = w24Var2.b();
        long j11 = jA2;
        chaVar3.c(j11, i28, this.C, 0, qgaVarB2 != null ? qgaVarB2.c : null);
        while (!arrayDeque2.isEmpty()) {
            u24 u24Var = (u24) arrayDeque2.removeFirst();
            this.x -= u24Var.c;
            long jA3 = u24Var.a;
            if (u24Var.b) {
                jA3 += j11;
            }
            if (sdaVar != null) {
                jA3 = sdaVar.a(jA3);
            }
            long j12 = jA3;
            for (cha chaVar4 : this.I) {
                chaVar4.c(j12, 1, u24Var.c, this.x, null);
            }
        }
        if (!w24Var2.c()) {
            this.B = null;
        }
        this.r = 3;
        return 0;
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        mp9 mp9VarF = jx6.F(di3Var, true, false);
        this.q = mp9VarF != null ? ImmutableList.of(mp9VarF) : ImmutableList.of();
        return mp9VarF == null;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0395  */
    /* JADX WARN: Code duplicated, block: B:257:0x05d0  */
    public final void g(long j) throws ParserException {
        na2 na2Var;
        na2 na2Var2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        while (true) {
            ArrayDeque arrayDeque = this.m;
            if (arrayDeque.isEmpty() || ((io6) arrayDeque.peek()).c != j) {
                break;
            }
            io6 io6Var = (io6) arrayDeque.pop();
            int i7 = io6Var.b;
            ArrayList arrayList4 = io6Var.e;
            ArrayList arrayList5 = io6Var.d;
            int i8 = this.b;
            int i9 = 12;
            SparseArray sparseArray = this.d;
            if (i7 == 1836019574) {
                DrmInitData drmInitDataA = a(arrayList5);
                io6 io6VarG = io6Var.g(1836475768);
                io6VarG.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList6 = io6VarG.d;
                int size = arrayList6.size();
                int i10 = 0;
                long jV = C.TIME_UNSET;
                while (i10 < size) {
                    jo6 jo6Var = (jo6) arrayList6.get(i10);
                    int i11 = jo6Var.b;
                    gl7 gl7Var = jo6Var.c;
                    if (i11 == 1953654136) {
                        gl7Var.F(i9);
                        arrayList = arrayList6;
                        Pair pairCreate = Pair.create(Integer.valueOf(gl7Var.g()), new na2(gl7Var.g() - 1, gl7Var.g(), gl7Var.g(), gl7Var.g()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (na2) pairCreate.second);
                    } else {
                        arrayList = arrayList6;
                        if (i11 == 1835362404) {
                            gl7Var.F(8);
                            jV = or0.c(gl7Var.g()) == 0 ? gl7Var.v() : gl7Var.y();
                        }
                    }
                    i10++;
                    arrayList6 = arrayList;
                    i9 = 12;
                }
                int i12 = 1;
                ArrayList arrayListG = or0.g(io6Var, new l64(), jV, drmInitDataA, (i8 & 16) != 0, false, new ho3(this, 20));
                int size2 = arrayListG.size();
                if (sparseArray.size() == 0) {
                    String strO = ofa.o(arrayListG);
                    int i13 = 0;
                    while (i13 < size2) {
                        eha ehaVar = (eha) arrayListG.get(i13);
                        oga ogaVar = ehaVar.a;
                        fi3 fi3Var = this.H;
                        int i14 = ogaVar.b;
                        int i15 = ogaVar.a;
                        cha chaVarTrack = fi3Var.track(i13, i14);
                        chaVarTrack.getClass();
                        if (sparseArray2.size() == i12) {
                            na2Var = (na2) sparseArray2.valueAt(0);
                        } else {
                            na2Var = (na2) sparseArray2.get(i15);
                            na2Var.getClass();
                        }
                        sparseArray.put(i15, new w24(chaVarTrack, ehaVar, na2Var, strO));
                        this.z = Math.max(this.z, ogaVar.e);
                        i13++;
                        i12 = 1;
                    }
                    this.H.endTracks();
                } else {
                    bxb.m(sparseArray.size() == size2);
                    for (int i16 = 0; i16 < size2; i16++) {
                        eha ehaVar2 = (eha) arrayListG.get(i16);
                        oga ogaVar2 = ehaVar2.a;
                        w24 w24Var = (w24) sparseArray.get(ogaVar2.a);
                        int i17 = ogaVar2.a;
                        if (sparseArray2.size() == 1) {
                            na2Var2 = (na2) sparseArray2.valueAt(0);
                        } else {
                            na2Var2 = (na2) sparseArray2.get(i17);
                            na2Var2.getClass();
                        }
                        w24Var.e(ehaVar2, na2Var2);
                    }
                }
            } else {
                int i18 = i8;
                if (i7 == 1836019558) {
                    int size3 = arrayList4.size();
                    int i19 = 0;
                    while (i19 < size3) {
                        io6 io6Var2 = (io6) arrayList4.get(i19);
                        if (io6Var2.b == 1953653094) {
                            jo6 jo6VarH = io6Var2.h(1952868452);
                            ArrayList arrayList7 = io6Var2.d;
                            jo6VarH.getClass();
                            gl7 gl7Var2 = jo6VarH.c;
                            gl7Var2.F(8);
                            int iG = gl7Var2.g();
                            byte[] bArr = or0.a;
                            w24 w24Var2 = (w24) sparseArray.get(gl7Var2.g());
                            if (w24Var2 == null) {
                                size3 = size3;
                                w24Var2 = null;
                            } else {
                                tga tgaVar = w24Var2.b;
                                if ((iG & 1) != 0) {
                                    long jY = gl7Var2.y();
                                    tgaVar.a = jY;
                                    tgaVar.b = jY;
                                }
                                na2 na2Var3 = w24Var2.e;
                                tgaVar.o = new na2((iG & 2) != 0 ? gl7Var2.g() - 1 : na2Var3.a, (iG & 8) != 0 ? gl7Var2.g() : na2Var3.b, (iG & 16) != 0 ? gl7Var2.g() : na2Var3.c, (iG & 32) != 0 ? gl7Var2.g() : na2Var3.d);
                            }
                            if (w24Var2 != null) {
                                tga tgaVar2 = w24Var2.b;
                                long j2 = tgaVar2.m;
                                boolean z2 = tgaVar2.n;
                                w24Var2.f();
                                w24Var2.m = true;
                                jo6 jo6VarH2 = io6Var2.h(1952867444);
                                if (jo6VarH2 == null || (i18 & 2) != 0) {
                                    tgaVar2.m = j2;
                                    tgaVar2.n = z2;
                                } else {
                                    gl7 gl7Var3 = jo6VarH2.c;
                                    gl7Var3.F(8);
                                    tgaVar2.m = or0.c(gl7Var3.g()) == 1 ? gl7Var3.y() : gl7Var3.v();
                                    tgaVar2.n = true;
                                }
                                int size4 = arrayList7.size();
                                int i20 = 0;
                                int i21 = 0;
                                int i22 = 0;
                                while (true) {
                                    i4 = 1953658222;
                                    if (i20 >= size4) {
                                        break;
                                    }
                                    jo6 jo6Var2 = (jo6) arrayList7.get(i20);
                                    int i23 = i20;
                                    if (jo6Var2.b == 1953658222) {
                                        gl7 gl7Var4 = jo6Var2.c;
                                        gl7Var4.F(12);
                                        int iX = gl7Var4.x();
                                        if (iX > 0) {
                                            i22 += iX;
                                            i21++;
                                        }
                                    }
                                    i20 = i23 + 1;
                                }
                                w24Var2.f4441h = 0;
                                w24Var2.g = 0;
                                w24Var2.f = 0;
                                tgaVar2.c = i21;
                                tgaVar2.d = i22;
                                if (tgaVar2.f.length < i21) {
                                    tgaVar2.e = new long[i21];
                                    tgaVar2.f = new int[i21];
                                }
                                if (tgaVar2.g.length < i22) {
                                    int i24 = (i22 * Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) / 100;
                                    tgaVar2.g = new int[i24];
                                    tgaVar2.f4199h = new long[i24];
                                    tgaVar2.f4200i = new boolean[i24];
                                    tgaVar2.k = new boolean[i24];
                                }
                                int i25 = 0;
                                int i26 = 0;
                                int i27 = 0;
                                while (true) {
                                    long j3 = 0;
                                    if (i25 >= size4) {
                                        arrayList2 = arrayList4;
                                        arrayList3 = arrayList5;
                                        i2 = i18;
                                        i3 = i19;
                                        oga ogaVar3 = w24Var2.d.a;
                                        na2 na2Var4 = (na2) tgaVar2.o;
                                        na2Var4.getClass();
                                        qga qgaVar = ogaVar3.l[na2Var4.a];
                                        jo6 jo6VarH3 = io6Var2.h(1935763834);
                                        if (jo6VarH3 != null) {
                                            qgaVar.getClass();
                                            gl7 gl7Var5 = jo6VarH3.c;
                                            int i28 = qgaVar.d;
                                            gl7Var5.F(8);
                                            int iG2 = gl7Var5.g();
                                            byte[] bArr2 = or0.a;
                                            if ((iG2 & 1) == 1) {
                                                gl7Var5.G(8);
                                            }
                                            int iT = gl7Var5.t();
                                            int iX2 = gl7Var5.x();
                                            if (iX2 > tgaVar2.d) {
                                                StringBuilder sbM = js1.m(iX2, "Saiz sample count ", " is greater than fragment sample count");
                                                sbM.append(tgaVar2.d);
                                                throw ParserException.createForMalformedContainer(sbM.toString(), null);
                                            }
                                            if (iT == 0) {
                                                boolean[] zArr = tgaVar2.k;
                                                i5 = 0;
                                                for (int i29 = 0; i29 < iX2; i29++) {
                                                    int iT2 = gl7Var5.t();
                                                    i5 += iT2;
                                                    zArr[i29] = iT2 > i28;
                                                }
                                                z = false;
                                            } else {
                                                i5 = iT * iX2;
                                                z = false;
                                                Arrays.fill(tgaVar2.k, 0, iX2, iT > i28);
                                            }
                                            Arrays.fill(tgaVar2.k, iX2, tgaVar2.d, z);
                                            if (i5 > 0) {
                                                ((gl7) tgaVar2.q).C(i5);
                                                tgaVar2.j = true;
                                                tgaVar2.l = true;
                                            }
                                        }
                                        jo6 jo6VarH4 = io6Var2.h(1935763823);
                                        if (jo6VarH4 != null) {
                                            gl7 gl7Var6 = jo6VarH4.c;
                                            gl7Var6.F(8);
                                            int iG3 = gl7Var6.g();
                                            byte[] bArr3 = or0.a;
                                            if ((iG3 & 1) == 1) {
                                                gl7Var6.G(8);
                                            }
                                            int iX3 = gl7Var6.x();
                                            if (iX3 != 1) {
                                                throw ParserException.createForMalformedContainer("Unexpected saio entry count: " + iX3, null);
                                            }
                                            tgaVar2.b += or0.c(iG3) == 0 ? gl7Var6.v() : gl7Var6.y();
                                        }
                                        byte[] bArr4 = null;
                                        jo6 jo6VarH5 = io6Var2.h(1936027235);
                                        if (jo6VarH5 != null) {
                                            f(jo6VarH5.c, 0, tgaVar2);
                                        }
                                        String str = qgaVar != null ? qgaVar.b : null;
                                        gl7 gl7Var7 = null;
                                        gl7 gl7Var8 = null;
                                        for (int i30 = 0; i30 < arrayList7.size(); i30++) {
                                            jo6 jo6Var3 = (jo6) arrayList7.get(i30);
                                            gl7 gl7Var9 = jo6Var3.c;
                                            int i31 = jo6Var3.b;
                                            if (i31 == 1935828848) {
                                                gl7Var9.F(12);
                                                if (gl7Var9.g() == 1936025959) {
                                                    gl7Var7 = gl7Var9;
                                                }
                                            } else if (i31 == 1936158820) {
                                                gl7Var9.F(12);
                                                if (gl7Var9.g() == 1936025959) {
                                                    gl7Var8 = gl7Var9;
                                                }
                                            }
                                        }
                                        if (gl7Var7 != null && gl7Var8 != null) {
                                            gl7Var7.F(8);
                                            int iC = or0.c(gl7Var7.g());
                                            gl7Var7.G(4);
                                            if (iC == 1) {
                                                gl7Var7.G(4);
                                            }
                                            if (gl7Var7.g() != 1) {
                                                throw ParserException.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
                                            }
                                            gl7Var8.F(8);
                                            int iC2 = or0.c(gl7Var8.g());
                                            gl7Var8.G(4);
                                            if (iC2 == 1) {
                                                if (gl7Var8.v() == 0) {
                                                    throw ParserException.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
                                                }
                                            } else if (iC2 >= 2) {
                                                gl7Var8.G(4);
                                            }
                                            if (gl7Var8.v() != 1) {
                                                throw ParserException.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
                                            }
                                            gl7Var8.G(1);
                                            int iT3 = gl7Var8.t();
                                            int i32 = (iT3 & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                                            int i33 = iT3 & 15;
                                            boolean z3 = gl7Var8.t() == 1;
                                            if (z3) {
                                                int iT4 = gl7Var8.t();
                                                byte[] bArr5 = new byte[16];
                                                gl7Var8.e(bArr5, 0, 16);
                                                if (iT4 == 0) {
                                                    int iT5 = gl7Var8.t();
                                                    bArr4 = new byte[iT5];
                                                    gl7Var8.e(bArr4, 0, iT5);
                                                }
                                                tgaVar2.j = true;
                                                tgaVar2.p = new qga(z3, str, iT4, bArr5, i32, i33, bArr4);
                                            }
                                        }
                                        int size5 = arrayList7.size();
                                        for (int i34 = 0; i34 < size5; i34++) {
                                            jo6 jo6Var4 = (jo6) arrayList7.get(i34);
                                            if (jo6Var4.b == 1970628964) {
                                                gl7 gl7Var10 = jo6Var4.c;
                                                gl7Var10.F(8);
                                                byte[] bArr6 = this.f4606h;
                                                gl7Var10.e(bArr6, 0, 16);
                                                if (Arrays.equals(bArr6, L)) {
                                                    f(gl7Var10, 16, tgaVar2);
                                                }
                                            }
                                        }
                                        break;
                                    }
                                    jo6 jo6Var5 = (jo6) arrayList7.get(i25);
                                    int i35 = size4;
                                    if (jo6Var5.b == i4) {
                                        int i36 = i26 + 1;
                                        gl7 gl7Var11 = jo6Var5.c;
                                        gl7Var11.F(8);
                                        int iG4 = gl7Var11.g();
                                        byte[] bArr7 = or0.a;
                                        oga ogaVar4 = w24Var2.d.a;
                                        na2 na2Var5 = (na2) tgaVar2.o;
                                        int i37 = jya.a;
                                        tgaVar2.f[i26] = gl7Var11.x();
                                        long[] jArr = tgaVar2.e;
                                        long j4 = tgaVar2.a;
                                        jArr[i26] = j4;
                                        if ((iG4 & 1) != 0) {
                                            jArr[i26] = j4 + ((long) gl7Var11.g());
                                        }
                                        boolean z4 = (iG4 & 4) != 0;
                                        int iG5 = na2Var5.d;
                                        if (z4) {
                                            iG5 = gl7Var11.g();
                                        }
                                        boolean z5 = z4;
                                        boolean z6 = (iG4 & 256) != 0;
                                        boolean z7 = (iG4 & 512) != 0;
                                        boolean z8 = (iG4 & 1024) != 0;
                                        boolean z9 = (iG4 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0;
                                        boolean z10 = z8;
                                        long[] jArr2 = ogaVar4.f3810i;
                                        int i38 = iG5;
                                        long[] jArr3 = ogaVar4.j;
                                        if (jArr2 != null && jArr2.length == 1 && jArr3 != null) {
                                            long j5 = jArr2[0];
                                            if (j5 == 0) {
                                                j3 = jArr3[0];
                                            } else {
                                                long j6 = ogaVar4.d;
                                                RoundingMode roundingMode = RoundingMode.DOWN;
                                                if (jya.W(j5, 1000000L, j6, roundingMode) + jya.W(jArr3[0], 1000000L, ogaVar4.c, roundingMode) >= ogaVar4.e) {
                                                    j3 = jArr3[0];
                                                }
                                            }
                                        }
                                        int[] iArr = tgaVar2.g;
                                        long[] jArr4 = tgaVar2.f4199h;
                                        boolean[] zArr2 = tgaVar2.f4200i;
                                        boolean z11 = ogaVar4.b == 2 && (i18 & 1) != 0;
                                        int i39 = tgaVar2.f[i26] + i27;
                                        long j7 = ogaVar4.c;
                                        long j8 = tgaVar2.m;
                                        int i40 = i27;
                                        while (i40 < i39) {
                                            int iG6 = z6 ? gl7Var11.g() : na2Var5.b;
                                            int i41 = i40;
                                            if (iG6 < 0) {
                                                throw ParserException.createForMalformedContainer("Unexpected negative value: " + iG6, null);
                                            }
                                            int iG7 = z7 ? gl7Var11.g() : na2Var5.c;
                                            if (iG7 < 0) {
                                                throw ParserException.createForMalformedContainer("Unexpected negative value: " + iG7, null);
                                            }
                                            int iG8 = z10 ? gl7Var11.g() : (i41 == 0 && z5) ? i38 : na2Var5.d;
                                            int i42 = i39;
                                            int i43 = i18;
                                            long jW = jya.W((((long) (z9 ? gl7Var11.g() : 0)) + j8) - j3, 1000000L, j7, RoundingMode.DOWN);
                                            jArr4[i41] = jW;
                                            if (!tgaVar2.n) {
                                                jArr4[i41] = jW + w24Var2.d.f2684h;
                                            }
                                            iArr[i41] = iG7;
                                            zArr2[i41] = ((iG8 >> 16) & 1) == 0 && (!z11 || i41 == 0);
                                            j8 += (long) iG6;
                                            i40 = i41 + 1;
                                            z11 = z11;
                                            i18 = i43;
                                            i39 = i42;
                                        }
                                        i6 = i18;
                                        tgaVar2.m = j8;
                                        i26 = i36;
                                        i27 = i39;
                                    } else {
                                        i6 = i18;
                                    }
                                    i25++;
                                    size4 = i35;
                                    arrayList4 = arrayList4;
                                    arrayList5 = arrayList5;
                                    i19 = i19;
                                    i18 = i6;
                                    i4 = 1953658222;
                                }
                            } else {
                                arrayList2 = arrayList4;
                                arrayList3 = arrayList5;
                                i2 = i18;
                                i3 = i19;
                            }
                        } else {
                            size3 = size3;
                            arrayList2 = arrayList4;
                            arrayList3 = arrayList5;
                            i2 = i18;
                            i3 = i19;
                        }
                        i19 = i3 + 1;
                        size3 = size3;
                        arrayList4 = arrayList2;
                        arrayList5 = arrayList3;
                        i18 = i2;
                    }
                    DrmInitData drmInitDataA2 = a(arrayList5);
                    if (drmInitDataA2 != null) {
                        int size6 = sparseArray.size();
                        for (int i44 = 0; i44 < size6; i44++) {
                            w24 w24Var3 = (w24) sparseArray.valueAt(i44);
                            oga ogaVar5 = w24Var3.d.a;
                            na2 na2Var6 = (na2) w24Var3.b.o;
                            int i45 = jya.a;
                            qga qgaVar2 = ogaVar5.l[na2Var6.a];
                            DrmInitData drmInitDataCopyWithSchemeType = drmInitDataA2.copyWithSchemeType(qgaVar2 != null ? qgaVar2.b : null);
                            mx3 mx3VarA = w24Var3.d.a.g.a();
                            mx3VarA.l = rk6.p(w24Var3.j);
                            mx3VarA.q = drmInitDataCopyWithSchemeType;
                            w24Var3.a.d(new b(mx3VarA));
                        }
                    }
                    if (this.y != C.TIME_UNSET) {
                        int size7 = sparseArray.size();
                        for (int i46 = 0; i46 < size7; i46++) {
                            w24 w24Var4 = (w24) sparseArray.valueAt(i46);
                            long j9 = this.y;
                            int i47 = w24Var4.f;
                            while (true) {
                                tga tgaVar3 = w24Var4.b;
                                if (i47 >= tgaVar3.d || tgaVar3.f4199h[i47] > j9) {
                                    break;
                                }
                                if (tgaVar3.f4200i[i47]) {
                                    w24Var4.f4442i = i47;
                                }
                                i47++;
                            }
                        }
                        this.y = C.TIME_UNSET;
                    }
                } else if (!arrayDeque.isEmpty()) {
                    ((io6) arrayDeque.peek()).e.add(io6Var);
                }
            }
        }
        this.r = 0;
        this.u = 0;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        SparseArray sparseArray = this.d;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((w24) sparseArray.valueAt(i2)).f();
        }
        this.n.clear();
        this.x = 0;
        ((PriorityQueue) this.o.e).clear();
        this.y = j2;
        this.m.clear();
        this.r = 0;
        this.u = 0;
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
