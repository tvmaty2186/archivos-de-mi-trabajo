package com.google.android.material.slider;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.newleaf.app.android.victor.R;
import defpackage.f4;
import defpackage.l4;
import defpackage.w34;
import defpackage.wg3;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class f extends wg3 {
    public final BaseSlider q;
    public final Rect r;

    public f(BaseSlider baseSlider) {
        super(baseSlider);
        this.r = new Rect();
        this.q = baseSlider;
    }

    @Override // defpackage.wg3
    public final int p(float f, float f2) {
        int i2 = 0;
        while (true) {
            BaseSlider baseSlider = this.q;
            if (i2 >= baseSlider.getValues().size()) {
                return -1;
            }
            Rect rect = this.r;
            baseSlider.w(i2, rect);
            if (rect.contains((int) f, (int) f2)) {
                return i2;
            }
            i2++;
        }
    }

    @Override // defpackage.wg3
    public final void q(ArrayList arrayList) {
        for (int i2 = 0; i2 < this.q.getValues().size(); i2++) {
            arrayList.add(Integer.valueOf(i2));
        }
    }

    @Override // defpackage.wg3
    public final boolean v(int i2, int i3, Bundle bundle) {
        BaseSlider baseSlider = this.q;
        if (!baseSlider.isEnabled()) {
            return false;
        }
        if (i3 != 4096 && i3 != 8192) {
            if (i3 != 16908349 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                return false;
            }
            float f = bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
            int i4 = BaseSlider.u0;
            if (!baseSlider.u(f, i2)) {
                return false;
            }
            baseSlider.x();
            baseSlider.postInvalidate();
            r(i2);
            return true;
        }
        int i5 = BaseSlider.u0;
        float fRound = baseSlider.V;
        if (fRound == 0.0f) {
            fRound = 1.0f;
        }
        float f2 = (baseSlider.R - baseSlider.Q) / fRound;
        if (f2 > 20.0f) {
            fRound *= Math.round(f2 / 20.0f);
        }
        if (i3 == 8192) {
            fRound = -fRound;
        }
        if (baseSlider.l()) {
            fRound = -fRound;
        }
        if (!baseSlider.u(w34.n(baseSlider.getValues().get(i2).floatValue() + fRound, baseSlider.getValueFrom(), baseSlider.getValueTo()), i2)) {
            return false;
        }
        baseSlider.x();
        baseSlider.postInvalidate();
        r(i2);
        return true;
    }

    @Override // defpackage.wg3
    public final void x(int i2, l4 l4Var) {
        String string;
        l4Var.b(f4.r);
        BaseSlider baseSlider = this.q;
        List<Float> values = baseSlider.getValues();
        float fFloatValue = values.get(i2).floatValue();
        float valueFrom = baseSlider.getValueFrom();
        float valueTo = baseSlider.getValueTo();
        if (baseSlider.isEnabled()) {
            if (fFloatValue > valueFrom) {
                l4Var.a(8192);
            }
            if (fFloatValue < valueTo) {
                l4Var.a(4096);
            }
        }
        l4Var.a.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, valueFrom, valueTo, fFloatValue));
        l4Var.q(SeekBar.class.getName());
        StringBuilder sb = new StringBuilder();
        if (baseSlider.getContentDescription() != null) {
            sb.append(baseSlider.getContentDescription());
            sb.append(",");
        }
        String strG = baseSlider.g(fFloatValue);
        String string2 = baseSlider.getContext().getString(R.string.material_slider_value);
        if (values.size() > 1) {
            if (i2 == baseSlider.getValues().size() - 1) {
                string = baseSlider.getContext().getString(R.string.material_slider_range_end);
            } else {
                string = i2 == 0 ? baseSlider.getContext().getString(R.string.material_slider_range_start) : "";
            }
            string2 = string;
        }
        Locale locale = Locale.US;
        sb.append(string2 + ", " + strG);
        l4Var.u(sb.toString());
        Rect rect = this.r;
        baseSlider.w(i2, rect);
        l4Var.o(rect);
    }
}
