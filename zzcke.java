package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Releasable;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzcke implements Releasable {
    protected final Context zza;
    protected final String zzb;
    protected final WeakReference zzc;

    public zzcke(zzcir zzcirVar) {
        Context context = zzcirVar.getContext();
        this.zza = context;
        this.zzb = com.google.android.gms.ads.internal.zzt.zzc().zze(context, zzcirVar.zzs().afmaVersion);
        this.zzc = new WeakReference(zzcirVar);
    }

    public abstract boolean zze(String str);

    public boolean zzf(String str, String[] strArr) {
        return zze(str);
    }

    public boolean zzg(String str, String[] strArr, zzcjw zzcjwVar) {
        return zze(str);
    }

    public abstract void zzl();

    public final void zzm(String str, String str2, long j, long j2, boolean z, long j3, long j4, long j5, int i2, int i3) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcjz(this, str, str2, j, j2, j3, j4, j5, z, i2, i3));
    }

    public final void zzn(String str, String str2, int i2, int i3, long j, long j2, boolean z, int i4, int i5) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcka(this, str, str2, i2, i3, j, j2, z, i4, i5));
    }

    public final void zzo(String str, String str2, int i2) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzckb(this, str, str2, i2));
    }

    public final void zzp(String str, String str2, long j) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzckc(this, str, str2, j));
    }

    public final void zzq(String str, @Nullable String str2, String str3, @Nullable String str4) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzckd(this, str, str2, str3, str4));
    }

    public final /* synthetic */ void zzw(String str, Map map) {
        zzcir zzcirVar = (zzcir) this.zzc.get();
        if (zzcirVar != null) {
            zzcirVar.zze("onPrecacheEvent", map);
        }
    }

    @Override // com.google.android.gms.common.api.Releasable
    public void release() {
    }

    public void zzh(int i2) {
    }

    public void zzi(int i2) {
    }

    public void zzj(int i2) {
    }

    public void zzk(int i2) {
    }
}
