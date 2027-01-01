package androidx.compose.runtime;

import defpackage.av9;
import defpackage.es6;
import defpackage.g05;
import defpackage.gf2;
import defpackage.gl1;
import defpackage.hp9;
import defpackage.j2b;
import defpackage.jv9;
import defpackage.kv9;
import defpackage.lv9;
import defpackage.qr6;
import defpackage.rl7;
import defpackage.tv;
import defpackage.wo9;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends kv9 implements av9 {
    public final Function0 a;
    public gf2 b = new gf2();

    public h(Function0 function0) {
        this.a = function0;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x009d A[EDGE_INSN: B:110:0x009d->B:33:0x009d BREAK  A[LOOP:1: B:18:0x004a->B:32:0x009a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x009a A[Catch: all -> 0x0039, LOOP:1: B:18:0x004a->B:32:0x009a, LOOP_END, TryCatch #2 {all -> 0x0039, blocks: (B:10:0x0024, B:12:0x0030, B:15:0x003c, B:18:0x004a, B:20:0x005a, B:22:0x0066, B:24:0x0070, B:26:0x0088, B:28:0x008e, B:32:0x009a, B:33:0x009d), top: B:103:0x0024 }] */
    public final gf2 a(gf2 gf2Var, wo9 wo9Var, boolean z, Function0 function0) {
        wo9 wo9VarK;
        lv9 lv9VarM;
        gf2 gf2Var2;
        g05 g05Var;
        int i2;
        if (!gf2Var.c(this, wo9Var)) {
            final qr6 qr6Var = new qr6();
            rl7 rl7Var = hp9.a;
            final g05 g05Var2 = (g05) rl7Var.Y();
            if (g05Var2 == null) {
                g05Var2 = new g05();
                rl7Var.f0(g05Var2);
            }
            final int i3 = g05Var2.a;
            es6 es6VarD = e.d();
            int i4 = es6VarD.c;
            if (i4 > 0) {
                Object[] objArr = es6VarD.a;
                int i5 = 0;
                do {
                    ((gl1) objArr[i5]).b();
                    i5++;
                } while (i5 < i4);
            }
            try {
                g05Var2.a = i3 + 1;
                Object objM = tv.M(function0, new Function1<Object, Unit>() { // from class: androidx.compose.runtime.DerivedSnapshotState$currentRecord$result$1$1$result$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m53invoke(@NotNull Object obj) {
                        if (obj == this.this$0) {
                            j2b.h("A derived state calculation cannot read itself");
                            return;
                        }
                        if (obj instanceof jv9) {
                            int i6 = g05Var2.a;
                            qr6 qr6Var2 = qr6Var;
                            int i7 = i6 - i3;
                            int iC = qr6Var2.c(obj);
                            int iMin = Math.min(i7, iC >= 0 ? qr6Var2.c[iC] : Integer.MAX_VALUE);
                            int iB = qr6Var2.b(obj);
                            if (iB < 0) {
                                iB = ~iB;
                            }
                            qr6Var2.b[iB] = obj;
                            qr6Var2.c[iB] = iMin;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m53invoke(obj);
                        return Unit.a;
                    }
                });
                g05Var2.a = i3;
                int i6 = es6VarD.c;
                if (i6 > 0) {
                    Object[] objArr2 = es6VarD.a;
                    int i7 = 0;
                    do {
                        ((gl1) objArr2[i7]).a();
                        i7++;
                    } while (i7 < i6);
                }
                Object obj = androidx.compose.runtime.snapshots.c.c;
                synchronized (obj) {
                    wo9VarK = androidx.compose.runtime.snapshots.c.k();
                    gf2 gf2Var3 = this.b;
                    synchronized (obj) {
                        lv9VarM = androidx.compose.runtime.snapshots.c.m(gf2Var3, this);
                        lv9VarM.a(gf2Var3);
                        lv9VarM.a = wo9VarK.d();
                    }
                    g05Var = (g05) hp9.a.Y();
                    if (g05Var != null || g05Var.a != 0) {
                        return gf2Var2;
                    }
                    androidx.compose.runtime.snapshots.c.k().m();
                    synchronized (obj) {
                        wo9 wo9VarK2 = androidx.compose.runtime.snapshots.c.k();
                        gf2Var2.c = wo9VarK2.d();
                        gf2Var2.d = wo9VarK2.h();
                        Unit unit = Unit.a;
                    }
                    return gf2Var2;
                }
                gf2Var2 = (gf2) lv9VarM;
                gf2Var2.e = qr6Var;
                gf2Var2.g = gf2Var2.d(this, wo9VarK);
                gf2Var2.f = objM;
                g05Var = (g05) hp9.a.Y();
                if (g05Var != null) {
                }
                return gf2Var2;
            } catch (Throwable th) {
                int i8 = es6VarD.c;
                if (i8 > 0) {
                    Object[] objArr3 = es6VarD.a;
                    int i9 = 0;
                    do {
                        ((gl1) objArr3[i9]).a();
                        i9++;
                    } while (i9 < i8);
                }
                throw th;
            }
        }
        if (z) {
            es6 es6VarD2 = e.d();
            int i10 = es6VarD2.c;
            if (i10 > 0) {
                Object[] objArr4 = es6VarD2.a;
                int i11 = 0;
                do {
                    ((gl1) objArr4[i11]).b();
                    i11++;
                } while (i11 < i10);
            }
            try {
                qr6 qr6Var2 = gf2Var.e;
                rl7 rl7Var2 = hp9.a;
                g05 g05Var3 = (g05) rl7Var2.Y();
                if (g05Var3 == null) {
                    g05Var3 = new g05();
                    rl7Var2.f0(g05Var3);
                }
                int i12 = g05Var3.a;
                Object[] objArr5 = qr6Var2.b;
                int[] iArr = qr6Var2.c;
                long[] jArr = qr6Var2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j = jArr[i13];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i13 != length) {
                                break;
                                break;
                            }
                            i13++;
                        } else {
                            int i14 = 8;
                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                            int i16 = 0;
                            while (i16 < i15) {
                                if ((j & 255) < 128) {
                                    int i17 = (i13 << 3) + i16;
                                    jv9 jv9Var = (jv9) objArr5[i17];
                                    i2 = i14;
                                    g05Var3.a = i12 + iArr[i17];
                                    Function1 function1F = wo9Var.f();
                                    if (function1F != null) {
                                        function1F.invoke(jv9Var);
                                    }
                                } else {
                                    i2 = i14;
                                }
                                j >>= i2;
                                i16++;
                                i14 = i2;
                            }
                            if (i15 != i14) {
                                break;
                            }
                            if (i13 != length) {
                                break;
                            }
                            i13++;
                        }
                    }
                }
                g05Var3.a = i12;
                Unit unit2 = Unit.a;
                int i18 = es6VarD2.c;
                if (i18 > 0) {
                    Object[] objArr6 = es6VarD2.a;
                    int i19 = 0;
                    do {
                        ((gl1) objArr6[i19]).a();
                        i19++;
                    } while (i19 < i18);
                }
            } catch (Throwable th2) {
                int i20 = es6VarD2.c;
                if (i20 > 0) {
                    Object[] objArr7 = es6VarD2.a;
                    int i21 = 0;
                    do {
                        ((gl1) objArr7[i21]).a();
                        i21++;
                    } while (i21 < i20);
                }
                throw th2;
            }
        }
        return gf2Var;
    }

    public final gf2 c() {
        wo9 wo9VarK = androidx.compose.runtime.snapshots.c.k();
        return a((gf2) androidx.compose.runtime.snapshots.c.j(this.b, wo9VarK), wo9VarK, false, this.a);
    }

    @Override // defpackage.jv9
    public final lv9 getFirstStateRecord() {
        return this.b;
    }

    @Override // defpackage.av9
    public final Object getValue() {
        Function1 function1F = androidx.compose.runtime.snapshots.c.k().f();
        if (function1F != null) {
            function1F.invoke(this);
        }
        wo9 wo9VarK = androidx.compose.runtime.snapshots.c.k();
        return a((gf2) androidx.compose.runtime.snapshots.c.j(this.b, wo9VarK), wo9VarK, true, this.a).f;
    }

    @Override // defpackage.jv9
    public final void prependStateRecord(lv9 lv9Var) {
        this.b = (gf2) lv9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        gf2 gf2Var = (gf2) androidx.compose.runtime.snapshots.c.i(this.b);
        sb.append(gf2Var.c(this, androidx.compose.runtime.snapshots.c.k()) ? String.valueOf(gf2Var.f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
