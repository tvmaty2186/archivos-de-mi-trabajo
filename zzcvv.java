package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import defpackage.ij6;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcvv implements zzbfr {
    private zzcly zza;
    private final Executor zzb;
    private final zzcvh zzc;
    private final Clock zzd;
    private boolean zze = false;
    private boolean zzf = false;
    private final zzcvk zzg = new zzcvk();

    public zzcvv(Executor executor, zzcvh zzcvhVar, Clock clock) {
        this.zzb = executor;
        this.zzc = zzcvhVar;
        this.zzd = clock;
    }

    private final void zzg() {
        try {
            final JSONObject jSONObjectZzb = this.zzc.zzb(this.zzg);
            if (this.zza != null) {
                this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcvu
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzf(jSONObjectZzb);
                    }
                });
            }
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Failed to call video active view js", e);
        }
    }

    public final void zza(zzcly zzclyVar) {
        this.zza = zzclyVar;
    }

    public final void zzb() {
        this.zze = false;
    }

    public final void zzd() {
        this.zze = true;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzbfr
    public final void zzdk(zzbfq zzbfqVar) {
        boolean z = this.zzf ? false : zzbfqVar.zzj;
        zzcvk zzcvkVar = this.zzg;
        zzcvkVar.zza = z;
        zzcvkVar.zzd = this.zzd.elapsedRealtime();
        zzcvkVar.zzf = zzbfqVar;
        if (this.zze) {
            zzg();
        }
    }

    public final void zze(boolean z) {
        this.zzf = z;
    }

    public final /* synthetic */ void zzf(JSONObject jSONObject) {
        String string = jSONObject.toString();
        String strQ = ij6.q(new StringBuilder(string.length() + 31), "Calling AFMA_updateActiveView(", string, ")");
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzd(strQ);
        this.zza.zzb("AFMA_updateActiveView", jSONObject);
    }
}
