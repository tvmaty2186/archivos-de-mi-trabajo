package defpackage;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pka {
    public static final pka e = new pka(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final ql4 c;
    public Object[] d;

    public pka(int i2, int i3, Object[] objArr, ql4 ql4Var) {
        this.a = i2;
        this.b = i3;
        this.c = ql4Var;
        this.d = objArr;
    }

    public static pka j(int i2, Object obj, Object obj2, int i3, Object obj3, Object obj4, int i4, ql4 ql4Var) {
        if (i4 > 30) {
            return new pka(0, 0, new Object[]{obj, obj2, obj3, obj4}, ql4Var);
        }
        int I = mq5.I(i2, i4);
        int I2 = mq5.I(i3, i4);
        if (I != I2) {
            return new pka((1 << I) | (1 << I2), 0, I < I2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, ql4Var);
        }
        return new pka(0, 1 << I, new Object[]{j(i2, obj, obj2, i3, obj3, obj4, i4 + 5, ql4Var)}, ql4Var);
    }

    public final Object[] a(int i2, int i3, int i4, Object obj, Object obj2, int i5, ql4 ql4Var) {
        Object obj3 = this.d[i2];
        pka pkaVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i2), i4, obj, obj2, i5 + 5, ql4Var);
        int iT = t(i3);
        int i6 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        lz.i(objArr, 0, objArr2, i2, 6);
        lz.g(objArr, i2, objArr2, i2 + 2, i6);
        objArr2[iT - 1] = pkaVarJ;
        lz.g(objArr, iT, objArr2, i6, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i2 = iBitCount * 2; i2 < length; i2++) {
            iBitCount += s(i2).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        a aVarI = jg8.i(jg8.j(0, this.d.length), 2);
        int i2 = aVarI.a;
        int i3 = aVarI.b;
        int i4 = aVarI.c;
        if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
            while (!Intrinsics.b(obj, this.d[i2])) {
                if (i2 != i3) {
                    i2 += i4;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i2, int i3, Object obj) {
        int I = 1 << mq5.I(i2, i3);
        if (h(I)) {
            return Intrinsics.b(obj, this.d[f(I)]);
        }
        if (!i(I)) {
            return false;
        }
        pka pkaVarS = s(t(I));
        return i3 == 30 ? pkaVarS.c(obj) : pkaVarS.d(i2, i3 + 5, obj);
    }

    public final boolean e(pka pkaVar) {
        if (this == pkaVar) {
            return true;
        }
        if (this.b == pkaVar.b && this.a == pkaVar.a) {
            int length = this.d.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (this.d[i2] == pkaVar.d[i2]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i2) {
        return Integer.bitCount(this.a & (i2 - 1)) * 2;
    }

    public final Object g(int i2, int i3, Object obj) {
        int I = 1 << mq5.I(i2, i3);
        if (h(I)) {
            int iF = f(I);
            if (Intrinsics.b(obj, this.d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(I)) {
            return null;
        }
        pka pkaVarS = s(t(I));
        if (i3 != 30) {
            return pkaVarS.g(i2, i3 + 5, obj);
        }
        a aVarI = jg8.i(jg8.j(0, pkaVarS.d.length), 2);
        int i4 = aVarI.a;
        int i5 = aVarI.b;
        int i6 = aVarI.c;
        if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
            while (!Intrinsics.b(obj, pkaVarS.d[i4])) {
                if (i4 != i5) {
                    i4 += i6;
                }
            }
            return pkaVarS.x(i4);
        }
        return null;
    }

    public final boolean h(int i2) {
        return (this.a & i2) != 0;
    }

    public final boolean i(int i2) {
        return (this.b & i2) != 0;
    }

    public final pka k(int i2, fp7 fp7Var) {
        fp7Var.setSize(fp7Var.size() - 1);
        fp7Var.d = x(i2);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != fp7Var.b) {
            return new pka(0, 0, mq5.d(i2, objArr), fp7Var.b);
        }
        this.d = mq5.d(i2, objArr);
        return this;
    }

    public final pka l(int i2, Object obj, Object obj2, int i3, fp7 fp7Var) {
        fp7 fp7Var2;
        pka pkaVarL;
        int I = 1 << mq5.I(i2, i3);
        boolean zH = h(I);
        ql4 ql4Var = this.c;
        if (zH) {
            int iF = f(I);
            if (!Intrinsics.b(obj, this.d[iF])) {
                fp7Var.setSize(fp7Var.size() + 1);
                ql4 ql4Var2 = fp7Var.b;
                if (ql4Var != ql4Var2) {
                    return new pka(this.a ^ I, this.b | I, a(iF, I, i2, obj, obj2, i3, ql4Var2), ql4Var2);
                }
                this.d = a(iF, I, i2, obj, obj2, i3, ql4Var2);
                this.a ^= I;
                this.b |= I;
                return this;
            }
            fp7Var.d = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (ql4Var == fp7Var.b) {
                this.d[iF + 1] = obj2;
                return this;
            }
            fp7Var.e++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new pka(this.a, this.b, objArrCopyOf, fp7Var.b);
        }
        if (!i(I)) {
            fp7Var.setSize(fp7Var.size() + 1);
            ql4 ql4Var3 = fp7Var.b;
            int iF2 = f(I);
            Object[] objArr2 = this.d;
            if (ql4Var != ql4Var3) {
                return new pka(this.a | I, this.b, mq5.c(objArr2, iF2, obj, obj2), ql4Var3);
            }
            this.d = mq5.c(objArr2, iF2, obj, obj2);
            this.a |= I;
            return this;
        }
        int iT = t(I);
        pka pkaVarS = s(iT);
        if (i3 == 30) {
            a aVarI = jg8.i(jg8.j(0, pkaVarS.d.length), 2);
            int i4 = aVarI.a;
            int i5 = aVarI.b;
            int i6 = aVarI.c;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!Intrinsics.b(obj, pkaVarS.d[i4])) {
                        if (i4 == i5) {
                            fp7Var.setSize(fp7Var.size() + 1);
                            pkaVarL = new pka(0, 0, mq5.c(pkaVarS.d, 0, obj, obj2), fp7Var.b);
                            break;
                        }
                        i4 += i6;
                    } else {
                        fp7Var.d = pkaVarS.x(i4);
                        if (pkaVarS.c != fp7Var.b) {
                            fp7Var.e++;
                            Object[] objArr3 = pkaVarS.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                            objArrCopyOf2[i4 + 1] = obj2;
                            pkaVarL = new pka(0, 0, objArrCopyOf2, fp7Var.b);
                            break;
                        }
                        pkaVarS.d[i4 + 1] = obj2;
                        pkaVarL = pkaVarS;
                        break;
                    }
                }
            } else {
                fp7Var.setSize(fp7Var.size() + 1);
                pkaVarL = new pka(0, 0, mq5.c(pkaVarS.d, 0, obj, obj2), fp7Var.b);
                break;
            }
            fp7Var2 = fp7Var;
        } else {
            fp7Var2 = fp7Var;
            pkaVarL = pkaVarS.l(i2, obj, obj2, i3 + 5, fp7Var2);
        }
        return pkaVarS == pkaVarL ? this : r(iT, pkaVarL, fp7Var2.b);
    }

    public final pka m(pka pkaVar, int i2, ve2 ve2Var, fp7 fp7Var) {
        pka pkaVar2;
        Object[] objArr;
        pka pkaVarJ;
        fp7 fp7Var2 = fp7Var;
        if (this == pkaVar) {
            ve2Var.a += b();
            return this;
        }
        int i3 = 0;
        if (i2 > 30) {
            ql4 ql4Var = fp7Var2.b;
            int i4 = pkaVar.b;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + pkaVar.d.length);
            int length = this.d.length;
            a aVarI = jg8.i(jg8.j(0, pkaVar.d.length), 2);
            int i5 = aVarI.a;
            int i6 = aVarI.b;
            int i7 = aVarI.c;
            if ((i7 > 0 && i5 <= i6) || (i7 < 0 && i6 <= i5)) {
                while (true) {
                    if (c(pkaVar.d[i5])) {
                        ve2Var.a++;
                    } else {
                        Object[] objArr3 = pkaVar.d;
                        objArrCopyOf[length] = objArr3[i5];
                        objArrCopyOf[length + 1] = objArr3[i5 + 1];
                        length += 2;
                    }
                    if (i5 == i6) {
                        break;
                    }
                    i5 += i7;
                }
            }
            if (length != this.d.length) {
                if (length == pkaVar.d.length) {
                    return pkaVar;
                }
                return length == objArrCopyOf.length ? new pka(0, 0, objArrCopyOf, ql4Var) : new pka(0, 0, Arrays.copyOf(objArrCopyOf, length), ql4Var);
            }
        } else {
            int i8 = this.b | pkaVar.b;
            int i9 = this.a;
            int i10 = pkaVar.a;
            int i11 = (i9 ^ i10) & (~i8);
            int i12 = i9 & i10;
            int i13 = i11;
            while (i12 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i12);
                if (Intrinsics.b(this.d[f(iLowestOneBit)], pkaVar.d[pkaVar.f(iLowestOneBit)])) {
                    i13 |= iLowestOneBit;
                } else {
                    i8 |= iLowestOneBit;
                }
                i12 ^= iLowestOneBit;
            }
            if ((i8 & i13) != 0) {
                n39.K("Check failed.");
                throw null;
            }
            if (Intrinsics.b(this.c, fp7Var2.b) && this.a == i13 && this.b == i8) {
                pkaVar2 = this;
            } else {
                pkaVar2 = new pka(i13, i8, new Object[Integer.bitCount(i8) + (Integer.bitCount(i13) * 2)], null);
            }
            int i14 = i8;
            int i15 = 0;
            while (i14 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i14);
                Object[] objArr4 = pkaVar2.d;
                int length2 = (objArr4.length - 1) - i15;
                if (i(iLowestOneBit2)) {
                    pkaVarJ = s(t(iLowestOneBit2));
                    if (pkaVar.i(iLowestOneBit2)) {
                        pkaVarJ = pkaVarJ.m(pkaVar.s(pkaVar.t(iLowestOneBit2)), i2 + 5, ve2Var, fp7Var2);
                        objArr = objArr4;
                    } else {
                        if (pkaVar.h(iLowestOneBit2)) {
                            int iF = pkaVar.f(iLowestOneBit2);
                            Object obj = pkaVar.d[iF];
                            Object objX = pkaVar.x(iF);
                            int size = fp7Var2.size();
                            objArr = objArr4;
                            pkaVarJ = pkaVarJ.l(obj != null ? obj.hashCode() : i3, obj, objX, i2 + 5, fp7Var2);
                            if (fp7Var.size() == size) {
                                ve2Var.a++;
                            }
                        } else {
                            objArr = objArr4;
                        }
                        fp7Var2 = fp7Var;
                    }
                } else {
                    objArr = objArr4;
                    if (pkaVar.i(iLowestOneBit2)) {
                        pka pkaVarS = pkaVar.s(pkaVar.t(iLowestOneBit2));
                        if (h(iLowestOneBit2)) {
                            int iF2 = f(iLowestOneBit2);
                            Object obj2 = this.d[iF2];
                            int i16 = i2 + 5;
                            if (pkaVarS.d(obj2 != null ? obj2.hashCode() : 0, i16, obj2)) {
                                ve2Var.a++;
                                fp7Var2 = fp7Var;
                                pkaVarJ = pkaVarS;
                            } else {
                                fp7Var2 = fp7Var;
                                pkaVarJ = pkaVarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i16, fp7Var2);
                            }
                        } else {
                            fp7Var2 = fp7Var;
                            pkaVarJ = pkaVarS;
                        }
                    } else {
                        fp7Var2 = fp7Var;
                        int iF3 = f(iLowestOneBit2);
                        Object obj3 = this.d[iF3];
                        Object objX2 = x(iF3);
                        int iF4 = pkaVar.f(iLowestOneBit2);
                        Object obj4 = pkaVar.d[iF4];
                        pkaVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, pkaVar.x(iF4), i2 + 5, fp7Var2.b);
                    }
                }
                objArr[length2] = pkaVarJ;
                i15++;
                i14 ^= iLowestOneBit2;
                i3 = 0;
            }
            int i17 = 0;
            while (i13 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i13);
                int i18 = i17 * 2;
                if (pkaVar.h(iLowestOneBit3)) {
                    int iF5 = pkaVar.f(iLowestOneBit3);
                    Object[] objArr5 = pkaVar2.d;
                    objArr5[i18] = pkaVar.d[iF5];
                    objArr5[i18 + 1] = pkaVar.x(iF5);
                    if (h(iLowestOneBit3)) {
                        ve2Var.a++;
                    }
                } else {
                    int iF6 = f(iLowestOneBit3);
                    Object[] objArr6 = pkaVar2.d;
                    objArr6[i18] = this.d[iF6];
                    objArr6[i18 + 1] = x(iF6);
                }
                i17++;
                i13 ^= iLowestOneBit3;
            }
            if (!e(pkaVar2)) {
                return pkaVar.e(pkaVar2) ? pkaVar : pkaVar2;
            }
        }
        return this;
    }

    public final pka n(int i2, Object obj, int i3, fp7 fp7Var) {
        pka pkaVarN;
        int I = 1 << mq5.I(i2, i3);
        if (h(I)) {
            int iF = f(I);
            if (Intrinsics.b(obj, this.d[iF])) {
                return p(iF, I, fp7Var);
            }
        } else if (i(I)) {
            int iT = t(I);
            pka pkaVarS = s(iT);
            if (i3 == 30) {
                a aVarI = jg8.i(jg8.j(0, pkaVarS.d.length), 2);
                int i4 = aVarI.a;
                int i5 = aVarI.b;
                int i6 = aVarI.c;
                if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                    while (true) {
                        if (!Intrinsics.b(obj, pkaVarS.d[i4])) {
                            if (i4 == i5) {
                                pkaVarN = pkaVarS;
                                break;
                            }
                            i4 += i6;
                        } else {
                            pkaVarN = pkaVarS.k(i4, fp7Var);
                            break;
                        }
                    }
                } else {
                    pkaVarN = pkaVarS;
                    break;
                }
            } else {
                pkaVarN = pkaVarS.n(i2, obj, i3 + 5, fp7Var);
            }
            return q(pkaVarS, pkaVarN, iT, I, fp7Var.b);
        }
        return this;
    }

    public final pka o(int i2, Object obj, Object obj2, int i3, fp7 fp7Var) {
        fp7 fp7Var2;
        pka pkaVarO;
        int I = 1 << mq5.I(i2, i3);
        if (h(I)) {
            int iF = f(I);
            return (Intrinsics.b(obj, this.d[iF]) && Intrinsics.b(obj2, x(iF))) ? p(iF, I, fp7Var) : this;
        }
        if (!i(I)) {
            return this;
        }
        int iT = t(I);
        pka pkaVarS = s(iT);
        if (i3 == 30) {
            a aVarI = jg8.i(jg8.j(0, pkaVarS.d.length), 2);
            int i4 = aVarI.a;
            int i5 = aVarI.b;
            int i6 = aVarI.c;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!Intrinsics.b(obj, pkaVarS.d[i4]) || !Intrinsics.b(obj2, pkaVarS.x(i4))) {
                        if (i4 == i5) {
                            pkaVarO = pkaVarS;
                            break;
                        }
                        i4 += i6;
                    } else {
                        pkaVarO = pkaVarS.k(i4, fp7Var);
                        break;
                    }
                }
            } else {
                pkaVarO = pkaVarS;
                break;
            }
            fp7Var2 = fp7Var;
        } else {
            fp7Var2 = fp7Var;
            pkaVarO = pkaVarS.o(i2, obj, obj2, i3 + 5, fp7Var2);
        }
        return q(pkaVarS, pkaVarO, iT, I, fp7Var2.b);
    }

    public final pka p(int i2, int i3, fp7 fp7Var) {
        fp7Var.setSize(fp7Var.size() - 1);
        fp7Var.d = x(i2);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != fp7Var.b) {
            return new pka(i3 ^ this.a, this.b, mq5.d(i2, objArr), fp7Var.b);
        }
        this.d = mq5.d(i2, objArr);
        this.a ^= i3;
        return this;
    }

    public final pka q(pka pkaVar, pka pkaVar2, int i2, int i3, ql4 ql4Var) {
        ql4 ql4Var2 = this.c;
        if (pkaVar2 != null) {
            return (ql4Var2 == ql4Var || pkaVar != pkaVar2) ? r(i2, pkaVar2, ql4Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (ql4Var2 != ql4Var) {
            return new pka(this.a, this.b ^ i3, mq5.e(i2, objArr), ql4Var);
        }
        this.d = mq5.e(i2, objArr);
        this.b ^= i3;
        return this;
    }

    public final pka r(int i2, pka pkaVar, ql4 ql4Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && pkaVar.d.length == 2 && pkaVar.b == 0) {
            pkaVar.a = this.b;
            return pkaVar;
        }
        if (this.c == ql4Var) {
            objArr[i2] = pkaVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i2] = pkaVar;
        return new pka(this.a, this.b, objArrCopyOf, ql4Var);
    }

    public final pka s(int i2) {
        Object obj = this.d[i2];
        obj.getClass();
        return (pka) obj;
    }

    public final int t(int i2) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i2 - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c5, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ce, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d1, code lost:
    
        r14.c = w(r7, r2, (defpackage.pka) r14.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00db, code lost:
    
        return r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.m10 u(int r14, java.lang.Object r15, defpackage.wt5 r16, int r17) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pka.u(int, java.lang.Object, wt5, int):m10");
    }

    public final pka v(int i2, int i3, Object obj) {
        pka pkaVarV;
        int I = 1 << mq5.I(i2, i3);
        if (h(I)) {
            int iF = f(I);
            if (!Intrinsics.b(obj, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length == 2) {
                return null;
            }
            return new pka(this.a ^ I, this.b, mq5.d(iF, objArr), null);
        }
        if (!i(I)) {
            return this;
        }
        int iT = t(I);
        pka pkaVarS = s(iT);
        if (i3 == 30) {
            a aVarI = jg8.i(jg8.j(0, pkaVarS.d.length), 2);
            int i4 = aVarI.a;
            int i5 = aVarI.b;
            int i6 = aVarI.c;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!Intrinsics.b(obj, pkaVarS.d[i4])) {
                        if (i4 == i5) {
                            pkaVarV = pkaVarS;
                            break;
                        }
                        i4 += i6;
                    } else {
                        Object[] objArr2 = pkaVarS.d;
                        if (objArr2.length != 2) {
                            pkaVarV = new pka(0, 0, mq5.d(i4, objArr2), null);
                            break;
                        }
                        pkaVarV = null;
                        break;
                    }
                }
            } else {
                pkaVarV = pkaVarS;
                break;
            }
        } else {
            pkaVarV = pkaVarS.v(i2, i3 + 5, obj);
        }
        if (pkaVarV != null) {
            return pkaVarS != pkaVarV ? w(iT, I, pkaVarV) : this;
        }
        Object[] objArr3 = this.d;
        if (objArr3.length == 1) {
            return null;
        }
        return new pka(this.a, this.b ^ I, mq5.e(iT, objArr3), null);
    }

    public final pka w(int i2, int i3, pka pkaVar) {
        Object[] objArr = pkaVar.d;
        if (objArr.length != 2 || pkaVar.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i2] = pkaVar;
            return new pka(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            pkaVar.a = this.b;
            return pkaVar;
        }
        int iF = f(i3);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        lz.g(objArrCopyOf2, i2 + 2, objArrCopyOf2, i2 + 1, objArr3.length);
        lz.g(objArrCopyOf2, iF + 2, objArrCopyOf2, iF, i2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new pka(this.a ^ i3, this.b ^ i3, objArrCopyOf2, null);
    }

    public final Object x(int i2) {
        return this.d[i2 + 1];
    }
}
