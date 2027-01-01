package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.view.View;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfxq extends zzfxt {

    @SuppressLint({"StaticFieldLeak"})
    private static final zzfxq zzb = new zzfxq();

    private zzfxq() {
    }

    public static zzfxq zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfxt
    public final boolean zzb() {
        Iterator it = zzfxr.zza().zzf().iterator();
        while (it.hasNext()) {
            View viewZzi = ((zzfwk) it.next()).zzi();
            if (viewZzi != null && viewZzi.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfxt
    public final void zzc(boolean z) {
        Iterator it = zzfxr.zza().zze().iterator();
        while (it.hasNext()) {
            ((zzfwk) it.next()).zzg().zzf(z);
        }
    }
}
