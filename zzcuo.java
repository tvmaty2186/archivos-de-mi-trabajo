package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.InputEvent;
import androidx.annotation.Nullable;
import defpackage.zu5;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcuo {
    zzcbe zza;
    zzcbe zzb;
    private final Context zzc;
    private final com.google.android.gms.ads.internal.util.zzg zzd;
    private final zzemz zze;
    private final zzdxy zzf;
    private final zzher zzg;
    private final Executor zzh;
    private final ScheduledExecutorService zzi;

    public zzcuo(Context context, com.google.android.gms.ads.internal.util.zzg zzgVar, zzemz zzemzVar, zzdxy zzdxyVar, zzher zzherVar, zzher zzherVar2, ScheduledExecutorService scheduledExecutorService) {
        this.zzc = context;
        this.zzd = zzgVar;
        this.zze = zzemzVar;
        this.zzf = zzdxyVar;
        this.zzg = zzherVar;
        this.zzh = zzherVar2;
        this.zzi = scheduledExecutorService;
    }

    public static boolean zzc(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlV));
    }

    private final zu5 zzk(final String str, @Nullable final InputEvent inputEvent, Random random) {
        try {
            if (!str.contains((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlV)) || this.zzd.zzx()) {
                return zzheh.zza(str);
            }
            final Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlW), String.valueOf(random.nextInt(Integer.MAX_VALUE)));
            if (inputEvent != null) {
                return (zzhdy) zzheh.zzh((zzhdy) zzheh.zzj(zzhdy.zzw(this.zze.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzcui
                    @Override // com.google.android.gms.internal.ads.zzhdo
                    public final /* synthetic */ zu5 zza(Object obj) {
                        return this.zza.zze(builderBuildUpon, str, inputEvent, (Integer) obj);
                    }
                }, this.zzh), Throwable.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzcuj
                    @Override // com.google.android.gms.internal.ads.zzhdo
                    public final /* synthetic */ zu5 zza(Object obj) {
                        return this.zza.zzf(builderBuildUpon, (Throwable) obj);
                    }
                }, this.zzg);
            }
            builderBuildUpon.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlX), "11");
            return zzheh.zza(builderBuildUpon.toString());
        } catch (Exception e) {
            return zzheh.zzc(e);
        }
    }

    public final void zza(String str, zzftx zzftxVar, Random random, @Nullable com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zzheh.zzs(zzheh.zzi(zzk(str, this.zzf.zzb(), random), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmb)).intValue(), TimeUnit.MILLISECONDS, this.zzi), new zzcuh(this, zzftxVar, str, zzvVar), this.zzg);
    }

    public final zu5 zzb(final String str, Random random) {
        return TextUtils.isEmpty(str) ? zzheh.zza(str) : zzheh.zzh(zzk(str, this.zzf.zzb(), random), Throwable.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzcun
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzd(str, (Throwable) obj);
            }
        }, this.zzg);
    }

    public final /* synthetic */ zu5 zzd(String str, final Throwable th) {
        this.zzg.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcum
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzh(th);
            }
        });
        return zzheh.zza(str);
    }

    public final /* synthetic */ zu5 zze(final Uri.Builder builder, String str, InputEvent inputEvent, Integer num) {
        if (num.intValue() != 1) {
            builder.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlX), "10");
            return zzheh.zza(builder.toString());
        }
        Uri.Builder builderBuildUpon = builder.build().buildUpon();
        builderBuildUpon.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlY), "1");
        builderBuildUpon.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlX), "12");
        if (str.contains((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlZ))) {
            builderBuildUpon.authority((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzma));
        }
        return (zzhdy) zzheh.zzj(zzhdy.zzw(this.zze.zzb(builderBuildUpon.build(), inputEvent)), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzcuk
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                String str2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlX);
                Uri.Builder builder2 = builder;
                builder2.appendQueryParameter(str2, "12");
                return zzheh.zza(builder2.toString());
            }
        }, this.zzh);
    }

    public final /* synthetic */ zu5 zzf(Uri.Builder builder, final Throwable th) {
        this.zzg.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcul
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzg(th);
            }
        });
        builder.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlX), "9");
        return zzheh.zza(builder.toString());
    }

    public final /* synthetic */ void zzg(Throwable th) {
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmc)).booleanValue();
        Context context = this.zzc;
        if (zBooleanValue) {
            zzcbe zzcbeVarZzc = zzcbc.zzc(context);
            this.zzb = zzcbeVarZzc;
            zzcbeVarZzc.zzh(th, "AttributionReporting");
        } else {
            zzcbe zzcbeVarZza = zzcbc.zza(context);
            this.zza = zzcbeVarZza;
            zzcbeVarZza.zzh(th, "AttributionReportingSampled");
        }
    }

    public final /* synthetic */ void zzh(Throwable th) {
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmc)).booleanValue();
        Context context = this.zzc;
        if (zBooleanValue) {
            zzcbe zzcbeVarZzc = zzcbc.zzc(context);
            this.zzb = zzcbeVarZzc;
            zzcbeVarZzc.zzh(th, "AttributionReporting.getUpdatedUrlAndRegisterSource");
        } else {
            zzcbe zzcbeVarZza = zzcbc.zza(context);
            this.zza = zzcbeVarZza;
            zzcbeVarZza.zzh(th, "AttributionReportingSampled.getUpdatedUrlAndRegisterSource");
        }
    }

    public final /* synthetic */ Context zzi() {
        return this.zzc;
    }

    public final /* synthetic */ zzher zzj() {
        return this.zzg;
    }
}
