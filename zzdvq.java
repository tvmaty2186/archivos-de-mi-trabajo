package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import com.google.android.gms.ads.nativead.NativeCustomFormatAd;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdvq implements zzbmt {
    final /* synthetic */ String zza = NativeCustomFormatAd.ASSET_NAME_VIDEO;
    final /* synthetic */ zzdvr zzb;

    public zzdvq(zzdvr zzdvrVar, String str) {
        Objects.requireNonNull(zzdvrVar);
        this.zzb = zzdvrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final void zza() {
        zzdvr zzdvrVar = this.zzb;
        if (zzdvrVar.zzb() != null) {
            zzdvrVar.zzb().zza(this.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final JSONObject zzc() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final JSONObject zzd() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final void zzb(MotionEvent motionEvent) {
    }
}
