package com.google.android.flexbox;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import defpackage.cq3;
import defpackage.dq3;
import defpackage.dv9;
import defpackage.ec2;
import defpackage.v10;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final cq3 a;
    public boolean[] b;
    public int[] c;
    public long[] d;
    public long[] e;

    public b(cq3 cq3Var) {
        this.a = cq3Var;
    }

    public static ArrayList e(int i2, int i3, List list) {
        int i4 = (i2 - i3) / 2;
        ArrayList arrayList = new ArrayList();
        a aVar = new a();
        aVar.g = i4;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (i5 == 0) {
                arrayList.add(aVar);
            }
            arrayList.add((a) list.get(i5));
            if (i5 == list.size() - 1) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public static int[] r(int i2, ArrayList arrayList, SparseIntArray sparseIntArray) {
        Collections.sort(arrayList);
        sparseIntArray.clear();
        int[] iArr = new int[i2];
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            dq3 dq3Var = (dq3) obj;
            int i5 = dq3Var.a;
            iArr[i3] = i5;
            sparseIntArray.append(i5, dq3Var.b);
            i3++;
        }
        return iArr;
    }

    public final void a(List list, a aVar, int i2, int i3) {
        aVar.m = i3;
        this.a.h(aVar);
        aVar.p = i2;
        list.add(aVar);
    }

    public final void b(ec2 ec2Var, int i2, int i3, int i4, int i5, int i6, List list) {
        int iC;
        int i7;
        int maxLine;
        int i8;
        boolean z;
        int i9 = i2;
        cq3 cq3Var = this.a;
        boolean zJ = cq3Var.j();
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        List arrayList = list == null ? new ArrayList() : list;
        ec2Var.a = arrayList;
        boolean z2 = i6 == -1;
        int paddingStart = zJ ? cq3Var.getPaddingStart() : cq3Var.getPaddingTop();
        int paddingEnd = zJ ? cq3Var.getPaddingEnd() : cq3Var.getPaddingBottom();
        int paddingTop = zJ ? cq3Var.getPaddingTop() : cq3Var.getPaddingStart();
        int paddingBottom = zJ ? cq3Var.getPaddingBottom() : cq3Var.getPaddingEnd();
        a aVar = new a();
        int i10 = i5;
        int i11 = 1;
        aVar.o = i10;
        int i12 = paddingStart + paddingEnd;
        aVar.e = i12;
        int flexItemCount = cq3Var.getFlexItemCount();
        boolean z3 = z2;
        int i13 = Integer.MIN_VALUE;
        int iCombineMeasuredStates = 0;
        int i14 = 0;
        int i15 = 0;
        while (i10 < flexItemCount) {
            int i16 = flexItemCount;
            View viewE = cq3Var.e(i10);
            if (viewE != null) {
                if (viewE.getVisibility() == 8) {
                    aVar.f991i++;
                    aVar.f990h++;
                    if (i10 == i16 - 1 && aVar.a() != 0) {
                        a(arrayList, aVar, i10, i14);
                    }
                } else {
                    FlexItem flexItem = (FlexItem) viewE.getLayoutParams();
                    if (flexItem.getAlignSelf() == 4) {
                        aVar.n.add(Integer.valueOf(i10));
                    }
                    int width = zJ ? flexItem.getWidth() : flexItem.getHeight();
                    if (flexItem.getFlexBasisPercent() != -1.0f && mode == 1073741824) {
                        width = Math.round(size * flexItem.getFlexBasisPercent());
                    }
                    if (zJ) {
                        iC = cq3Var.g(i9, flexItem.getMarginLeft() + i12 + flexItem.getMarginRight(), width);
                        int iC2 = cq3Var.c(i3, paddingTop + paddingBottom + flexItem.getMarginTop() + flexItem.getMarginBottom() + i14, flexItem.getHeight());
                        viewE.measure(iC, iC2);
                        v(i10, iC, iC2, viewE);
                    } else {
                        int iG = cq3Var.g(i3, paddingTop + paddingBottom + flexItem.getMarginLeft() + flexItem.getMarginRight() + i14, flexItem.getWidth());
                        iC = cq3Var.c(i9, flexItem.getMarginTop() + i12 + flexItem.getMarginBottom(), width);
                        viewE.measure(iG, iC);
                        v(i10, iG, iC, viewE);
                    }
                    cq3Var.i(i10, viewE);
                    c(i10, viewE);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewE.getMeasuredState());
                    int i17 = aVar.e;
                    int measuredWidth = (zJ ? viewE.getMeasuredWidth() : viewE.getMeasuredHeight()) + (zJ ? flexItem.getMarginLeft() : flexItem.getMarginTop()) + (zJ ? flexItem.getMarginRight() : flexItem.getMarginBottom());
                    int size2 = arrayList.size();
                    if (cq3Var.getFlexWrap() != 0) {
                        if (!flexItem.isWrapBefore()) {
                            if (mode != 0 && ((maxLine = cq3Var.getMaxLine()) == -1 || maxLine > size2 + 1)) {
                                int iF = cq3Var.f(viewE, i10, i15);
                                if (iF > 0) {
                                    measuredWidth += iF;
                                }
                                if (size < i17 + measuredWidth) {
                                }
                            }
                            aVar.f990h += i11;
                            i15++;
                            i7 = i13;
                        }
                        if (aVar.a() > 0) {
                            a(arrayList, aVar, i10 > 0 ? i10 - 1 : 0, i14);
                            i14 += aVar.g;
                        }
                        if (zJ) {
                            if (flexItem.getHeight() == -1) {
                                viewE.measure(iC, cq3Var.c(i3, cq3Var.getPaddingBottom() + cq3Var.getPaddingTop() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i14, flexItem.getHeight()));
                                c(i10, viewE);
                            }
                        } else if (flexItem.getWidth() == -1) {
                            viewE.measure(cq3Var.g(i3, cq3Var.getPaddingRight() + cq3Var.getPaddingLeft() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i14, flexItem.getWidth()), iC);
                            c(i10, viewE);
                        }
                        aVar = new a();
                        aVar.f990h = i11;
                        aVar.e = i12;
                        aVar.o = i10;
                        i7 = Integer.MIN_VALUE;
                        i15 = 0;
                    } else {
                        aVar.f990h += i11;
                        i15++;
                        i7 = i13;
                    }
                    int[] iArr = this.c;
                    if (iArr != null) {
                        iArr[i10] = arrayList.size();
                    }
                    aVar.e = (zJ ? viewE.getMeasuredWidth() : viewE.getMeasuredHeight()) + (zJ ? flexItem.getMarginLeft() : flexItem.getMarginTop()) + (zJ ? flexItem.getMarginRight() : flexItem.getMarginBottom()) + aVar.e;
                    aVar.j += flexItem.getFlexGrow();
                    aVar.k += flexItem.getFlexShrink();
                    cq3Var.a(viewE, i10, i15, aVar);
                    int iMax = Math.max(i7, cq3Var.d(viewE) + (zJ ? viewE.getMeasuredHeight() : viewE.getMeasuredWidth()) + (zJ ? flexItem.getMarginTop() : flexItem.getMarginLeft()) + (zJ ? flexItem.getMarginBottom() : flexItem.getMarginRight()));
                    aVar.g = Math.max(aVar.g, iMax);
                    if (zJ) {
                        int flexWrap = cq3Var.getFlexWrap();
                        int i18 = aVar.l;
                        if (flexWrap != 2) {
                            aVar.l = Math.max(i18, viewE.getBaseline() + flexItem.getMarginTop());
                        } else {
                            aVar.l = Math.max(i18, (viewE.getMeasuredHeight() - viewE.getBaseline()) + flexItem.getMarginBottom());
                        }
                    }
                    if (i10 == i16 - 1 && aVar.a() != 0) {
                        a(arrayList, aVar, i10, i14);
                        i14 += aVar.g;
                    }
                    if (i6 != -1 && arrayList.size() > 0) {
                        i8 = 1;
                        if (((a) v10.c(1, arrayList)).p >= i6 && i10 >= i6 && !z3) {
                            i14 = -aVar.g;
                            z = true;
                        }
                        if (i14 <= i4 && z) {
                            break;
                        } else {
                            i13 = iMax;
                        }
                    } else {
                        i8 = 1;
                    }
                    z = z3;
                    if (i14 <= i4) {
                    }
                    i13 = iMax;
                }
                i10++;
                i9 = i2;
                i11 = i8;
                z3 = z;
                flexItemCount = i16;
                mode = mode;
            } else if (i10 == i16 - 1 && aVar.a() != 0) {
                a(arrayList, aVar, i10, i14);
            }
            z = z3;
            mode = mode;
            i8 = i11;
            i10++;
            i9 = i2;
            i11 = i8;
            z3 = z;
            flexItemCount = i16;
            mode = mode;
        }
        ec2Var.b = iCombineMeasuredStates;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public final void c(int i2, View view) {
        boolean z;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth >= flexItem.getMinWidth()) {
            if (measuredWidth > flexItem.getMaxWidth()) {
                measuredWidth = flexItem.getMaxWidth();
            } else {
                z = false;
            }
            if (measuredHeight < flexItem.getMinHeight()) {
                measuredHeight = flexItem.getMinHeight();
            } else if (measuredHeight > flexItem.getMaxHeight()) {
                measuredHeight = flexItem.getMaxHeight();
            } else {
                z2 = z;
            }
            if (z2) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                v(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
                this.a.i(i2, view);
            }
        }
        measuredWidth = flexItem.getMinWidth();
        z = true;
        if (measuredHeight < flexItem.getMinHeight()) {
            measuredHeight = flexItem.getMinHeight();
        } else if (measuredHeight > flexItem.getMaxHeight()) {
            measuredHeight = flexItem.getMaxHeight();
        } else {
            z2 = z;
        }
        if (z2) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            v(i2, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
            this.a.i(i2, view);
        }
    }

    public final void d(int i2, List list) {
        int i3 = this.c[i2];
        if (i3 == -1) {
            i3 = 0;
        }
        for (int size = list.size() - 1; size >= i3; size--) {
            list.remove(size);
        }
        int[] iArr = this.c;
        int length = iArr.length - 1;
        if (i2 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i2, length, -1);
        }
        long[] jArr = this.d;
        int length2 = jArr.length - 1;
        if (i2 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i2, length2, 0L);
        }
    }

    public final ArrayList f(int i2) {
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            FlexItem flexItem = (FlexItem) this.a.b(i3).getLayoutParams();
            dq3 dq3Var = new dq3();
            dq3Var.b = flexItem.getOrder();
            dq3Var.a = i3;
            arrayList.add(dq3Var);
        }
        return arrayList;
    }

    public final void g(int i2, int i3, int i4) {
        int mode;
        int size;
        cq3 cq3Var = this.a;
        int flexDirection = cq3Var.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i3);
            int size2 = View.MeasureSpec.getSize(i3);
            mode = mode2;
            size = size2;
        } else if (flexDirection != 2 && flexDirection != 3) {
            zg0.p(dv9.h("Invalid flex direction: ", flexDirection));
            return;
        } else {
            mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
        }
        List<a> flexLinesInternal = cq3Var.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = cq3Var.getSumOfCrossSize() + i4;
            int i5 = 0;
            if (flexLinesInternal.size() == 1) {
                ((a) flexLinesInternal.get(0)).g = size - i4;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = cq3Var.getAlignContent();
                if (alignContent == 1) {
                    a aVar = new a();
                    aVar.g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, aVar);
                    return;
                }
                if (alignContent == 2) {
                    cq3Var.setFlexLines(e(size, sumOfCrossSize, flexLinesInternal));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f = 0.0f;
                    while (i5 < size4) {
                        arrayList.add((a) flexLinesInternal.get(i5));
                        if (i5 != flexLinesInternal.size() - 1) {
                            a aVar2 = new a();
                            if (i5 == flexLinesInternal.size() - 2) {
                                aVar2.g = Math.round(f + size3);
                                f = 0.0f;
                            } else {
                                aVar2.g = Math.round(size3);
                            }
                            int i6 = aVar2.g;
                            float f2 = (size3 - i6) + f;
                            if (f2 > 1.0f) {
                                aVar2.g = i6 + 1;
                                f2 -= 1.0f;
                            } else if (f2 < -1.0f) {
                                aVar2.g = i6 - 1;
                                f2 += 1.0f;
                            }
                            f = f2;
                            arrayList.add(aVar2);
                        }
                        i5++;
                    }
                    cq3Var.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        cq3Var.setFlexLines(e(size, sumOfCrossSize, flexLinesInternal));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    a aVar3 = new a();
                    aVar3.g = size5;
                    for (a aVar4 : flexLinesInternal) {
                        arrayList2.add(aVar3);
                        arrayList2.add(aVar4);
                        arrayList2.add(aVar3);
                    }
                    cq3Var.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f3 = 0.0f;
                    while (i5 < size7) {
                        a aVar5 = (a) flexLinesInternal.get(i5);
                        float f4 = aVar5.g + size6;
                        if (i5 == flexLinesInternal.size() - 1) {
                            f4 += f3;
                            f3 = 0.0f;
                        }
                        int iRound = Math.round(f4);
                        float f5 = (f4 - iRound) + f3;
                        if (f5 > 1.0f) {
                            iRound++;
                            f5 -= 1.0f;
                        } else if (f5 < -1.0f) {
                            iRound--;
                            f5 += 1.0f;
                        }
                        f3 = f5;
                        aVar5.g = iRound;
                        i5++;
                    }
                }
            }
        }
    }

    public final void h(int i2, int i3, int i4) {
        int size;
        int paddingLeft;
        int paddingRight;
        b bVar;
        int i5;
        int i6;
        cq3 cq3Var = this.a;
        int flexItemCount = cq3Var.getFlexItemCount();
        boolean[] zArr = this.b;
        if (zArr == null) {
            if (flexItemCount < 10) {
                flexItemCount = 10;
            }
            this.b = new boolean[flexItemCount];
        } else if (zArr.length < flexItemCount) {
            int length = zArr.length * 2;
            if (length >= flexItemCount) {
                flexItemCount = length;
            }
            this.b = new boolean[flexItemCount];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i4 >= cq3Var.getFlexItemCount()) {
            return;
        }
        int flexDirection = cq3Var.getFlexDirection();
        int flexDirection2 = cq3Var.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824) {
                size = cq3Var.getLargestMainSize();
            }
            paddingLeft = cq3Var.getPaddingLeft();
            paddingRight = cq3Var.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                zg0.p(dv9.h("Invalid flex direction: ", flexDirection));
                return;
            }
            int mode2 = View.MeasureSpec.getMode(i3);
            size = View.MeasureSpec.getSize(i3);
            if (mode2 != 1073741824) {
                size = cq3Var.getLargestMainSize();
            }
            paddingLeft = cq3Var.getPaddingTop();
            paddingRight = cq3Var.getPaddingBottom();
        }
        int i7 = paddingRight + paddingLeft;
        int i8 = size;
        int[] iArr = this.c;
        int i9 = iArr != null ? iArr[i4] : 0;
        List flexLinesInternal = cq3Var.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i9 < size2) {
            a aVar = (a) flexLinesInternal.get(i9);
            if (aVar.e < i8) {
                bVar = this;
                i5 = i2;
                i6 = i3;
                bVar.l(i5, i6, aVar, i8, i7, false);
            } else {
                bVar = this;
                i5 = i2;
                i6 = i3;
                bVar.q(i5, i6, aVar, i8, i7, false);
            }
            i9++;
            this = bVar;
            i2 = i5;
            i3 = i6;
        }
    }

    public final void i(int i2) {
        int[] iArr = this.c;
        if (iArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.c = new int[i2];
        } else if (iArr.length < i2) {
            int length = iArr.length * 2;
            if (length >= i2) {
                i2 = length;
            }
            this.c = Arrays.copyOf(iArr, i2);
        }
    }

    public final void j(int i2) {
        long[] jArr = this.d;
        if (jArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.d = new long[i2];
        } else if (jArr.length < i2) {
            int length = jArr.length * 2;
            if (length >= i2) {
                i2 = length;
            }
            this.d = Arrays.copyOf(jArr, i2);
        }
    }

    public final void k(int i2) {
        long[] jArr = this.e;
        if (jArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.e = new long[i2];
        } else if (jArr.length < i2) {
            int length = jArr.length * 2;
            if (length >= i2) {
                i2 = length;
            }
            this.e = Arrays.copyOf(jArr, i2);
        }
    }

    public final void l(int i2, int i3, a aVar, int i4, int i5, boolean z) {
        int i6;
        float f;
        float f2;
        boolean z2;
        int i7;
        int iMax;
        double d;
        boolean z3;
        double d2;
        float f3 = aVar.j;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i4 < (i6 = aVar.e)) {
            return;
        }
        float f5 = (i4 - i6) / f3;
        aVar.e = i5 + aVar.f;
        if (!z) {
            aVar.g = Integer.MIN_VALUE;
        }
        int i8 = 0;
        boolean z4 = false;
        int i9 = 0;
        float f6 = 0.0f;
        while (i8 < aVar.f990h) {
            int i10 = aVar.o + i8;
            cq3 cq3Var = this.a;
            View viewE = cq3Var.e(i10);
            if (viewE == null || viewE.getVisibility() == 8) {
                f = f4;
                i6 = i6;
                f2 = f5;
                z2 = z4;
                i7 = i8;
            } else {
                FlexItem flexItem = (FlexItem) viewE.getLayoutParams();
                int flexDirection = cq3Var.getFlexDirection();
                f = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    i6 = i6;
                    float f7 = f5;
                    z2 = z4;
                    int measuredWidth = viewE.getMeasuredWidth();
                    long[] jArr = this.e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i10];
                    }
                    int measuredHeight = viewE.getMeasuredHeight();
                    long[] jArr2 = this.e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i10] >> 32);
                    }
                    if (this.b[i10] || flexItem.getFlexGrow() <= f) {
                        i7 = i8;
                        f2 = f7;
                    } else {
                        float flexGrow = (f7 * flexItem.getFlexGrow()) + measuredWidth;
                        if (i8 == aVar.f990h - 1) {
                            flexGrow += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(flexGrow);
                        if (iRound > flexItem.getMaxWidth()) {
                            iRound = flexItem.getMaxWidth();
                            this.b[i10] = true;
                            aVar.j -= flexItem.getFlexGrow();
                            z2 = true;
                            i7 = i8;
                            f2 = f7;
                        } else {
                            float f8 = (flexGrow - iRound) + f6;
                            i7 = i8;
                            f2 = f7;
                            double d3 = f8;
                            if (d3 > 1.0d) {
                                iRound++;
                                d = d3 - 1.0d;
                            } else if (d3 < -1.0d) {
                                iRound--;
                                d = d3 + 1.0d;
                            } else {
                                f6 = f8;
                            }
                            f6 = (float) d;
                        }
                        int iM = m(i3, flexItem, aVar.m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewE.measure(iMakeMeasureSpec, iM);
                        int measuredWidth2 = viewE.getMeasuredWidth();
                        int measuredHeight2 = viewE.getMeasuredHeight();
                        v(i10, iMakeMeasureSpec, iM, viewE);
                        cq3Var.i(i10, viewE);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i9, cq3Var.d(viewE) + measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom());
                    aVar.e = measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight() + aVar.e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewE.getMeasuredHeight();
                    long[] jArr3 = this.e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i10] >> 32);
                    }
                    int measuredWidth3 = viewE.getMeasuredWidth();
                    long[] jArr4 = this.e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i10];
                    }
                    if (this.b[i10] || flexItem.getFlexGrow() <= f) {
                        i6 = i6;
                        z3 = z4;
                    } else {
                        float flexGrow2 = (flexItem.getFlexGrow() * f5) + measuredHeight3;
                        if (i8 == aVar.f990h - 1) {
                            flexGrow2 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(flexGrow2);
                        if (iRound2 > flexItem.getMaxHeight()) {
                            iRound2 = flexItem.getMaxHeight();
                            this.b[i10] = true;
                            aVar.j -= flexItem.getFlexGrow();
                            z3 = true;
                        } else {
                            float f9 = (flexGrow2 - iRound2) + f6;
                            double d4 = f9;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d2 = d4 - 1.0d;
                            } else {
                                if (d4 < -1.0d) {
                                    iRound2--;
                                    d2 = d4 + 1.0d;
                                } else {
                                    f6 = f9;
                                }
                                z3 = z4;
                            }
                            f6 = (float) d2;
                            z3 = z4;
                        }
                        int iN = n(i2, flexItem, aVar.m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewE.measure(iN, iMakeMeasureSpec2);
                        int measuredWidth4 = viewE.getMeasuredWidth();
                        int measuredHeight4 = viewE.getMeasuredHeight();
                        v(i10, iN, iMakeMeasureSpec2, viewE);
                        cq3Var.i(i10, viewE);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i9, cq3Var.d(viewE) + measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight());
                    aVar.e = measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom() + aVar.e;
                    f2 = f5;
                    z2 = z3;
                    i7 = i8;
                }
                aVar.g = Math.max(aVar.g, iMax);
                i9 = iMax;
            }
            i8 = i7 + 1;
            f5 = f2;
            f4 = f;
            i6 = i6;
            z4 = z2;
        }
        int i11 = i6;
        if (!z4 || i11 == aVar.e) {
            return;
        }
        l(i2, i3, aVar, i4, i5, true);
    }

    public final int m(int i2, FlexItem flexItem, int i3) {
        cq3 cq3Var = this.a;
        int iC = cq3Var.c(i2, cq3Var.getPaddingBottom() + cq3Var.getPaddingTop() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i3, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(iC);
        if (size > flexItem.getMaxHeight()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMaxHeight(), View.MeasureSpec.getMode(iC));
        }
        return size < flexItem.getMinHeight() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMinHeight(), View.MeasureSpec.getMode(iC)) : iC;
    }

    public final int n(int i2, FlexItem flexItem, int i3) {
        cq3 cq3Var = this.a;
        int iG = cq3Var.g(i2, cq3Var.getPaddingRight() + cq3Var.getPaddingLeft() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i3, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(iG);
        if (size > flexItem.getMaxWidth()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMaxWidth(), View.MeasureSpec.getMode(iG));
        }
        return size < flexItem.getMinWidth() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMinWidth(), View.MeasureSpec.getMode(iG)) : iG;
    }

    public final void o(View view, a aVar, int i2, int i3, int i4, int i5) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        cq3 cq3Var = this.a;
        int alignItems = cq3Var.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i6 = aVar.g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (cq3Var.getFlexWrap() != 2) {
                    int i7 = i3 + i6;
                    view.layout(i2, (i7 - view.getMeasuredHeight()) - flexItem.getMarginBottom(), i4, i7 - flexItem.getMarginBottom());
                    return;
                } else {
                    view.layout(i2, view.getMeasuredHeight() + (i3 - i6) + flexItem.getMarginTop(), i4, view.getMeasuredHeight() + (i5 - i6) + flexItem.getMarginTop());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i6 - view.getMeasuredHeight()) + flexItem.getMarginTop()) - flexItem.getMarginBottom()) / 2;
                if (cq3Var.getFlexWrap() != 2) {
                    int i8 = i3 + measuredHeight;
                    view.layout(i2, i8, i4, view.getMeasuredHeight() + i8);
                    return;
                } else {
                    int i9 = i3 - measuredHeight;
                    view.layout(i2, i9, i4, view.getMeasuredHeight() + i9);
                    return;
                }
            }
            if (alignItems == 3) {
                int flexWrap = cq3Var.getFlexWrap();
                int i10 = aVar.l;
                if (flexWrap != 2) {
                    int iMax = Math.max(i10 - view.getBaseline(), flexItem.getMarginTop());
                    view.layout(i2, i3 + iMax, i4, i5 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (i10 - view.getMeasuredHeight()), flexItem.getMarginBottom());
                    view.layout(i2, i3 - iMax2, i4, i5 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (cq3Var.getFlexWrap() != 2) {
            view.layout(i2, i3 + flexItem.getMarginTop(), i4, i5 + flexItem.getMarginTop());
        } else {
            view.layout(i2, i3 - flexItem.getMarginBottom(), i4, i5 - flexItem.getMarginBottom());
        }
    }

    public final void p(View view, a aVar, boolean z, int i2, int i3, int i4, int i5) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.a.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i6 = aVar.g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i2 + i6) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i3, ((i4 + i6) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i5);
                    return;
                }
                view.layout(view.getMeasuredWidth() + (i2 - i6) + flexItem.getMarginLeft(), i3, view.getMeasuredWidth() + (i4 - i6) + flexItem.getMarginLeft(), i5);
                return;
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int marginStart = ((marginLayoutParams.getMarginStart() + (i6 - view.getMeasuredWidth())) - marginLayoutParams.getMarginEnd()) / 2;
                if (z) {
                    view.layout(i2 - marginStart, i3, i4 - marginStart, i5);
                    return;
                } else {
                    view.layout(i2 + marginStart, i3, i4 + marginStart, i5);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z) {
            view.layout(i2 - flexItem.getMarginRight(), i3, i4 - flexItem.getMarginRight(), i5);
        } else {
            view.layout(i2 + flexItem.getMarginLeft(), i3, i4 + flexItem.getMarginLeft(), i5);
        }
    }

    public final void q(int i2, int i3, a aVar, int i4, int i5, boolean z) {
        float f;
        int iMax;
        int minWidth;
        int minHeight;
        int i6 = aVar.e;
        float f2 = aVar.k;
        float f3 = 0.0f;
        if (f2 <= 0.0f || i4 > i6) {
            return;
        }
        float f4 = (i6 - i4) / f2;
        aVar.e = i5 + aVar.f;
        if (!z) {
            aVar.g = Integer.MIN_VALUE;
        }
        int i7 = 0;
        boolean z2 = false;
        int i8 = 0;
        float f5 = 0.0f;
        while (i7 < aVar.f990h) {
            int i9 = aVar.o + i7;
            cq3 cq3Var = this.a;
            View viewE = cq3Var.e(i9);
            if (viewE == null || viewE.getVisibility() == 8) {
                f = f3;
                f4 = f4;
            } else {
                FlexItem flexItem = (FlexItem) viewE.getLayoutParams();
                int flexDirection = cq3Var.getFlexDirection();
                f = f3;
                if (flexDirection == 0 || flexDirection == 1) {
                    f4 = f4;
                    int measuredWidth = viewE.getMeasuredWidth();
                    long[] jArr = this.e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i9];
                    }
                    int measuredHeight = viewE.getMeasuredHeight();
                    long[] jArr2 = this.e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i9] >> 32);
                    }
                    if (!this.b[i9] && flexItem.getFlexShrink() > f) {
                        float flexShrink = measuredWidth - (f4 * flexItem.getFlexShrink());
                        if (i7 == aVar.f990h - 1) {
                            flexShrink += f5;
                            f5 = f;
                        }
                        int iRound = Math.round(flexShrink);
                        if (iRound < flexItem.getMinWidth()) {
                            minWidth = flexItem.getMinWidth();
                            this.b[i9] = true;
                            aVar.k -= flexItem.getFlexShrink();
                            z2 = true;
                        } else {
                            float f6 = (flexShrink - iRound) + f5;
                            double d = f6;
                            if (d > 1.0d) {
                                minWidth = iRound + 1;
                                f6 -= 1.0f;
                            } else if (d < -1.0d) {
                                minWidth = iRound - 1;
                                f6 += 1.0f;
                            } else {
                                minWidth = iRound;
                            }
                            f5 = f6;
                        }
                        int iM = m(i3, flexItem, aVar.m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(minWidth, 1073741824);
                        viewE.measure(iMakeMeasureSpec, iM);
                        int measuredWidth2 = viewE.getMeasuredWidth();
                        int measuredHeight2 = viewE.getMeasuredHeight();
                        v(i9, iMakeMeasureSpec, iM, viewE);
                        cq3Var.i(i9, viewE);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i8, cq3Var.d(viewE) + measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom());
                    aVar.e = measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight() + aVar.e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewE.getMeasuredHeight();
                    long[] jArr3 = this.e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i9] >> 32);
                    }
                    int measuredWidth3 = viewE.getMeasuredWidth();
                    long[] jArr4 = this.e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i9];
                    }
                    if (this.b[i9] || flexItem.getFlexShrink() <= f) {
                        f4 = f4;
                    } else {
                        float flexShrink2 = measuredHeight3 - (flexItem.getFlexShrink() * f4);
                        if (i7 == aVar.f990h - 1) {
                            flexShrink2 += f5;
                            f5 = f;
                        }
                        int iRound2 = Math.round(flexShrink2);
                        if (iRound2 < flexItem.getMinHeight()) {
                            minHeight = flexItem.getMinHeight();
                            this.b[i9] = true;
                            aVar.k -= flexItem.getFlexShrink();
                            z2 = true;
                        } else {
                            float f7 = (flexShrink2 - iRound2) + f5;
                            double d2 = f7;
                            if (d2 > 1.0d) {
                                minHeight = iRound2 + 1;
                                f7 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                minHeight = iRound2 - 1;
                                f7 += 1.0f;
                            } else {
                                minHeight = iRound2;
                            }
                            f5 = f7;
                        }
                        int iN = n(i2, flexItem, aVar.m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(minHeight, 1073741824);
                        viewE.measure(iN, iMakeMeasureSpec2);
                        int measuredWidth4 = viewE.getMeasuredWidth();
                        int measuredHeight4 = viewE.getMeasuredHeight();
                        v(i9, iN, iMakeMeasureSpec2, viewE);
                        cq3Var.i(i9, viewE);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i8, cq3Var.d(viewE) + measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight());
                    aVar.e = measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom() + aVar.e;
                }
                aVar.g = Math.max(aVar.g, iMax);
                i8 = iMax;
            }
            i7++;
            f3 = f;
            f4 = f4;
        }
        if (!z2 || i6 == aVar.e) {
            return;
        }
        q(i2, i3, aVar, i4, i5, true);
    }

    public final void s(View view, int i2, int i3) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int marginLeft = (i2 - flexItem.getMarginLeft()) - flexItem.getMarginRight();
        cq3 cq3Var = this.a;
        int iMin = Math.min(Math.max(marginLeft - cq3Var.d(view), flexItem.getMinWidth()), flexItem.getMaxWidth());
        long[] jArr = this.e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i3] >> 32) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        v(i3, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        cq3Var.i(i3, view);
    }

    public final void t(View view, int i2, int i3) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int marginTop = (i2 - flexItem.getMarginTop()) - flexItem.getMarginBottom();
        cq3 cq3Var = this.a;
        int iMin = Math.min(Math.max(marginTop - cq3Var.d(view), flexItem.getMinHeight()), flexItem.getMaxHeight());
        long[] jArr = this.e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i3] : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        v(i3, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        cq3Var.i(i3, view);
    }

    public final void u(int i2) {
        View viewE;
        cq3 cq3Var = this.a;
        if (i2 >= cq3Var.getFlexItemCount()) {
            return;
        }
        int flexDirection = cq3Var.getFlexDirection();
        if (cq3Var.getAlignItems() != 4) {
            for (a aVar : cq3Var.getFlexLinesInternal()) {
                ArrayList arrayList = aVar.n;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    Integer num = (Integer) obj;
                    View viewE2 = cq3Var.e(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        t(viewE2, aVar.g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            zg0.p(dv9.h("Invalid flex direction: ", flexDirection));
                            return;
                        }
                        s(viewE2, aVar.g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.c;
        List flexLinesInternal = cq3Var.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i4 = iArr != null ? iArr[i2] : 0; i4 < size2; i4++) {
            a aVar2 = (a) flexLinesInternal.get(i4);
            int i5 = aVar2.f990h;
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = aVar2.o + i6;
                if (i6 < cq3Var.getFlexItemCount() && (viewE = cq3Var.e(i7)) != null && viewE.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewE.getLayoutParams();
                    if (flexItem.getAlignSelf() == -1 || flexItem.getAlignSelf() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            t(viewE, aVar2.g, i7);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                zg0.p(dv9.h("Invalid flex direction: ", flexDirection));
                                return;
                            }
                            s(viewE, aVar2.g, i7);
                        }
                    }
                }
            }
        }
    }

    public final void v(int i2, int i3, int i4, View view) {
        long[] jArr = this.d;
        if (jArr != null) {
            jArr[i2] = (((long) i3) & 4294967295L) | (((long) i4) << 32);
        }
        long[] jArr2 = this.e;
        if (jArr2 != null) {
            jArr2[i2] = (((long) view.getMeasuredHeight()) << 32) | (((long) view.getMeasuredWidth()) & 4294967295L);
        }
    }
}
