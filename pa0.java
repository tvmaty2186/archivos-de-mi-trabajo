package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pa0 implements bi3 {
    public final gl7 a;
    public final n3 b;
    public final boolean c;
    public final x1a d;
    public int e;
    public fi3 f;
    public ra0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v61[] f3866i;
    public long j;
    public v61 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public pa0(int i2, nl4 nl4Var) {
        this.d = nl4Var;
        this.c = (i2 & 1) == 0;
        this.a = new gl7(12);
        this.b = new n3(2);
        this.f = new ds8(14);
        this.f3866i = new v61[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.f3865h = C.TIME_UNSET;
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        this.e = 0;
        if (this.c) {
            fi3Var = new h20(fi3Var, this.d);
        }
        this.f = fi3Var;
        this.j = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x039a  */
    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        boolean z;
        int i2;
        v61 v61Var;
        long j;
        int i3;
        v61 v61Var2;
        int i4 = 0;
        if (this.j != -1) {
            long position = di3Var.getPosition();
            long j2 = this.j;
            if (j2 < position || j2 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE + position) {
                sp3Var.b = j2;
                z = true;
            } else {
                di3Var.skipFully((int) (j2 - position));
                z = false;
            }
        } else {
            z = false;
        }
        this.j = -1L;
        if (z) {
            return 1;
        }
        int i5 = this.e;
        int i6 = 4;
        v61 v61Var3 = null;
        n3 n3Var = this.b;
        int i7 = 2;
        gl7 gl7Var = this.a;
        switch (i5) {
            case 0:
                if (!e(di3Var)) {
                    throw ParserException.createForMalformedContainer("AVI Header List not found", null);
                }
                di3Var.skipFully(12);
                this.e = 1;
                return 0;
            case 1:
                di3Var.readFully(gl7Var.a, 0, 12);
                gl7Var.F(0);
                n3Var.getClass();
                n3Var.b = gl7Var.i();
                n3Var.c = gl7Var.i();
                n3Var.d = 0;
                if (n3Var.b != 1414744396) {
                    throw ParserException.createForMalformedContainer("LIST expected, found: " + n3Var.b, null);
                }
                int i8 = gl7Var.i();
                n3Var.d = i8;
                if (i8 == 1819436136) {
                    this.l = n3Var.c;
                    this.e = 2;
                    return 0;
                }
                throw ParserException.createForMalformedContainer("hdrl expected, found: " + n3Var.d, null);
            case 2:
                int i9 = this.l - 4;
                gl7 gl7Var2 = new gl7(i9);
                di3Var.readFully(gl7Var2.a, 0, i9);
                du5 du5VarB = du5.b(1819436136, gl7Var2);
                int i10 = du5VarB.b;
                if (i10 != 1819436136) {
                    throw ParserException.createForMalformedContainer("Unexpected header list type " + i10, null);
                }
                ra0 ra0Var = (ra0) du5VarB.a(ra0.class);
                if (ra0Var == null) {
                    throw ParserException.createForMalformedContainer("AviHeader not found", null);
                }
                this.g = ra0Var;
                this.f3865h = ((long) ra0Var.c) * ((long) ra0Var.a);
                ArrayList arrayList = new ArrayList();
                cva it = du5VarB.a.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    la0 la0Var = (la0) it.next();
                    if (la0Var.getType() == 1819440243) {
                        du5 du5Var = (du5) la0Var;
                        int i12 = i11 + 1;
                        ta0 ta0Var = (ta0) du5Var.a(ta0.class);
                        ay9 ay9Var = (ay9) du5Var.a(ay9.class);
                        if (ta0Var == null) {
                            te6.J0("Missing Stream Header");
                        } else {
                            if (ay9Var == null) {
                                te6.J0("Missing Stream Format");
                            } else {
                                long j3 = ta0Var.d;
                                long j4 = ((long) ta0Var.b) * 1000000;
                                i2 = i12;
                                long j5 = ta0Var.c;
                                int i13 = jya.a;
                                long jW = jya.W(j3, j4, j5, RoundingMode.DOWN);
                                b bVar = ay9Var.a;
                                mx3 mx3VarA = bVar.a();
                                mx3VarA.a = Integer.toString(i11);
                                int i14 = ta0Var.e;
                                if (i14 != 0) {
                                    mx3VarA.n = i14;
                                }
                                ey9 ey9Var = (ey9) du5Var.a(ey9.class);
                                if (ey9Var != null) {
                                    mx3VarA.b = ey9Var.a;
                                }
                                int i15 = rk6.i(bVar.n);
                                if (i15 == 1 || i15 == i7) {
                                    cha chaVarTrack = this.f.track(i11, i15);
                                    dv9.t(mx3VarA, chaVarTrack);
                                    this.f3865h = Math.max(this.f3865h, jW);
                                    v61Var = new v61(i11, ta0Var, chaVarTrack);
                                } else {
                                    v61Var = null;
                                }
                            }
                            if (v61Var != null) {
                                arrayList.add(v61Var);
                            }
                            i11 = i2;
                        }
                        i2 = i12;
                        v61Var = null;
                        if (v61Var != null) {
                            arrayList.add(v61Var);
                        }
                        i11 = i2;
                    }
                    i4 = 0;
                    i7 = 2;
                }
                int i16 = i4;
                this.f3866i = (v61[]) arrayList.toArray(new v61[i16]);
                this.f.endTracks();
                this.e = 3;
                return i16;
            case 3:
                if (this.m != -1) {
                    long position2 = di3Var.getPosition();
                    long j6 = this.m;
                    if (position2 != j6) {
                        this.j = j6;
                        return 0;
                    }
                }
                di3Var.peekFully(gl7Var.a, 0, 12);
                di3Var.resetPeekPosition();
                gl7Var.F(0);
                n3Var.getClass();
                n3Var.b = gl7Var.i();
                n3Var.c = gl7Var.i();
                n3Var.d = 0;
                int i17 = gl7Var.i();
                int i18 = n3Var.b;
                if (i18 == 1179011410) {
                    di3Var.skipFully(12);
                    return 0;
                }
                if (i18 != 1414744396 || i17 != 1769369453) {
                    this.j = di3Var.getPosition() + ((long) n3Var.c) + 8;
                    return 0;
                }
                long position3 = di3Var.getPosition();
                this.m = position3;
                this.n = position3 + ((long) n3Var.c) + 8;
                if (!this.p) {
                    ra0 ra0Var2 = this.g;
                    ra0Var2.getClass();
                    if ((ra0Var2.b & 16) == 16) {
                        this.e = 4;
                        this.j = this.n;
                        return 0;
                    }
                    this.f.f(new na0(this.f3865h));
                    this.p = true;
                }
                this.j = di3Var.getPosition() + 12;
                this.e = 6;
                return 0;
            case 4:
                di3Var.readFully(gl7Var.a, 0, 8);
                gl7Var.F(0);
                int i19 = gl7Var.i();
                int i20 = gl7Var.i();
                if (i19 != 829973609) {
                    this.j = di3Var.getPosition() + ((long) i20);
                    return 0;
                }
                this.e = 5;
                this.o = i20;
                return 0;
            case 5:
                gl7 gl7Var3 = new gl7(this.o);
                di3Var.readFully(gl7Var3.a, 0, this.o);
                if (gl7Var3.a() < 16) {
                    j = 0;
                } else {
                    int i21 = gl7Var3.b;
                    gl7Var3.G(8);
                    long jI = gl7Var3.i();
                    long j7 = this.m;
                    j = jI > j7 ? 0L : j7 + 8;
                    gl7Var3.F(i21);
                }
                while (gl7Var3.a() >= 16) {
                    int i22 = gl7Var3.i();
                    int i23 = gl7Var3.i();
                    long jI2 = ((long) gl7Var3.i()) + j;
                    gl7Var3.G(i6);
                    v61[] v61VarArr = this.f3866i;
                    int length = v61VarArr.length;
                    int i24 = 0;
                    while (true) {
                        if (i24 >= length) {
                            v61Var2 = null;
                            break;
                        }
                        v61Var2 = v61VarArr[i24];
                        if (v61Var2.c == i22 || v61Var2.d == i22) {
                            break;
                        }
                        i24++;
                    }
                    if (v61Var2 != null) {
                        boolean z2 = (i23 & 16) == 16;
                        if (v61Var2.l == -1) {
                            v61Var2.l = jI2;
                        }
                        if (z2) {
                            if (v61Var2.k == v61Var2.n.length) {
                                long[] jArr = v61Var2.m;
                                v61Var2.m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                int[] iArr = v61Var2.n;
                                v61Var2.n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                            }
                            long[] jArr2 = v61Var2.m;
                            int i25 = v61Var2.k;
                            jArr2[i25] = jI2;
                            v61Var2.n[i25] = v61Var2.j;
                            v61Var2.k = i25 + 1;
                        }
                        v61Var2.j++;
                    }
                    i6 = 4;
                }
                for (v61 v61Var4 : this.f3866i) {
                    v61Var4.m = Arrays.copyOf(v61Var4.m, v61Var4.k);
                    v61Var4.n = Arrays.copyOf(v61Var4.n, v61Var4.k);
                    if ((v61Var4.c & 1651965952) == 1651965952 && v61Var4.a.f != 0 && (i3 = v61Var4.k) > 0) {
                        v61Var4.f = i3;
                    }
                }
                this.p = true;
                int length2 = this.f3866i.length;
                fi3 fi3Var = this.f;
                long j8 = this.f3865h;
                if (length2 == 0) {
                    fi3Var.f(new na0(j8));
                } else {
                    fi3Var.f(new na0(this, j8, 0));
                }
                this.e = 6;
                this.j = this.m;
                return 0;
            case 6:
                if (di3Var.getPosition() >= this.n) {
                    return -1;
                }
                v61 v61Var5 = this.k;
                if (v61Var5 != null) {
                    int i26 = v61Var5.f4355h;
                    int iB = i26 - v61Var5.b.b(di3Var, i26, false);
                    v61Var5.f4355h = iB;
                    boolean z3 = iB == 0;
                    if (z3) {
                        if (v61Var5.g > 0) {
                            cha chaVar = v61Var5.b;
                            int i27 = v61Var5.f4356i;
                            chaVar.c((v61Var5.e * ((long) i27)) / ((long) v61Var5.f), Arrays.binarySearch(v61Var5.n, i27) >= 0 ? 1 : 0, v61Var5.g, 0, null);
                        }
                        v61Var5.f4356i++;
                    }
                    if (z3) {
                        this.k = null;
                    }
                    return 0;
                }
                if ((di3Var.getPosition() & 1) == 1) {
                    di3Var.skipFully(1);
                }
                di3Var.peekFully(gl7Var.a, 0, 12);
                gl7Var.F(0);
                int i28 = gl7Var.i();
                if (i28 == 1414744396) {
                    gl7Var.F(8);
                    di3Var.skipFully(gl7Var.i() == 1769369453 ? 12 : 8);
                    di3Var.resetPeekPosition();
                    return 0;
                }
                int i29 = gl7Var.i();
                if (i28 == 1263424842) {
                    this.j = di3Var.getPosition() + ((long) i29) + 8;
                    return 0;
                }
                di3Var.skipFully(8);
                di3Var.resetPeekPosition();
                for (v61 v61Var6 : this.f3866i) {
                    if (v61Var6.c == i28 || v61Var6.d == i28) {
                        v61Var3 = v61Var6;
                        break;
                    }
                }
                if (v61Var3 == null) {
                    this.j = di3Var.getPosition() + ((long) i29);
                    return 0;
                }
                v61Var3.g = i29;
                v61Var3.f4355h = i29;
                this.k = v61Var3;
                return 0;
            default:
                l2c.o();
                return 0;
        }
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        gl7 gl7Var = this.a;
        di3Var.peekFully(gl7Var.a, 0, 12);
        gl7Var.F(0);
        if (gl7Var.i() == 1179011410) {
            gl7Var.G(4);
            if (gl7Var.i() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (v61 v61Var : this.f3866i) {
            if (v61Var.k == 0) {
                v61Var.f4356i = 0;
            } else {
                v61Var.f4356i = v61Var.n[jya.e(v61Var.m, j, true)];
            }
        }
        if (j != 0) {
            this.e = 6;
        } else if (this.f3866i.length == 0) {
            this.e = 0;
        } else {
            this.e = 3;
        }
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
