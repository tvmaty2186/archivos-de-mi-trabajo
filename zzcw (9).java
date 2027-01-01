package com.google.ads.interactivemedia.v3.impl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzcw extends AnimatorListenerAdapter {
    final /* synthetic */ ViewGroup zza;

    public zzcw(zzda zzdaVar, ViewGroup viewGroup) {
        this.zza = viewGroup;
        Objects.requireNonNull(zzdaVar);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.zza;
        viewGroup.setVisibility(8);
        viewGroup.removeAllViews();
    }
}
