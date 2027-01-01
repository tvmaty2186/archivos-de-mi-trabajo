package com.bytedance.adsdk.ugeno.yoga.zb;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.lud;
import com.bytedance.adsdk.ugeno.ycx.fby;
import com.bytedance.adsdk.ugeno.ycx.ul;
import com.bytedance.adsdk.ugeno.yoga.dj;
import com.bytedance.adsdk.ugeno.yoga.ea;
import com.bytedance.adsdk.ugeno.yoga.jc;
import com.bytedance.adsdk.ugeno.yoga.jw;
import com.bytedance.adsdk.ugeno.yoga.lt;
import com.bytedance.adsdk.ugeno.yoga.ry;
import com.bytedance.adsdk.ugeno.yoga.xkz;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya extends ViewGroup implements ul, com.bytedance.adsdk.ugeno.zb.zb {
    private fby dj;
    private lud sya;
    private final Map<View, jc> ycx;
    private final jc zb;

    public sya(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.dj = new fby(this);
        jc jcVarYcx = ea.ycx();
        this.zb = jcVarYcx;
        this.ycx = new HashMap();
        jcVarYcx.ycx(this);
        jcVarYcx.ycx((com.bytedance.adsdk.ugeno.yoga.ul) new zb());
        ycx((ycx) generateDefaultLayoutParams(), jcVarYcx, this);
    }

    public static void ycx(ycx ycxVar, jc jcVar, View view) {
        if (view.getResources().getConfiguration().getLayoutDirection() == 1) {
            jcVar.ycx(com.bytedance.adsdk.ugeno.yoga.sya.LTR);
        }
        Drawable background = view.getBackground();
        if (background != null) {
            Rect rect = new Rect();
            if (background.getPadding(rect)) {
                jcVar.zb(dj.LEFT, rect.left);
                jcVar.zb(dj.TOP, rect.top);
                jcVar.zb(dj.RIGHT, rect.right);
                jcVar.zb(dj.BOTTOM, rect.bottom);
            }
        }
        for (int i2 = 0; i2 < ycxVar.ycx.size(); i2++) {
            int iKeyAt = ycxVar.ycx.keyAt(i2);
            float fFloatValue = ycxVar.ycx.valueAt(i2).floatValue();
            if (iKeyAt == 4) {
                jcVar.sya(com.bytedance.adsdk.ugeno.yoga.ycx.ycx(Math.round(fFloatValue)));
            } else if (iKeyAt == 0) {
                jcVar.ycx(com.bytedance.adsdk.ugeno.yoga.ycx.ycx(Math.round(fFloatValue)));
            } else if (iKeyAt == 9) {
                jcVar.zb(com.bytedance.adsdk.ugeno.yoga.ycx.ycx(Math.round(fFloatValue)));
            } else if (iKeyAt == 25) {
                jcVar.ok(fFloatValue);
            } else if (iKeyAt == 8) {
                if (fFloatValue < 0.0f) {
                    jcVar.sya();
                } else {
                    jcVar.sya(fFloatValue);
                }
            } else if (iKeyAt == 1) {
                jcVar.ycx(com.bytedance.adsdk.ugeno.yoga.lud.ycx(Math.round(fFloatValue)));
            } else if (iKeyAt == 6) {
                jcVar.ycx(fFloatValue);
            } else if (iKeyAt == 7) {
                jcVar.zb(fFloatValue);
            } else if (iKeyAt == 16) {
                if (fFloatValue == -1.0f) {
                    jcVar.ul(100.0f);
                } else if (fFloatValue == -2.0f) {
                    jcVar.lud();
                } else {
                    jcVar.lt(fFloatValue);
                }
            } else if (iKeyAt == 18) {
                jcVar.ycx(dj.LEFT, fFloatValue);
            } else if (iKeyAt == 3) {
                jcVar.ycx(lt.ycx(Math.round(fFloatValue)));
            } else if (iKeyAt == 17) {
                jcVar.ycx(dj.TOP, fFloatValue);
            } else if (iKeyAt == 20) {
                jcVar.ycx(dj.RIGHT, fFloatValue);
            } else if (iKeyAt == 19) {
                jcVar.ycx(dj.BOTTOM, fFloatValue);
            } else if (iKeyAt == 28) {
                jcVar.jw(fFloatValue);
            } else if (iKeyAt == 27) {
                jcVar.fby(fFloatValue);
            } else if (iKeyAt == 22) {
                jcVar.zb(dj.LEFT, fFloatValue);
            } else if (iKeyAt == 21) {
                jcVar.zb(dj.TOP, fFloatValue);
            } else if (iKeyAt == 24) {
                jcVar.zb(dj.RIGHT, fFloatValue);
            } else if (iKeyAt == 23) {
                jcVar.zb(dj.BOTTOM, fFloatValue);
            } else if (iKeyAt == 11) {
                jcVar.sya(dj.LEFT, fFloatValue);
            } else if (iKeyAt == 10) {
                jcVar.sya(dj.TOP, fFloatValue);
            } else if (iKeyAt == 13) {
                jcVar.sya(dj.RIGHT, fFloatValue);
            } else if (iKeyAt == 12) {
                jcVar.sya(dj.BOTTOM, fFloatValue);
            } else if (iKeyAt == 14) {
                jcVar.ycx(ry.ycx(Math.round(fFloatValue)));
            } else if (iKeyAt == 15) {
                if (fFloatValue == -1.0f) {
                    jcVar.lud(100.0f);
                } else if (fFloatValue == -2.0f) {
                    jcVar.dj();
                } else {
                    jcVar.dj(fFloatValue);
                }
            } else if (iKeyAt == 2) {
                jcVar.ycx(xkz.ycx(Math.round(fFloatValue)));
            }
        }
    }

    private void zb(jc jcVar, int i2) {
        if (i2 == -1) {
            jcVar.ul(100.0f);
        } else if (i2 == -2) {
            jcVar.lud();
        } else {
            jcVar.lt(i2);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        jc jcVarYcx;
        this.zb.ycx((com.bytedance.adsdk.ugeno.yoga.ul) null);
        if (view instanceof com.bytedance.adsdk.ugeno.yoga.zb.zb) {
            throw null;
        }
        super.addView(view, i2, layoutParams);
        if (this.ycx.containsKey(view)) {
            return;
        }
        if (view instanceof sya) {
            jcVarYcx = ((sya) view).getYogaNode();
        } else {
            jcVarYcx = this.ycx.containsKey(view) ? this.ycx.get(view) : ea.ycx();
            jcVarYcx.ycx(view);
            jcVarYcx.ycx((com.bytedance.adsdk.ugeno.yoga.ul) new zb());
        }
        ycx((ycx) view.getLayoutParams(), jcVarYcx, view);
        this.ycx.put(view, jcVarYcx);
        int visibility = view.getVisibility();
        jc jcVar = this.zb;
        if (visibility == 8) {
            view.setTag(151060224, Integer.valueOf(jcVar.ycx()));
        } else {
            jcVar.ycx(jcVarYcx, jcVar.ycx());
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ycx;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        lud ludVar = this.sya;
        if (ludVar != null) {
            ludVar.zb(canvas);
        }
    }

    public void dj(View view, int i2) {
        int iYcx;
        view.setVisibility(i2);
        try {
            jc jcVar = this.ycx.get(view);
            Object tag = view.getTag(151060224);
            if (i2 != 0) {
                if (i2 != 8 || (iYcx = this.zb.ycx(jcVar)) == -1) {
                    return;
                }
                this.zb.zb(iYcx);
                view.setTag(151060224, Integer.valueOf(iYcx));
                ycx(this.zb);
                return;
            }
            if (tag == null || this.zb.ycx(jcVar) != -1) {
                return;
            }
            int iIntValue = ((Integer) tag).intValue();
            int iYcx2 = this.zb.ycx();
            jc jcVar2 = this.zb;
            if (iIntValue < iYcx2) {
                jcVar2.ycx(this.ycx.get(view), iIntValue);
            } else {
                jcVar2.ycx(this.ycx.get(view), this.zb.ycx());
            }
            ycx(this.zb);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ycx(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ycx(layoutParams);
    }

    public float getBorderRadius() {
        return this.dj.ycx();
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.ul
    public float getRipple() {
        return this.dj.getRipple();
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.ul
    public float getRubIn() {
        return this.dj.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.ul
    public float getShine() {
        return this.dj.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.ul
    public float getStretch() {
        return this.dj.getStretch();
    }

    public jc getYogaNode() {
        return this.zb;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        lud ludVar = this.sya;
        if (ludVar != null) {
            ludVar.ul();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lud ludVar = this.sya;
        if (ludVar != null) {
            ludVar.fby();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        lud ludVar = this.sya;
        if (ludVar != null) {
            ludVar.ycx(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        lud ludVar = this.sya;
        if (ludVar != null) {
            ludVar.lt();
        }
        if (!(getParent() instanceof sya)) {
            ycx(View.MeasureSpec.makeMeasureSpec(i4 - i2, 1073741824), View.MeasureSpec.makeMeasureSpec(i5 - i3, 1073741824));
        }
        ycx(this.zb, 0.0f, 0.0f);
        lud ludVar2 = this.sya;
        if (ludVar2 != null) {
            ludVar2.ycx(i2, i3, i4, i5);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        if (!(getParent() instanceof sya)) {
            ycx(i2, i3);
        }
        lud ludVar = this.sya;
        if (ludVar != null) {
            int[] iArrYcx = ludVar.ycx(i2, i3);
            setMeasuredDimension(iArrYcx[0], iArrYcx[1]);
        } else {
            setMeasuredDimension(Math.round(this.zb.fby()), Math.round(this.zb.jw()));
        }
        lud ludVar2 = this.sya;
        if (ludVar2 != null) {
            ludVar2.lud();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        lud ludVar = this.sya;
        if (ludVar != null) {
            ludVar.zb(i2, i3, i4, i5);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        lud ludVar = this.sya;
        if (ludVar != null) {
            ludVar.ycx(z);
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ycx(getChildAt(i2), false);
        }
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ycx(getChildAt(i2), true);
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        ycx(view, false);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i2) {
        ycx(getChildAt(i2), false);
        super.removeViewAt(i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        ycx(view, true);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            ycx(getChildAt(i4), false);
        }
        super.removeViews(i2, i3);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            ycx(getChildAt(i4), true);
        }
        super.removeViewsInLayout(i2, i3);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        this.dj.ycx(i2);
    }

    public void setBorderRadius(float f) {
        this.dj.ycx(f);
    }

    public void setRipple(float f) {
        fby fbyVar = this.dj;
        if (fbyVar != null) {
            fbyVar.zb(f);
        }
    }

    public void setRubIn(float f) {
        fby fbyVar = this.dj;
        if (fbyVar != null) {
            fbyVar.lud(f);
        }
    }

    public void setShine(float f) {
        fby fbyVar = this.dj;
        if (fbyVar != null) {
            fbyVar.sya(f);
        }
    }

    public void setStretch(float f) {
        fby fbyVar = this.dj;
        if (fbyVar != null) {
            fbyVar.dj(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.zb
    public void sya(View view, int i2) {
        dj(view, i2);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.zb
    public void zb(View view, int i2) {
        jc jcVarYcx;
        if (view == null || (jcVarYcx = ycx(view)) == null) {
            return;
        }
        zb(jcVarYcx, i2);
        view.requestLayout();
    }

    @Override // com.bytedance.adsdk.ugeno.zb.zb
    public void zb(int i2) {
        jc jcVar = this.zb;
        if (jcVar != null) {
            zb(jcVar, i2);
            requestLayout();
        }
    }

    public sya(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb implements com.bytedance.adsdk.ugeno.yoga.ul {
        @Override // com.bytedance.adsdk.ugeno.yoga.ul
        public long ycx(jc jcVar, float f, com.bytedance.adsdk.ugeno.yoga.fby fbyVar, float f2, com.bytedance.adsdk.ugeno.yoga.fby fbyVar2) {
            View view = (View) jcVar.jc();
            if (view == null || (view instanceof sya)) {
                return jw.ycx(0, 0);
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((int) f, ycx(fbyVar)), View.MeasureSpec.makeMeasureSpec((int) f2, ycx(fbyVar2)));
            return jw.ycx(view.getMeasuredWidth(), view.getMeasuredHeight());
        }

        private int ycx(com.bytedance.adsdk.ugeno.yoga.fby fbyVar) {
            if (fbyVar == com.bytedance.adsdk.ugeno.yoga.fby.AT_MOST) {
                return Integer.MIN_VALUE;
            }
            return fbyVar == com.bytedance.adsdk.ugeno.yoga.fby.EXACTLY ? 1073741824 : 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx extends ViewGroup.LayoutParams {
        private float dj;
        private float dy;
        private float ea;
        private float fby;
        private float jc;
        private float jw;
        private float lt;
        private float lud;
        private float ok;
        private float pmi;
        private float ry;
        private float sya;
        private float syc;
        private float uh;
        private float ul;
        private float wie;
        private float xkz;
        SparseArray<Float> ycx;
        SparseArray<String> zb;

        public ycx(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof ycx) {
                ycx ycxVar = (ycx) layoutParams;
                this.ycx = ycxVar.ycx.clone();
                this.zb = ycxVar.zb.clone();
                return;
            }
            this.ycx = new SparseArray<>();
            this.zb = new SparseArray<>();
            if (layoutParams.width >= 0) {
                this.ycx.put(15, Float.valueOf(((ViewGroup.LayoutParams) this).width));
            }
            if (layoutParams.height >= 0) {
                this.ycx.put(16, Float.valueOf(((ViewGroup.LayoutParams) this).height));
            }
        }

        public void dj(float f) {
            this.jc = f;
            this.ycx.put(8, Float.valueOf(f));
        }

        public void dy(float f) {
            this.pmi = f;
            this.ycx.put(27, Float.valueOf(f));
        }

        public void ea(float f) {
            this.sya = f;
            this.ycx.put(17, Float.valueOf(f));
        }

        public void fby(float f) {
            this.xkz = f;
            this.ycx.put(11, Float.valueOf(f));
        }

        public void jc(float f) {
            this.dy = f;
            this.ycx.put(13, Float.valueOf(f));
        }

        public void jw(float f) {
            this.syc = f;
            this.ycx.put(12, Float.valueOf(f));
        }

        public void lt(float f) {
            this.ok = f;
            this.ycx.put(14, Float.valueOf(f));
        }

        public void lud(float f) {
            this.ea = f;
            this.ycx.put(9, Float.valueOf(f));
        }

        public void ok(float f) {
            this.dj = f;
            this.ycx.put(18, Float.valueOf(f));
        }

        public void ry(float f) {
            this.lud = f;
            this.ycx.put(19, Float.valueOf(f));
        }

        public void sya(float f) {
            this.jw = f;
            this.ycx.put(7, Float.valueOf(f));
        }

        public void syc(float f) {
            this.wie = f;
            this.ycx.put(25, Float.valueOf(f));
        }

        public void ul(float f) {
            this.ry = f;
            this.ycx.put(10, Float.valueOf(f));
        }

        public void wie(float f) {
            this.uh = f;
            this.ycx.put(28, Float.valueOf(f));
        }

        public void xkz(float f) {
            this.lt = f;
            this.ycx.put(20, Float.valueOf(f));
        }

        public void ycx(float f) {
            this.ul = f;
            this.ycx.put(5, Float.valueOf(f));
        }

        public void zb(float f) {
            this.fby = f;
            this.ycx.put(6, Float.valueOf(f));
        }

        public ycx(int i2, int i3) {
            super(i2, i3);
            this.ycx = new SparseArray<>();
            this.zb = new SparseArray<>();
            if (i2 == -2 || i2 == -1 || i2 >= 0) {
                this.ycx.put(15, Float.valueOf(i2));
            }
            if (i3 == -2 || i3 == -1 || i3 >= 0) {
                this.ycx.put(16, Float.valueOf(i3));
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.zb
    public void ycx(int i2) {
        jc jcVar = this.zb;
        if (jcVar != null) {
            ycx(jcVar, i2);
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.zb
    public void ycx(View view, int i2) {
        jc jcVarYcx;
        if (view == null || (jcVarYcx = ycx(view)) == null) {
            return;
        }
        ycx(jcVarYcx, i2);
        view.requestLayout();
    }

    private void ycx(jc jcVar, int i2) {
        if (i2 == -1) {
            jcVar.lud(100.0f);
        } else if (i2 == -2) {
            jcVar.dj();
        } else {
            jcVar.dj(i2);
        }
    }

    private void ycx(jc jcVar) {
        if (jcVar.zb() != null) {
            ycx(jcVar.zb());
        } else {
            jcVar.ycx(Float.NaN, Float.NaN);
        }
    }

    private void ycx(View view, boolean z) {
        try {
            jc jcVar = this.ycx.get(view);
            if (jcVar == null) {
                return;
            }
            jc jcVarZb = jcVar.zb();
            for (int i2 = 0; i2 < jcVarZb.ycx(); i2++) {
                if (jcVarZb.ycx(i2).equals(jcVar)) {
                    jcVarZb.zb(i2);
                    break;
                }
            }
            jcVar.ycx((Object) null);
            this.ycx.remove(view);
            if (z) {
                this.zb.ycx(Float.NaN, Float.NaN);
            }
        } catch (Throwable unused) {
        }
    }

    private void ycx(jc jcVar, float f, float f2) {
        View view = (View) jcVar.jc();
        if (view != null && view != this) {
            if (view.getVisibility() == 8) {
                return;
            }
            int iRound = Math.round(jcVar.lt() + f);
            int iRound2 = Math.round(jcVar.ul() + f2);
            view.measure(View.MeasureSpec.makeMeasureSpec(Math.round(jcVar.fby()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(jcVar.jw()), 1073741824));
            view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
        }
        int iYcx = jcVar.ycx();
        for (int i2 = 0; i2 < iYcx; i2++) {
            if (equals(view)) {
                ycx(jcVar.ycx(i2), f, f2);
            } else if (!(view instanceof sya)) {
                ycx(jcVar.ycx(i2), jcVar.lt() + f, jcVar.ul() + f2);
            }
        }
    }

    private void ycx(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        if (mode2 == 1073741824) {
            this.zb.lt(size2);
        }
        if (mode == 1073741824) {
            this.zb.dj(size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.zb.ea(size2);
        }
        if (mode == Integer.MIN_VALUE) {
            this.zb.jc(size);
        }
        this.zb.ycx(Float.NaN, Float.NaN);
    }

    public jc ycx(View view) {
        return this.ycx.get(view);
    }

    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        this.sya = syaVar;
    }
}
