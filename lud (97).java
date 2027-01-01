package com.bytedance.adsdk.ugeno.lt;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.fby.ul;
import com.google.android.flexbox.FlexItem;
import defpackage.cp;
import defpackage.j2b;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud extends ViewGroup implements com.bytedance.adsdk.ugeno.lt.ycx {
    private int dj;
    private List<sya> dy;
    private int ea;
    private Drawable fby;
    private int jc;
    private int jw;
    private int lt;
    private int lud;
    private int ok;
    private dj.ycx pmi;
    private int[] ry;
    private int sya;
    private dj syc;
    private Drawable ul;
    private com.bytedance.adsdk.ugeno.lud wie;
    private SparseIntArray xkz;
    private int ycx;
    private int zb;

    public lud(Context context) {
        super(context, null);
        this.lt = -1;
        this.syc = new dj(this);
        this.dy = new ArrayList();
        this.pmi = new dj.ycx();
    }

    private boolean dj(int i2) {
        if (i2 >= 0 && i2 < this.dy.size()) {
            if (lud(i2)) {
                if (ycx()) {
                    return (this.jw & 1) != 0;
                }
                return (this.jc & 1) != 0;
            }
            if (ycx()) {
                return (this.jw & 2) != 0;
            }
            if ((this.jc & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean lt(int i2) {
        if (i2 >= 0 && i2 < this.dy.size()) {
            for (int i3 = i2 + 1; i3 < this.dy.size(); i3++) {
                if (this.dy.get(i3).zb() > 0) {
                    return false;
                }
            }
            if (ycx()) {
                return (this.jw & 4) != 0;
            }
            if ((this.jc & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean lud(int i2, int i3) {
        for (int i4 = 1; i4 <= i3; i4++) {
            View viewSya = sya(i2 - i4);
            if (viewSya != null && viewSya.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private void sya(int i2, int i3) {
        this.dy.clear();
        this.pmi.ycx();
        this.syc.zb(this.pmi, i2, i3);
        this.dy = this.pmi.ycx;
        this.syc.ycx(i2, i3);
        this.syc.zb(i2, i3, getPaddingRight() + getPaddingLeft());
        this.syc.ycx();
        ycx(this.ycx, i2, i3, this.pmi.zb);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:55:0x010d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0113  */
    /* JADX WARN: Code duplicated, block: B:60:0x0118  */
    /* JADX WARN: Code duplicated, block: B:62:0x013d  */
    /* JADX WARN: Code duplicated, block: B:63:0x015f  */
    /* JADX WARN: Code duplicated, block: B:65:0x016f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0187  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01de  */
    private void ycx(boolean z, int i2, int i3, int i4, int i5) {
        float measuredWidth;
        float f;
        float f2;
        float fMax;
        int i6;
        int i7;
        View viewSya;
        boolean z2;
        int i8;
        int i9;
        float f3;
        float f4;
        int i10;
        float f5;
        int i11;
        View view;
        dj djVar;
        sya syaVar;
        dj djVar2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i12 = i4 - i2;
        int paddingBottom = (i5 - i3) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.dy.size();
        for (int i13 = 0; i13 < size; i13++) {
            sya syaVar2 = this.dy.get(i13);
            if (dj(i13)) {
                int i14 = this.ea;
                paddingBottom -= i14;
                paddingTop += i14;
            }
            int i15 = paddingBottom;
            int i16 = this.sya;
            char c = 4;
            int i17 = 2;
            boolean z3 = true;
            if (i16 == 0) {
                measuredWidth = paddingLeft;
                f = i12 - paddingRight;
            } else if (i16 != 1) {
                if (i16 == 2) {
                    int i18 = syaVar2.lud;
                    measuredWidth = paddingLeft + ((i12 - i18) / 2.0f);
                    f = (i12 - paddingRight) - ((i12 - i18) / 2.0f);
                } else if (i16 == 3) {
                    measuredWidth = paddingLeft;
                    int iZb = syaVar2.zb();
                    f2 = (i12 - syaVar2.lud) / (iZb != 1 ? iZb - 1 : 1.0f);
                    f = i12 - paddingRight;
                } else if (i16 == 4) {
                    int iZb2 = syaVar2.zb();
                    float f6 = iZb2 != 0 ? (i12 - syaVar2.lud) / iZb2 : 0.0f;
                    float f7 = f6 / 2.0f;
                    measuredWidth = paddingLeft + f7;
                    float f8 = (i12 - paddingRight) - f7;
                    f2 = f6;
                    f = f8;
                } else {
                    if (i16 != 5) {
                        cp.h(this.sya, "Invalid justifyContent is set: ");
                        return;
                    }
                    int iZb3 = syaVar2.zb();
                    f2 = iZb3 != 0 ? (i12 - syaVar2.lud) / (iZb3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f2;
                    f = (i12 - paddingRight) - f2;
                }
                fMax = Math.max(f2, 0.0f);
                i6 = 0;
                while (i6 < syaVar2.fby) {
                    i7 = syaVar2.syc + i6;
                    viewSya = sya(i7);
                    char c2 = c;
                    if (viewSya != null) {
                        z2 = z3;
                        if (viewSya.getVisibility() != 8) {
                            ycx ycxVar = (ycx) viewSya.getLayoutParams();
                            f3 = measuredWidth + ((ViewGroup.MarginLayoutParams) ycxVar).leftMargin;
                            f4 = f - ((ViewGroup.MarginLayoutParams) ycxVar).rightMargin;
                            if (dj(i7, i6)) {
                                int i19 = this.ok;
                                float f9 = i19;
                                f3 += f9;
                                f4 -= f9;
                                i10 = i19;
                            } else {
                                i10 = 0;
                            }
                            f5 = f4;
                            if (i6 == syaVar2.fby - 1 || (this.jc & 4) <= 0) {
                                i11 = 0;
                            } else {
                                i11 = this.ok;
                            }
                            if (this.zb == i17) {
                                i8 = i17;
                                djVar2 = this.syc;
                                if (z) {
                                    view = viewSya;
                                    djVar2.ycx(view, syaVar2, Math.round(f5) - viewSya.getMeasuredWidth(), i15 - viewSya.getMeasuredHeight(), Math.round(f5), i15);
                                } else {
                                    view = viewSya;
                                    djVar2.ycx(view, syaVar2, Math.round(f3), i15 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f3), i15);
                                }
                                i9 = i15;
                            } else {
                                i6 = i6;
                                view = viewSya;
                                z2 = z2;
                                i8 = i17;
                                i9 = i15;
                                djVar = this.syc;
                                if (z) {
                                    djVar.ycx(view, syaVar2, Math.round(f5) - view.getMeasuredWidth(), paddingTop, Math.round(f5), view.getMeasuredHeight() + paddingTop);
                                } else {
                                    int i20 = paddingTop;
                                    djVar.ycx(view, syaVar2, Math.round(f3), i20, view.getMeasuredWidth() + Math.round(f3), view.getMeasuredHeight() + i20);
                                    paddingTop = i20;
                                }
                            }
                            measuredWidth = f3 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) ycxVar).rightMargin;
                            float measuredWidth2 = f5 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) ycxVar).leftMargin);
                            if (z) {
                                syaVar = syaVar2;
                                syaVar.ycx(view, i11, 0, i10, 0);
                            } else {
                                syaVar = syaVar2;
                                syaVar.ycx(view, i10, 0, i11, 0);
                            }
                            syaVar2 = syaVar;
                            f = measuredWidth2;
                        } else {
                            z2 = z2;
                        }
                        i6++;
                        c = c2;
                        i17 = i8;
                        z3 = z2;
                        i15 = i9;
                    } else {
                        z2 = z3;
                    }
                    i8 = i17;
                    i6 = i6;
                    i9 = i15;
                    i6++;
                    c = c2;
                    i17 = i8;
                    z3 = z2;
                    i15 = i9;
                }
                int i21 = syaVar2.ul;
                paddingTop += i21;
                paddingBottom = i15 - i21;
            } else {
                int i22 = syaVar2.lud;
                f = i22 - paddingLeft;
                measuredWidth = (i12 - i22) + paddingRight;
            }
            f2 = 0.0f;
            fMax = Math.max(f2, 0.0f);
            i6 = 0;
            while (i6 < syaVar2.fby) {
                i7 = syaVar2.syc + i6;
                viewSya = sya(i7);
                char c3 = c;
                if (viewSya != null) {
                    z2 = z3;
                    if (viewSya.getVisibility() != 8) {
                        ycx ycxVar2 = (ycx) viewSya.getLayoutParams();
                        f3 = measuredWidth + ((ViewGroup.MarginLayoutParams) ycxVar2).leftMargin;
                        f4 = f - ((ViewGroup.MarginLayoutParams) ycxVar2).rightMargin;
                        if (dj(i7, i6)) {
                            int i110 = this.ok;
                            float f10 = i110;
                            f3 += f10;
                            f4 -= f10;
                            i10 = i110;
                        } else {
                            i10 = 0;
                        }
                        f5 = f4;
                        if (i6 == syaVar2.fby - 1) {
                            i11 = 0;
                        } else {
                            i11 = 0;
                        }
                        if (this.zb == i17) {
                            i8 = i17;
                            djVar2 = this.syc;
                            if (z) {
                                view = viewSya;
                                djVar2.ycx(view, syaVar2, Math.round(f5) - viewSya.getMeasuredWidth(), i15 - viewSya.getMeasuredHeight(), Math.round(f5), i15);
                            } else {
                                view = viewSya;
                                djVar2.ycx(view, syaVar2, Math.round(f3), i15 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f3), i15);
                            }
                            i9 = i15;
                        } else {
                            i6 = i6;
                            view = viewSya;
                            z2 = z2;
                            i8 = i17;
                            i9 = i15;
                            djVar = this.syc;
                            if (z) {
                                djVar.ycx(view, syaVar2, Math.round(f5) - view.getMeasuredWidth(), paddingTop, Math.round(f5), view.getMeasuredHeight() + paddingTop);
                            } else {
                                int i23 = paddingTop;
                                djVar.ycx(view, syaVar2, Math.round(f3), i23, view.getMeasuredWidth() + Math.round(f3), view.getMeasuredHeight() + i23);
                                paddingTop = i23;
                            }
                        }
                        measuredWidth = f3 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) ycxVar2).rightMargin;
                        float measuredWidth3 = f5 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) ycxVar2).leftMargin);
                        if (z) {
                            syaVar = syaVar2;
                            syaVar.ycx(view, i11, 0, i10, 0);
                        } else {
                            syaVar = syaVar2;
                            syaVar.ycx(view, i10, 0, i11, 0);
                        }
                        syaVar2 = syaVar;
                        f = measuredWidth3;
                    } else {
                        z2 = z2;
                    }
                    i6++;
                    c = c3;
                    i17 = i8;
                    z3 = z2;
                    i15 = i9;
                } else {
                    z2 = z3;
                }
                i8 = i17;
                i6 = i6;
                i9 = i15;
                i6++;
                c = c3;
                i17 = i8;
                z3 = z2;
                i15 = i9;
            }
            int i24 = syaVar2.ul;
            paddingTop += i24;
            paddingBottom = i15 - i24;
        }
    }

    private void zb(Canvas canvas, boolean z, boolean z2) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.dy.size();
        for (int i2 = 0; i2 < size; i2++) {
            sya syaVar = this.dy.get(i2);
            for (int i3 = 0; i3 < syaVar.fby; i3++) {
                int i4 = syaVar.syc + i3;
                View viewSya = sya(i4);
                if (viewSya != null && viewSya.getVisibility() != 8) {
                    ycx ycxVar = (ycx) viewSya.getLayoutParams();
                    if (dj(i4, i3)) {
                        zb(canvas, syaVar.ycx, z2 ? viewSya.getBottom() + ((ViewGroup.MarginLayoutParams) ycxVar).bottomMargin : (viewSya.getTop() - ((ViewGroup.MarginLayoutParams) ycxVar).topMargin) - this.ea, syaVar.ul);
                    }
                    if (i3 == syaVar.fby - 1 && (this.jw & 4) > 0) {
                        zb(canvas, syaVar.ycx, z2 ? (viewSya.getTop() - ((ViewGroup.MarginLayoutParams) ycxVar).topMargin) - this.ea : viewSya.getBottom() + ((ViewGroup.MarginLayoutParams) ycxVar).bottomMargin, syaVar.ul);
                    }
                }
            }
            if (dj(i2)) {
                ycx(canvas, z ? syaVar.sya : syaVar.ycx - this.ok, paddingTop, iMax);
            }
            if (lt(i2) && (this.jc & 4) > 0) {
                ycx(canvas, z ? syaVar.ycx - this.ok : syaVar.sya, paddingTop, iMax);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (this.xkz == null) {
            this.xkz = new SparseIntArray(getChildCount());
        }
        this.ry = this.syc.ycx(view, i2, layoutParams, this.xkz);
        super.addView(view, i2, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ycx;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ycx) {
            return new ycx((ycx) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new ycx((ViewGroup.MarginLayoutParams) layoutParams) : new ycx(layoutParams);
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public int getAlignContent() {
        return this.lud;
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public int getAlignItems() {
        return this.dj;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.ul;
    }

    public Drawable getDividerDrawableVertical() {
        return this.fby;
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public int getFlexDirection() {
        return this.ycx;
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<sya> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.dy.size());
        for (sya syaVar : this.dy) {
            if (syaVar.zb() != 0) {
                arrayList.add(syaVar);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public List<sya> getFlexLinesInternal() {
        return this.dy;
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public int getFlexWrap() {
        return this.zb;
    }

    public int getJustifyContent() {
        return this.sya;
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public int getLargestMainSize() {
        Iterator<sya> it = this.dy.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().lud);
        }
        return iMax;
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public int getMaxLine() {
        return this.lt;
    }

    public int getShowDividerHorizontal() {
        return this.jw;
    }

    public int getShowDividerVertical() {
        return this.jc;
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public int getSumOfCrossSize() {
        int size = this.dy.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            sya syaVar = this.dy.get(i3);
            if (dj(i3)) {
                i2 += ycx() ? this.ea : this.ok;
            }
            if (lt(i3)) {
                i2 += ycx() ? this.ea : this.ok;
            }
            i2 += syaVar.ul;
        }
        return i2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.lud ludVar = this.wie;
        if (ludVar != null) {
            ludVar.ul();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.lud ludVar = this.wie;
        if (ludVar != null) {
            ludVar.fby();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.fby == null && this.ul == null) {
            return;
        }
        if (this.jw == 0 && this.jc == 0) {
            return;
        }
        int iYcx = ul.ycx(this);
        int i2 = this.ycx;
        if (i2 == 0) {
            ycx(canvas, iYcx == 1, this.zb == 2);
            return;
        }
        if (i2 == 1) {
            ycx(canvas, iYcx != 1, this.zb == 2);
            return;
        }
        if (i2 == 2) {
            boolean z = iYcx == 1;
            if (this.zb == 2) {
                z = !z;
            }
            zb(canvas, z, false);
            return;
        }
        if (i2 != 3) {
            return;
        }
        boolean z2 = iYcx == 1;
        if (this.zb == 2) {
            z2 = !z2;
        }
        zb(canvas, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        boolean z2;
        com.bytedance.adsdk.ugeno.lud ludVar = this.wie;
        if (ludVar != null) {
            ludVar.lt();
        }
        int iYcx = ul.ycx(this);
        int i6 = this.ycx;
        if (i6 == 0) {
            ycx(iYcx == 1, i2, i3, i4, i5);
        } else if (i6 == 1) {
            ycx(iYcx != 1, i2, i3, i4, i5);
        } else if (i6 == 2) {
            z2 = iYcx == 1;
            if (this.zb == 2) {
                z2 = !z2;
            }
            ycx(z2, false, i2, i3, i4, i5);
        } else {
            if (i6 != 3) {
                cp.h(this.ycx, "Invalid flex direction is set: ");
                return;
            }
            z2 = iYcx == 1;
            if (this.zb == 2) {
                z2 = !z2;
            }
            ycx(z2, true, i2, i3, i4, i5);
        }
        com.bytedance.adsdk.ugeno.lud ludVar2 = this.wie;
        if (ludVar2 != null) {
            ludVar2.ycx(i2, i3, i4, i5);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        com.bytedance.adsdk.ugeno.lud ludVar = this.wie;
        if (ludVar != null) {
            int[] iArrYcx = ludVar.ycx(i2, i3);
            ycx(iArrYcx[0], iArrYcx[1]);
        } else {
            ycx(i2, i3);
        }
        com.bytedance.adsdk.ugeno.lud ludVar2 = this.wie;
        if (ludVar2 != null) {
            ludVar2.lud();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        com.bytedance.adsdk.ugeno.lud ludVar = this.wie;
        if (ludVar != null) {
            ludVar.zb(i2, i3, i4, i5);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        com.bytedance.adsdk.ugeno.lud ludVar = this.wie;
        if (ludVar != null) {
            ludVar.ycx(z);
        }
    }

    public void setAlignContent(int i2) {
        if (this.lud != i2) {
            this.lud = i2;
            requestLayout();
        }
    }

    public void setAlignItems(int i2) {
        if (this.dj != i2) {
            this.dj = i2;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.ul) {
            return;
        }
        this.ul = drawable;
        if (drawable != null) {
            this.ea = drawable.getIntrinsicHeight();
        } else {
            this.ea = 0;
        }
        zb();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.fby) {
            return;
        }
        this.fby = drawable;
        if (drawable != null) {
            this.ok = drawable.getIntrinsicWidth();
        } else {
            this.ok = 0;
        }
        zb();
        requestLayout();
    }

    public void setFlexDirection(int i2) {
        if (this.ycx != i2) {
            this.ycx = i2;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public void setFlexLines(List<sya> list) {
        this.dy = list;
    }

    public void setFlexWrap(int i2) {
        if (this.zb != i2) {
            this.zb = i2;
            requestLayout();
        }
    }

    public void setJustifyContent(int i2) {
        if (this.sya != i2) {
            this.sya = i2;
            requestLayout();
        }
    }

    public void setMaxLine(int i2) {
        if (this.lt != i2) {
            this.lt = i2;
            requestLayout();
        }
    }

    public void setShowDivider(int i2) {
        setShowDividerVertical(i2);
        setShowDividerHorizontal(i2);
    }

    public void setShowDividerHorizontal(int i2) {
        if (i2 != this.jw) {
            this.jw = i2;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i2) {
        if (i2 != this.jc) {
            this.jc = i2;
            requestLayout();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx extends ViewGroup.MarginLayoutParams implements zb {
        public static final Parcelable.Creator<ycx> CREATOR = new Parcelable.Creator<ycx>() { // from class: com.bytedance.adsdk.ugeno.lt.lud.ycx.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public ycx createFromParcel(Parcel parcel) {
                return new ycx(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public ycx[] newArray(int i2) {
                return new ycx[i2];
            }
        };
        private int dj;
        private int fby;
        private boolean jc;
        private int jw;
        private int lt;
        private float lud;
        private float sya;
        private int ul;
        private int ycx;
        private float zb;

        public ycx(Parcel parcel) {
            super(0, 0);
            this.ycx = 1;
            this.zb = 0.0f;
            this.sya = 0.0f;
            this.dj = -1;
            this.lud = -1.0f;
            this.lt = -1;
            this.ul = -1;
            this.fby = FlexItem.MAX_SIZE;
            this.jw = FlexItem.MAX_SIZE;
            this.ycx = parcel.readInt();
            this.zb = parcel.readFloat();
            this.sya = parcel.readFloat();
            this.dj = parcel.readInt();
            this.lud = parcel.readFloat();
            this.lt = parcel.readInt();
            this.ul = parcel.readInt();
            this.fby = parcel.readInt();
            this.jw = parcel.readInt();
            this.jc = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public float dj() {
            return this.zb;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public int dy() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public boolean ea() {
            return this.jc;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public int fby() {
            return this.ul;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public int jc() {
            return this.jw;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public int jw() {
            return this.fby;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public int lt() {
            return this.dj;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public float lud() {
            return this.sya;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public float ok() {
            return this.lud;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public int ry() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public int sya() {
            return this.ycx;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public int syc() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public int ul() {
            return this.lt;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.ycx);
            parcel.writeFloat(this.zb);
            parcel.writeFloat(this.sya);
            parcel.writeInt(this.dj);
            parcel.writeFloat(this.lud);
            parcel.writeInt(this.lt);
            parcel.writeInt(this.ul);
            parcel.writeInt(this.fby);
            parcel.writeInt(this.jw);
            parcel.writeByte(this.jc ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public int xkz() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public int ycx() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public int zb() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        public void dj(int i2) {
            this.dj = i2;
        }

        public void sya(int i2) {
            this.ycx = i2;
        }

        public void ycx(float f) {
            this.zb = f;
        }

        public void zb(float f) {
            this.sya = f;
        }

        public void sya(float f) {
            this.lud = f;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public void ycx(int i2) {
            this.lt = i2;
        }

        @Override // com.bytedance.adsdk.ugeno.lt.zb
        public void zb(int i2) {
            this.ul = i2;
        }

        public ycx(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.ycx = 1;
            this.zb = 0.0f;
            this.sya = 0.0f;
            this.dj = -1;
            this.lud = -1.0f;
            this.lt = -1;
            this.ul = -1;
            this.fby = FlexItem.MAX_SIZE;
            this.jw = FlexItem.MAX_SIZE;
        }

        public ycx(int i2, int i3) {
            super(new ViewGroup.LayoutParams(i2, i3));
            this.ycx = 1;
            this.zb = 0.0f;
            this.sya = 0.0f;
            this.dj = -1;
            this.lud = -1.0f;
            this.lt = -1;
            this.ul = -1;
            this.fby = FlexItem.MAX_SIZE;
            this.jw = FlexItem.MAX_SIZE;
        }

        public ycx(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.ycx = 1;
            this.zb = 0.0f;
            this.sya = 0.0f;
            this.dj = -1;
            this.lud = -1.0f;
            this.lt = -1;
            this.ul = -1;
            this.fby = FlexItem.MAX_SIZE;
            this.jw = FlexItem.MAX_SIZE;
        }

        public ycx(ycx ycxVar) {
            super((ViewGroup.MarginLayoutParams) ycxVar);
            this.ycx = 1;
            this.zb = 0.0f;
            this.sya = 0.0f;
            this.dj = -1;
            this.lud = -1.0f;
            this.lt = -1;
            this.ul = -1;
            this.fby = FlexItem.MAX_SIZE;
            this.jw = FlexItem.MAX_SIZE;
            this.ycx = ycxVar.ycx;
            this.zb = ycxVar.zb;
            this.sya = ycxVar.sya;
            this.dj = ycxVar.dj;
            this.lud = ycxVar.lud;
            this.lt = ycxVar.lt;
            this.ul = ycxVar.ul;
            this.fby = ycxVar.fby;
            this.jw = ycxVar.jw;
            this.jc = ycxVar.jc;
        }
    }

    private boolean lud(int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.dy.get(i3).zb() > 0) {
                return false;
            }
        }
        return true;
    }

    public View sya(int i2) {
        if (i2 < 0) {
            return null;
        }
        int[] iArr = this.ry;
        if (i2 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i2]);
    }

    private boolean dj(int i2, int i3) {
        if (lud(i2, i3)) {
            if (ycx()) {
                return (this.jc & 1) != 0;
            }
            return (this.jw & 1) != 0;
        }
        if (ycx()) {
            return (this.jc & 2) != 0;
        }
        return (this.jw & 2) != 0;
    }

    private void zb(int i2, int i3) {
        this.dy.clear();
        this.pmi.ycx();
        this.syc.ycx(this.pmi, i2, i3);
        this.dy = this.pmi.ycx;
        this.syc.ycx(i2, i3);
        if (this.dj == 3) {
            for (sya syaVar : this.dy) {
                int iMax = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < syaVar.fby; i4++) {
                    View viewSya = sya(syaVar.syc + i4);
                    if (viewSya != null && viewSya.getVisibility() != 8) {
                        ycx ycxVar = (ycx) viewSya.getLayoutParams();
                        int i5 = this.zb;
                        int i6 = syaVar.ok;
                        if (i5 != 2) {
                            iMax = Math.max(iMax, viewSya.getMeasuredHeight() + Math.max(i6 - viewSya.getBaseline(), ((ViewGroup.MarginLayoutParams) ycxVar).topMargin) + ((ViewGroup.MarginLayoutParams) ycxVar).bottomMargin);
                        } else {
                            iMax = Math.max(iMax, viewSya.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ycxVar).topMargin + Math.max(viewSya.getBaseline() + (i6 - viewSya.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) ycxVar).bottomMargin));
                        }
                    }
                }
                syaVar.ul = iMax;
            }
        }
        this.syc.zb(i2, i3, getPaddingBottom() + getPaddingTop());
        this.syc.ycx();
        ycx(this.ycx, i2, i3, this.pmi.zb);
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public View zb(int i2) {
        return sya(i2);
    }

    private void zb(Canvas canvas, int i2, int i3, int i4) {
        Drawable drawable = this.ul;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i2, i3, i4 + i2, this.ea + i3);
        this.ul.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public int zb(int i2, int i3, int i4) {
        return ViewGroup.getChildMeasureSpec(i2, i3, i4);
    }

    private void zb() {
        if (this.ul == null && this.fby == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    private void ycx(int i2, int i3) {
        if (this.xkz == null) {
            this.xkz = new SparseIntArray(getChildCount());
        }
        if (this.syc.zb(this.xkz)) {
            this.ry = this.syc.ycx(this.xkz);
        }
        int i4 = this.ycx;
        if (i4 == 0 || i4 == 1) {
            zb(i2, i3);
        } else if (i4 != 2 && i4 != 3) {
            cp.h(this.ycx, "Invalid value for the flex direction is set: ");
        } else {
            sya(i2, i3);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public View ycx(int i2) {
        return getChildAt(i2);
    }

    private void ycx(int i2, int i3, int i4, int i5) {
        int paddingBottom;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (i2 == 0 || i2 == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i2 != 2 && i2 != 3) {
                zg0.p("Invalid flex direction: ".concat(String.valueOf(i2)));
                return;
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i5 = View.combineMeasuredStates(i5, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i3, i5);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i3, i5);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i5 = View.combineMeasuredStates(i5, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i3, i5);
        } else {
            j2b.h("Unknown width mode is set: ".concat(String.valueOf(mode)));
            return;
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < paddingBottom) {
                i5 = View.combineMeasuredStates(i5, 256);
            } else {
                size2 = paddingBottom;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i4, i5);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i4, i5);
        } else if (mode2 == 1073741824) {
            if (size2 < paddingBottom) {
                i5 = View.combineMeasuredStates(i5, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i4, i5);
        } else {
            j2b.h("Unknown height mode is set: ".concat(String.valueOf(mode2)));
            return;
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public boolean ycx() {
        int i2 = this.ycx;
        return i2 == 0 || i2 == 1;
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public int ycx(View view) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    /* JADX WARN: Code duplicated, block: B:57:0x010d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0112  */
    /* JADX WARN: Code duplicated, block: B:61:0x0133  */
    /* JADX WARN: Code duplicated, block: B:62:0x0150  */
    /* JADX WARN: Code duplicated, block: B:64:0x015a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0174  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c8  */
    private void ycx(boolean z, boolean z2, int i2, int i3, int i4, int i5) {
        float measuredHeight;
        float f;
        float f2;
        float fMax;
        int i6;
        int i7;
        int i8;
        View viewSya;
        char c;
        int i9;
        int i10;
        float f3;
        float f4;
        int i11;
        float f5;
        int i12;
        dj djVar;
        sya syaVar;
        dj djVar2;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i13 = i5 - i3;
        int i14 = (i4 - i2) - paddingRight;
        int size = this.dy.size();
        for (int i15 = 0; i15 < size; i15++) {
            sya syaVar2 = this.dy.get(i15);
            if (dj(i15)) {
                int i16 = this.ok;
                paddingLeft += i16;
                i14 -= i16;
            }
            int i17 = i14;
            int i18 = this.sya;
            char c2 = 4;
            int i19 = 1;
            if (i18 == 0) {
                measuredHeight = paddingTop;
                f = i13 - paddingBottom;
            } else if (i18 == 1) {
                int i20 = syaVar2.lud;
                f = i20 - paddingTop;
                measuredHeight = (i13 - i20) + paddingBottom;
            } else {
                if (i18 == 2) {
                    int i21 = syaVar2.lud;
                    measuredHeight = paddingTop + ((i13 - i21) / 2.0f);
                    f = (i13 - paddingBottom) - ((i13 - i21) / 2.0f);
                } else if (i18 == 3) {
                    measuredHeight = paddingTop;
                    int iZb = syaVar2.zb();
                    f2 = (i13 - syaVar2.lud) / (iZb != 1 ? iZb - 1 : 1.0f);
                    f = i13 - paddingBottom;
                } else if (i18 == 4) {
                    int iZb2 = syaVar2.zb();
                    f2 = iZb2 != 0 ? (i13 - syaVar2.lud) / iZb2 : 0.0f;
                    float f6 = f2 / 2.0f;
                    measuredHeight = paddingTop + f6;
                    f = (i13 - paddingBottom) - f6;
                } else if (i18 == 5) {
                    int iZb3 = syaVar2.zb();
                    f2 = iZb3 != 0 ? (i13 - syaVar2.lud) / (iZb3 + 1) : 0.0f;
                    measuredHeight = paddingTop + f2;
                    f = (i13 - paddingBottom) - f2;
                } else {
                    cp.h(this.sya, "Invalid justifyContent is set: ");
                    return;
                }
                fMax = Math.max(f2, 0.0f);
                i6 = 0;
                while (i6 < syaVar2.fby) {
                    i7 = syaVar2.syc + i6;
                    i8 = i19;
                    viewSya = sya(i7);
                    if (viewSya != null) {
                        c = c2;
                        if (viewSya.getVisibility() != 8) {
                            ycx ycxVar = (ycx) viewSya.getLayoutParams();
                            f3 = measuredHeight + ((ViewGroup.MarginLayoutParams) ycxVar).topMargin;
                            f4 = f - ((ViewGroup.MarginLayoutParams) ycxVar).bottomMargin;
                            if (dj(i7, i6)) {
                                i11 = this.ea;
                                float f7 = i11;
                                f3 += f7;
                                f4 -= f7;
                            } else {
                                i11 = 0;
                            }
                            f5 = f4;
                            if (i6 == syaVar2.fby - i8 || (this.jw & 4) <= 0) {
                                i12 = 0;
                            } else {
                                i12 = this.ea;
                            }
                            if (z) {
                                i9 = i6;
                                djVar2 = this.syc;
                                if (z2) {
                                    djVar2.ycx(viewSya, syaVar2, true, i17 - viewSya.getMeasuredWidth(), Math.round(f5) - viewSya.getMeasuredHeight(), i17, Math.round(f5));
                                } else {
                                    djVar2.ycx(viewSya, syaVar2, true, i17 - viewSya.getMeasuredWidth(), Math.round(f3), i17, viewSya.getMeasuredHeight() + Math.round(f3));
                                }
                                i10 = i17;
                            } else {
                                i9 = i6;
                                i8 = i8;
                                i10 = i17;
                                djVar = this.syc;
                                if (z2) {
                                    djVar.ycx(viewSya, syaVar2, false, paddingLeft, Math.round(f5) - viewSya.getMeasuredHeight(), viewSya.getMeasuredWidth() + paddingLeft, Math.round(f5));
                                } else {
                                    int i22 = paddingLeft;
                                    djVar.ycx(viewSya, syaVar2, false, i22, Math.round(f3), viewSya.getMeasuredWidth() + i22, viewSya.getMeasuredHeight() + Math.round(f3));
                                    paddingLeft = i22;
                                }
                            }
                            measuredHeight = f3 + viewSya.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) ycxVar).bottomMargin;
                            float measuredHeight2 = f5 - ((viewSya.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) ycxVar).topMargin);
                            if (z2) {
                                syaVar = syaVar2;
                                syaVar.ycx(viewSya, 0, i12, 0, i11);
                            } else {
                                syaVar = syaVar2;
                                syaVar.ycx(viewSya, 0, i11, 0, i12);
                            }
                            syaVar2 = syaVar;
                            f = measuredHeight2;
                        }
                        i6 = i9 + 1;
                        c2 = c;
                        i19 = i8;
                        i17 = i10;
                    } else {
                        c = c2;
                    }
                    i9 = i6;
                    i8 = i8;
                    i10 = i17;
                    i6 = i9 + 1;
                    c2 = c;
                    i19 = i8;
                    i17 = i10;
                }
                int i23 = syaVar2.ul;
                paddingLeft += i23;
                i14 = i17 - i23;
            }
            f2 = 0.0f;
            fMax = Math.max(f2, 0.0f);
            i6 = 0;
            while (i6 < syaVar2.fby) {
                i7 = syaVar2.syc + i6;
                i8 = i19;
                viewSya = sya(i7);
                if (viewSya != null) {
                    c = c2;
                    if (viewSya.getVisibility() != 8) {
                        ycx ycxVar2 = (ycx) viewSya.getLayoutParams();
                        f3 = measuredHeight + ((ViewGroup.MarginLayoutParams) ycxVar2).topMargin;
                        f4 = f - ((ViewGroup.MarginLayoutParams) ycxVar2).bottomMargin;
                        if (dj(i7, i6)) {
                            i11 = this.ea;
                            float f8 = i11;
                            f3 += f8;
                            f4 -= f8;
                        } else {
                            i11 = 0;
                        }
                        f5 = f4;
                        if (i6 == syaVar2.fby - i8) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                        }
                        if (z) {
                            i9 = i6;
                            djVar2 = this.syc;
                            if (z2) {
                                djVar2.ycx(viewSya, syaVar2, true, i17 - viewSya.getMeasuredWidth(), Math.round(f5) - viewSya.getMeasuredHeight(), i17, Math.round(f5));
                            } else {
                                djVar2.ycx(viewSya, syaVar2, true, i17 - viewSya.getMeasuredWidth(), Math.round(f3), i17, viewSya.getMeasuredHeight() + Math.round(f3));
                            }
                            i10 = i17;
                        } else {
                            i9 = i6;
                            i8 = i8;
                            i10 = i17;
                            djVar = this.syc;
                            if (z2) {
                                djVar.ycx(viewSya, syaVar2, false, paddingLeft, Math.round(f5) - viewSya.getMeasuredHeight(), viewSya.getMeasuredWidth() + paddingLeft, Math.round(f5));
                            } else {
                                int i24 = paddingLeft;
                                djVar.ycx(viewSya, syaVar2, false, i24, Math.round(f3), viewSya.getMeasuredWidth() + i24, viewSya.getMeasuredHeight() + Math.round(f3));
                                paddingLeft = i24;
                            }
                        }
                        measuredHeight = f3 + viewSya.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) ycxVar2).bottomMargin;
                        float measuredHeight3 = f5 - ((viewSya.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) ycxVar2).topMargin);
                        if (z2) {
                            syaVar = syaVar2;
                            syaVar.ycx(viewSya, 0, i12, 0, i11);
                        } else {
                            syaVar = syaVar2;
                            syaVar.ycx(viewSya, 0, i11, 0, i12);
                        }
                        syaVar2 = syaVar;
                        f = measuredHeight3;
                    }
                    i6 = i9 + 1;
                    c2 = c;
                    i19 = i8;
                    i17 = i10;
                } else {
                    c = c2;
                }
                i9 = i6;
                i8 = i8;
                i10 = i17;
                i6 = i9 + 1;
                c2 = c;
                i19 = i8;
                i17 = i10;
            }
            int i25 = syaVar2.ul;
            paddingLeft += i25;
            i14 = i17 - i25;
        }
    }

    private void ycx(Canvas canvas, boolean z, boolean z2) {
        int i2;
        int i3;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.dy.size();
        for (int i4 = 0; i4 < size; i4++) {
            sya syaVar = this.dy.get(i4);
            for (int i5 = 0; i5 < syaVar.fby; i5++) {
                int i6 = syaVar.syc + i5;
                View viewSya = sya(i6);
                if (viewSya != null && viewSya.getVisibility() != 8) {
                    ycx ycxVar = (ycx) viewSya.getLayoutParams();
                    if (dj(i6, i5)) {
                        if (z) {
                            left = viewSya.getRight() + ((ViewGroup.MarginLayoutParams) ycxVar).rightMargin;
                        } else {
                            left = (viewSya.getLeft() - ((ViewGroup.MarginLayoutParams) ycxVar).leftMargin) - this.ok;
                        }
                        ycx(canvas, left, syaVar.zb, syaVar.ul);
                    }
                    if (i5 == syaVar.fby - 1 && (this.jc & 4) > 0) {
                        if (z) {
                            right = (viewSya.getLeft() - ((ViewGroup.MarginLayoutParams) ycxVar).leftMargin) - this.ok;
                        } else {
                            right = viewSya.getRight() + ((ViewGroup.MarginLayoutParams) ycxVar).rightMargin;
                        }
                        ycx(canvas, right, syaVar.zb, syaVar.ul);
                    }
                }
            }
            if (dj(i4)) {
                if (z2) {
                    i3 = syaVar.dj;
                } else {
                    i3 = syaVar.zb - this.ea;
                }
                zb(canvas, paddingLeft, i3, iMax);
            }
            if (lt(i4) && (this.jw & 4) > 0) {
                if (z2) {
                    i2 = syaVar.zb - this.ea;
                } else {
                    i2 = syaVar.dj;
                }
                zb(canvas, paddingLeft, i2, iMax);
            }
        }
    }

    private void ycx(Canvas canvas, int i2, int i3, int i4) {
        Drawable drawable = this.fby;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i2, i3, this.ok + i2, i4 + i3);
        this.fby.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public int ycx(View view, int i2, int i3) {
        int i4;
        int i5;
        if (ycx()) {
            i4 = dj(i2, i3) ? this.ok : 0;
            if ((this.jc & 4) <= 0) {
                return i4;
            }
            i5 = this.ok;
        } else {
            i4 = dj(i2, i3) ? this.ea : 0;
            if ((this.jw & 4) <= 0) {
                return i4;
            }
            i5 = this.ea;
        }
        return i4 + i5;
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public void ycx(sya syaVar) {
        if (ycx()) {
            if ((this.jc & 4) > 0) {
                int i2 = syaVar.lud;
                int i3 = this.ok;
                syaVar.lud = i2 + i3;
                syaVar.lt += i3;
                return;
            }
            return;
        }
        if ((this.jw & 4) > 0) {
            int i4 = syaVar.lud;
            int i5 = this.ea;
            syaVar.lud = i4 + i5;
            syaVar.lt += i5;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public int ycx(int i2, int i3, int i4) {
        return ViewGroup.getChildMeasureSpec(i2, i3, i4);
    }

    @Override // com.bytedance.adsdk.ugeno.lt.ycx
    public void ycx(View view, int i2, int i3, sya syaVar) {
        if (dj(i2, i3)) {
            if (ycx()) {
                int i4 = syaVar.lud;
                int i5 = this.ok;
                syaVar.lud = i4 + i5;
                syaVar.lt += i5;
                return;
            }
            int i6 = syaVar.lud;
            int i7 = this.ea;
            syaVar.lud = i6 + i7;
            syaVar.lt += i7;
        }
    }

    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        this.wie = syaVar;
    }
}
