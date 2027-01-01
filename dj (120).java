package com.bytedance.adsdk.ugeno.lt;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import defpackage.v10;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class dj {
    static final /* synthetic */ boolean sya = true;
    private final com.bytedance.adsdk.ugeno.lt.ycx dj;
    private long[] lt;
    private boolean[] lud;
    int[] ycx;
    long[] zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        List<sya> ycx;
        int zb;

        public void ycx() {
            this.ycx = null;
            this.zb = 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb implements Comparable<zb> {
        int ycx;
        int zb;

        private zb() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Order{order=");
            sb.append(this.zb);
            sb.append(", index=");
            return v10.g(sb, this.ycx, '}');
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public int compareTo(zb zbVar) {
            int i2 = this.zb;
            int i3 = zbVar.zb;
            return i2 != i3 ? i2 - i3 : this.ycx - zbVar.ycx;
        }
    }

    public dj(com.bytedance.adsdk.ugeno.lt.ycx ycxVar) {
        this.dj = ycxVar;
    }

    private int dj(boolean z) {
        com.bytedance.adsdk.ugeno.lt.ycx ycxVar = this.dj;
        return z ? ycxVar.getPaddingBottom() : ycxVar.getPaddingEnd();
    }

    private int lt(com.bytedance.adsdk.ugeno.lt.zb zbVar, boolean z) {
        return z ? zbVar.dy() : zbVar.syc();
    }

    private int lud(com.bytedance.adsdk.ugeno.lt.zb zbVar, boolean z) {
        return z ? zbVar.xkz() : zbVar.ry();
    }

    private void sya(int i2) {
        boolean[] zArr = this.lud;
        if (zArr == null) {
            this.lud = new boolean[Math.max(i2, 10)];
        } else if (zArr.length < i2) {
            this.lud = new boolean[Math.max(zArr.length * 2, i2)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    private void zb(int i2, int i3, sya syaVar, int i4, int i5, boolean z) {
        float f;
        float f2;
        int iMax;
        int iUl;
        int i6 = syaVar.lud;
        float f3 = syaVar.ea;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i4 > i6) {
            return;
        }
        float f5 = (i6 - i4) / f3;
        syaVar.lud = i5 + syaVar.lt;
        if (!z) {
            syaVar.ul = Integer.MIN_VALUE;
        }
        int i7 = 0;
        boolean z2 = false;
        int i8 = 0;
        float f6 = 0.0f;
        while (i7 < syaVar.fby) {
            int i9 = syaVar.syc + i7;
            View viewZb = this.dj.zb(i9);
            if (viewZb == null || viewZb.getVisibility() == 8) {
                f = f4;
                f2 = f5;
            } else {
                com.bytedance.adsdk.ugeno.lt.zb zbVar = (com.bytedance.adsdk.ugeno.lt.zb) viewZb.getLayoutParams();
                int flexDirection = this.dj.getFlexDirection();
                f = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewZb.getMeasuredWidth();
                    long[] jArr = this.lt;
                    if (jArr != null) {
                        measuredWidth = ycx(jArr[i9]);
                    }
                    int measuredHeight = viewZb.getMeasuredHeight();
                    long[] jArr2 = this.lt;
                    f2 = f5;
                    if (jArr2 != null) {
                        measuredHeight = zb(jArr2[i9]);
                    }
                    if (!this.lud[i9] && zbVar.lud() > f) {
                        float fLud = measuredWidth - (zbVar.lud() * f2);
                        if (i7 == syaVar.fby - 1) {
                            fLud += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fLud);
                        if (iRound < zbVar.ul()) {
                            iUl = zbVar.ul();
                            this.lud[i9] = true;
                            syaVar.ea -= zbVar.lud();
                            z2 = true;
                        } else {
                            float f7 = (fLud - iRound) + f6;
                            double d = f7;
                            if (d > 1.0d) {
                                iUl = iRound + 1;
                                f7 -= 1.0f;
                            } else if (d < -1.0d) {
                                iUl = iRound - 1;
                                f7 += 1.0f;
                            } else {
                                iUl = iRound;
                            }
                            f6 = f7;
                        }
                        int iZb = zb(i3, zbVar, syaVar.ry);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iUl, 1073741824);
                        viewZb.measure(iMakeMeasureSpec, iZb);
                        int measuredWidth2 = viewZb.getMeasuredWidth();
                        int measuredHeight2 = viewZb.getMeasuredHeight();
                        ycx(i9, iMakeMeasureSpec, iZb, viewZb);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i8, zbVar.dy() + zbVar.xkz() + measuredHeight + this.dj.ycx(viewZb));
                    syaVar.lud = zbVar.syc() + zbVar.ry() + measuredWidth + syaVar.lud;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewZb.getMeasuredHeight();
                    long[] jArr3 = this.lt;
                    if (jArr3 != null) {
                        measuredHeight3 = zb(jArr3[i9]);
                    }
                    int measuredWidth3 = viewZb.getMeasuredWidth();
                    long[] jArr4 = this.lt;
                    if (jArr4 != null) {
                        measuredWidth3 = ycx(jArr4[i9]);
                    }
                    if (!this.lud[i9] && zbVar.lud() > f) {
                        float fLud2 = measuredHeight3 - (zbVar.lud() * f5);
                        if (i7 == syaVar.fby - 1) {
                            fLud2 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fLud2);
                        if (iRound2 < zbVar.fby()) {
                            iRound2 = zbVar.fby();
                            this.lud[i9] = true;
                            syaVar.ea -= zbVar.lud();
                            z2 = true;
                        } else {
                            float f8 = (fLud2 - iRound2) + f6;
                            double d2 = f8;
                            if (d2 > 1.0d) {
                                iRound2++;
                                f8 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iRound2--;
                                f8 += 1.0f;
                            }
                            f6 = f8;
                        }
                        int iYcx = ycx(i2, zbVar, syaVar.ry);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewZb.measure(iYcx, iMakeMeasureSpec2);
                        int measuredWidth4 = viewZb.getMeasuredWidth();
                        int measuredHeight4 = viewZb.getMeasuredHeight();
                        ycx(i9, iYcx, iMakeMeasureSpec2, viewZb);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i8, zbVar.syc() + zbVar.ry() + measuredWidth3 + this.dj.ycx(viewZb));
                    syaVar.lud = zbVar.dy() + zbVar.xkz() + measuredHeight3 + syaVar.lud;
                    f2 = f5;
                }
                syaVar.ul = Math.max(syaVar.ul, iMax);
                i8 = iMax;
            }
            i7++;
            f5 = f2;
            f4 = f;
        }
        if (!z2 || i6 == syaVar.lud) {
            return;
        }
        zb(i2, i3, syaVar, i4, i5, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ycx(ycx ycxVar, int i2, int i3, int i4, int i5, int i6, List<sya> list) {
        int i7;
        boolean z;
        int i8;
        int i9;
        int i10;
        int iYcx;
        int i11;
        int i12;
        int i13;
        sya syaVar;
        int i14;
        int i15;
        boolean z2;
        int i16;
        int i17;
        int i18 = i2;
        boolean zYcx = this.dj.ycx();
        int mode = View.MeasureSpec.getMode(i18);
        int size = View.MeasureSpec.getSize(i18);
        List<sya> arrayList = list == null ? new ArrayList() : list;
        ycxVar.ycx = arrayList;
        boolean z3 = i6 == -1;
        int iYcx2 = ycx(zYcx);
        int iZb = zb(zYcx);
        int iSya = sya(zYcx);
        int iDj = dj(zYcx);
        sya syaVar2 = new sya();
        int i19 = i5;
        syaVar2.syc = i19;
        int i20 = iYcx2 + iZb;
        syaVar2.lud = i20;
        int flexItemCount = this.dj.getFlexItemCount();
        boolean z4 = z3;
        sya syaVar3 = syaVar2;
        int i21 = Integer.MIN_VALUE;
        int i22 = 0;
        int iCombineMeasuredStates = 0;
        int i23 = 0;
        while (i19 < flexItemCount) {
            View viewZb = this.dj.zb(i19);
            if (viewZb == null) {
                if (ycx(i19, flexItemCount, syaVar3)) {
                    ycx(arrayList, syaVar3, i19, i22);
                }
                i8 = i20;
                z = true;
            } else {
                z = true;
                i8 = i20;
                if (viewZb.getVisibility() == 8) {
                    syaVar3.jw++;
                    syaVar3.fby++;
                    if (ycx(i19, flexItemCount, syaVar3)) {
                        ycx(arrayList, syaVar3, i19, i22);
                    }
                } else {
                    if (viewZb instanceof CompoundButton) {
                        ycx((CompoundButton) viewZb);
                    }
                    com.bytedance.adsdk.ugeno.lt.zb zbVar = (com.bytedance.adsdk.ugeno.lt.zb) viewZb.getLayoutParams();
                    int i24 = flexItemCount;
                    if (zbVar.lt() == 4) {
                        syaVar3.xkz.add(Integer.valueOf(i19));
                    }
                    int iYcx3 = ycx(zbVar, zYcx);
                    if (zbVar.ok() != -1.0f && mode == 1073741824) {
                        iYcx3 = Math.round(zbVar.ok() * size);
                    }
                    com.bytedance.adsdk.ugeno.lt.ycx ycxVar2 = this.dj;
                    if (zYcx) {
                        iYcx = ycxVar2.ycx(i18, i8 + sya(zbVar, true) + dj(zbVar, true), iYcx3);
                        i9 = i22;
                        int iZb2 = this.dj.zb(i3, iSya + iDj + lud(zbVar, true) + lt(zbVar, true) + i22, zb(zbVar, true));
                        viewZb.measure(iYcx, iZb2);
                        ycx(i19, iYcx, iZb2, viewZb);
                        i10 = 0;
                    } else {
                        i9 = i22;
                        i10 = 0;
                        int iYcx4 = ycxVar2.ycx(i3, iSya + iDj + lud(zbVar, false) + lt(zbVar, false) + i9, zb(zbVar, false));
                        int iZb3 = this.dj.zb(i18, i8 + sya(zbVar, false) + dj(zbVar, false), iYcx3);
                        viewZb.measure(iYcx4, iZb3);
                        ycx(i19, iYcx4, iZb3, viewZb);
                        iYcx = iZb3;
                    }
                    ycx(viewZb, i19);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewZb.getMeasuredState());
                    int i25 = i10;
                    i11 = i19;
                    int i26 = iYcx;
                    sya syaVar4 = syaVar3;
                    int i27 = i23;
                    i12 = i8;
                    i13 = i9;
                    boolean z5 = zYcx;
                    size = size;
                    if (ycx(viewZb, mode, size, syaVar3.lud, ycx(viewZb, zYcx) + sya(zbVar, zYcx) + dj(zbVar, zYcx), zbVar, i11, i27, arrayList.size())) {
                        if (syaVar4.zb() > 0) {
                            ycx(arrayList, syaVar4, i11 > 0 ? i11 - 1 : i25, i13);
                            i17 = i13 + syaVar4.ul;
                        } else {
                            i17 = i13;
                        }
                        if (z5) {
                            if (zbVar.zb() == -1) {
                                com.bytedance.adsdk.ugeno.lt.ycx ycxVar3 = this.dj;
                                viewZb.measure(i26, ycxVar3.zb(i3, zbVar.dy() + zbVar.xkz() + ycxVar3.getPaddingTop() + this.dj.getPaddingBottom() + i17, zbVar.zb()));
                                ycx(viewZb, i11);
                            }
                        } else if (zbVar.ycx() == -1) {
                            com.bytedance.adsdk.ugeno.lt.ycx ycxVar4 = this.dj;
                            viewZb.measure(ycxVar4.ycx(i3, zbVar.syc() + zbVar.ry() + ycxVar4.getPaddingLeft() + this.dj.getPaddingRight() + i17, zbVar.ycx()), i26);
                            ycx(viewZb, i11);
                        }
                        sya syaVar5 = new sya();
                        syaVar5.fby = 1;
                        syaVar5.lud = i12;
                        syaVar5.syc = i11;
                        i13 = i17;
                        i14 = i25;
                        syaVar = syaVar5;
                        i15 = Integer.MIN_VALUE;
                    } else {
                        syaVar = syaVar4;
                        syaVar.fby++;
                        i14 = i27 + 1;
                        i15 = i21;
                    }
                    syaVar.wie = (syaVar.wie ? 1 : 0) | (zbVar.dj() != 0.0f ? 1 : i25);
                    syaVar.pmi = (syaVar.pmi ? 1 : 0) | (zbVar.lud() != 0.0f ? 1 : i25);
                    int[] iArr = this.ycx;
                    if (iArr != null) {
                        iArr[i11] = arrayList.size();
                    }
                    z2 = z5;
                    syaVar.lud = ycx(viewZb, z2) + sya(zbVar, z2) + dj(zbVar, z2) + syaVar.lud;
                    syaVar.jc = zbVar.dj() + syaVar.jc;
                    syaVar.ea = zbVar.lud() + syaVar.ea;
                    this.dj.ycx(viewZb, i11, i14, syaVar);
                    int iMax = Math.max(i15, zb(viewZb, z2) + lud(zbVar, z2) + lt(zbVar, z2) + this.dj.ycx(viewZb));
                    syaVar.ul = Math.max(syaVar.ul, iMax);
                    if (z2) {
                        int flexWrap = this.dj.getFlexWrap();
                        int i28 = syaVar.ok;
                        if (flexWrap != 2) {
                            syaVar.ok = Math.max(i28, zbVar.xkz() + viewZb.getBaseline());
                        } else {
                            syaVar.ok = Math.max(i28, zbVar.dy() + (viewZb.getMeasuredHeight() - viewZb.getBaseline()));
                        }
                    }
                    i16 = i24;
                    if (ycx(i11, i16, syaVar)) {
                        ycx(arrayList, syaVar, i11, i13);
                        i13 += syaVar.ul;
                    }
                    if (i6 != -1 && arrayList.size() > 0) {
                        if (((sya) v10.c(1, arrayList)).dy >= i6 && i11 >= i6 && !z4) {
                            i13 = -syaVar.ycx();
                            z4 = true;
                        }
                    }
                    if (i13 > i4 && z4) {
                        i7 = iCombineMeasuredStates;
                        ycxVar.zb = i7;
                    } else {
                        i21 = iMax;
                        i23 = i14;
                    }
                }
                int i29 = i11 + 1;
                zYcx = z2;
                syaVar3 = syaVar;
                i20 = i12;
                i22 = i13;
                i18 = i2;
                flexItemCount = i16;
                i19 = i29;
                mode = mode;
            }
            i11 = i19;
            mode = mode;
            i16 = flexItemCount;
            i13 = i22;
            z2 = zYcx;
            i12 = i8;
            syaVar = syaVar3;
            int i210 = i11 + 1;
            zYcx = z2;
            syaVar3 = syaVar;
            i20 = i12;
            i22 = i13;
            i18 = i2;
            flexItemCount = i16;
            i19 = i210;
            mode = mode;
        }
        i7 = iCombineMeasuredStates;
        ycxVar.zb = i7;
    }

    private int dj(com.bytedance.adsdk.ugeno.lt.zb zbVar, boolean z) {
        if (z) {
            return zbVar.syc();
        }
        return zbVar.dy();
    }

    private int sya(com.bytedance.adsdk.ugeno.lt.zb zbVar, boolean z) {
        if (z) {
            return zbVar.ry();
        }
        return zbVar.xkz();
    }

    private int sya(boolean z) {
        com.bytedance.adsdk.ugeno.lt.ycx ycxVar = this.dj;
        if (z) {
            return ycxVar.getPaddingTop();
        }
        return ycxVar.getPaddingStart();
    }

    public long zb(int i2, int i3) {
        return (((long) i2) & 4294967295L) | (((long) i3) << 32);
    }

    private List<zb> zb(int i2) {
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            com.bytedance.adsdk.ugeno.lt.zb zbVar = (com.bytedance.adsdk.ugeno.lt.zb) this.dj.ycx(i3).getLayoutParams();
            zb zbVar2 = new zb();
            zbVar2.zb = zbVar.sya();
            zbVar2.ycx = i3;
            arrayList.add(zbVar2);
        }
        return arrayList;
    }

    public boolean zb(SparseIntArray sparseIntArray) {
        int flexItemCount = this.dj.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i2 = 0; i2 < flexItemCount; i2++) {
            View viewYcx = this.dj.ycx(i2);
            if (viewYcx != null && ((com.bytedance.adsdk.ugeno.lt.zb) viewYcx.getLayoutParams()).sya() != sparseIntArray.get(i2)) {
                return true;
            }
        }
        return false;
    }

    public void zb(ycx ycxVar, int i2, int i3) {
        ycx(ycxVar, i3, i2, Integer.MAX_VALUE, 0, -1, (List<sya>) null);
    }

    private int zb(boolean z) {
        com.bytedance.adsdk.ugeno.lt.ycx ycxVar = this.dj;
        if (z) {
            return ycxVar.getPaddingEnd();
        }
        return ycxVar.getPaddingBottom();
    }

    private int zb(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int zb(com.bytedance.adsdk.ugeno.lt.zb zbVar, boolean z) {
        if (z) {
            return zbVar.zb();
        }
        return zbVar.ycx();
    }

    public int zb(long j) {
        return (int) (j >> 32);
    }

    private int zb(int i2, com.bytedance.adsdk.ugeno.lt.zb zbVar, int i3) {
        com.bytedance.adsdk.ugeno.lt.ycx ycxVar = this.dj;
        int iZb = ycxVar.zb(i2, zbVar.dy() + zbVar.xkz() + ycxVar.getPaddingTop() + this.dj.getPaddingBottom() + i3, zbVar.zb());
        int size = View.MeasureSpec.getSize(iZb);
        if (size > zbVar.jc()) {
            return View.MeasureSpec.makeMeasureSpec(zbVar.jc(), View.MeasureSpec.getMode(iZb));
        }
        return size < zbVar.fby() ? View.MeasureSpec.makeMeasureSpec(zbVar.fby(), View.MeasureSpec.getMode(iZb)) : iZb;
    }

    public void zb(int i2, int i3, int i4) {
        int mode;
        int size;
        int flexDirection = this.dj.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i3);
            int size2 = View.MeasureSpec.getSize(i3);
            mode = mode2;
            size = size2;
        } else if (flexDirection != 2 && flexDirection != 3) {
            zg0.p("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            return;
        } else {
            mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
        }
        List<sya> flexLinesInternal = this.dj.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.dj.getSumOfCrossSize() + i4;
            int i5 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).ul = size - i4;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.dj.getAlignContent();
                if (alignContent == 1) {
                    sya syaVar = new sya();
                    syaVar.ul = size - sumOfCrossSize;
                    flexLinesInternal.add(0, syaVar);
                    return;
                }
                if (alignContent == 2) {
                    this.dj.setFlexLines(ycx(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize < size) {
                        float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size4 = flexLinesInternal.size();
                        float f = 0.0f;
                        while (i5 < size4) {
                            arrayList.add(flexLinesInternal.get(i5));
                            if (i5 != flexLinesInternal.size() - 1) {
                                sya syaVar2 = new sya();
                                if (i5 == flexLinesInternal.size() - 2) {
                                    syaVar2.ul = Math.round(f + size3);
                                    f = 0.0f;
                                } else {
                                    syaVar2.ul = Math.round(size3);
                                }
                                int i6 = syaVar2.ul;
                                float f2 = (size3 - i6) + f;
                                if (f2 > 1.0f) {
                                    syaVar2.ul = i6 + 1;
                                    f2 -= 1.0f;
                                } else if (f2 < -1.0f) {
                                    syaVar2.ul = i6 - 1;
                                    f2 += 1.0f;
                                }
                                f = f2;
                                arrayList.add(syaVar2);
                            }
                            i5++;
                        }
                        this.dj.setFlexLines(arrayList);
                        return;
                    }
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.dj.setFlexLines(ycx(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    sya syaVar3 = new sya();
                    syaVar3.ul = size5;
                    for (sya syaVar4 : flexLinesInternal) {
                        arrayList2.add(syaVar3);
                        arrayList2.add(syaVar4);
                        arrayList2.add(syaVar3);
                    }
                    this.dj.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f3 = 0.0f;
                    while (i5 < size7) {
                        sya syaVar5 = flexLinesInternal.get(i5);
                        float f4 = syaVar5.ul + size6;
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
                        syaVar5.ul = iRound;
                        i5++;
                    }
                }
            }
        }
    }

    private void zb(View view, int i2, int i3) {
        int measuredHeight;
        com.bytedance.adsdk.ugeno.lt.zb zbVar = (com.bytedance.adsdk.ugeno.lt.zb) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i2 - zbVar.ry()) - zbVar.syc()) - this.dj.ycx(view), zbVar.ul()), zbVar.jw());
        long[] jArr = this.lt;
        if (jArr != null) {
            measuredHeight = zb(jArr[i3]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        ycx(i3, iMakeMeasureSpec2, iMakeMeasureSpec, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] ycx(View view, int i2, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.dj.getFlexItemCount();
        List<zb> listZb = zb(flexItemCount);
        zb zbVar = new zb();
        if (view != null && (layoutParams instanceof com.bytedance.adsdk.ugeno.lt.zb)) {
            zbVar.zb = ((com.bytedance.adsdk.ugeno.lt.zb) layoutParams).sya();
        } else {
            zbVar.zb = 1;
        }
        if (i2 != -1 && i2 != flexItemCount && i2 < this.dj.getFlexItemCount()) {
            zbVar.ycx = i2;
            while (i2 < flexItemCount) {
                listZb.get(i2).ycx++;
                i2++;
            }
        } else {
            zbVar.ycx = flexItemCount;
        }
        listZb.add(zbVar);
        return ycx(flexItemCount + 1, listZb, sparseIntArray);
    }

    public int[] ycx(SparseIntArray sparseIntArray) {
        int flexItemCount = this.dj.getFlexItemCount();
        return ycx(flexItemCount, zb(flexItemCount), sparseIntArray);
    }

    private int[] ycx(int i2, List<zb> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i2];
        int i3 = 0;
        for (zb zbVar : list) {
            int i4 = zbVar.ycx;
            iArr[i3] = i4;
            sparseIntArray.append(i4, zbVar.zb);
            i3++;
        }
        return iArr;
    }

    public void ycx(ycx ycxVar, int i2, int i3) {
        ycx(ycxVar, i2, i3, Integer.MAX_VALUE, 0, -1, (List<sya>) null);
    }

    public int ycx(long j) {
        return (int) j;
    }

    private void ycx(CompoundButton compoundButton) {
        com.bytedance.adsdk.ugeno.lt.zb zbVar = (com.bytedance.adsdk.ugeno.lt.zb) compoundButton.getLayoutParams();
        int iUl = zbVar.ul();
        int iFby = zbVar.fby();
        Drawable drawableYcx = com.bytedance.adsdk.ugeno.fby.lud.ycx(compoundButton);
        int minimumWidth = drawableYcx == null ? 0 : drawableYcx.getMinimumWidth();
        int minimumHeight = drawableYcx != null ? drawableYcx.getMinimumHeight() : 0;
        if (iUl == -1) {
            iUl = minimumWidth;
        }
        zbVar.ycx(iUl);
        if (iFby == -1) {
            iFby = minimumHeight;
        }
        zbVar.zb(iFby);
    }

    private int ycx(boolean z) {
        com.bytedance.adsdk.ugeno.lt.ycx ycxVar = this.dj;
        if (z) {
            return ycxVar.getPaddingStart();
        }
        return ycxVar.getPaddingTop();
    }

    private int ycx(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private int ycx(com.bytedance.adsdk.ugeno.lt.zb zbVar, boolean z) {
        if (z) {
            return zbVar.ycx();
        }
        return zbVar.zb();
    }

    private boolean ycx(View view, int i2, int i3, int i4, int i5, com.bytedance.adsdk.ugeno.lt.zb zbVar, int i6, int i7, int i8) {
        if (this.dj.getFlexWrap() == 0) {
            return false;
        }
        if (zbVar.ea()) {
            return true;
        }
        if (i2 == 0) {
            return false;
        }
        int maxLine = this.dj.getMaxLine();
        if (maxLine != -1 && maxLine <= i8 + 1) {
            return false;
        }
        int iYcx = this.dj.ycx(view, i6, i7);
        if (iYcx > 0) {
            i5 += iYcx;
        }
        return i3 < i4 + i5;
    }

    private boolean ycx(int i2, int i3, sya syaVar) {
        return i2 == i3 - 1 && syaVar.zb() != 0;
    }

    private void ycx(List<sya> list, sya syaVar, int i2, int i3) {
        syaVar.ry = i3;
        this.dj.ycx(syaVar);
        syaVar.dy = i2;
        list.add(syaVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    private void ycx(View view, int i2) {
        boolean z;
        com.bytedance.adsdk.ugeno.lt.zb zbVar = (com.bytedance.adsdk.ugeno.lt.zb) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth < zbVar.ul()) {
            measuredWidth = zbVar.ul();
        } else {
            if (measuredWidth > zbVar.jw()) {
                measuredWidth = zbVar.jw();
            } else {
                z = false;
            }
            if (measuredHeight < zbVar.fby()) {
                measuredHeight = zbVar.fby();
            } else if (measuredHeight > zbVar.jc()) {
                measuredHeight = zbVar.jc();
            } else {
                z2 = z;
            }
            if (z2) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                ycx(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
            }
        }
        z = true;
        if (measuredHeight < zbVar.fby()) {
            measuredHeight = zbVar.fby();
        } else if (measuredHeight > zbVar.jc()) {
            measuredHeight = zbVar.jc();
        } else {
            z2 = z;
        }
        if (z2) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            ycx(i2, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
        }
    }

    public void ycx(int i2, int i3) {
        ycx(i2, i3, 0);
    }

    public void ycx(int i2, int i3, int i4) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i5;
        int i6;
        dj djVar;
        sya(this.dj.getFlexItemCount());
        if (i4 >= this.dj.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.dj.getFlexDirection();
        int flexDirection2 = this.dj.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            int largestMainSize = this.dj.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.dj.getPaddingLeft();
            paddingRight = this.dj.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                zg0.p("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                return;
            }
            int mode2 = View.MeasureSpec.getMode(i3);
            size = View.MeasureSpec.getSize(i3);
            if (mode2 != 1073741824) {
                size = this.dj.getLargestMainSize();
            }
            paddingLeft = this.dj.getPaddingTop();
            paddingRight = this.dj.getPaddingBottom();
        }
        int i7 = paddingLeft + paddingRight;
        int i8 = size;
        int[] iArr = this.ycx;
        int i9 = iArr != null ? iArr[i4] : 0;
        List<sya> flexLinesInternal = this.dj.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i9 < size2) {
            sya syaVar = flexLinesInternal.get(i9);
            int i10 = syaVar.lud;
            if (i10 < i8 && syaVar.wie) {
                djVar = this;
                i5 = i2;
                i6 = i3;
                djVar.ycx(i5, i6, syaVar, i8, i7, false);
            } else {
                i5 = i2;
                i6 = i3;
                if (i10 <= i8 || !syaVar.pmi) {
                    djVar = this;
                } else {
                    djVar = this;
                    djVar.zb(i5, i6, syaVar, i8, i7, false);
                }
            }
            i9++;
            this = djVar;
            i2 = i5;
            i3 = i6;
        }
    }

    private void ycx(int i2, int i3, sya syaVar, int i4, int i5, boolean z) {
        int i6;
        float f;
        float f2;
        int iMax;
        double d;
        double d2;
        float f3 = syaVar.jc;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i4 < (i6 = syaVar.lud)) {
            return;
        }
        float f5 = (i4 - i6) / f3;
        syaVar.lud = i5 + syaVar.lt;
        if (!z) {
            syaVar.ul = Integer.MIN_VALUE;
        }
        int i7 = 0;
        boolean z2 = false;
        int i8 = 0;
        float f6 = 0.0f;
        while (i7 < syaVar.fby) {
            int i9 = syaVar.syc + i7;
            View viewZb = this.dj.zb(i9);
            if (viewZb == null || viewZb.getVisibility() == 8) {
                f = f4;
                f2 = f5;
                z2 = z2;
            } else {
                com.bytedance.adsdk.ugeno.lt.zb zbVar = (com.bytedance.adsdk.ugeno.lt.zb) viewZb.getLayoutParams();
                int flexDirection = this.dj.getFlexDirection();
                f = f4;
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewZb.getMeasuredHeight();
                    long[] jArr = this.lt;
                    if (jArr != null) {
                        measuredHeight = zb(jArr[i9]);
                    }
                    int measuredWidth = viewZb.getMeasuredWidth();
                    long[] jArr2 = this.lt;
                    f2 = f5;
                    boolean z3 = z2;
                    if (jArr2 != null) {
                        measuredWidth = ycx(jArr2[i9]);
                    }
                    if (this.lud[i9] || zbVar.dj() <= f) {
                        z2 = z3;
                    } else {
                        float fDj = (zbVar.dj() * f2) + measuredHeight;
                        if (i7 == syaVar.fby - 1) {
                            fDj += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fDj);
                        if (iRound > zbVar.jc()) {
                            iRound = zbVar.jc();
                            this.lud[i9] = true;
                            syaVar.jc -= zbVar.dj();
                            z2 = true;
                        } else {
                            float f7 = (fDj - iRound) + f6;
                            double d3 = f7;
                            if (d3 > 1.0d) {
                                iRound++;
                                d2 = d3 - 1.0d;
                            } else {
                                if (d3 < -1.0d) {
                                    iRound--;
                                    d2 = d3 + 1.0d;
                                }
                                f6 = f7;
                                z2 = z3;
                            }
                            f7 = (float) d2;
                            f6 = f7;
                            z2 = z3;
                        }
                        int iYcx = ycx(i2, zbVar, syaVar.ry);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewZb.measure(iYcx, iMakeMeasureSpec);
                        int measuredWidth2 = viewZb.getMeasuredWidth();
                        int measuredHeight2 = viewZb.getMeasuredHeight();
                        ycx(i9, iYcx, iMakeMeasureSpec, viewZb);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i8, zbVar.syc() + zbVar.ry() + measuredWidth + this.dj.ycx(viewZb));
                    syaVar.lud = zbVar.dy() + zbVar.xkz() + measuredHeight + syaVar.lud;
                } else {
                    f2 = f5;
                    boolean z4 = z2;
                    int measuredWidth3 = viewZb.getMeasuredWidth();
                    long[] jArr3 = this.lt;
                    if (jArr3 != null) {
                        measuredWidth3 = ycx(jArr3[i9]);
                    }
                    int measuredHeight3 = viewZb.getMeasuredHeight();
                    long[] jArr4 = this.lt;
                    if (jArr4 != null) {
                        measuredHeight3 = zb(jArr4[i9]);
                    }
                    if (this.lud[i9] || zbVar.dj() <= f) {
                        z2 = z4;
                    } else {
                        float fDj2 = (zbVar.dj() * f2) + measuredWidth3;
                        if (i7 == syaVar.fby - 1) {
                            fDj2 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fDj2);
                        if (iRound2 > zbVar.jw()) {
                            iRound2 = zbVar.jw();
                            this.lud[i9] = true;
                            syaVar.jc -= zbVar.dj();
                            z2 = true;
                        } else {
                            float f8 = (fDj2 - iRound2) + f6;
                            double d4 = f8;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d = d4 - 1.0d;
                            } else {
                                if (d4 < -1.0d) {
                                    iRound2--;
                                    d = d4 + 1.0d;
                                }
                                f6 = f8;
                                z2 = z4;
                            }
                            f8 = (float) d;
                            f6 = f8;
                            z2 = z4;
                        }
                        int iZb = zb(i3, zbVar, syaVar.ry);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewZb.measure(iMakeMeasureSpec2, iZb);
                        int measuredWidth4 = viewZb.getMeasuredWidth();
                        int measuredHeight4 = viewZb.getMeasuredHeight();
                        ycx(i9, iMakeMeasureSpec2, iZb, viewZb);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i8, zbVar.dy() + zbVar.xkz() + measuredHeight3 + this.dj.ycx(viewZb));
                    syaVar.lud = zbVar.syc() + zbVar.ry() + measuredWidth3 + syaVar.lud;
                    iMax = iMax2;
                }
                syaVar.ul = Math.max(syaVar.ul, iMax);
                i8 = iMax;
            }
            i7++;
            f5 = f2;
            f4 = f;
        }
        if (!z2 || i6 == syaVar.lud) {
            return;
        }
        ycx(i2, i3, syaVar, i4, i5, true);
    }

    private int ycx(int i2, com.bytedance.adsdk.ugeno.lt.zb zbVar, int i3) {
        com.bytedance.adsdk.ugeno.lt.ycx ycxVar = this.dj;
        int iYcx = ycxVar.ycx(i2, zbVar.syc() + zbVar.ry() + ycxVar.getPaddingLeft() + this.dj.getPaddingRight() + i3, zbVar.ycx());
        int size = View.MeasureSpec.getSize(iYcx);
        if (size > zbVar.jw()) {
            return View.MeasureSpec.makeMeasureSpec(zbVar.jw(), View.MeasureSpec.getMode(iYcx));
        }
        return size < zbVar.ul() ? View.MeasureSpec.makeMeasureSpec(zbVar.ul(), View.MeasureSpec.getMode(iYcx)) : iYcx;
    }

    private List<sya> ycx(List<sya> list, int i2, int i3) {
        int i4 = (i2 - i3) / 2;
        ArrayList arrayList = new ArrayList();
        sya syaVar = new sya();
        syaVar.ul = i4;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (i5 == 0) {
                arrayList.add(syaVar);
            }
            arrayList.add(list.get(i5));
            if (i5 == list.size() - 1) {
                arrayList.add(syaVar);
            }
        }
        return arrayList;
    }

    public void ycx() {
        ycx(0);
    }

    public void ycx(int i2) {
        View viewZb;
        if (i2 >= this.dj.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.dj.getFlexDirection();
        if (this.dj.getAlignItems() == 4) {
            int[] iArr = this.ycx;
            List<sya> flexLinesInternal = this.dj.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i3 = iArr != null ? iArr[i2] : 0; i3 < size; i3++) {
                sya syaVar = flexLinesInternal.get(i3);
                int i4 = syaVar.fby;
                for (int i5 = 0; i5 < i4; i5++) {
                    int i6 = syaVar.syc + i5;
                    if (i5 < this.dj.getFlexItemCount() && (viewZb = this.dj.zb(i6)) != null && viewZb.getVisibility() != 8) {
                        com.bytedance.adsdk.ugeno.lt.zb zbVar = (com.bytedance.adsdk.ugeno.lt.zb) viewZb.getLayoutParams();
                        if (zbVar.lt() == -1 || zbVar.lt() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    zg0.p("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                                    return;
                                }
                                zb(viewZb, syaVar.ul, i6);
                            } else {
                                ycx(viewZb, syaVar.ul, i6);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (sya syaVar2 : this.dj.getFlexLinesInternal()) {
            for (Integer num : syaVar2.xkz) {
                View viewZb2 = this.dj.zb(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        zg0.p("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                        return;
                    }
                    zb(viewZb2, syaVar2.ul, num.intValue());
                } else {
                    ycx(viewZb2, syaVar2.ul, num.intValue());
                }
            }
        }
    }

    private void ycx(View view, int i2, int i3) {
        int measuredWidth;
        com.bytedance.adsdk.ugeno.lt.zb zbVar = (com.bytedance.adsdk.ugeno.lt.zb) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i2 - zbVar.xkz()) - zbVar.dy()) - this.dj.ycx(view), zbVar.fby()), zbVar.jc());
        long[] jArr = this.lt;
        if (jArr != null) {
            measuredWidth = ycx(jArr[i3]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        ycx(i3, iMakeMeasureSpec, iMakeMeasureSpec2, view);
    }

    public void ycx(View view, sya syaVar, int i2, int i3, int i4, int i5) {
        com.bytedance.adsdk.ugeno.lt.zb zbVar = (com.bytedance.adsdk.ugeno.lt.zb) view.getLayoutParams();
        int alignItems = this.dj.getAlignItems();
        if (zbVar.lt() != -1) {
            alignItems = zbVar.lt();
        }
        int i6 = syaVar.ul;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.dj.getFlexWrap() != 2) {
                    int i7 = i3 + i6;
                    view.layout(i2, (i7 - view.getMeasuredHeight()) - zbVar.dy(), i4, i7 - zbVar.dy());
                    return;
                }
                int measuredHeight = view.getMeasuredHeight();
                int iXkz = zbVar.xkz() + measuredHeight + (i3 - i6);
                int measuredHeight2 = view.getMeasuredHeight();
                view.layout(i2, iXkz, i4, zbVar.xkz() + measuredHeight2 + (i5 - i6));
                return;
            }
            if (alignItems == 2) {
                int iXkz2 = ((zbVar.xkz() + (i6 - view.getMeasuredHeight())) - zbVar.dy()) / 2;
                if (this.dj.getFlexWrap() != 2) {
                    int i8 = i3 + iXkz2;
                    view.layout(i2, i8, i4, view.getMeasuredHeight() + i8);
                    return;
                } else {
                    int i9 = i3 - iXkz2;
                    view.layout(i2, i9, i4, view.getMeasuredHeight() + i9);
                    return;
                }
            }
            if (alignItems == 3) {
                int flexWrap = this.dj.getFlexWrap();
                int i10 = syaVar.ok;
                if (flexWrap != 2) {
                    int iMax = Math.max(i10 - view.getBaseline(), zbVar.xkz());
                    view.layout(i2, i3 + iMax, i4, i5 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (i10 - view.getMeasuredHeight()), zbVar.dy());
                    view.layout(i2, i3 - iMax2, i4, i5 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.dj.getFlexWrap() != 2) {
            view.layout(i2, zbVar.xkz() + i3, i4, zbVar.xkz() + i5);
        } else {
            view.layout(i2, i3 - zbVar.dy(), i4, i5 - zbVar.dy());
        }
    }

    public void ycx(View view, sya syaVar, boolean z, int i2, int i3, int i4, int i5) {
        com.bytedance.adsdk.ugeno.lt.zb zbVar = (com.bytedance.adsdk.ugeno.lt.zb) view.getLayoutParams();
        int alignItems = this.dj.getAlignItems();
        if (zbVar.lt() != -1) {
            alignItems = zbVar.lt();
        }
        int i6 = syaVar.ul;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i2 + i6) - view.getMeasuredWidth()) - zbVar.syc(), i3, ((i4 + i6) - view.getMeasuredWidth()) - zbVar.syc(), i5);
                    return;
                }
                int measuredWidth = view.getMeasuredWidth();
                view.layout(zbVar.ry() + measuredWidth + (i2 - i6), i3, zbVar.ry() + view.getMeasuredWidth() + (i4 - i6), i5);
                return;
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int iYcx = ((com.bytedance.adsdk.ugeno.fby.lt.ycx(marginLayoutParams) + (i6 - view.getMeasuredWidth())) - com.bytedance.adsdk.ugeno.fby.lt.zb(marginLayoutParams)) / 2;
                if (!z) {
                    view.layout(i2 + iYcx, i3, i4 + iYcx, i5);
                    return;
                } else {
                    view.layout(i2 - iYcx, i3, i4 - iYcx, i5);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z) {
            view.layout(zbVar.ry() + i2, i3, zbVar.ry() + i4, i5);
        } else {
            view.layout(i2 - zbVar.syc(), i3, i4 - zbVar.syc(), i5);
        }
    }

    private void ycx(int i2, int i3, int i4, View view) {
        long[] jArr = this.zb;
        if (jArr != null) {
            jArr[i2] = zb(i3, i4);
        }
        long[] jArr2 = this.lt;
        if (jArr2 != null) {
            jArr2[i2] = zb(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
