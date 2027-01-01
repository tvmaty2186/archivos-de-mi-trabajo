package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import defpackage.zu5;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfeu implements zzfdv {
    private final Context zza;
    private final ScheduledExecutorService zzb;
    private final Executor zzc;
    private final int zzd;
    private final boolean zze;
    private final boolean zzf;
    private final zzcfz zzg;

    public zzfeu(zzcfz zzcfzVar, Context context, ScheduledExecutorService scheduledExecutorService, Executor executor, int i2, boolean z, boolean z2) {
        this.zzg = zzcfzVar;
        this.zza = context;
        this.zzb = scheduledExecutorService;
        this.zzc = executor;
        this.zzd = i2;
        this.zze = z;
        this.zzf = z2;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        zzhdy zzhdyVarZzw = zzhdy.zzw(this.zzg.zza(this.zza, this.zzd));
        zzgvq zzgvqVar = new zzgvq() { // from class: com.google.android.gms.internal.ads.zzfet
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzc((AdvertisingIdClient.Info) obj);
            }
        };
        Executor executor = this.zzc;
        return (zzhdy) zzheh.zzg((zzhdy) zzheh.zzi((zzhdy) zzheh.zzk(zzhdyVarZzw, zzgvqVar, executor), ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbP)).longValue(), TimeUnit.MILLISECONDS, this.zzb), Throwable.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzfes
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzd((Throwable) obj);
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 40;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final /* synthetic */ zzfev zzc(AdvertisingIdClient.Info info) {
        zzgey zzgeyVar = new zzgey();
        if (this.zze) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeo)).booleanValue()) {
                Context context = this.zza;
                zzgfc zzgfcVarZzh = zzgfc.zzh(context);
                Objects.requireNonNull(info);
                String id = info.getId();
                Objects.requireNonNull(id);
                zzgeyVar = zzgfcVarZzh.zzj(id, context.getPackageName(), ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzet)).longValue(), this.zzf);
            }
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzen)).booleanValue()) {
                try {
                    Context context2 = this.zza;
                    zzgfc zzgfcVarZzh2 = zzgfc.zzh(context2);
                    Objects.requireNonNull(info);
                    String id2 = info.getId();
                    Objects.requireNonNull(id2);
                    zzgeyVar = zzgfcVarZzh2.zzj(id2, context2.getPackageName(), ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzet)).longValue(), this.zzf);
                } catch (IOException | IllegalArgumentException e) {
                    com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdIdInfoSignalSource.getPaidV1");
                    zzgeyVar = new zzgey();
                }
            }
        }
        return new zzfev(info, null, zzgeyVar);
    }

    public final /* synthetic */ zzfev zzd(Throwable th) {
        com.google.android.gms.ads.internal.client.zzay.zza();
        ContentResolver contentResolver = this.zza.getContentResolver();
        return new zzfev(null, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"), new zzgey());
    }
}
