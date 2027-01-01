package com.google.ads.interactivemedia.v3.impl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzcv extends AnimatorListenerAdapter {
    final /* synthetic */ zzda zza;

    public zzcv(zzda zzdaVar) {
        Objects.requireNonNull(zzdaVar);
        this.zza = zzdaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        zzda zzdaVar = this.zza;
        zzdaVar.zze(zzdaVar.zzf(), JavaScriptMessage.MsgType.pauseAdView);
    }
}
