package com.google.android.material.slider;

import android.animation.ValueAnimator;
import defpackage.d7b;
import defpackage.ho;
import defpackage.jfa;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ BaseSlider a;

    public b(BaseSlider baseSlider) {
        this.a = baseSlider;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        BaseSlider baseSlider = this.a;
        ArrayList arrayList = baseSlider.l;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jfa jfaVar = (jfa) obj;
            jfaVar.N = 1.2f;
            jfaVar.L = fFloatValue;
            jfaVar.M = fFloatValue;
            jfaVar.O = ho.b(0.0f, 1.0f, 0.19f, 1.0f, fFloatValue);
            jfaVar.invalidateSelf();
        }
        WeakHashMap weakHashMap = d7b.a;
        baseSlider.postInvalidateOnAnimation();
    }
}
