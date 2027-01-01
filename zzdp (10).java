package com.google.ads.interactivemedia.v3.internal;

import android.os.AsyncTask;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzdp extends AsyncTask {
    private zzdq zza;
    protected final zzdh zzd;

    public zzdp(zzdh zzdhVar) {
        this.zzd = zzdhVar;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        zzdq zzdqVar = this.zza;
        if (zzdqVar != null) {
            zzdqVar.zzb(this);
        }
    }

    public final void zzb(zzdq zzdqVar) {
        this.zza = zzdqVar;
    }
}
