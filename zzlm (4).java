package com.google.ads.interactivemedia.v3.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzlm {
    private final int zza;
    private final String zzb;
    private final Object zzc;
    private final Object zzd;

    public /* synthetic */ zzlm(int i2, String str, Object obj, Object obj2, byte[] bArr) {
        this.zza = i2;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        zzld.zzb().zza(this);
    }

    public static zzlm zzf(int i2, String str, int i3, int i4) {
        return new zzli(1, str, Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static zzlm zzg(int i2, String str, long j, long j2) {
        return new zzlj(1, str, Long.valueOf(j), Long.valueOf(j2));
    }

    public static zzlm zzh(int i2, String str, float f, float f2) {
        return new zzlk(1, str, Float.valueOf(f), Float.valueOf(f2));
    }

    public static zzlm zzi(int i2, String str) {
        zzll zzllVar = new zzll(1, "gads:sdk_core_constants:experiment_id", null, null);
        zzld.zzb().zzb(zzllVar);
        return zzllVar;
    }

    public static zzlm zzj(int i2, String str) {
        zzll zzllVar = new zzll(1, "gads:sdk_core_constants_service:experiment_id", null, null);
        zzld.zzb().zzc(zzllVar);
        return zzllVar;
    }

    public abstract Object zza(Bundle bundle);

    public abstract Object zzb(JSONObject jSONObject);

    public abstract Object zzc(SharedPreferences sharedPreferences);

    public final String zzd() {
        return this.zzb;
    }

    public final Object zze() {
        return zzld.zzc().zzb() ? this.zzd : this.zzc;
    }

    public final int zzk() {
        return this.zza;
    }
}
