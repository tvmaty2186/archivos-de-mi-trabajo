package defpackage;

import android.os.Handler;
import android.util.Pair;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class re6 {
    public final hda a = new hda();
    public final jda b = new jda();
    public final r52 c;
    public final Handler d;
    public long e;
    public int f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public me6 f4042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public me6 f4043i;
    public me6 j;
    public int k;
    public Object l;
    public long m;

    public re6(r52 r52Var, Handler handler) {
        this.c = r52Var;
        this.d = handler;
    }

    public static ye6 l(kda kdaVar, Object obj, long j, long j2, jda jdaVar, hda hdaVar) {
        kdaVar.g(obj, hdaVar);
        kdaVar.n(hdaVar.c, jdaVar);
        int iB = kdaVar.b(obj);
        while (hdaVar.d == 0) {
            sd sdVar = hdaVar.g;
            if (sdVar.a <= 0 || !hdaVar.g(sdVar.d) || hdaVar.c(0L) != -1) {
                break;
            }
            int i2 = iB + 1;
            if (iB >= jdaVar.o) {
                break;
            }
            kdaVar.f(i2, hdaVar, true);
            obj = hdaVar.b;
            obj.getClass();
            iB = i2;
        }
        kdaVar.g(obj, hdaVar);
        int iC = hdaVar.c(j);
        return iC == -1 ? new ye6(obj, j2, hdaVar.b(j)) : new ye6(obj, iC, hdaVar.f(iC), j2, -1);
    }

    public final me6 a() {
        me6 me6Var = this.f4042h;
        if (me6Var == null) {
            return null;
        }
        if (me6Var == this.f4043i) {
            this.f4043i = me6Var.l;
        }
        me6Var.f();
        int i2 = this.k - 1;
        this.k = i2;
        if (i2 == 0) {
            this.j = null;
            me6 me6Var2 = this.f4042h;
            this.l = me6Var2.b;
            this.m = me6Var2.f.a.d;
        }
        this.f4042h = this.f4042h.l;
        j();
        return this.f4042h;
    }

    public final void b() {
        if (this.k == 0) {
            return;
        }
        me6 me6Var = this.f4042h;
        jna.i(me6Var);
        this.l = me6Var.b;
        this.m = me6Var.f.a.d;
        while (me6Var != null) {
            me6Var.f();
            me6Var = me6Var.l;
        }
        this.f4042h = null;
        this.j = null;
        this.f4043i = null;
        this.k = 0;
        j();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
    public final pe6 c(kda kdaVar, me6 me6Var, long j) {
        kda kdaVar2;
        long jLongValue;
        boolean z;
        Object obj;
        long j2;
        long j3;
        long j4;
        long j5;
        pe6 pe6Var = me6Var.f;
        long j6 = me6Var.o;
        long j7 = pe6Var.e;
        long j8 = pe6Var.c;
        long j9 = (j6 + j7) - j;
        boolean z2 = pe6Var.g;
        ye6 ye6Var = pe6Var.a;
        hda hdaVar = this.a;
        if (!z2) {
            boolean z3 = true;
            Object obj2 = ye6Var.a;
            int i2 = ye6Var.e;
            kdaVar.g(obj2, hdaVar);
            if (!ye6Var.a()) {
                int iF = hdaVar.f(i2);
                if (!hdaVar.g(i2) || hdaVar.e(i2, iF) != 3) {
                    z3 = false;
                }
                if (iF != hdaVar.g.a(i2).b && !z3) {
                    return e(kdaVar, ye6Var.a, ye6Var.e, iF, pe6Var.e, ye6Var.d);
                }
                kdaVar.g(obj2, hdaVar);
                long jD = hdaVar.d(i2);
                return f(kdaVar, ye6Var.a, jD == Long.MIN_VALUE ? hdaVar.d : jD + hdaVar.g.a(i2).g, pe6Var.e, ye6Var.d);
            }
            int i3 = ye6Var.b;
            int i4 = hdaVar.g.a(i3).b;
            if (i4 == -1) {
                return null;
            }
            int iA = hdaVar.g.a(i3).a(ye6Var.c);
            if (iA < i4) {
                return e(kdaVar, ye6Var.a, i3, iA, pe6Var.c, ye6Var.d);
            }
            if (j8 == C.TIME_UNSET) {
                kdaVar2 = kdaVar;
                Pair pairJ = kdaVar2.j(this.b, hdaVar, hdaVar.c, C.TIME_UNSET, Math.max(0L, j9));
                if (pairJ == null) {
                    return null;
                }
                jLongValue = ((Long) pairJ.second).longValue();
            } else {
                kdaVar2 = kdaVar;
                jLongValue = j8;
            }
            int i5 = ye6Var.b;
            kdaVar2.g(obj2, hdaVar);
            long jD2 = hdaVar.d(i5);
            return f(kdaVar2, ye6Var.a, Math.max(jD2 == Long.MIN_VALUE ? hdaVar.d : jD2 + hdaVar.g.a(i5).g, jLongValue), pe6Var.c, ye6Var.d);
        }
        long j10 = 0;
        int iD = kdaVar.d(kdaVar.b(ye6Var.a), this.a, this.b, this.f, this.g);
        if (iD == -1) {
            return null;
        }
        int i6 = kdaVar.f(iD, hdaVar, true).c;
        Object obj3 = hdaVar.b;
        obj3.getClass();
        long j11 = ye6Var.d;
        if (kdaVar.m(i6, this.b, 0L).n == iD) {
            z = true;
            Pair pairJ2 = kdaVar.j(this.b, this.a, i6, C.TIME_UNSET, Math.max(0L, j9));
            if (pairJ2 == null) {
                return null;
            }
            Object obj4 = pairJ2.first;
            long jLongValue2 = ((Long) pairJ2.second).longValue();
            me6 me6Var2 = me6Var.l;
            if (me6Var2 == null || !me6Var2.b.equals(obj4)) {
                j5 = this.e;
                this.e = 1 + j5;
            } else {
                j5 = me6Var2.f.a.d;
            }
            obj = obj4;
            j2 = jLongValue2;
            j11 = j5;
            j10 = -9223372036854775807L;
        } else {
            z = true;
            obj = obj3;
            j2 = 0;
        }
        ye6 ye6VarL = l(kdaVar, obj, j2, j11, this.b, this.a);
        if (j10 == C.TIME_UNSET || j8 == C.TIME_UNSET) {
            j3 = j2;
            j4 = j10;
        } else {
            boolean z4 = (kdaVar.g(ye6Var.a, hdaVar).g.a <= 0 || !hdaVar.g(hdaVar.g.d)) ? false : z;
            if (ye6VarL.a() && z4) {
                j3 = j2;
                j4 = j8;
            } else if (z4) {
                j4 = j10;
                j3 = j8;
            } else {
                j3 = j2;
                j4 = j10;
            }
        }
        return d(kdaVar, ye6VarL, j4, j3);
    }

    public final pe6 d(kda kdaVar, ye6 ye6Var, long j, long j2) {
        kdaVar.g(ye6Var.a, this.a);
        boolean zA = ye6Var.a();
        Object obj = ye6Var.a;
        return zA ? e(kdaVar, obj, ye6Var.b, ye6Var.c, j, ye6Var.d) : f(kdaVar, obj, j2, j, ye6Var.d);
    }

    public final pe6 e(kda kdaVar, Object obj, int i2, int i3, long j, long j2) {
        ye6 ye6Var = new ye6(obj, i2, i3, j2, -1);
        hda hdaVar = this.a;
        long jA = kdaVar.g(obj, hdaVar).a(i2, i3);
        long jMax = i3 == hdaVar.f(i2) ? hdaVar.g.b : 0L;
        boolean zG = hdaVar.g(i2);
        if (jA != C.TIME_UNSET && jMax >= jA) {
            jMax = Math.max(0L, jA - 1);
        }
        return new pe6(ye6Var, jMax, j, C.TIME_UNSET, jA, zG, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bf  */
    public final pe6 f(kda kdaVar, Object obj, long j, long j2, long j3) {
        boolean z;
        boolean z2;
        long j4;
        long jD;
        long j5;
        long jMax;
        hda hdaVar = this.a;
        kdaVar.g(obj, hdaVar);
        int iB = hdaVar.b(j);
        int i2 = 1;
        if (iB == -1) {
            sd sdVar = hdaVar.g;
            if (sdVar.a <= 0 || !hdaVar.g(sdVar.d)) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else if (hdaVar.g(iB) && hdaVar.d(iB) == hdaVar.d) {
            qd qdVarA = hdaVar.g.a(iB);
            int i3 = qdVarA.b;
            if (i3 == -1) {
                z = true;
                break;
            }
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    z = false;
                    break;
                }
                int i5 = qdVarA.e[i4];
                if (i5 == 0 || i5 == 1) {
                    z = true;
                    break;
                }
                i4++;
            }
            if (z) {
                z2 = false;
            } else {
                z2 = true;
                iB = -1;
            }
        } else {
            z2 = false;
        }
        ye6 ye6Var = new ye6(obj, j3, iB);
        boolean z3 = !ye6Var.a() && iB == -1;
        boolean zI = i(kdaVar, ye6Var);
        boolean zH = h(kdaVar, ye6Var, z3);
        boolean z4 = iB != -1 && hdaVar.g(iB);
        if (iB == -1) {
            if (z2) {
                jD = hdaVar.d;
            } else {
                j4 = -9223372036854775807L;
            }
            if (j4 != C.TIME_UNSET || j4 == Long.MIN_VALUE) {
                j5 = hdaVar.d;
            } else {
                j5 = j4;
            }
            if (j5 != C.TIME_UNSET || j < j5) {
                jMax = j;
            } else {
                if (!zH && z2) {
                    i2 = 0;
                }
                jMax = Math.max(0L, j5 - ((long) i2));
            }
            return new pe6(ye6Var, jMax, j2, j4, j5, z4, z3, zI, zH);
        }
        jD = hdaVar.d(iB);
        j4 = jD;
        if (j4 != C.TIME_UNSET) {
            j5 = hdaVar.d;
        } else {
            j5 = hdaVar.d;
        }
        if (j5 != C.TIME_UNSET) {
            jMax = j;
        } else {
            jMax = j;
        }
        return new pe6(ye6Var, jMax, j2, j4, j5, z4, z3, zI, zH);
    }

    public final pe6 g(kda kdaVar, pe6 pe6Var) {
        long jA;
        ye6 ye6Var = pe6Var.a;
        boolean zA = ye6Var.a();
        int i2 = ye6Var.e;
        boolean zG = false;
        boolean z = !zA && i2 == -1;
        int i3 = ye6Var.b;
        boolean zI = i(kdaVar, ye6Var);
        boolean zH = h(kdaVar, ye6Var, z);
        Object obj = ye6Var.a;
        hda hdaVar = this.a;
        kdaVar.g(obj, hdaVar);
        long jD = (ye6Var.a() || i2 == -1) ? -9223372036854775807L : hdaVar.d(i2);
        if (ye6Var.a()) {
            jA = hdaVar.a(i3, ye6Var.c);
        } else {
            jA = (jD == C.TIME_UNSET || jD == Long.MIN_VALUE) ? hdaVar.d : jD;
        }
        if (ye6Var.a()) {
            zG = hdaVar.g(i3);
        } else if (i2 != -1 && hdaVar.g(i2)) {
            zG = true;
        }
        return new pe6(ye6Var, pe6Var.b, pe6Var.c, jD, jA, zG, z, zI, zH);
    }

    public final boolean h(kda kdaVar, ye6 ye6Var, boolean z) {
        int iB = kdaVar.b(ye6Var.a);
        if (!kdaVar.m(kdaVar.f(iB, this.a, false).c, this.b, 0L).f3400h) {
            if (kdaVar.d(iB, this.a, this.b, this.f, this.g) == -1 && z) {
                return true;
            }
        }
        return false;
    }

    public final boolean i(kda kdaVar, ye6 ye6Var) {
        boolean z = !ye6Var.a() && ye6Var.e == -1;
        Object obj = ye6Var.a;
        if (z) {
            if (kdaVar.m(kdaVar.g(obj, this.a).c, this.b, 0L).o == kdaVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (me6 me6Var = this.f4042h; me6Var != null; me6Var = me6Var.l) {
            ev4VarBuilder.d(me6Var.f.a);
        }
        me6 me6Var2 = this.f4043i;
        this.d.post(new bw4(this, 9, ev4VarBuilder, me6Var2 == null ? null : me6Var2.f.a));
    }

    public final boolean k(me6 me6Var) {
        boolean z = false;
        jna.h(me6Var != null);
        if (me6Var.equals(this.j)) {
            return false;
        }
        this.j = me6Var;
        while (true) {
            me6Var = me6Var.l;
            if (me6Var == null) {
                break;
            }
            if (me6Var == this.f4043i) {
                this.f4043i = this.f4042h;
                z = true;
            }
            me6Var.f();
            this.k--;
        }
        me6 me6Var2 = this.j;
        if (me6Var2.l != null) {
            me6Var2.b();
            me6Var2.l = null;
            me6Var2.c();
        }
        j();
        return z;
    }

    public final ye6 m(kda kdaVar, Object obj, long j) {
        long j2;
        int iB;
        Object obj2 = obj;
        hda hdaVar = this.a;
        int i2 = kdaVar.g(obj2, hdaVar).c;
        Object obj3 = this.l;
        if (obj3 == null || (iB = kdaVar.b(obj3)) == -1 || kdaVar.f(iB, hdaVar, false).c != i2) {
            me6 me6Var = this.f4042h;
            while (true) {
                if (me6Var == null) {
                    me6 me6Var2 = this.f4042h;
                    while (true) {
                        if (me6Var2 == null) {
                            j2 = this.e;
                            this.e = 1 + j2;
                            if (this.f4042h != null) {
                                break;
                            }
                            this.l = obj2;
                            this.m = j2;
                            break;
                        }
                        int iB2 = kdaVar.b(me6Var2.b);
                        if (iB2 != -1 && kdaVar.f(iB2, hdaVar, false).c == i2) {
                            j2 = me6Var2.f.a.d;
                            break;
                        }
                        me6Var2 = me6Var2.l;
                    }
                } else {
                    if (me6Var.b.equals(obj2)) {
                        j2 = me6Var.f.a.d;
                        break;
                    }
                    me6Var = me6Var.l;
                }
            }
        } else {
            j2 = this.m;
        }
        kdaVar.g(obj2, hdaVar);
        int i3 = hdaVar.c;
        jda jdaVar = this.b;
        kdaVar.n(i3, jdaVar);
        boolean z = false;
        for (int iB3 = kdaVar.b(obj); iB3 >= jdaVar.n; iB3--) {
            kdaVar.f(iB3, hdaVar, true);
            boolean z2 = hdaVar.g.a > 0;
            z |= z2;
            if (hdaVar.c(hdaVar.d) != -1) {
                obj2 = hdaVar.b;
                obj2.getClass();
            }
            if (z && (!z2 || hdaVar.d != 0)) {
                break;
            }
        }
        return l(kdaVar, obj2, j, j2, this.b, this.a);
    }

    public final boolean n(kda kdaVar) {
        kda kdaVar2;
        me6 me6Var;
        me6 me6Var2 = this.f4042h;
        if (me6Var2 == null) {
            return true;
        }
        int iB = kdaVar.b(me6Var2.b);
        while (true) {
            kdaVar2 = kdaVar;
            iB = kdaVar2.d(iB, this.a, this.b, this.f, this.g);
            while (true) {
                me6Var = me6Var2.l;
                if (me6Var == null || me6Var2.f.g) {
                    break;
                }
                me6Var2 = me6Var;
            }
            if (iB == -1 || me6Var == null || kdaVar2.b(me6Var.b) != iB) {
                break;
            }
            me6Var2 = me6Var;
            kdaVar = kdaVar2;
        }
        boolean zK = k(me6Var2);
        me6Var2.f = g(kdaVar2, me6Var2.f);
        return !zK;
    }

    public final boolean o(kda kdaVar, long j, long j2) {
        boolean zK;
        pe6 pe6VarG;
        me6 me6Var = this.f4042h;
        me6 me6Var2 = null;
        while (me6Var != null) {
            pe6 pe6Var = me6Var.f;
            if (me6Var2 != null) {
                pe6 pe6VarC = c(kdaVar, me6Var2, j);
                if (pe6VarC == null) {
                    zK = k(me6Var2);
                } else if (pe6Var.b == pe6VarC.b && pe6Var.a.equals(pe6VarC.a)) {
                    pe6VarG = pe6VarC;
                } else {
                    zK = k(me6Var2);
                }
                return !zK;
            }
            pe6VarG = g(kdaVar, pe6Var);
            long j3 = pe6VarG.e;
            me6Var.f = pe6VarG.a(pe6Var.c);
            long j4 = pe6Var.e;
            if (j4 == C.TIME_UNSET || j4 == j3) {
                me6Var2 = me6Var;
                me6Var = me6Var.l;
            } else {
                me6Var.h();
                boolean z = me6Var == this.f4043i && !me6Var.f.f && (j2 == Long.MIN_VALUE || j2 >= ((j3 > C.TIME_UNSET ? 1 : (j3 == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : me6Var.o + j3));
                if (k(me6Var) || z) {
                    return false;
                }
            }
        }
        return true;
    }
}
