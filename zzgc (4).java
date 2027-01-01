package com.google.android.gms.internal.pal;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzgc {
    private final int zza;
    private final String zzb;
    private final Object zzc;

    public /* synthetic */ zzgc(int i2, String str, Object obj, zzgb zzgbVar) {
        this.zza = i2;
        this.zzb = str;
        this.zzc = obj;
        zzfv.zza().zzb(this);
    }

    public static zzgc zze(int i2, String str, float f) {
        return new zzfz(1, str, Float.valueOf(f));
    }

    public static zzgc zzf(int i2, String str, int i3) {
        return new zzfx(1, str, Integer.valueOf(i3));
    }

    public static zzgc zzg(int i2, String str, long j) {
        return new zzfy(1, str, Long.valueOf(j));
    }

    public static zzgc zzh(int i2, String str, Boolean bool) {
        return new zzfw(i2, str, bool);
    }

    public static zzgc zzi(int i2, String str, String str2) {
        return new zzga(1, str, str2);
    }

    public static zzgc zzj(int i2, String str) {
        zzgc zzgcVarZzi = zzi(1, "gads:sdk_core_constants:experiment_id", null);
        zzfv.zza().zza(zzgcVarZzi);
        return zzgcVarZzi;
    }

    public abstract Object zza(JSONObject jSONObject);

    public abstract Object zzb(Bundle bundle);

    public abstract Object zzc(SharedPreferences sharedPreferences);

    public final int zzd() {
        return this.zza;
    }

    public final Object zzk() {
        return this.zzc;
    }

    public final String zzl() {
        return this.zzb;
    }
}
