package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.annotation.Nullable;
import defpackage.bxb;
import defpackage.mqb;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcol {

    @Nullable
    private String zza;

    @Nullable
    private zzikj zzb;

    @Nullable
    private zziob zzc;
    private final ScheduledExecutorService zzd;
    private final AtomicBoolean zze = new AtomicBoolean(false);

    public zzcol(zzcny zzcnyVar, ScheduledExecutorService scheduledExecutorService) {
        this.zzd = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final void zze() {
        try {
            String strE = bxb.F("GET_VARIATIONS_HEADER") ? mqb.e() : null;
            if (strE != null && !strE.isEmpty()) {
                this.zza = strE;
                byte[] bArrDecode = Base64.decode(strE, 10);
                this.zzb = zzikj.zzc(bArrDecode, zzigm.zzc());
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkv)).booleanValue()) {
                    this.zzc = zziob.zzc(bArrDecode, zzigm.zzc());
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkt)).booleanValue()) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzks)).booleanValue()) {
                        this.zzd.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcok
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zze();
                            }
                        }, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzku)).intValue(), TimeUnit.MINUTES);
                    }
                }
            }
        } catch (zzihu | IllegalArgumentException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzi(e, "ChromeVariations");
        }
    }

    public final void zza() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzks)).booleanValue() && !this.zze.getAndSet(true)) {
            zze();
        }
    }

    @Nullable
    public final String zzb() {
        zziob zziobVar = this.zzc;
        if (zziobVar != null) {
            return Base64.encodeToString(zziobVar.zzaN(), 10);
        }
        return null;
    }

    @Nullable
    public final String zzc() {
        return this.zza;
    }

    @Nullable
    public final zzikj zzd() {
        return this.zzb;
    }
}
