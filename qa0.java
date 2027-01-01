package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qa0 implements ci3 {
    public int c;
    public sa0 e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3945h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w61 f3946i;
    public int m;
    public boolean n;
    public final hl7 a = new hl7(12);
    public final n3 b = new n3(3);
    public gi3 d = new bs8(9);
    public w61[] g = new w61[0];
    public long k = -1;
    public long l = -1;
    public int j = -1;
    public long f = C.TIME_UNSET;

    /* JADX WARN: Code duplicated, block: B:159:0x0369  */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws ParserException, EOFException, InterruptedIOException {
        boolean z;
        w61 w61Var;
        w61 w61Var2;
        long j = this.f3945h;
        if (j != -1) {
            long j2 = ((z72) ei3Var).d;
            if (j < j2 || j > PlaybackStateCompat.ACTION_SET_REPEAT_MODE + j2) {
                sp3Var.b = j;
                z = true;
            } else {
                ((z72) ei3Var).skipFully((int) (j - j2));
                z = false;
            }
        } else {
            z = false;
        }
        this.f3945h = -1L;
        if (z) {
            return 1;
        }
        int i2 = this.c;
        w61 w61Var3 = null;
        n3 n3Var = this.b;
        int i3 = 2;
        hl7 hl7Var = this.a;
        switch (i2) {
            case 0:
                if (!d(ei3Var)) {
                    throw ParserException.createForMalformedContainer("AVI Header List not found", null);
                }
                ((z72) ei3Var).skipFully(12);
                this.c = 1;
                return 0;
            case 1:
                ((z72) ei3Var).readFully(hl7Var.a, 0, 12, false);
                hl7Var.A(0);
                n3Var.b = hl7Var.f();
                n3Var.c = hl7Var.f();
                n3Var.d = 0;
                if (n3Var.b != 1414744396) {
                    throw ParserException.createForMalformedContainer("LIST expected, found: " + n3Var.b, null);
                }
                int iF = hl7Var.f();
                n3Var.d = iF;
                if (iF == 1819436136) {
                    this.j = n3Var.c;
                    this.c = 2;
                    return 0;
                }
                throw ParserException.createForMalformedContainer("hdrl expected, found: " + n3Var.d, null);
            case 2:
                int i4 = this.j - 4;
                hl7 hl7Var2 = new hl7(i4);
                ((z72) ei3Var).readFully(hl7Var2.a, 0, i4, false);
                eu5 eu5VarB = eu5.b(1819436136, hl7Var2);
                int i5 = eu5VarB.b;
                if (i5 != 1819436136) {
                    throw ParserException.createForMalformedContainer("Unexpected header list type " + i5, null);
                }
                sa0 sa0Var = (sa0) eu5VarB.a(sa0.class);
                if (sa0Var == null) {
                    throw ParserException.createForMalformedContainer("AviHeader not found", null);
                }
                this.e = sa0Var;
                this.f = ((long) sa0Var.c) * ((long) sa0Var.a);
                ArrayList arrayList = new ArrayList();
                cva it = eu5VarB.a.iterator();
                int i6 = 0;
                while (it.hasNext()) {
                    ma0 ma0Var = (ma0) it.next();
                    if (ma0Var.getType() == 1819440243) {
                        eu5 eu5Var = (eu5) ma0Var;
                        int i7 = i6 + 1;
                        ua0 ua0Var = (ua0) eu5Var.a(ua0.class);
                        by9 by9Var = (by9) eu5Var.a(by9.class);
                        if (ua0Var == null || by9Var == null) {
                            hw6.u0();
                        } else {
                            long jD = iya.D(ua0Var.d, ((long) ua0Var.b) * 1000000, ua0Var.c);
                            ox3 ox3Var = by9Var.a;
                            nx3 nx3VarA = ox3Var.a();
                            nx3VarA.a = Integer.toString(i6);
                            int i8 = ua0Var.e;
                            if (i8 != 0) {
                                nx3VarA.l = i8;
                            }
                            fy9 fy9Var = (fy9) eu5Var.a(fy9.class);
                            if (fy9Var != null) {
                                nx3VarA.b = fy9Var.a;
                            }
                            int iF2 = qk6.f(ox3Var.l);
                            if (iF2 == 1 || iF2 == i3) {
                                dha dhaVarMo564track = this.d.mo564track(i6, iF2);
                                dhaVarMo564track.b(new ox3(nx3VarA));
                                w61 w61Var4 = new w61(i6, iF2, jD, ua0Var.d, dhaVarMo564track);
                                this.f = jD;
                                w61Var = w61Var4;
                            }
                            if (w61Var != null) {
                                arrayList.add(w61Var);
                            }
                            i6 = i7;
                        }
                        w61Var = null;
                        if (w61Var != null) {
                            arrayList.add(w61Var);
                        }
                        i6 = i7;
                    }
                    i3 = 2;
                }
                this.g = (w61[]) arrayList.toArray(new w61[0]);
                this.d.endTracks();
                this.c = 3;
                return 0;
            case 3:
                long j3 = this.k;
                if (j3 != -1 && ((z72) ei3Var).d != j3) {
                    this.f3945h = j3;
                    return 0;
                }
                ((z72) ei3Var).peekFully(hl7Var.a, 0, 12, false);
                z72 z72Var = (z72) ei3Var;
                z72Var.f = 0;
                hl7Var.A(0);
                n3Var.b = hl7Var.f();
                n3Var.c = hl7Var.f();
                n3Var.d = 0;
                int iF3 = hl7Var.f();
                int i9 = n3Var.b;
                if (i9 == 1179011410) {
                    z72Var.skipFully(12);
                    return 0;
                }
                if (i9 != 1414744396 || iF3 != 1769369453) {
                    this.f3945h = z72Var.d + ((long) n3Var.c) + 8;
                    return 0;
                }
                long j4 = z72Var.d;
                this.k = j4;
                this.l = j4 + ((long) n3Var.c) + 8;
                if (!this.n) {
                    sa0 sa0Var2 = this.e;
                    sa0Var2.getClass();
                    if ((sa0Var2.b & 16) == 16) {
                        this.c = 4;
                        this.f3945h = this.l;
                        return 0;
                    }
                    this.d.h(new oa0(this.f));
                    this.n = true;
                }
                this.f3945h = z72Var.d + 12;
                this.c = 6;
                return 0;
            case 4:
                ((z72) ei3Var).readFully(hl7Var.a, 0, 8, false);
                hl7Var.A(0);
                int iF4 = hl7Var.f();
                int iF5 = hl7Var.f();
                if (iF4 != 829973609) {
                    this.f3945h = ((z72) ei3Var).d + ((long) iF5);
                    return 0;
                }
                this.c = 5;
                this.m = iF5;
                return 0;
            case 5:
                hl7 hl7Var3 = new hl7(this.m);
                ((z72) ei3Var).readFully(hl7Var3.a, 0, this.m, false);
                long j5 = 0;
                if (hl7Var3.a() >= 16) {
                    int i10 = hl7Var3.b;
                    hl7Var3.B(8);
                    long jF = hl7Var3.f();
                    long j6 = this.k;
                    j5 = jF <= j6 ? j6 + 8 : 0L;
                    hl7Var3.A(i10);
                }
                while (hl7Var3.a() >= 16) {
                    int iF6 = hl7Var3.f();
                    int iF7 = hl7Var3.f();
                    long jF2 = ((long) hl7Var3.f()) + j5;
                    hl7Var3.f();
                    w61[] w61VarArr = this.g;
                    int length = w61VarArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            w61Var2 = null;
                            break;
                        }
                        w61Var2 = w61VarArr[i11];
                        if (w61Var2.b == iF6 || w61Var2.c == iF6) {
                            break;
                        }
                        i11++;
                    }
                    if (w61Var2 != null) {
                        if ((iF7 & 16) == 16) {
                            if (w61Var2.j == w61Var2.l.length) {
                                long[] jArr = w61Var2.k;
                                w61Var2.k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                int[] iArr = w61Var2.l;
                                w61Var2.l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                            }
                            long[] jArr2 = w61Var2.k;
                            int i12 = w61Var2.j;
                            jArr2[i12] = jF2;
                            w61Var2.l[i12] = w61Var2.f4456i;
                            w61Var2.j = i12 + 1;
                        }
                        w61Var2.f4456i++;
                    }
                }
                for (w61 w61Var5 : this.g) {
                    w61Var5.k = Arrays.copyOf(w61Var5.k, w61Var5.j);
                    w61Var5.l = Arrays.copyOf(w61Var5.l, w61Var5.j);
                }
                this.n = true;
                this.d.h(new oa0(this, this.f, 0));
                this.c = 6;
                this.f3945h = this.k;
                return 0;
            case 6:
                if (((z72) ei3Var).d >= this.l) {
                    return -1;
                }
                w61 w61Var6 = this.f3946i;
                if (w61Var6 != null) {
                    int i13 = w61Var6.g;
                    int iA = i13 - w61Var6.a.a(ei3Var, i13, false);
                    w61Var6.g = iA;
                    boolean z2 = iA == 0;
                    if (z2) {
                        if (w61Var6.f > 0) {
                            dha dhaVar = w61Var6.a;
                            int i14 = w61Var6.f4455h;
                            dhaVar.c((w61Var6.d * ((long) i14)) / ((long) w61Var6.e), Arrays.binarySearch(w61Var6.l, i14) >= 0 ? 1 : 0, w61Var6.f, 0, null);
                        }
                        w61Var6.f4455h++;
                    }
                    if (z2) {
                        this.f3946i = null;
                    }
                    return 0;
                }
                z72 z72Var2 = (z72) ei3Var;
                if ((z72Var2.d & 1) == 1) {
                    z72Var2.skipFully(1);
                }
                z72Var2.peekFully(hl7Var.a, 0, 12, false);
                hl7Var.A(0);
                int iF8 = hl7Var.f();
                if (iF8 == 1414744396) {
                    hl7Var.A(8);
                    z72Var2.skipFully(hl7Var.f() == 1769369453 ? 12 : 8);
                    z72Var2.f = 0;
                    return 0;
                }
                int iF9 = hl7Var.f();
                if (iF8 == 1263424842) {
                    this.f3945h = z72Var2.d + ((long) iF9) + 8;
                    return 0;
                }
                z72Var2.skipFully(8);
                z72Var2.f = 0;
                for (w61 w61Var7 : this.g) {
                    if (w61Var7.b == iF8 || w61Var7.c == iF8) {
                        w61Var3 = w61Var7;
                        break;
                    }
                }
                if (w61Var3 == null) {
                    this.f3945h = z72Var2.d + ((long) iF9);
                    return 0;
                }
                w61Var3.f = iF9;
                w61Var3.g = iF9;
                this.f3946i = w61Var3;
                return 0;
            default:
                l2c.o();
                return 0;
        }
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.c = 0;
        this.d = gi3Var;
        this.f3945h = -1L;
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        hl7 hl7Var = this.a;
        ei3Var.peekFully(hl7Var.a, 0, 12);
        hl7Var.A(0);
        if (hl7Var.f() == 1179011410) {
            hl7Var.B(4);
            if (hl7Var.f() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        this.f3945h = -1L;
        this.f3946i = null;
        for (w61 w61Var : this.g) {
            if (w61Var.j == 0) {
                w61Var.f4455h = 0;
            } else {
                w61Var.f4455h = w61Var.l[iya.e(w61Var.k, j, true)];
            }
        }
        if (j != 0) {
            this.c = 6;
        } else if (this.g.length == 0) {
            this.c = 0;
        } else {
            this.c = 3;
        }
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
