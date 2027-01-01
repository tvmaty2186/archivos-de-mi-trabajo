package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;
import defpackage.ho3;
import defpackage.iy4;
import defpackage.nf;
import defpackage.zg0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final p d;
    public final Pools$SimplePool a = new Pools$SimplePool(30);
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public int f = 0;
    public final iy4 e = new iy4(this);

    public a(p pVar) {
        this.d = pVar;
    }

    public final boolean a(int i2) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            nf nfVar = (nf) arrayList.get(i3);
            int i4 = nfVar.a;
            if (i4 != 8) {
                if (i4 == 1) {
                    int i5 = nfVar.b;
                    int i6 = nfVar.d + i5;
                    while (i5 < i6) {
                        if (f(i5, i3 + 1) == i2) {
                            return true;
                        }
                        i5++;
                    }
                } else {
                    continue;
                }
            } else {
                if (f(nfVar.d, i3 + 1) == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.d.a((nf) arrayList.get(i2));
        }
        k(arrayList);
        this.f = 0;
    }

    public final void c() {
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            nf nfVar = (nf) arrayList.get(i2);
            int i3 = nfVar.a;
            p pVar = this.d;
            if (i3 == 1) {
                pVar.a(nfVar);
                int i4 = nfVar.b;
                int i5 = nfVar.d;
                RecyclerView recyclerView = pVar.a;
                recyclerView.offsetPositionRecordsForInsert(i4, i5);
                recyclerView.mItemsAddedOrRemoved = true;
            } else if (i3 == 2) {
                pVar.a(nfVar);
                int i6 = nfVar.b;
                int i7 = nfVar.d;
                RecyclerView recyclerView2 = pVar.a;
                recyclerView2.offsetPositionRecordsForRemove(i6, i7, true);
                recyclerView2.mItemsAddedOrRemoved = true;
                recyclerView2.mState.c += i7;
            } else if (i3 == 4) {
                pVar.a(nfVar);
                int i8 = nfVar.b;
                int i9 = nfVar.d;
                Object obj = nfVar.c;
                RecyclerView recyclerView3 = pVar.a;
                recyclerView3.viewRangeUpdate(i8, i9, obj);
                recyclerView3.mItemsChanged = true;
            } else if (i3 == 8) {
                pVar.a(nfVar);
                int i10 = nfVar.b;
                int i11 = nfVar.d;
                RecyclerView recyclerView4 = pVar.a;
                recyclerView4.offsetPositionRecordsForMove(i10, i11);
                recyclerView4.mItemsAddedOrRemoved = true;
            }
        }
        k(arrayList);
        this.f = 0;
    }

    public final void d(nf nfVar) {
        int i2;
        Pools$SimplePool pools$SimplePool;
        int i3 = nfVar.a;
        if (i3 == 1 || i3 == 8) {
            zg0.p("should not dispatch add or move for pre layout");
            return;
        }
        int iL = l(nfVar.b, i3);
        int i4 = nfVar.b;
        int i5 = nfVar.a;
        if (i5 == 2) {
            i2 = 0;
        } else {
            if (i5 != 4) {
                ho3.g(nfVar, "op should be remove or update.");
                return;
            }
            i2 = 1;
        }
        int i6 = 1;
        int i7 = 1;
        while (true) {
            int i8 = nfVar.d;
            pools$SimplePool = this.a;
            if (i6 >= i8) {
                break;
            }
            int iL2 = l((i2 * i6) + nfVar.b, nfVar.a);
            int i9 = nfVar.a;
            if (i9 == 2 ? iL2 != iL : !(i9 == 4 && iL2 == iL + 1)) {
                nf nfVarH = h(i9, iL, i7, nfVar.c);
                e(nfVarH, i4);
                nfVarH.c = null;
                pools$SimplePool.d(nfVarH);
                if (nfVar.a == 4) {
                    i4 += i7;
                }
                i7 = 1;
                iL = iL2;
            } else {
                i7++;
            }
            i6++;
        }
        Object obj = nfVar.c;
        nfVar.c = null;
        pools$SimplePool.d(nfVar);
        if (i7 > 0) {
            nf nfVarH2 = h(nfVar.a, iL, i7, obj);
            e(nfVarH2, i4);
            nfVarH2.c = null;
            pools$SimplePool.d(nfVarH2);
        }
    }

    public final void e(nf nfVar, int i2) {
        p pVar = this.d;
        pVar.a(nfVar);
        int i3 = nfVar.a;
        if (i3 == 2) {
            int i4 = nfVar.d;
            RecyclerView recyclerView = pVar.a;
            recyclerView.offsetPositionRecordsForRemove(i2, i4, true);
            recyclerView.mItemsAddedOrRemoved = true;
            recyclerView.mState.c += i4;
            return;
        }
        if (i3 != 4) {
            zg0.p("only remove and update ops can be dispatched in first pass");
            return;
        }
        int i5 = nfVar.d;
        Object obj = nfVar.c;
        RecyclerView recyclerView2 = pVar.a;
        recyclerView2.viewRangeUpdate(i2, i5, obj);
        recyclerView2.mItemsChanged = true;
    }

    public final int f(int i2, int i3) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        while (i3 < size) {
            nf nfVar = (nf) arrayList.get(i3);
            int i4 = nfVar.a;
            int i5 = nfVar.b;
            if (i4 == 8) {
                if (i5 == i2) {
                    i2 = nfVar.d;
                } else {
                    if (i5 < i2) {
                        i2--;
                    }
                    if (nfVar.d <= i2) {
                        i2++;
                    }
                }
            } else if (i5 > i2) {
                continue;
            } else if (i4 == 2) {
                int i6 = nfVar.d;
                if (i2 < i5 + i6) {
                    return -1;
                }
                i2 -= i6;
            } else if (i4 == 1) {
                i2 += nfVar.d;
            }
            i3++;
        }
        return i2;
    }

    public final boolean g() {
        return this.b.size() > 0;
    }

    public final nf h(int i2, int i3, int i4, Object obj) {
        nf nfVar = (nf) this.a.e();
        if (nfVar != null) {
            nfVar.a = i2;
            nfVar.b = i3;
            nfVar.d = i4;
            nfVar.c = obj;
            return nfVar;
        }
        nf nfVar2 = new nf();
        nfVar2.a = i2;
        nfVar2.b = i3;
        nfVar2.d = i4;
        nfVar2.c = obj;
        return nfVar2;
    }

    public final void i(nf nfVar) {
        this.c.add(nfVar);
        int i2 = nfVar.a;
        p pVar = this.d;
        if (i2 == 1) {
            int i3 = nfVar.b;
            int i4 = nfVar.d;
            RecyclerView recyclerView = pVar.a;
            recyclerView.offsetPositionRecordsForInsert(i3, i4);
            recyclerView.mItemsAddedOrRemoved = true;
            return;
        }
        if (i2 == 2) {
            int i5 = nfVar.b;
            int i6 = nfVar.d;
            RecyclerView recyclerView2 = pVar.a;
            recyclerView2.offsetPositionRecordsForRemove(i5, i6, false);
            recyclerView2.mItemsAddedOrRemoved = true;
            return;
        }
        if (i2 == 4) {
            int i7 = nfVar.b;
            int i8 = nfVar.d;
            Object obj = nfVar.c;
            RecyclerView recyclerView3 = pVar.a;
            recyclerView3.viewRangeUpdate(i7, i8, obj);
            recyclerView3.mItemsChanged = true;
            return;
        }
        if (i2 != 8) {
            ho3.g(nfVar, "Unknown update op type for ");
            return;
        }
        int i9 = nfVar.b;
        int i10 = nfVar.d;
        RecyclerView recyclerView4 = pVar.a;
        recyclerView4.offsetPositionRecordsForMove(i9, i10);
        recyclerView4.mItemsAddedOrRemoved = true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0185  */
    /* JADX WARN: Code duplicated, block: B:102:0x0189  */
    /* JADX WARN: Code duplicated, block: B:196:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x018e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:73:0x011f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0121  */
    /* JADX WARN: Code duplicated, block: B:76:0x0127  */
    /* JADX WARN: Code duplicated, block: B:79:0x0132  */
    /* JADX WARN: Code duplicated, block: B:82:0x013d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0148  */
    /* JADX WARN: Code duplicated, block: B:86:0x014e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0150  */
    /* JADX WARN: Code duplicated, block: B:89:0x0156  */
    /* JADX WARN: Code duplicated, block: B:92:0x0161  */
    /* JADX WARN: Code duplicated, block: B:95:0x016c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0177  */
    public final void j() {
        ArrayList arrayList;
        int i2;
        byte b;
        Object obj;
        int i3;
        int i4;
        int i5;
        Object obj2;
        boolean z;
        byte b2;
        nf nfVarH;
        int i6;
        int i7;
        int i8;
        nf nfVarH2;
        boolean z2;
        boolean z3;
        nf nfVarH3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        iy4 iy4Var = this.e;
        iy4Var.getClass();
        while (true) {
            arrayList = this.b;
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                i2 = 8;
                b = -1;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((nf) arrayList.get(size)).a != 8) {
                    z4 = true;
                } else if (z4) {
                    break;
                }
                size--;
            }
            obj = null;
            i3 = 2;
            i4 = 4;
            if (size == -1) {
                break;
            }
            int i17 = size + 1;
            a aVar = (a) iy4Var.a;
            Pools$SimplePool pools$SimplePool = aVar.a;
            nf nfVar = (nf) arrayList.get(size);
            nf nfVar2 = (nf) arrayList.get(i17);
            int i18 = nfVar2.a;
            if (i18 == 1) {
                int i19 = nfVar.d;
                int i20 = nfVar2.b;
                int i21 = i19 < i20 ? -1 : 0;
                int i22 = nfVar.b;
                if (i22 < i20) {
                    i21++;
                }
                if (i20 <= i22) {
                    nfVar.b = i22 + nfVar2.d;
                }
                int i23 = nfVar2.b;
                if (i23 <= i19) {
                    nfVar.d = i19 + nfVar2.d;
                }
                nfVar2.b = i23 + i21;
                arrayList.set(size, nfVar2);
                arrayList.set(i17, nfVar);
            } else if (i18 == 2) {
                int i24 = nfVar.b;
                int i25 = nfVar.d;
                int i26 = nfVar2.b;
                if (i24 < i25) {
                    z3 = i26 == i24 && nfVar2.d == i25 - i24;
                    z2 = false;
                } else if (i26 == i25 + 1 && nfVar2.d == i24 - i25) {
                    z3 = true;
                    z2 = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                if (i25 < i26) {
                    nfVar2.b = i26 - 1;
                } else {
                    int i27 = nfVar2.d;
                    if (i25 < i26 + i27) {
                        nfVar2.d = i27 - 1;
                        nfVar.a = 2;
                        nfVar.d = 1;
                        if (nfVar2.d == 0) {
                            arrayList.remove(i17);
                            nfVar2.c = null;
                            pools$SimplePool.d(nfVar2);
                        }
                    }
                }
                int i28 = nfVar.b;
                int i29 = nfVar2.b;
                if (i28 <= i29) {
                    nfVar2.b = i29 + 1;
                } else {
                    int i30 = i29 + nfVar2.d;
                    if (i28 < i30) {
                        nfVarH3 = aVar.h(2, i28 + 1, i30 - i28, null);
                        nfVar2.d = nfVar.b - nfVar2.b;
                    }
                    if (z3) {
                        arrayList.set(size, nfVar2);
                        arrayList.remove(i17);
                        nfVar.c = null;
                        pools$SimplePool.d(nfVar);
                    } else {
                        if (z2) {
                            if (nfVarH3 != null) {
                                i15 = nfVar.b;
                                if (i15 > nfVarH3.b) {
                                    nfVar.b = i15 - nfVarH3.d;
                                }
                                i16 = nfVar.d;
                                if (i16 > nfVarH3.b) {
                                    nfVar.d = i16 - nfVarH3.d;
                                }
                            }
                            i13 = nfVar.b;
                            if (i13 > nfVar2.b) {
                                nfVar.b = i13 - nfVar2.d;
                            }
                            i14 = nfVar.d;
                            if (i14 > nfVar2.b) {
                                nfVar.d = i14 - nfVar2.d;
                            }
                        } else {
                            if (nfVarH3 != null) {
                                i11 = nfVar.b;
                                if (i11 >= nfVarH3.b) {
                                    nfVar.b = i11 - nfVarH3.d;
                                }
                                i12 = nfVar.d;
                                if (i12 >= nfVarH3.b) {
                                    nfVar.d = i12 - nfVarH3.d;
                                }
                            }
                            i9 = nfVar.b;
                            if (i9 >= nfVar2.b) {
                                nfVar.b = i9 - nfVar2.d;
                            }
                            i10 = nfVar.d;
                            if (i10 >= nfVar2.b) {
                                nfVar.d = i10 - nfVar2.d;
                            }
                        }
                        arrayList.set(size, nfVar2);
                        if (nfVar.b != nfVar.d) {
                            arrayList.set(i17, nfVar);
                        } else {
                            arrayList.remove(i17);
                        }
                        if (nfVarH3 != null) {
                            arrayList.add(size, nfVarH3);
                        }
                    }
                }
                nfVarH3 = null;
                if (z3) {
                    arrayList.set(size, nfVar2);
                    arrayList.remove(i17);
                    nfVar.c = null;
                    pools$SimplePool.d(nfVar);
                } else {
                    if (z2) {
                        if (nfVarH3 != null) {
                            i15 = nfVar.b;
                            if (i15 > nfVarH3.b) {
                                nfVar.b = i15 - nfVarH3.d;
                            }
                            i16 = nfVar.d;
                            if (i16 > nfVarH3.b) {
                                nfVar.d = i16 - nfVarH3.d;
                            }
                        }
                        i13 = nfVar.b;
                        if (i13 > nfVar2.b) {
                            nfVar.b = i13 - nfVar2.d;
                        }
                        i14 = nfVar.d;
                        if (i14 > nfVar2.b) {
                            nfVar.d = i14 - nfVar2.d;
                        }
                    } else {
                        if (nfVarH3 != null) {
                            i11 = nfVar.b;
                            if (i11 >= nfVarH3.b) {
                                nfVar.b = i11 - nfVarH3.d;
                            }
                            i12 = nfVar.d;
                            if (i12 >= nfVarH3.b) {
                                nfVar.d = i12 - nfVarH3.d;
                            }
                        }
                        i9 = nfVar.b;
                        if (i9 >= nfVar2.b) {
                            nfVar.b = i9 - nfVar2.d;
                        }
                        i10 = nfVar.d;
                        if (i10 >= nfVar2.b) {
                            nfVar.d = i10 - nfVar2.d;
                        }
                    }
                    arrayList.set(size, nfVar2);
                    if (nfVar.b != nfVar.d) {
                        arrayList.set(i17, nfVar);
                    } else {
                        arrayList.remove(i17);
                    }
                    if (nfVarH3 != null) {
                        arrayList.add(size, nfVarH3);
                    }
                }
            } else if (i18 == 4) {
                int i31 = nfVar.d;
                int i32 = nfVar2.b;
                if (i31 < i32) {
                    nfVar2.b = i32 - 1;
                } else {
                    int i33 = nfVar2.d;
                    if (i31 < i32 + i33) {
                        nfVar2.d = i33 - 1;
                        nfVarH = aVar.h(4, nfVar.b, 1, nfVar2.c);
                    }
                    i6 = nfVar.b;
                    i7 = nfVar2.b;
                    if (i6 <= i7) {
                        nfVar2.b = i7 + 1;
                    } else {
                        i8 = i7 + nfVar2.d;
                        if (i6 < i8) {
                            int i34 = i8 - i6;
                            nfVarH2 = aVar.h(4, i6 + 1, i34, nfVar2.c);
                            nfVar2.d -= i34;
                        }
                        arrayList.set(i17, nfVar);
                        if (nfVar2.d > 0) {
                            arrayList.set(size, nfVar2);
                        } else {
                            arrayList.remove(size);
                            nfVar2.c = null;
                            pools$SimplePool.d(nfVar2);
                        }
                        if (nfVarH != null) {
                            arrayList.add(size, nfVarH);
                        }
                        if (nfVarH2 != null) {
                            arrayList.add(size, nfVarH2);
                        }
                    }
                    nfVarH2 = null;
                    arrayList.set(i17, nfVar);
                    if (nfVar2.d > 0) {
                        arrayList.set(size, nfVar2);
                    } else {
                        arrayList.remove(size);
                        nfVar2.c = null;
                        pools$SimplePool.d(nfVar2);
                    }
                    if (nfVarH != null) {
                        arrayList.add(size, nfVarH);
                    }
                    if (nfVarH2 != null) {
                        arrayList.add(size, nfVarH2);
                    }
                }
                nfVarH = null;
                i6 = nfVar.b;
                i7 = nfVar2.b;
                if (i6 <= i7) {
                    nfVar2.b = i7 + 1;
                } else {
                    i8 = i7 + nfVar2.d;
                    if (i6 < i8) {
                        int i35 = i8 - i6;
                        nfVarH2 = aVar.h(4, i6 + 1, i35, nfVar2.c);
                        nfVar2.d -= i35;
                    }
                    arrayList.set(i17, nfVar);
                    if (nfVar2.d > 0) {
                        arrayList.set(size, nfVar2);
                    } else {
                        arrayList.remove(size);
                        nfVar2.c = null;
                        pools$SimplePool.d(nfVar2);
                    }
                    if (nfVarH != null) {
                        arrayList.add(size, nfVarH);
                    }
                    if (nfVarH2 != null) {
                        arrayList.add(size, nfVarH2);
                    }
                }
                nfVarH2 = null;
                arrayList.set(i17, nfVar);
                if (nfVar2.d > 0) {
                    arrayList.set(size, nfVar2);
                } else {
                    arrayList.remove(size);
                    nfVar2.c = null;
                    pools$SimplePool.d(nfVar2);
                }
                if (nfVarH != null) {
                    arrayList.add(size, nfVarH);
                }
                if (nfVarH2 != null) {
                    arrayList.add(size, nfVarH2);
                }
            }
        }
        int size2 = arrayList.size();
        int i36 = 0;
        while (i36 < size2) {
            nf nfVarH4 = (nf) arrayList.get(i36);
            int i37 = nfVarH4.a;
            if (i37 != 1) {
                Pools$SimplePool pools$SimplePool2 = this.a;
                p pVar = this.d;
                if (i37 == i3) {
                    int i38 = nfVarH4.b;
                    int i39 = nfVarH4.d + i38;
                    int i40 = i38;
                    int i41 = 0;
                    byte b3 = -1;
                    while (i40 < i39) {
                        RecyclerView recyclerView = pVar.a;
                        c0 c0VarFindViewHolderForPosition = recyclerView.findViewHolderForPosition(i40, true);
                        if (c0VarFindViewHolderForPosition == null) {
                            c0VarFindViewHolderForPosition = null;
                        } else {
                            if (recyclerView.mChildHelper.c.contains(c0VarFindViewHolderForPosition.itemView)) {
                                int i42 = RecyclerView.HORIZONTAL;
                                c0VarFindViewHolderForPosition = null;
                            }
                        }
                        if (c0VarFindViewHolderForPosition != null || a(i40)) {
                            if (b3 == 0) {
                                d(h(2, i38, i41, null));
                                z = true;
                            } else {
                                z = false;
                            }
                            b2 = 1;
                        } else {
                            if (b3 == 1) {
                                i(h(2, i38, i41, null));
                                z = true;
                            } else {
                                z = false;
                            }
                            b2 = 0;
                        }
                        if (z) {
                            i40 -= i41;
                            i39 -= i41;
                            i41 = 1;
                        } else {
                            i41++;
                        }
                        i40++;
                        b3 = b2;
                    }
                    obj2 = null;
                    if (i41 != nfVarH4.d) {
                        nfVarH4.c = null;
                        pools$SimplePool2.d(nfVarH4);
                        i5 = 2;
                        nfVarH4 = h(2, i38, i41, null);
                    } else {
                        i5 = 2;
                    }
                    if (b3 == 0) {
                        d(nfVarH4);
                    } else {
                        i(nfVarH4);
                    }
                } else if (i37 != i4) {
                    if (i37 == i2) {
                        i(nfVarH4);
                    }
                    i5 = i3;
                    obj2 = obj;
                } else {
                    int i43 = nfVarH4.b;
                    int i44 = nfVarH4.d + i43;
                    int i45 = i43;
                    int i46 = 0;
                    while (i43 < i44) {
                        RecyclerView recyclerView2 = pVar.a;
                        c0 c0VarFindViewHolderForPosition2 = recyclerView2.findViewHolderForPosition(i43, true);
                        if (c0VarFindViewHolderForPosition2 == null) {
                            c0VarFindViewHolderForPosition2 = null;
                        } else {
                            if (recyclerView2.mChildHelper.c.contains(c0VarFindViewHolderForPosition2.itemView)) {
                                int i47 = RecyclerView.HORIZONTAL;
                                c0VarFindViewHolderForPosition2 = null;
                            }
                        }
                        if (c0VarFindViewHolderForPosition2 != null || a(i43)) {
                            if (b == 0) {
                                d(h(4, i45, i46, nfVarH4.c));
                                i45 = i43;
                                i46 = 0;
                            }
                            b = 1;
                        } else {
                            if (b == 1) {
                                i(h(4, i45, i46, nfVarH4.c));
                                i45 = i43;
                                i46 = 0;
                            }
                            b = 0;
                        }
                        i46++;
                        i43++;
                    }
                    if (i46 != nfVarH4.d) {
                        Object obj3 = nfVarH4.c;
                        nfVarH4.c = null;
                        pools$SimplePool2.d(nfVarH4);
                        nfVarH4 = h(4, i45, i46, obj3);
                    }
                    if (b == 0) {
                        d(nfVarH4);
                    } else {
                        i(nfVarH4);
                    }
                    obj2 = null;
                    i5 = 2;
                }
            } else {
                i5 = i3;
                obj2 = obj;
                i(nfVarH4);
            }
            i36++;
            obj = obj2;
            i3 = i5;
            i2 = 8;
            b = -1;
            i4 = 4;
        }
        arrayList.clear();
    }

    public final void k(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            nf nfVar = (nf) arrayList.get(i2);
            nfVar.c = null;
            this.a.d(nfVar);
        }
        arrayList.clear();
    }

    public final int l(int i2, int i3) {
        int i4;
        int i5;
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            nf nfVar = (nf) arrayList.get(size);
            int i6 = nfVar.a;
            int i7 = nfVar.b;
            if (i6 == 8) {
                int i8 = nfVar.d;
                if (i7 < i8) {
                    i5 = i8;
                    i4 = i7;
                } else {
                    i4 = i8;
                    i5 = i7;
                }
                if (i2 < i4 || i2 > i5) {
                    if (i2 < i7) {
                        if (i3 == 1) {
                            nfVar.b = i7 + 1;
                            nfVar.d = i8 + 1;
                        } else if (i3 == 2) {
                            nfVar.b = i7 - 1;
                            nfVar.d = i8 - 1;
                        }
                    }
                } else if (i4 == i7) {
                    if (i3 == 1) {
                        nfVar.d = i8 + 1;
                    } else if (i3 == 2) {
                        nfVar.d = i8 - 1;
                    }
                    i2++;
                } else {
                    if (i3 == 1) {
                        nfVar.b = i7 + 1;
                    } else if (i3 == 2) {
                        nfVar.b = i7 - 1;
                    }
                    i2--;
                }
            } else if (i7 <= i2) {
                if (i6 == 1) {
                    i2 -= nfVar.d;
                } else if (i6 == 2) {
                    i2 += nfVar.d;
                }
            } else if (i3 == 1) {
                nfVar.b = i7 + 1;
            } else if (i3 == 2) {
                nfVar.b = i7 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            nf nfVar2 = (nf) arrayList.get(size2);
            int i9 = nfVar2.a;
            int i10 = nfVar2.d;
            Pools$SimplePool pools$SimplePool = this.a;
            if (i9 == 8) {
                if (i10 == nfVar2.b || i10 < 0) {
                    arrayList.remove(size2);
                    nfVar2.c = null;
                    pools$SimplePool.d(nfVar2);
                }
            } else if (i10 <= 0) {
                arrayList.remove(size2);
                nfVar2.c = null;
                pools$SimplePool.d(nfVar2);
            }
        }
        return i2;
    }
}
