package com.google.android.gms.internal.ads;

import android.view.ViewTreeObserver;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfwm implements ViewTreeObserver.OnWindowFocusChangeListener {
    public zzfwm(zzfwn zzfwnVar) {
        Objects.requireNonNull(zzfwnVar);
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        zzfxz.zza();
        zzfxq.zza().zzg();
    }
}
