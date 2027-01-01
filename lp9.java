package defpackage;

import androidx.collection.b;
import androidx.compose.runtime.collection.a;
import androidx.compose.runtime.e;
import androidx.compose.runtime.h;
import androidx.compose.runtime.snapshots.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lp9 {
    public final Function1 a;
    public Object b;
    public qr6 c;
    public int j;
    public int d = -1;
    public final si5 e = new si5(18);
    public final sr6 f = new sr6();
    public final ur6 g = new ur6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final es6 f3589h = new es6(new h[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final gl1 f3590i = new gl1(this, 1);
    public final si5 k = new si5(18);
    public final HashMap l = new HashMap();

    public lp9(Function1 function1) {
        this.a = function1;
    }

    public final void a(Object obj, Function1 function1, Function0 function0) {
        boolean z;
        int i2;
        int i3;
        Object obj2 = this.b;
        qr6 qr6Var = this.c;
        int i4 = this.d;
        this.b = obj;
        this.c = (qr6) this.f.e(obj);
        if (this.d == -1) {
            this.d = c.k().d();
        }
        gl1 gl1Var = this.f3590i;
        es6 es6VarD = e.d();
        boolean z2 = true;
        try {
            es6VarD.b(gl1Var);
            tv.M(function0, function1);
            es6VarD.m(es6VarD.c - 1);
            Object obj3 = this.b;
            obj3.getClass();
            int i5 = this.d;
            qr6 qr6Var2 = this.c;
            if (qr6Var2 != null) {
                long[] jArr = qr6Var2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j = jArr[i6];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i7 = 8;
                            int i8 = 8 - ((~(i6 - length)) >>> 31);
                            z = z2;
                            int i9 = 0;
                            while (i9 < i8) {
                                if ((j & 255) < 128) {
                                    int i10 = (i6 << 3) + i9;
                                    i3 = i7;
                                    Object obj4 = qr6Var2.b[i10];
                                    i2 = i9;
                                    boolean z3 = qr6Var2.c[i10] != i5 ? z : false;
                                    if (z3) {
                                        d(obj3, obj4);
                                    }
                                    if (z3) {
                                        qr6Var2.e(i10);
                                    }
                                } else {
                                    i2 = i9;
                                    i3 = i7;
                                }
                                j >>= i3;
                                i9 = i2 + 1;
                                i7 = i3;
                            }
                            if (i8 != i7) {
                                break;
                            }
                        } else {
                            z = z2;
                        }
                        if (i6 == length) {
                            break;
                        }
                        i6++;
                        z2 = z;
                    }
                }
            }
            this.b = obj2;
            this.c = qr6Var;
            this.d = i4;
        } catch (Throwable th) {
            es6VarD.m(es6VarD.c - 1);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0264  */
    /* JADX WARN: Code duplicated, block: B:103:0x0271  */
    /* JADX WARN: Code duplicated, block: B:105:0x027d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0283  */
    /* JADX WARN: Code duplicated, block: B:111:0x0297 A[DONT_INVERT, PHI: r21
      0x0297: PHI (r21v39 boolean) = (r21v38 boolean), (r21v40 boolean) binds: [B:102:0x026f, B:110:0x0295] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x0299 A[LOOP:6: B:101:0x0265->B:112:0x0299, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x029c  */
    /* JADX WARN: Code duplicated, block: B:169:0x03f5 A[DONT_INVERT, PHI: r21
      0x03f5: PHI (r21v22 boolean) = (r21v21 boolean), (r21v23 boolean) binds: [B:158:0x03c4, B:168:0x03f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:170:0x03f7 A[LOOP:16: B:157:0x03b6->B:170:0x03f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:205:0x04db A[DONT_INVERT, PHI: r21
      0x04db: PHI (r21v11 boolean) = (r21v10 boolean), (r21v12 boolean) binds: [B:196:0x04b3, B:204:0x04d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:206:0x04dd A[LOOP:20: B:195:0x04a9->B:206:0x04dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:227:0x0540 A[DONT_INVERT, PHI: r21
      0x0540: PHI (r21v5 boolean) = (r21v4 boolean), (r21v6 boolean) binds: [B:218:0x0518, B:226:0x053e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:228:0x0542 A[LOOP:18: B:217:0x050e->B:228:0x0542, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:285:0x0167 A[EDGE_INSN: B:285:0x0167->B:59:0x0167 BREAK  A[LOOP:4: B:43:0x0105->B:55:0x0140], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x02a1 A[EDGE_INSN: B:289:0x02a1->B:114:0x02a1 BREAK  A[LOOP:6: B:101:0x0265->B:112:0x0299], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x02a1 A[EDGE_INSN: B:290:0x02a1->B:114:0x02a1 BREAK  A[LOOP:6: B:101:0x0265->B:112:0x0299], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x028d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x0247 A[EDGE_INSN: B:295:0x0247->B:94:0x0247 BREAK  A[LOOP:8: B:78:0x01f6->B:89:0x022a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x054a A[EDGE_INSN: B:309:0x054a->B:230:0x054a BREAK  A[LOOP:18: B:217:0x050e->B:228:0x0542], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x0418 A[EDGE_INSN: B:314:0x0418->B:174:0x0418 BREAK  A[LOOP:16: B:157:0x03b6->B:170:0x03f7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x04f2 A[EDGE_INSN: B:320:0x04f2->B:210:0x04f2 BREAK  A[LOOP:20: B:195:0x04a9->B:206:0x04dd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x013e A[DONT_INVERT, PHI: r21
      0x013e: PHI (r21v55 boolean) = (r21v54 boolean), (r21v56 boolean) binds: [B:44:0x0113, B:53:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0140 A[LOOP:4: B:43:0x0105->B:55:0x0140, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x0228 A[DONT_INVERT, PHI: r21
      0x0228: PHI (r21v45 boolean) = (r21v44 boolean), (r21v46 boolean) binds: [B:79:0x0200, B:87:0x0226] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x022a A[LOOP:8: B:78:0x01f6->B:89:0x022a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x0253  */
    /* JADX WARN: Code duplicated, block: B:98:0x0257  */
    public final boolean b(Set set) {
        char c;
        long j;
        boolean z;
        Iterator it;
        HashMap map;
        si5 si5Var;
        Object objE;
        HashMap map2;
        si5 si5Var2;
        long[] jArr;
        Iterator it2;
        si5 si5Var3;
        long[] jArr2;
        long j2;
        es6 es6Var;
        Object[] objArr;
        si5 si5Var4;
        qr6 qr6Var;
        long[] jArr3;
        Object[] objArr2;
        si5 si5Var5;
        int i2;
        long[] jArr4;
        Object[] objArr3;
        int i3;
        int i4;
        long j3;
        int i5;
        int i6;
        si5 si5Var6;
        int i7;
        Object obj;
        Object objE2;
        Object[] objArr4;
        long[] jArr5;
        int length;
        int i8;
        long j4;
        int i9;
        int i10;
        Object objE3;
        Object[] objArr5;
        long j5;
        Object[] objArr6;
        Object obj2;
        int i11;
        boolean z2 = set instanceof a;
        es6 es6Var2 = this.f3589h;
        int i12 = 8;
        si5 si5Var7 = this.k;
        HashMap map3 = this.l;
        si5 si5Var8 = this.e;
        ur6 ur6Var = this.g;
        if (z2) {
            b bVar = ((a) set).a;
            Object[] objArr7 = bVar.b;
            long[] jArr6 = bVar.a;
            int length2 = jArr6.length - 2;
            if (length2 >= 0) {
                int i13 = 0;
                c = 7;
                z = false;
                j = -9187201950435737472L;
                while (true) {
                    long j6 = jArr6[i13];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8 - ((~(i13 - length2)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j6 & 255) < 128) {
                                int i16 = i12;
                                Object obj3 = objArr7[(i13 << 3) + i15];
                                if (obj3 instanceof kv9) {
                                    jArr4 = jArr6;
                                    if (!((kv9) obj3).m822isReadInh_f27i8$runtime_release(2)) {
                                        objArr3 = objArr7;
                                        i3 = length2;
                                        i4 = i13;
                                        j3 = j6;
                                        i5 = i14;
                                        i6 = i15;
                                        si5Var6 = si5Var7;
                                    }
                                    i7 = 8;
                                } else {
                                    jArr4 = jArr6;
                                }
                                if (!((sr6) si5Var7.b).b(obj3) || (objE3 = ((sr6) si5Var7.b).e(obj3)) == null) {
                                    objArr3 = objArr7;
                                } else {
                                    if (objE3 instanceof ur6) {
                                        ur6 ur6Var2 = (ur6) objE3;
                                        Object[] objArr8 = ur6Var2.b;
                                        long[] jArr7 = ur6Var2.a;
                                        objArr3 = objArr7;
                                        int length3 = jArr7.length - 2;
                                        if (length3 >= 0) {
                                            j3 = j6;
                                            int i17 = 0;
                                            Object[] objArr9 = objArr8;
                                            while (true) {
                                                long j7 = jArr7[i17];
                                                i6 = i15;
                                                si5Var6 = si5Var7;
                                                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i18 = 8 - ((~(i17 - length3)) >>> 31);
                                                    int i19 = 0;
                                                    while (i19 < i18) {
                                                        if ((j7 & 255) < 128) {
                                                            j5 = j7;
                                                            h hVar = (h) objArr9[(i17 << 3) + i19];
                                                            hVar.getClass();
                                                            objArr6 = objArr9;
                                                            if (Intrinsics.b(hVar.c().f, map3.get(hVar))) {
                                                                length2 = length2;
                                                                i13 = i13;
                                                                obj2 = obj3;
                                                                i11 = i14;
                                                                es6Var2.b(hVar);
                                                            } else {
                                                                Object objE4 = ((sr6) si5Var8.b).e(hVar);
                                                                if (objE4 != null) {
                                                                    if (objE4 instanceof ur6) {
                                                                        ur6 ur6Var3 = (ur6) objE4;
                                                                        Object[] objArr10 = ur6Var3.b;
                                                                        long[] jArr8 = ur6Var3.a;
                                                                        int length4 = jArr8.length - 2;
                                                                        if (length4 >= 0) {
                                                                            length2 = length2;
                                                                            i13 = i13;
                                                                            int i20 = 0;
                                                                            while (true) {
                                                                                long j8 = jArr8[i20];
                                                                                obj2 = obj3;
                                                                                i11 = i14;
                                                                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                                    if (i20 != length4) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    i20++;
                                                                                    i14 = i11;
                                                                                    obj3 = obj2;
                                                                                    i16 = 8;
                                                                                } else {
                                                                                    int i21 = 8 - ((~(i20 - length4)) >>> 31);
                                                                                    for (int i22 = 0; i22 < i21; i22++) {
                                                                                        if ((j8 & 255) < 128) {
                                                                                            ur6Var.d(objArr10[(i20 << 3) + i22]);
                                                                                            z = true;
                                                                                        }
                                                                                        j8 >>= i16;
                                                                                    }
                                                                                    if (i21 != i16) {
                                                                                        break;
                                                                                    }
                                                                                    if (i20 != length4) {
                                                                                        break;
                                                                                    }
                                                                                    i20++;
                                                                                    i14 = i11;
                                                                                    obj3 = obj2;
                                                                                    i16 = 8;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        length2 = length2;
                                                                        i13 = i13;
                                                                        obj2 = obj3;
                                                                        i11 = i14;
                                                                        ur6Var.d(objE4);
                                                                        z = true;
                                                                    }
                                                                }
                                                            }
                                                            j7 = j5 >> 8;
                                                            i19++;
                                                            i16 = 8;
                                                            objArr9 = objArr6;
                                                            length2 = length2;
                                                            i13 = i13;
                                                            i14 = i11;
                                                            obj3 = obj2;
                                                        } else {
                                                            j5 = j7;
                                                            objArr6 = objArr9;
                                                        }
                                                        obj2 = obj3;
                                                        i11 = i14;
                                                        j7 = j5 >> 8;
                                                        i19++;
                                                        i16 = 8;
                                                        objArr9 = objArr6;
                                                        length2 = length2;
                                                        i13 = i13;
                                                        i14 = i11;
                                                        obj3 = obj2;
                                                    }
                                                    i3 = length2;
                                                    i4 = i13;
                                                    objArr5 = objArr9;
                                                    obj = obj3;
                                                    i5 = i14;
                                                    if (i18 != i16) {
                                                        break;
                                                    }
                                                } else {
                                                    i3 = length2;
                                                    i4 = i13;
                                                    objArr5 = objArr9;
                                                    obj = obj3;
                                                    i5 = i14;
                                                }
                                                if (i17 == length3) {
                                                    break;
                                                }
                                                i17++;
                                                si5Var7 = si5Var6;
                                                i15 = i6;
                                                objArr9 = objArr5;
                                                length2 = i3;
                                                i13 = i4;
                                                i14 = i5;
                                                obj3 = obj;
                                                i16 = 8;
                                            }
                                        }
                                    } else {
                                        objArr3 = objArr7;
                                        i3 = length2;
                                        i4 = i13;
                                        j3 = j6;
                                        obj = obj3;
                                        i5 = i14;
                                        i6 = i15;
                                        si5Var6 = si5Var7;
                                        h hVar2 = (h) objE3;
                                        if (Intrinsics.b(hVar2.c().f, map3.get(hVar2))) {
                                            es6Var2.b(hVar2);
                                        } else {
                                            Object objE5 = ((sr6) si5Var8.b).e(hVar2);
                                            if (objE5 != null) {
                                                if (objE5 instanceof ur6) {
                                                    ur6 ur6Var4 = (ur6) objE5;
                                                    Object[] objArr11 = ur6Var4.b;
                                                    long[] jArr9 = ur6Var4.a;
                                                    int length5 = jArr9.length - 2;
                                                    if (length5 >= 0) {
                                                        int i23 = 0;
                                                        while (true) {
                                                            long j9 = jArr9[i23];
                                                            if ((((~j9) << 7) & j9 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                if (i23 != length5) {
                                                                    break;
                                                                    break;
                                                                }
                                                                i23++;
                                                            } else {
                                                                int i24 = 8 - ((~(i23 - length5)) >>> 31);
                                                                for (int i25 = 0; i25 < i24; i25++) {
                                                                    if ((j9 & 255) < 128) {
                                                                        ur6Var.d(objArr11[(i23 << 3) + i25]);
                                                                        z = true;
                                                                    }
                                                                    j9 >>= 8;
                                                                }
                                                                if (i24 != 8) {
                                                                    break;
                                                                }
                                                                if (i23 != length5) {
                                                                    break;
                                                                }
                                                                i23++;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    ur6Var.d(objE5);
                                                    z = true;
                                                }
                                            }
                                        }
                                    }
                                    objE2 = ((sr6) si5Var8.b).e(obj);
                                    if (objE2 != null) {
                                        if (objE2 instanceof ur6) {
                                            ur6 ur6Var5 = (ur6) objE2;
                                            objArr4 = ur6Var5.b;
                                            jArr5 = ur6Var5.a;
                                            length = jArr5.length - 2;
                                            if (length >= 0) {
                                                i8 = 0;
                                                while (true) {
                                                    j4 = jArr5[i8];
                                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        if (i8 != length) {
                                                            break;
                                                            break;
                                                        }
                                                        i8++;
                                                    } else {
                                                        i9 = 8 - ((~(i8 - length)) >>> 31);
                                                        for (i10 = 0; i10 < i9; i10++) {
                                                            if ((j4 & 255) < 128) {
                                                                ur6Var.d(objArr4[(i8 << 3) + i10]);
                                                                z = true;
                                                            }
                                                            j4 >>= 8;
                                                        }
                                                        if (i9 == 8) {
                                                            break;
                                                        }
                                                        if (i8 != length) {
                                                            break;
                                                        }
                                                        i8++;
                                                    }
                                                }
                                            }
                                        } else {
                                            ur6Var.d(objE2);
                                            z = true;
                                        }
                                    }
                                    i7 = 8;
                                }
                                i3 = length2;
                                i4 = i13;
                                j3 = j6;
                                obj = obj3;
                                i5 = i14;
                                i6 = i15;
                                si5Var6 = si5Var7;
                                objE2 = ((sr6) si5Var8.b).e(obj);
                                if (objE2 != null) {
                                    if (objE2 instanceof ur6) {
                                        ur6 ur6Var6 = (ur6) objE2;
                                        objArr4 = ur6Var6.b;
                                        jArr5 = ur6Var6.a;
                                        length = jArr5.length - 2;
                                        if (length >= 0) {
                                            i8 = 0;
                                            while (true) {
                                                j4 = jArr5[i8];
                                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    if (i8 != length) {
                                                        break;
                                                        break;
                                                    }
                                                    i8++;
                                                } else {
                                                    i9 = 8 - ((~(i8 - length)) >>> 31);
                                                    while (i10 < i9) {
                                                        if ((j4 & 255) < 128) {
                                                            ur6Var.d(objArr4[(i8 << 3) + i10]);
                                                            z = true;
                                                        }
                                                        j4 >>= 8;
                                                    }
                                                    if (i9 == 8) {
                                                        break;
                                                        break;
                                                    }
                                                    if (i8 != length) {
                                                        break;
                                                        break;
                                                    }
                                                    i8++;
                                                }
                                            }
                                        }
                                    } else {
                                        ur6Var.d(objE2);
                                        z = true;
                                    }
                                }
                                i7 = 8;
                            } else {
                                jArr4 = jArr6;
                                objArr3 = objArr7;
                                i3 = length2;
                                i4 = i13;
                                j3 = j6;
                                i5 = i14;
                                i6 = i15;
                                si5Var6 = si5Var7;
                                i7 = i12;
                            }
                            j6 = j3 >> i7;
                            i15 = i6 + 1;
                            jArr6 = jArr4;
                            i12 = i7;
                            objArr7 = objArr3;
                            si5Var7 = si5Var6;
                            length2 = i3;
                            i13 = i4;
                            i14 = i5;
                        }
                        jArr3 = jArr6;
                        objArr2 = objArr7;
                        int i26 = length2;
                        int i27 = i13;
                        si5Var5 = si5Var7;
                        if (i14 != i12) {
                            break;
                        }
                        length2 = i26;
                        i2 = i27;
                    } else {
                        jArr3 = jArr6;
                        objArr2 = objArr7;
                        si5Var5 = si5Var7;
                        i2 = i13;
                    }
                    if (i2 == length2) {
                        break;
                    }
                    i13 = i2 + 1;
                    jArr6 = jArr3;
                    objArr7 = objArr2;
                    si5Var7 = si5Var5;
                    i12 = 8;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                z = false;
            }
        } else {
            si5 si5Var9 = si5Var7;
            c = 7;
            j = -9187201950435737472L;
            Iterator it3 = set.iterator();
            z = false;
            while (it3.hasNext()) {
                Object next = it3.next();
                if (!(next instanceof kv9) || ((kv9) next).m822isReadInh_f27i8$runtime_release(2)) {
                    si5 si5Var10 = si5Var9;
                    if (!((sr6) si5Var10.b).b(next) || (objE = ((sr6) si5Var10.b).e(next)) == null) {
                        it = it3;
                        map = map3;
                        si5Var = si5Var8;
                        si5Var9 = si5Var10;
                    } else if (objE instanceof ur6) {
                        ur6 ur6Var7 = (ur6) objE;
                        Object[] objArr12 = ur6Var7.b;
                        long[] jArr10 = ur6Var7.a;
                        int length6 = jArr10.length - 2;
                        if (length6 >= 0) {
                            int i28 = 0;
                            while (true) {
                                long j10 = jArr10[i28];
                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i29 = 8 - ((~(i28 - length6)) >>> 31);
                                    int i30 = 0;
                                    while (i30 < i29) {
                                        if ((j10 & 255) < 128) {
                                            it2 = it3;
                                            h hVar3 = (h) objArr12[(i28 << 3) + i30];
                                            hVar3.getClass();
                                            si5Var3 = si5Var10;
                                            jArr2 = jArr10;
                                            if (Intrinsics.b(hVar3.c().f, map3.get(hVar3))) {
                                                map3 = map3;
                                                si5Var8 = si5Var8;
                                                j2 = j10;
                                                es6Var2.b(hVar3);
                                            } else {
                                                Object objE6 = ((sr6) si5Var8.b).e(hVar3);
                                                if (objE6 != null) {
                                                    if (objE6 instanceof ur6) {
                                                        ur6 ur6Var8 = (ur6) objE6;
                                                        Object[] objArr13 = ur6Var8.b;
                                                        long[] jArr11 = ur6Var8.a;
                                                        int length7 = jArr11.length - 2;
                                                        if (length7 >= 0) {
                                                            j2 = j10;
                                                            int i31 = 0;
                                                            while (true) {
                                                                long j11 = jArr11[i31];
                                                                map3 = map3;
                                                                si5Var8 = si5Var8;
                                                                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                    if (i31 != length7) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i31++;
                                                                    si5Var8 = si5Var8;
                                                                    map3 = map3;
                                                                } else {
                                                                    int i32 = 8 - ((~(i31 - length7)) >>> 31);
                                                                    for (int i33 = 0; i33 < i32; i33++) {
                                                                        if ((j11 & 255) < 128) {
                                                                            ur6Var.d(objArr13[(i31 << 3) + i33]);
                                                                            z = true;
                                                                        }
                                                                        j11 >>= 8;
                                                                    }
                                                                    if (i32 != 8) {
                                                                        break;
                                                                    }
                                                                    if (i31 != length7) {
                                                                        break;
                                                                    }
                                                                    i31++;
                                                                    si5Var8 = si5Var8;
                                                                    map3 = map3;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        map3 = map3;
                                                        si5Var8 = si5Var8;
                                                        j2 = j10;
                                                        ur6Var.d(objE6);
                                                        z = true;
                                                    }
                                                }
                                            }
                                            j10 = j2 >> 8;
                                            i30++;
                                            it3 = it2;
                                            jArr10 = jArr2;
                                            si5Var10 = si5Var3;
                                            si5Var8 = si5Var8;
                                            map3 = map3;
                                        } else {
                                            it2 = it3;
                                            si5Var3 = si5Var10;
                                            jArr2 = jArr10;
                                        }
                                        j2 = j10;
                                        j10 = j2 >> 8;
                                        i30++;
                                        it3 = it2;
                                        jArr10 = jArr2;
                                        si5Var10 = si5Var3;
                                        si5Var8 = si5Var8;
                                        map3 = map3;
                                    }
                                    it = it3;
                                    map2 = map3;
                                    si5Var2 = si5Var8;
                                    si5Var9 = si5Var10;
                                    jArr = jArr10;
                                    if (i29 != 8) {
                                        break;
                                    }
                                } else {
                                    it = it3;
                                    map2 = map3;
                                    si5Var2 = si5Var8;
                                    si5Var9 = si5Var10;
                                    jArr = jArr10;
                                }
                                if (i28 == length6) {
                                    break;
                                }
                                i28++;
                                it3 = it;
                                jArr10 = jArr;
                                si5Var10 = si5Var9;
                                si5Var8 = si5Var2;
                                map3 = map2;
                            }
                        } else {
                            it = it3;
                            map2 = map3;
                            si5Var2 = si5Var8;
                            si5Var9 = si5Var10;
                        }
                        si5Var = si5Var2;
                        map = map2;
                    } else {
                        it = it3;
                        si5 si5Var11 = si5Var8;
                        si5Var9 = si5Var10;
                        h hVar4 = (h) objE;
                        map = map3;
                        if (Intrinsics.b(hVar4.c().f, map.get(hVar4))) {
                            si5Var = si5Var11;
                            es6Var2.b(hVar4);
                        } else {
                            si5Var = si5Var11;
                            Object objE7 = ((sr6) si5Var.b).e(hVar4);
                            if (objE7 != null) {
                                if (objE7 instanceof ur6) {
                                    ur6 ur6Var9 = (ur6) objE7;
                                    Object[] objArr14 = ur6Var9.b;
                                    long[] jArr12 = ur6Var9.a;
                                    int length8 = jArr12.length - 2;
                                    if (length8 >= 0) {
                                        int i34 = 0;
                                        while (true) {
                                            long j12 = jArr12[i34];
                                            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                if (i34 != length8) {
                                                    break;
                                                    break;
                                                }
                                                i34++;
                                            } else {
                                                int i35 = 8 - ((~(i34 - length8)) >>> 31);
                                                for (int i36 = 0; i36 < i35; i36++) {
                                                    if ((j12 & 255) < 128) {
                                                        ur6Var.d(objArr14[(i34 << 3) + i36]);
                                                        z = true;
                                                    }
                                                    j12 >>= 8;
                                                }
                                                if (i35 != 8) {
                                                    break;
                                                }
                                                if (i34 != length8) {
                                                    break;
                                                }
                                                i34++;
                                            }
                                        }
                                    }
                                } else {
                                    ur6Var.d(objE7);
                                    z = true;
                                }
                            }
                        }
                    }
                    Object objE8 = ((sr6) si5Var.b).e(next);
                    if (objE8 != null) {
                        if (objE8 instanceof ur6) {
                            ur6 ur6Var10 = (ur6) objE8;
                            Object[] objArr15 = ur6Var10.b;
                            long[] jArr13 = ur6Var10.a;
                            int length9 = jArr13.length - 2;
                            if (length9 >= 0) {
                                int i37 = 0;
                                while (true) {
                                    long j13 = jArr13[i37];
                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i37 != length9) {
                                            break;
                                            break;
                                        }
                                        i37++;
                                    } else {
                                        int i38 = 8 - ((~(i37 - length9)) >>> 31);
                                        for (int i39 = 0; i39 < i38; i39++) {
                                            if ((j13 & 255) < 128) {
                                                ur6Var.d(objArr15[(i37 << 3) + i39]);
                                                z = true;
                                            }
                                            j13 >>= 8;
                                        }
                                        if (i38 != 8) {
                                            break;
                                        }
                                        if (i37 != length9) {
                                            break;
                                        }
                                        i37++;
                                    }
                                }
                            }
                        } else {
                            ur6Var.d(objE8);
                            z = true;
                        }
                    }
                } else {
                    it = it3;
                    map = map3;
                    si5Var = si5Var8;
                }
                si5Var8 = si5Var;
                map3 = map;
                it3 = it;
            }
        }
        si5 si5Var12 = si5Var8;
        if (es6Var2.j()) {
            int i40 = es6Var2.c;
            if (i40 > 0) {
                Object[] objArr16 = es6Var2.a;
                int i41 = 0;
                while (true) {
                    h hVar5 = (h) objArr16[i41];
                    int iD = c.k().d();
                    Object objE9 = ((sr6) si5Var12.b).e(hVar5);
                    if (objE9 != null) {
                        boolean z3 = objE9 instanceof ur6;
                        sr6 sr6Var = this.f;
                        if (z3) {
                            ur6 ur6Var11 = (ur6) objE9;
                            Object[] objArr17 = ur6Var11.b;
                            long[] jArr14 = ur6Var11.a;
                            int length10 = jArr14.length - 2;
                            if (length10 >= 0) {
                                int i42 = 0;
                                while (true) {
                                    long j14 = jArr14[i42];
                                    objArr = objArr16;
                                    es6Var = es6Var2;
                                    if ((((~j14) << c) & j14 & j) != j) {
                                        int i43 = 8 - ((~(i42 - length10)) >>> 31);
                                        int i44 = 0;
                                        while (i44 < i43) {
                                            if ((j14 & 255) < 128) {
                                                Object obj4 = objArr17[(i42 << 3) + i44];
                                                qr6 qr6Var2 = (qr6) sr6Var.e(obj4);
                                                if (qr6Var2 == null) {
                                                    qr6Var = new qr6();
                                                    sr6Var.i(obj4, qr6Var);
                                                    Unit unit = Unit.a;
                                                } else {
                                                    qr6Var = qr6Var2;
                                                }
                                                c(hVar5, iD, obj4, qr6Var);
                                            }
                                            j14 >>= 8;
                                            i44++;
                                            si5Var12 = si5Var12;
                                        }
                                        si5Var4 = si5Var12;
                                        if (i43 != 8) {
                                            break;
                                        }
                                    } else {
                                        si5Var4 = si5Var12;
                                    }
                                    if (i42 == length10) {
                                        break;
                                    }
                                    i42++;
                                    es6Var2 = es6Var;
                                    objArr16 = objArr;
                                    si5Var12 = si5Var4;
                                }
                            } else {
                                objArr = objArr16;
                                es6Var = es6Var2;
                                si5Var4 = si5Var12;
                            }
                        } else {
                            objArr = objArr16;
                            es6Var = es6Var2;
                            si5Var4 = si5Var12;
                            qr6 qr6Var3 = (qr6) sr6Var.e(objE9);
                            if (qr6Var3 == null) {
                                qr6Var3 = new qr6();
                                sr6Var.i(objE9, qr6Var3);
                                Unit unit2 = Unit.a;
                            }
                            c(hVar5, iD, objE9, qr6Var3);
                        }
                    } else {
                        objArr = objArr16;
                        es6Var = es6Var2;
                        si5Var4 = si5Var12;
                    }
                    i41++;
                    if (i41 >= i40) {
                        break;
                    }
                    es6Var2 = es6Var;
                    objArr16 = objArr;
                    si5Var12 = si5Var4;
                }
            } else {
                es6Var = es6Var2;
            }
            es6Var.e();
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d A[LOOP:0: B:15:0x0048->B:28:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[EDGE_INSN: B:37:0x0090->B:29:0x0090 BREAK  A[LOOP:0: B:15:0x0048->B:28:0x008d], SYNTHETIC] */
    public final void c(Object obj, int i2, Object obj2, qr6 qr6Var) {
        int i3;
        if (this.j > 0) {
            return;
        }
        int iB = qr6Var.b(obj);
        if (iB < 0) {
            iB = ~iB;
            i3 = -1;
        } else {
            i3 = qr6Var.c[iB];
        }
        qr6Var.b[iB] = obj;
        qr6Var.c[iB] = i2;
        if ((obj instanceof h) && i3 != i2) {
            gf2 gf2VarC = ((h) obj).c();
            this.l.put(obj, gf2VarC.f);
            qr6 qr6Var2 = gf2VarC.e;
            si5 si5Var = this.k;
            si5Var.C(obj);
            Object[] objArr = qr6Var2.b;
            long[] jArr = qr6Var2.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j = jArr[i4];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j & 255) < 128) {
                                jv9 jv9Var = (jv9) objArr[(i4 << 3) + i6];
                                if (jv9Var instanceof kv9) {
                                    ((kv9) jv9Var).m823recordReadInh_f27i8$runtime_release(2);
                                }
                                si5Var.q(jv9Var, obj);
                            }
                            j >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
        if (i3 == -1) {
            if (obj instanceof kv9) {
                ((kv9) obj).m823recordReadInh_f27i8$runtime_release(2);
            }
            this.e.q(obj, obj2);
        }
    }

    public final void d(Object obj, Object obj2) {
        si5 si5Var = this.e;
        si5Var.B(obj2, obj);
        if (!(obj2 instanceof h) || ((sr6) si5Var.b).b(obj2)) {
            return;
        }
        this.k.C(obj2);
        this.l.remove(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:2: B:16:0x0066->B:28:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac A[EDGE_INSN: B:49:0x00ac->B:30:0x00ac BREAK  A[LOOP:2: B:16:0x0066->B:28:0x009f], SYNTHETIC] */
    public final void e(Function1 function1) {
        long[] jArr;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i2;
        sr6 sr6Var = this.f;
        long[] jArr3 = sr6Var.a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr3[i3];
            char c2 = 7;
            long j4 = -9187201950435737472L;
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j3 & 255) < 128) {
                        int i7 = (i3 << 3) + i6;
                        c = c2;
                        Object obj = sr6Var.b[i7];
                        j2 = j4;
                        qr6 qr6Var = (qr6) sr6Var.c[i7];
                        Boolean bool = (Boolean) function1.invoke(obj);
                        if (bool.booleanValue()) {
                            Object[] objArr = qr6Var.b;
                            int[] iArr = qr6Var.c;
                            long[] jArr4 = qr6Var.a;
                            int i8 = i4;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                jArr2 = jArr3;
                                j = j3;
                                int i9 = 0;
                                while (true) {
                                    long j5 = jArr4[i9];
                                    long[] jArr5 = jArr4;
                                    if ((((~j5) << c) & j5 & j2) != j2) {
                                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                        for (int i11 = 0; i11 < i10; i11++) {
                                            if ((j5 & 255) < 128) {
                                                int i12 = (i9 << 3) + i11;
                                                Object obj2 = objArr[i12];
                                                int i13 = iArr[i12];
                                                d(obj, obj2);
                                            }
                                            j5 >>= i8;
                                        }
                                        if (i10 != i8) {
                                            break;
                                        }
                                        if (i9 != length2) {
                                            break;
                                        }
                                        i9++;
                                        jArr4 = jArr5;
                                        i8 = 8;
                                    } else if (i9 != length2) {
                                        break;
                                        break;
                                    } else {
                                        i9++;
                                        jArr4 = jArr5;
                                        i8 = 8;
                                    }
                                }
                            } else {
                                jArr2 = jArr3;
                                j = j3;
                            }
                        } else {
                            jArr2 = jArr3;
                            j = j3;
                        }
                        if (bool.booleanValue()) {
                            sr6Var.h(i7);
                        }
                        i2 = 8;
                    } else {
                        jArr2 = jArr3;
                        j = j3;
                        c = c2;
                        j2 = j4;
                        i2 = i4;
                    }
                    i6++;
                    i4 = i2;
                    j3 = j >> i2;
                    c2 = c;
                    j4 = j2;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i5 != i4) {
                    return;
                }
            } else {
                jArr = jArr3;
            }
            if (i3 == length) {
                return;
            }
            i3++;
            jArr3 = jArr;
        }
    }
}
