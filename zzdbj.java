package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.zu5;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdbj implements zzdhi, zzdmv {
    private zzcca zza;
    private final Context zzc;
    private final zzfrw zzd;
    private final VersionInfoParcel zze;
    private final Executor zzf;
    private boolean zzg = false;
    private boolean zzh = false;
    private final AtomicBoolean zzb = new AtomicBoolean();

    public zzdbj(Context context, zzfrw zzfrwVar, VersionInfoParcel versionInfoParcel, Executor executor) {
        this.zzc = context;
        this.zzd = zzfrwVar;
        this.zze = versionInfoParcel;
        this.zzf = executor;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    public final void zzc() {
        zzcca zzccaVar;
        int i2;
        zzbvm zzbvmVarZzb;
        if (!this.zzb.getAndSet(true)) {
            if (((Boolean) zzbls.zzo.zze()).booleanValue()) {
                i2 = 2;
            } else {
                i2 = 3;
                if (!((Boolean) zzbls.zzp.zze()).booleanValue()) {
                    if (((Boolean) zzbls.zzn.zze()).booleanValue()) {
                        try {
                            String strOptString = new JSONObject(com.google.android.gms.ads.internal.zzt.zzh().zzp().zzi().zzd()).optString("local_flag_write");
                            if (TextUtils.equals(strOptString, "client")) {
                                i2 = 2;
                            } else if (!TextUtils.equals(strOptString, NotificationCompat.CATEGORY_SERVICE)) {
                                i2 = 1;
                            }
                        } catch (JSONException unused) {
                        }
                    } else {
                        i2 = 1;
                    }
                }
            }
            int i3 = i2 - 1;
            if (i3 == 1) {
                zzbvmVarZzb = com.google.android.gms.ads.internal.zzt.zzr().zzb(this.zzc, VersionInfoParcel.forPackage(), this.zzd);
            } else if (i3 == 2) {
                zzbvmVarZzb = com.google.android.gms.ads.internal.zzt.zzr().zza(this.zzc, VersionInfoParcel.forPackage(), this.zzd);
            }
            zzbvg zzbvgVar = zzbvj.zza;
            this.zza = new zzccd(this.zzc, zzbvmVarZzb.zza("google.afma.sdkConstants.getSdkConstants", zzbvgVar, zzbvgVar), this.zze, this.zzf);
            this.zzg = true;
        }
        if (this.zzg && (zzccaVar = this.zza) != null) {
            zu5 zu5VarZzb = zzccaVar.zzb();
            if (!this.zzh && ((Boolean) zzblk.zzi.zze()).booleanValue()) {
                zu5VarZzb.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdbi
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzf();
                    }
                }, this.zzf);
            }
            zzcgy.zza(zu5VarZzb, "persistFlagsClient", zzcgv.zzh);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdmv
    public final void zzd(@Nullable com.google.android.gms.ads.nonagon.signalgeneration.zzbc zzbcVar) {
        zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdQ(zzcch zzcchVar) {
        zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzdmv
    public final void zze(@Nullable String str) {
        zzc();
    }

    public final /* synthetic */ void zzf() {
        zzbjc.zze(this.zzc);
        this.zzh = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdR(zzfmb zzfmbVar) {
    }
}
