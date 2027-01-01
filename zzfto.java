package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import defpackage.ij6;
import defpackage.zu5;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfto {
    private final com.google.android.gms.ads.internal.util.client.zzx zza;
    private final com.google.android.gms.ads.internal.util.client.zzu zzb;
    private final zzhes zzc;

    @Nullable
    private final zzftp zzd;

    @Nullable
    private final zzcol zze;

    public zzfto(com.google.android.gms.ads.internal.util.client.zzx zzxVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzhes zzhesVar, @Nullable zzftp zzftpVar, @Nullable zzcol zzcolVar) {
        this.zza = zzxVar;
        this.zzb = zzuVar;
        this.zzc = zzhesVar;
        this.zzd = zzftpVar;
        this.zze = zzcolVar;
    }

    private final zu5 zze(final String str, final long j, final int i2) {
        final String strQ;
        com.google.android.gms.ads.internal.util.client.zzx zzxVar = this.zza;
        if (i2 > zzxVar.zza()) {
            zzftp zzftpVar = this.zzd;
            if (zzftpVar == null || !zzxVar.zzd()) {
                return zzheh.zza(com.google.android.gms.ads.internal.util.client.zzt.RETRIABLE_FAILURE);
            }
            zzftpVar.zza(str, "", 2);
            return zzheh.zza(com.google.android.gms.ads.internal.util.client.zzt.BUFFERED);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkd)).booleanValue()) {
            Uri uri = Uri.parse(str);
            String encodedQuery = uri.getEncodedQuery();
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            builderClearQuery.appendQueryParameter("pa", Integer.toString(i2));
            String strValueOf = String.valueOf(builderClearQuery.build());
            strQ = ij6.q(new StringBuilder(strValueOf.length() + 1 + String.valueOf(encodedQuery).length()), strValueOf, "&", encodedQuery);
        } else {
            strQ = str;
        }
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzftn
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzb(i2, j, str, (com.google.android.gms.ads.internal.util.client.zzt) obj);
            }
        };
        zzhes zzhesVar = this.zzc;
        return j == 0 ? zzheh.zzj(zzhesVar.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzftm
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzd(strQ);
            }
        }), zzhdoVar, zzhesVar) : zzheh.zzj(zzhesVar.schedule(new Callable() { // from class: com.google.android.gms.internal.ads.zzftl
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc(strQ);
            }
        }, j, TimeUnit.MILLISECONDS), zzhdoVar, zzhesVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final com.google.android.gms.ads.internal.util.client.zzt zzd(String str) {
        zzcol zzcolVar;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkv)).booleanValue() || (zzcolVar = this.zze) == null || (!com.google.android.gms.ads.internal.zzt.zzc().zzh(str) && !com.google.android.gms.ads.internal.zzt.zzc().zzi(str))) {
            return this.zzb.zzc(str, null);
        }
        String strZzb = zzcolVar.zzb();
        HashMap map = new HashMap();
        if (strZzb != null) {
            map.put((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkw), strZzb);
        }
        return this.zzb.zzc(str, map);
    }

    public final zu5 zza(String str) {
        if (str != null) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzg)).booleanValue() || !str.isEmpty()) {
                try {
                    return zze(str, 0L, 1);
                } catch (NullPointerException | RejectedExecutionException unused) {
                    return zzheh.zza(com.google.android.gms.ads.internal.util.client.zzt.PERMANENT_FAILURE);
                }
            }
        }
        return zzheh.zza(com.google.android.gms.ads.internal.util.client.zzt.PERMANENT_FAILURE);
    }

    public final /* synthetic */ zu5 zzb(int i2, long j, String str, com.google.android.gms.ads.internal.util.client.zzt zztVar) {
        if (zztVar != com.google.android.gms.ads.internal.util.client.zzt.RETRIABLE_FAILURE) {
            return zzheh.zza(zztVar);
        }
        com.google.android.gms.ads.internal.util.client.zzx zzxVar = this.zza;
        long jZzb = zzxVar.zzb();
        if (i2 != 1) {
            jZzb = (long) (zzxVar.zzc() * j);
        }
        return zze(str, jZzb, i2 + 1);
    }
}
