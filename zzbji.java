package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbji {
    private final int zza;
    private final String zzb;
    private final Object zzc;
    private final Object zzd;

    public /* synthetic */ zzbji(int i2, String str, Object obj, Object obj2, byte[] bArr) {
        this.zza = i2;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        com.google.android.gms.ads.internal.client.zzba.zzb().zza(this);
    }

    public static zzbji zzh(int i2, String str, int i3, int i4) {
        return new zzbje(1, str, Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static zzbji zzi(int i2, String str, long j, long j2) {
        return new zzbjf(1, str, Long.valueOf(j), Long.valueOf(j2));
    }

    public static zzbji zzj(int i2, String str, float f, float f2) {
        return new zzbjg(1, str, Float.valueOf(f), Float.valueOf(f2));
    }

    public static zzbji zzk(int i2, String str) {
        zzbjh zzbjhVar = new zzbjh(1, "gads:sdk_core_constants:experiment_id", null, null);
        com.google.android.gms.ads.internal.client.zzba.zzb().zzb(zzbjhVar);
        return zzbjhVar;
    }

    public static zzbji zzl(int i2, String str) {
        zzbjh zzbjhVar = new zzbjh(1, "gads:sdk_core_constants_service:experiment_id", null, null);
        com.google.android.gms.ads.internal.client.zzba.zzb().zzc(zzbjhVar);
        return zzbjhVar;
    }

    public abstract Object zza(Bundle bundle);

    public abstract void zzb(SharedPreferences.Editor editor, Object obj);

    public abstract Object zzc(JSONObject jSONObject);

    public abstract Object zzd(SharedPreferences sharedPreferences);

    public final String zze() {
        return this.zzb;
    }

    public final Object zzf() {
        return com.google.android.gms.ads.internal.client.zzba.zzc().zzb() ? this.zzd : this.zzc;
    }

    public final Object zzg() {
        return com.google.android.gms.ads.internal.client.zzba.zzc().zzd(this);
    }

    public final int zzm() {
        return this.zza;
    }
}
