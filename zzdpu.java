package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdpu implements zzbqs {
    private final WeakReference zza;

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final void zza(Object obj, Map map) {
        zzdpy zzdpyVar = (zzdpy) this.zza.get();
        if (zzdpyVar != null && "_ac".equals((String) map.get("eventName"))) {
            zzdpyVar.zzD().onAdClicked();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmz)).booleanValue()) {
                zzdpyVar.zzE().zzdv();
                if (TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                    return;
                }
                zzdpyVar.zzE().zzdU();
            }
        }
    }
}
