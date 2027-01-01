package defpackage;

import android.os.Trace;
import androidx.collection.b;
import androidx.compose.runtime.InvalidationResult;
import androidx.compose.runtime.c;
import androidx.compose.runtime.d;
import androidx.compose.runtime.h;
import androidx.compose.runtime.internal.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class am1 implements or1, xl1 {
    public final yl1 a;
    public final i0 b;
    public final AtomicReference c = new AtomicReference(null);
    public final Object d = new Object();
    public final vr6 e;
    public final mn9 f;
    public final si5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ur6 f76h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ur6 f77i;
    public final si5 j;
    public final c41 k;
    public final c41 l;
    public final si5 m;
    public si5 n;
    public boolean o;
    public final bs8 p;
    public final d q;
    public boolean r;
    public Function2 s;

    public am1(yl1 yl1Var, i0 i0Var) {
        this.a = yl1Var;
        this.b = i0Var;
        vr6 vr6Var = new vr6(new ur6());
        this.e = vr6Var;
        mn9 mn9Var = new mn9();
        if (yl1Var.c()) {
            mn9Var.j = new ir6();
        }
        if (yl1Var.e()) {
            mn9Var.c();
        }
        this.f = mn9Var;
        this.g = new si5(18);
        this.f76h = new ur6();
        this.f77i = new ur6();
        this.j = new si5(18);
        c41 c41Var = new c41();
        this.k = c41Var;
        c41 c41Var2 = new c41();
        this.l = c41Var2;
        this.m = new si5(18);
        this.n = new si5(18);
        this.p = new bs8(6);
        d dVar = new d(i0Var, yl1Var, mn9Var, vr6Var, c41Var, c41Var2, this);
        yl1Var.k(dVar);
        this.q = dVar;
        a aVar = c.a;
    }

    @Override // defpackage.xl1
    public final boolean a() {
        return this.r;
    }

    @Override // defpackage.xl1
    public final void b(Function2 function2) {
        if (this.r) {
            n39.K("The composition is disposed");
            throw null;
        }
        this.s = function2;
        this.a.a(this, (a) function2);
    }

    public final void c() {
        this.c.set(null);
        this.k.f403i.c0();
        this.l.f403i.c0();
        vr6 vr6Var = this.e;
        if (vr6Var.a.b()) {
            return;
        }
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        if (vr6Var.a.b()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            androidx.collection.a aVar = new androidx.collection.a(vr6Var);
            while (aVar.hasNext()) {
                sr8 sr8Var = (sr8) aVar.next();
                aVar.remove();
                sr8Var.c();
            }
            Unit unit = Unit.a;
        } finally {
            Trace.endSection();
        }
    }

    public final void d(Object obj, boolean z) {
        Object objE = ((sr6) this.g.b).e(obj);
        if (objE == null) {
            return;
        }
        boolean z2 = objE instanceof ur6;
        ur6 ur6Var = this.f76h;
        ur6 ur6Var2 = this.f77i;
        si5 si5Var = this.m;
        if (!z2) {
            to8 to8Var = (to8) objE;
            if (si5Var.B(obj, to8Var) || to8Var.b(obj) == InvalidationResult.IGNORED) {
                return;
            }
            if (to8Var.g == null || z) {
                ur6Var.d(to8Var);
                return;
            } else {
                ur6Var2.d(to8Var);
                return;
            }
        }
        ur6 ur6Var3 = (ur6) objE;
        Object[] objArr = ur6Var3.b;
        long[] jArr = ur6Var3.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        to8 to8Var2 = (to8) objArr[(i2 << 3) + i4];
                        if (!si5Var.B(obj, to8Var2) && to8Var2.b(obj) != InvalidationResult.IGNORED) {
                            if (to8Var2.g == null || z) {
                                ur6Var.d(to8Var2);
                            } else {
                                ur6Var2.d(to8Var2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.xl1
    public final void dispose() {
        synchronized (this.d) {
            try {
                d dVar = this.q;
                if (dVar.E) {
                    n39.K("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!this.r) {
                    this.r = true;
                    a aVar = c.b;
                    c41 c41Var = dVar.K;
                    if (c41Var != null) {
                        g(c41Var);
                    }
                    boolean z = this.f.b > 0;
                    if (z || !this.e.a.b()) {
                        kfa kfaVar = new kfa(this.e);
                        if (z) {
                            on9 on9VarF = this.f.f();
                            try {
                                iw6.T(on9VarF, kfaVar);
                                Unit unit = Unit.a;
                                on9VarF.e(true);
                                this.b.a();
                                this.b.h();
                                kfaVar.e();
                            } catch (Throwable th) {
                                on9VarF.e(false);
                                throw th;
                            }
                        }
                        kfaVar.d();
                    }
                    this.q.l();
                }
                Unit unit2 = Unit.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.a.o(this);
    }

    /* JADX WARN: Code duplicated, block: B:220:0x0126 A[EDGE_INSN: B:220:0x0126->B:215:0x0126 BREAK  A[LOOP:13: B:63:0x0159->B:74:0x018d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x018d A[LOOP:13: B:63:0x0159->B:74:0x018d, LOOP_END] */
    public final void e(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean zA;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean zB;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c2;
        long j8;
        int i2;
        int i3;
        boolean z2 = set instanceof androidx.compose.runtime.collection.a;
        si5 si5Var = this.j;
        Object obj = null;
        int i4 = 8;
        if (z2) {
            b bVar = ((androidx.compose.runtime.collection.a) set).a;
            Object[] objArr = bVar.b;
            long[] jArr9 = bVar.a;
            int length = jArr9.length - 2;
            if (length >= 0) {
                int i5 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr9[i5];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i5 << 3) + i7];
                                c2 = c3;
                                if (obj2 instanceof to8) {
                                    ((to8) obj2).b(obj);
                                } else {
                                    d(obj2, z);
                                    Object objE = ((sr6) si5Var.b).e(obj2);
                                    if (objE != null) {
                                        if (objE instanceof ur6) {
                                            ur6 ur6Var = (ur6) objE;
                                            Object[] objArr2 = ur6Var.b;
                                            long[] jArr10 = ur6Var.a;
                                            int length2 = jArr10.length - 2;
                                            if (length2 >= 0) {
                                                int i8 = i4;
                                                i2 = length;
                                                int i9 = 0;
                                                while (true) {
                                                    long j10 = jArr10[i9];
                                                    j8 = j9;
                                                    long[] jArr11 = jArr10;
                                                    if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                                        int i11 = 0;
                                                        while (i11 < i10) {
                                                            if ((j10 & 255) < 128) {
                                                                d((h) objArr2[(i9 << 3) + i11], z);
                                                            }
                                                            j10 >>= i8;
                                                            i11++;
                                                            jArr9 = jArr9;
                                                        }
                                                        jArr8 = jArr9;
                                                        if (i10 != i8) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr8 = jArr9;
                                                    }
                                                    if (i9 == length2) {
                                                        break;
                                                    }
                                                    i9++;
                                                    jArr10 = jArr11;
                                                    j9 = j8;
                                                    jArr9 = jArr8;
                                                    i8 = 8;
                                                }
                                            }
                                        } else {
                                            jArr8 = jArr9;
                                            j8 = j9;
                                            i2 = length;
                                            d((h) objE, z);
                                        }
                                    }
                                    i3 = 8;
                                }
                                jArr8 = jArr9;
                                j8 = j9;
                                i2 = length;
                                i3 = 8;
                            } else {
                                jArr8 = jArr9;
                                c2 = c3;
                                j8 = j9;
                                i2 = length;
                                i3 = i4;
                            }
                            j9 = j8 >> i3;
                            i7++;
                            length = i2;
                            i4 = i3;
                            c3 = c2;
                            jArr9 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr9;
                        c = c3;
                        int i12 = length;
                        if (i6 != i4) {
                            break;
                        } else {
                            length = i12;
                        }
                    } else {
                        jArr7 = jArr9;
                        c = 7;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    jArr9 = jArr7;
                    obj = null;
                    i4 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof to8) {
                    ((to8) obj3).b(null);
                } else {
                    d(obj3, z);
                    Object objE2 = ((sr6) si5Var.b).e(obj3);
                    if (objE2 != null) {
                        if (objE2 instanceof ur6) {
                            ur6 ur6Var2 = (ur6) objE2;
                            Object[] objArr3 = ur6Var2.b;
                            long[] jArr12 = ur6Var2.a;
                            int length3 = jArr12.length - 2;
                            if (length3 >= 0) {
                                int i13 = 0;
                                while (true) {
                                    long j11 = jArr12[i13];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i13 != length3) {
                                            break;
                                            break;
                                        }
                                        i13++;
                                    } else {
                                        int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                        for (int i15 = 0; i15 < i14; i15++) {
                                            if ((j11 & 255) < 128) {
                                                d((h) objArr3[(i13 << 3) + i15], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i14 != 8) {
                                            break;
                                        } else if (i13 != length3) {
                                            break;
                                        } else {
                                            i13++;
                                        }
                                    }
                                }
                            }
                        } else {
                            d((h) objE2, z);
                        }
                    }
                }
            }
        }
        si5 si5Var2 = this.g;
        ur6 ur6Var3 = this.f76h;
        if (z) {
            ur6 ur6Var4 = this.f77i;
            if (ur6Var4.c()) {
                sr6 sr6Var = (sr6) si5Var2.b;
                long[] jArr13 = sr6Var.a;
                int length4 = jArr13.length - 2;
                if (length4 >= 0) {
                    int i16 = 0;
                    while (true) {
                        long j12 = jArr13[i16];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i17 = 8 - ((~(i16 - length4)) >>> 31);
                            int i18 = 0;
                            while (i18 < i17) {
                                if ((j12 & j2) < j) {
                                    int i19 = (i16 << 3) + i18;
                                    Object obj4 = sr6Var.b[i19];
                                    Object obj5 = sr6Var.c[i19];
                                    if (obj5 instanceof ur6) {
                                        ur6 ur6Var5 = (ur6) obj5;
                                        Object[] objArr4 = ur6Var5.b;
                                        long[] jArr14 = ur6Var5.a;
                                        int length5 = jArr14.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i20 = 0;
                                            while (true) {
                                                long j13 = jArr14[i20];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr15 = jArr14;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i21 = 8 - ((~(i20 - length5)) >>> 31);
                                                    int i22 = 0;
                                                    while (i22 < i21) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr13;
                                                            int i23 = (i20 << 3) + i22;
                                                            j7 = j13;
                                                            to8 to8Var = (to8) objArr5[i23];
                                                            if (ur6Var4.a(to8Var) || ur6Var3.a(to8Var)) {
                                                                ur6Var5.k(i23);
                                                            }
                                                        } else {
                                                            jArr6 = jArr13;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        i22++;
                                                        jArr13 = jArr6;
                                                    }
                                                    jArr5 = jArr13;
                                                    if (i21 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr13;
                                                }
                                                if (i20 == length5) {
                                                    break;
                                                }
                                                i20++;
                                                objArr4 = objArr5;
                                                jArr14 = jArr15;
                                                jArr13 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr13;
                                            j6 = j12;
                                        }
                                        zB = ur6Var5.b();
                                    } else {
                                        jArr5 = jArr13;
                                        j6 = j12;
                                        obj5.getClass();
                                        to8 to8Var2 = (to8) obj5;
                                        zB = ur6Var4.a(to8Var2) || ur6Var3.a(to8Var2);
                                    }
                                    if (zB) {
                                        sr6Var.h(i19);
                                    }
                                } else {
                                    jArr5 = jArr13;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i18++;
                                jArr13 = jArr5;
                            }
                            jArr4 = jArr13;
                            if (i17 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr13;
                        }
                        if (i16 == length4) {
                            break;
                        }
                        i16++;
                        jArr13 = jArr4;
                    }
                }
                ur6Var4.e();
                j();
                return;
            }
        }
        if (ur6Var3.c()) {
            sr6 sr6Var2 = (sr6) si5Var2.b;
            long[] jArr16 = sr6Var2.a;
            int length6 = jArr16.length - 2;
            if (length6 >= 0) {
                int i24 = 0;
                while (true) {
                    long j14 = jArr16[i24];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i25 = 8 - ((~(i24 - length6)) >>> 31);
                        int i26 = 0;
                        while (i26 < i25) {
                            if ((j14 & j2) < j) {
                                int i27 = (i24 << 3) + i26;
                                Object obj6 = sr6Var2.b[i27];
                                Object obj7 = sr6Var2.c[i27];
                                if (obj7 instanceof ur6) {
                                    ur6 ur6Var6 = (ur6) obj7;
                                    Object[] objArr6 = ur6Var6.b;
                                    long[] jArr17 = ur6Var6.a;
                                    int length7 = jArr17.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i28 = 0;
                                        while (true) {
                                            long j15 = jArr17[i28];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr18 = jArr17;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i29 = 8 - ((~(i28 - length7)) >>> 31);
                                                int i30 = 0;
                                                while (i30 < i29) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr16;
                                                        int i31 = (i28 << 3) + i30;
                                                        j5 = j15;
                                                        if (ur6Var3.a((to8) objArr7[i31])) {
                                                            ur6Var6.k(i31);
                                                        }
                                                    } else {
                                                        jArr3 = jArr16;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i30++;
                                                    jArr16 = jArr3;
                                                }
                                                jArr2 = jArr16;
                                                if (i29 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr16;
                                            }
                                            if (i28 == length7) {
                                                break;
                                            }
                                            i28++;
                                            objArr6 = objArr7;
                                            jArr17 = jArr18;
                                            jArr16 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr16;
                                        j4 = j14;
                                    }
                                    zA = ur6Var6.b();
                                } else {
                                    jArr2 = jArr16;
                                    j4 = j14;
                                    obj7.getClass();
                                    zA = ur6Var3.a((to8) obj7);
                                }
                                if (zA) {
                                    sr6Var2.h(i27);
                                }
                            } else {
                                jArr2 = jArr16;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i26++;
                            jArr16 = jArr2;
                        }
                        jArr = jArr16;
                        if (i25 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr16;
                    }
                    if (i24 == length6) {
                        break;
                    }
                    i24++;
                    jArr16 = jArr;
                }
            }
            j();
            ur6Var3.e();
        }
    }

    public final void f() {
        synchronized (this.d) {
            try {
                g(this.k);
                m();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.e.a.b()) {
                            vr6 vr6Var = this.e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!vr6Var.a.b()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    androidx.collection.a aVar = new androidx.collection.a(vr6Var);
                                    while (aVar.b.hasNext()) {
                                        sr8 sr8Var = (sr8) aVar.b.next();
                                        aVar.remove();
                                        sr8Var.c();
                                    }
                                    Unit unit2 = Unit.a;
                                } finally {
                                    Trace.endSection();
                                }
                            }
                        }
                        throw th;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Exception e) {
                    c();
                    throw e;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01d1  */
    public final void g(c41 c41Var) throws Throwable {
        kfa kfaVar;
        long[] jArr;
        int i2;
        kfa kfaVar2;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i3;
        boolean zB;
        int i4;
        i0 i0Var = this.b;
        c41 c41Var2 = this.l;
        kfa kfaVar3 = new kfa(this.e);
        try {
            if (c41Var.f403i.e0()) {
                if (c41Var2.f403i.e0()) {
                    kfaVar3.d();
                    return;
                }
                return;
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    on9 on9VarF = this.f.f();
                    int i5 = 0;
                    try {
                        c41Var.f403i.d0(i0Var, on9VarF, kfaVar3);
                        Unit unit = Unit.a;
                        on9VarF.e(true);
                        i0Var.h();
                        Trace.endSection();
                        kfaVar3.e();
                        ArrayList arrayList = (ArrayList) kfaVar3.d;
                        if (!arrayList.isEmpty()) {
                            Trace.beginSection("Compose:sideeffects");
                            try {
                                int size = arrayList.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    ((Function0) arrayList.get(i6)).invoke();
                                }
                                arrayList.clear();
                                Unit unit2 = Unit.a;
                                Trace.endSection();
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        }
                        if (this.o) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.o = false;
                                sr6 sr6Var = (sr6) this.g.b;
                                long[] jArr3 = sr6Var.a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i7 = 0;
                                    while (true) {
                                        long j3 = jArr3[i7];
                                        char c2 = 7;
                                        long j4 = -9187201950435737472L;
                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i8 = 8;
                                            int i9 = 8 - ((~(i7 - length)) >>> 31);
                                            int i10 = i5;
                                            while (i10 < i9) {
                                                if ((j3 & 255) < 128) {
                                                    c = c2;
                                                    int i11 = (i7 << 3) + i10;
                                                    j2 = j4;
                                                    Object obj = sr6Var.b[i11];
                                                    Object obj2 = sr6Var.c[i11];
                                                    if (obj2 instanceof ur6) {
                                                        ur6 ur6Var = (ur6) obj2;
                                                        Object[] objArr = ur6Var.b;
                                                        long[] jArr4 = ur6Var.a;
                                                        int i12 = i8;
                                                        int length2 = jArr4.length - 2;
                                                        if (length2 >= 0) {
                                                            kfaVar2 = kfaVar3;
                                                            jArr2 = jArr3;
                                                            int i13 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j5 = jArr4[i13];
                                                                    j = j3;
                                                                    if ((((~j5) << c) & j5 & j2) != j2) {
                                                                        int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                                        int i15 = 0;
                                                                        while (i15 < i14) {
                                                                            if ((j5 & 255) < 128) {
                                                                                i4 = i10;
                                                                                int i16 = (i13 << 3) + i15;
                                                                                if (!((to8) objArr[i16]).a()) {
                                                                                    ur6Var.k(i16);
                                                                                }
                                                                            } else {
                                                                                i4 = i10;
                                                                            }
                                                                            j5 >>= i12;
                                                                            i15++;
                                                                            i10 = i4;
                                                                        }
                                                                        i2 = i10;
                                                                        if (i14 != i12) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        i2 = i10;
                                                                    }
                                                                    if (i13 == length2) {
                                                                        break;
                                                                    }
                                                                    i13++;
                                                                    j3 = j;
                                                                    i10 = i2;
                                                                    i12 = 8;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            i2 = i10;
                                                            kfaVar2 = kfaVar3;
                                                            jArr2 = jArr3;
                                                            j = j3;
                                                        }
                                                        zB = ur6Var.b();
                                                    } else {
                                                        i2 = i10;
                                                        kfaVar2 = kfaVar3;
                                                        jArr2 = jArr3;
                                                        j = j3;
                                                        obj2.getClass();
                                                        zB = !((to8) obj2).a();
                                                    }
                                                    if (zB) {
                                                        sr6Var.h(i11);
                                                    }
                                                    i3 = 8;
                                                } else {
                                                    i2 = i10;
                                                    kfaVar2 = kfaVar3;
                                                    jArr2 = jArr3;
                                                    j = j3;
                                                    c = c2;
                                                    j2 = j4;
                                                    i3 = i8;
                                                }
                                                j3 = j >> i3;
                                                i8 = i3;
                                                c2 = c;
                                                j4 = j2;
                                                kfaVar3 = kfaVar2;
                                                jArr3 = jArr2;
                                                i10 = i2 + 1;
                                            }
                                            kfaVar = kfaVar3;
                                            jArr = jArr3;
                                            if (i9 != i8) {
                                                break;
                                            }
                                        } else {
                                            kfaVar = kfaVar3;
                                            jArr = jArr3;
                                        }
                                        if (i7 == length) {
                                            break;
                                        }
                                        i7++;
                                        kfaVar3 = kfaVar;
                                        jArr3 = jArr;
                                        i5 = 0;
                                    }
                                } else {
                                    kfaVar = kfaVar3;
                                }
                                j();
                                Unit unit3 = Unit.a;
                                Trace.endSection();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            kfaVar = kfaVar3;
                        }
                        if (c41Var2.f403i.e0()) {
                            kfaVar.d();
                        }
                    } catch (Throwable th4) {
                        try {
                            on9VarF.e(false);
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                if (c41Var2.f403i.e0()) {
                    kfaVar3.d();
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            if (c41Var2.f403i.e0()) {
                kfaVar3.d();
            }
            throw th;
        }
    }

    public final void h() {
        synchronized (this.d) {
            try {
                if (this.l.f403i.f0()) {
                    g(this.l);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.e.a.b()) {
                            vr6 vr6Var = this.e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!vr6Var.a.b()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    androidx.collection.a aVar = new androidx.collection.a(vr6Var);
                                    while (aVar.b.hasNext()) {
                                        sr8 sr8Var = (sr8) aVar.b.next();
                                        aVar.remove();
                                        sr8Var.c();
                                    }
                                    Unit unit2 = Unit.a;
                                } finally {
                                    Trace.endSection();
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e) {
                        c();
                        throw e;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void i() {
        synchronized (this.d) {
            try {
                this.q.u = null;
                if (!this.e.a.b()) {
                    vr6 vr6Var = this.e;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!vr6Var.a.b()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            androidx.collection.a aVar = new androidx.collection.a(vr6Var);
                            while (aVar.hasNext()) {
                                sr8 sr8Var = (sr8) aVar.next();
                                aVar.remove();
                                sr8Var.c();
                            }
                            Unit unit = Unit.a;
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
                Unit unit2 = Unit.a;
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.e.a.b()) {
                            vr6 vr6Var2 = this.e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!vr6Var2.a.b()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    androidx.collection.a aVar2 = new androidx.collection.a(vr6Var2);
                                    while (aVar2.hasNext()) {
                                        sr8 sr8Var2 = (sr8) aVar2.next();
                                        aVar2.remove();
                                        sr8Var2.c();
                                    }
                                    Unit unit3 = Unit.a;
                                } finally {
                                    Trace.endSection();
                                }
                            }
                        }
                        throw th2;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                } catch (Exception e) {
                    c();
                    throw e;
                }
            }
        }
    }

    public final void j() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i2;
        int i3;
        long j4;
        char c2;
        long j5;
        long j6;
        int i4;
        boolean zB;
        Object[] objArr;
        int i5;
        int i6;
        Object[] objArr2;
        sr6 sr6Var = (sr6) this.j.b;
        long[] jArr3 = sr6Var.a;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i7 = 8;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j9 = jArr3[i8];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i11 = (i8 << 3) + i10;
                            Object obj = sr6Var.b[i11];
                            Object obj2 = sr6Var.c[i11];
                            c2 = c3;
                            boolean z = obj2 instanceof ur6;
                            j5 = j8;
                            si5 si5Var = this.g;
                            if (z) {
                                ur6 ur6Var = (ur6) obj2;
                                Object[] objArr3 = ur6Var.b;
                                long[] jArr4 = ur6Var.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i12 = i7;
                                    j6 = j9;
                                    int i13 = 0;
                                    while (true) {
                                        long j10 = jArr4[i13];
                                        jArr2 = jArr3;
                                        i2 = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                            int i15 = 0;
                                            while (i15 < i14) {
                                                if ((j10 & j4) < 128) {
                                                    i5 = i15;
                                                    int i16 = (i13 << 3) + i5;
                                                    i6 = i10;
                                                    objArr2 = objArr3;
                                                    if (!((sr6) si5Var.b).b((h) objArr3[i16])) {
                                                        ur6Var.k(i16);
                                                    }
                                                } else {
                                                    i5 = i15;
                                                    i6 = i10;
                                                    objArr2 = objArr3;
                                                }
                                                j10 >>= i12;
                                                i15 = i5 + 1;
                                                objArr3 = objArr2;
                                                i10 = i6;
                                            }
                                            i3 = i10;
                                            objArr = objArr3;
                                            if (i14 != i12) {
                                                break;
                                            }
                                        } else {
                                            i3 = i10;
                                            objArr = objArr3;
                                        }
                                        if (i13 == length2) {
                                            break;
                                        }
                                        i13++;
                                        jArr3 = jArr2;
                                        length = i2;
                                        objArr3 = objArr;
                                        i10 = i3;
                                        i12 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i2 = length;
                                    i3 = i10;
                                    j6 = j9;
                                }
                                zB = ur6Var.b();
                            } else {
                                jArr2 = jArr3;
                                i2 = length;
                                i3 = i10;
                                j6 = j9;
                                obj2.getClass();
                                zB = !((sr6) si5Var.b).b((h) obj2);
                            }
                            if (zB) {
                                sr6Var.h(i11);
                            }
                            i4 = 8;
                        } else {
                            jArr2 = jArr3;
                            i2 = length;
                            i3 = i10;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i4 = i7;
                        }
                        j9 = j6 >> i4;
                        i10 = i3 + 1;
                        i7 = i4;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i2;
                    }
                    jArr = jArr3;
                    int i17 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (i9 != i7) {
                        break;
                    } else {
                        length = i17;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i8 == length) {
                    break;
                }
                i8++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i7 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        ur6 ur6Var2 = this.f77i;
        if (!ur6Var2.c()) {
            return;
        }
        Object[] objArr4 = ur6Var2.b;
        long[] jArr5 = ur6Var2.a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i18 = 0;
        while (true) {
            long j11 = jArr5[i18];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i19 = 8 - ((~(i18 - length3)) >>> 31);
                for (int i20 = 0; i20 < i19; i20++) {
                    if ((j11 & j) < j3) {
                        int i21 = (i18 << 3) + i20;
                        if (((to8) objArr4[i21]).g == null) {
                            ur6Var2.k(i21);
                        }
                    }
                    j11 >>= 8;
                }
                if (i19 != 8) {
                    return;
                }
            }
            if (i18 == length3) {
                return;
            } else {
                i18++;
            }
        }
    }

    public final void k(a aVar) throws Exception {
        try {
            synchronized (this.d) {
                l();
                si5 si5Var = this.n;
                this.n = new si5(18);
                try {
                    this.p.getClass();
                    d dVar = this.q;
                    if (!dVar.e.f403i.e0()) {
                        iw6.o("Expected applyChanges() to have been called");
                        throw null;
                    }
                    dVar.m(si5Var, aVar);
                } catch (Exception e) {
                    this.n = si5Var;
                    throw e;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.e.a.b()) {
                    vr6 vr6Var = this.e;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!vr6Var.a.b()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            androidx.collection.a aVar2 = new androidx.collection.a(vr6Var);
                            while (aVar2.b.hasNext()) {
                                sr8 sr8Var = (sr8) aVar2.b.next();
                                aVar2.remove();
                                sr8Var.c();
                            }
                            Unit unit = Unit.a;
                        } finally {
                            Trace.endSection();
                        }
                    }
                }
                throw th;
            } catch (Exception e2) {
                c();
                throw e2;
            }
        }
    }

    public final void l() {
        Object obj = jx6.a;
        AtomicReference atomicReference = this.c;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                iw6.p("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                e((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                iw6.p("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                e(set, true);
            }
        }
    }

    public final void m() {
        AtomicReference atomicReference = this.c;
        Object andSet = atomicReference.getAndSet(null);
        if (Intrinsics.b(andSet, jx6.a)) {
            return;
        }
        if (andSet instanceof Set) {
            e((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                e(set, false);
            }
            return;
        }
        if (andSet == null) {
            iw6.p("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        iw6.p("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    public final void n(ArrayList arrayList) throws Exception {
        boolean z;
        vr6 vr6Var = this.e;
        if (arrayList.size() > 0) {
            z = false;
            ((co6) ((Pair) arrayList.get(0)).getFirst()).getClass();
        } else {
            z = true;
        }
        iw6.U(z);
        try {
            d dVar = this.q;
            dVar.getClass();
            try {
                dVar.y(arrayList);
                dVar.h();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                dVar.a();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                if (!vr6Var.a.b()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!vr6Var.a.b()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            androidx.collection.a aVar = new androidx.collection.a(vr6Var);
                            while (aVar.hasNext()) {
                                sr8 sr8Var = (sr8) aVar.next();
                                aVar.remove();
                                sr8Var.c();
                            }
                            Unit unit2 = Unit.a;
                        } finally {
                            Trace.endSection();
                        }
                    }
                }
                throw th2;
            } catch (Exception e) {
                c();
                throw e;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e1 A[Catch: all -> 0x0069, LOOP:0: B:54:0x00aa->B:66:0x00e1, LOOP_END, TryCatch #0 {, blocks: (B:28:0x0054, B:30:0x005a, B:35:0x0064, B:40:0x006c, B:42:0x0073, B:43:0x0080, B:46:0x0086, B:47:0x0090, B:49:0x009a, B:51:0x009e, B:54:0x00aa, B:56:0x00ba, B:58:0x00c6, B:60:0x00cf, B:63:0x00d9, B:66:0x00e1, B:67:0x00e4, B:70:0x00e9), top: B:83:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9 A[Catch: all -> 0x0069, EDGE_INSN: B:70:0x00e9->B:71:0x00ee BREAK  A[LOOP:0: B:54:0x00aa->B:66:0x00e1], TRY_LEAVE, TryCatch #0 {, blocks: (B:28:0x0054, B:30:0x005a, B:35:0x0064, B:40:0x006c, B:42:0x0073, B:43:0x0080, B:46:0x0086, B:47:0x0090, B:49:0x009a, B:51:0x009e, B:54:0x00aa, B:56:0x00ba, B:58:0x00c6, B:60:0x00cf, B:63:0x00d9, B:66:0x00e1, B:67:0x00e4, B:70:0x00e9), top: B:83:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9 A[SYNTHETIC] */
    public final InvalidationResult o(to8 to8Var, Object obj) {
        int iR;
        int i2 = to8Var.a;
        if ((i2 & 2) != 0) {
            to8Var.a = i2 | 4;
        }
        ek ekVar = to8Var.c;
        if (ekVar == null || !ekVar.a()) {
            return InvalidationResult.IGNORED;
        }
        mn9 mn9Var = this.f;
        mn9Var.getClass();
        boolean z = true;
        if (!(ekVar.a() && (iR = qhc.R(mn9Var.f3657h, ekVar.a, mn9Var.b)) >= 0 && Intrinsics.b(mn9Var.f3657h.get(iR), ekVar))) {
            synchronized (this.d) {
            }
            return InvalidationResult.IGNORED;
        }
        if (to8Var.d == null) {
            return InvalidationResult.IGNORED;
        }
        synchronized (this.d) {
            d dVar = this.q;
            if (!dVar.E || !dVar.S(to8Var, obj)) {
                z = false;
            }
            if (z) {
                return InvalidationResult.IMMINENT;
            }
            this.p.getClass();
            if (obj != null) {
                boolean z2 = obj instanceof h;
                si5 si5Var = this.n;
                if (z2) {
                    Object objE = ((sr6) si5Var.b).e(to8Var);
                    if (objE != null) {
                        if (!(objE instanceof ur6)) {
                            if (objE != gc1.d) {
                                this.n.q(to8Var, obj);
                                break;
                            }
                        } else {
                            ur6 ur6Var = (ur6) objE;
                            Object[] objArr = ur6Var.b;
                            long[] jArr = ur6Var.a;
                            int length = jArr.length - 2;
                            if (length < 0) {
                                this.n.q(to8Var, obj);
                                break;
                            }
                            int i3 = 0;
                            loop0: while (true) {
                                long j = jArr[i3];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i3 == length) {
                                        this.n.q(to8Var, obj);
                                        break;
                                    }
                                    i3++;
                                } else {
                                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= i4) {
                                            if (i4 == 8) {
                                                if (i3 == length) {
                                                    i3++;
                                                }
                                            }
                                            this.n.q(to8Var, obj);
                                            break;
                                        }
                                        if ((255 & j) < 128 && objArr[(i3 << 3) + i5] == gc1.d) {
                                            break loop0;
                                        }
                                        j >>= 8;
                                        i5++;
                                    }
                                }
                            }
                        }
                    } else {
                        this.n.q(to8Var, obj);
                        break;
                    }
                } else {
                    ((sr6) si5Var.b).i(to8Var, gc1.d);
                }
            } else {
                ((sr6) this.n.b).i(to8Var, gc1.d);
            }
            this.a.i(this);
            return this.q.E ? InvalidationResult.DEFERRED : InvalidationResult.SCHEDULED;
        }
    }

    public final void p() {
        am1 am1Var;
        synchronized (this.d) {
            try {
                for (Object obj : this.f.c) {
                    to8 to8Var = obj instanceof to8 ? (to8) obj : null;
                    if (to8Var != null && (am1Var = to8Var.b) != null) {
                        am1Var.o(to8Var, null);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q(Object obj) {
        Object objE = ((sr6) this.g.b).e(obj);
        if (objE == null) {
            return;
        }
        boolean z = objE instanceof ur6;
        si5 si5Var = this.m;
        if (!z) {
            to8 to8Var = (to8) objE;
            if (to8Var.b(obj) == InvalidationResult.IMMINENT) {
                si5Var.q(obj, to8Var);
                return;
            }
            return;
        }
        ur6 ur6Var = (ur6) objE;
        Object[] objArr = ur6Var.b;
        long[] jArr = ur6Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        to8 to8Var2 = (to8) objArr[(i2 << 3) + i4];
                        if (to8Var2.b(obj) == InvalidationResult.IMMINENT) {
                            si5Var.q(obj, to8Var2);
                        }
                    }
                    j >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[LOOP:0: B:7:0x001c->B:21:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[SYNTHETIC] */
    public final boolean r(Set set) {
        boolean z = set instanceof androidx.compose.runtime.collection.a;
        si5 si5Var = this.j;
        si5 si5Var2 = this.g;
        if (z) {
            b bVar = ((androidx.compose.runtime.collection.a) set).a;
            Object[] objArr = bVar.b;
            long[] jArr = bVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                loop0: while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i2 << 3) + i4];
                                if (((sr6) si5Var2.b).b(obj) || ((sr6) si5Var.b).b(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 == 8) {
                            if (i2 != length) {
                                i2++;
                            }
                        }
                    } else if (i2 != length) {
                        i2++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (((sr6) si5Var2.b).b(obj2) || ((sr6) si5Var.b).b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean s() {
        boolean zB;
        synchronized (this.d) {
            try {
                l();
                try {
                    si5 si5Var = this.n;
                    this.n = new si5(18);
                    try {
                        this.p.getClass();
                        zB = this.q.B(si5Var);
                        if (!zB) {
                            m();
                        }
                    } catch (Exception e) {
                        this.n = si5Var;
                        throw e;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.e.a.b()) {
                            vr6 vr6Var = this.e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!vr6Var.a.b()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    androidx.collection.a aVar = new androidx.collection.a(vr6Var);
                                    while (aVar.b.hasNext()) {
                                        sr8 sr8Var = (sr8) aVar.b.next();
                                        aVar.remove();
                                        sr8Var.c();
                                    }
                                    Unit unit = Unit.a;
                                } finally {
                                    Trace.endSection();
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e2) {
                        c();
                        throw e2;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(androidx.compose.runtime.collection.a aVar) {
        Object obj;
        while (true) {
            Object obj2 = this.c.get();
            if (obj2 == null ? true : obj2.equals(jx6.a)) {
                obj = aVar;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, aVar};
            } else {
                if (!(obj2 instanceof Object[])) {
                    gx8.g(this.c, "corrupt pendingModifications: ");
                    return;
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = aVar;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.c;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.d) {
                            m();
                            Unit unit = Unit.a;
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00be A[LOOP:0: B:28:0x0070->B:43:0x00be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1 A[EDGE_INSN: B:50:0x00c1->B:44:0x00c1 BREAK  A[LOOP:0: B:28:0x0070->B:43:0x00be], SYNTHETIC] */
    public final void u(Object obj) {
        to8 to8VarV;
        int i2;
        d dVar = this.q;
        if (dVar.z <= 0 && (to8VarV = dVar.v()) != null) {
            int i3 = to8VarV.a | 1;
            to8VarV.a = i3;
            if ((i3 & 32) == 0) {
                qr6 qr6Var = to8VarV.f;
                if (qr6Var == null) {
                    qr6Var = new qr6();
                    to8VarV.f = qr6Var;
                }
                int i4 = to8VarV.e;
                int iB = qr6Var.b(obj);
                if (iB < 0) {
                    iB = ~iB;
                    i2 = -1;
                } else {
                    i2 = qr6Var.c[iB];
                }
                qr6Var.b[iB] = obj;
                qr6Var.c[iB] = i4;
                if (i2 == to8VarV.e) {
                    return;
                }
            }
            if (obj instanceof kv9) {
                ((kv9) obj).m823recordReadInh_f27i8$runtime_release(1);
            }
            this.g.q(obj, to8VarV);
            if (obj instanceof h) {
                h hVar = (h) obj;
                gf2 gf2VarC = hVar.c();
                si5 si5Var = this.j;
                si5Var.C(obj);
                qr6 qr6Var2 = gf2VarC.e;
                Object[] objArr = qr6Var2.b;
                long[] jArr = qr6Var2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j = jArr[i5];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i5 != length) {
                                break;
                                break;
                            }
                            i5++;
                        } else {
                            int i6 = 8;
                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                            int i8 = 0;
                            while (i8 < i7) {
                                if ((j & 255) < 128) {
                                    jv9 jv9Var = (jv9) objArr[(i5 << 3) + i8];
                                    if (jv9Var instanceof kv9) {
                                        ((kv9) jv9Var).m823recordReadInh_f27i8$runtime_release(1);
                                    }
                                    si5Var.q(jv9Var, obj);
                                }
                                j >>= i6;
                                i8++;
                                i6 = i6;
                            }
                            if (i7 != i6) {
                                break;
                            } else if (i5 != length) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                Object obj2 = gf2VarC.f;
                sr6 sr6Var = to8VarV.g;
                if (sr6Var == null) {
                    sr6Var = new sr6();
                    to8VarV.g = sr6Var;
                }
                sr6Var.i(hVar, obj2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060, B:25:0x0065), top: B:30:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0065 A[EDGE_INSN: B:33:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    public final void v(Object obj) {
        synchronized (this.d) {
            try {
                q(obj);
                Object objE = ((sr6) this.j.b).e(obj);
                if (objE != null) {
                    if (objE instanceof ur6) {
                        ur6 ur6Var = (ur6) objE;
                        Object[] objArr = ur6Var.b;
                        long[] jArr = ur6Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j = jArr[i2];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i2 != length) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                                    for (int i4 = 0; i4 < i3; i4++) {
                                        if ((255 & j) < 128) {
                                            q((h) objArr[(i2 << 3) + i4]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i3 != 8) {
                                        break;
                                    } else if (i2 != length) {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                        }
                    } else {
                        q((h) objE);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
