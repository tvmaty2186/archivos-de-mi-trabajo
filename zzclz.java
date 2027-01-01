package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzclz implements View.OnAttachStateChangeListener {
    final /* synthetic */ zzcer zza;
    final /* synthetic */ zzcmj zzb;

    public zzclz(zzcmj zzcmjVar, zzcer zzcerVar) {
        this.zza = zzcerVar;
        Objects.requireNonNull(zzcmjVar);
        this.zzb = zzcmjVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.zzb.zzZ(view, this.zza, 10);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
