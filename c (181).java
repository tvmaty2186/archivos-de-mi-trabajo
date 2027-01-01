package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import defpackage.f94;
import defpackage.jfa;
import defpackage.ph6;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class c extends AnimatorListenerAdapter {
    public final /* synthetic */ BaseSlider a;

    public c(BaseSlider baseSlider) {
        this.a = baseSlider;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        BaseSlider baseSlider = this.a;
        ViewGroup viewGroupQ = f94.q(baseSlider);
        ph6 ph6Var = viewGroupQ == null ? null : new ph6(viewGroupQ);
        ArrayList arrayList = baseSlider.l;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ViewOverlay) ph6Var.b).remove((jfa) obj);
        }
    }
}
