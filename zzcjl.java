package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.common.util.IOUtils;
import defpackage.ho3;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcjl implements zzhw {
    private final Context zza;
    private final zzhw zzb;
    private final String zzc;
    private final int zzd;
    private final boolean zze;
    private InputStream zzf;
    private boolean zzg;
    private Uri zzh;
    private volatile zzbic zzi;
    private boolean zzj = false;
    private boolean zzk = false;
    private zzia zzl;

    public zzcjl(Context context, zzhw zzhwVar, String str, int i2, zziu zziuVar, zzcjk zzcjkVar) {
        this.zza = context;
        this.zzb = zzhwVar;
        this.zzc = str;
        this.zzd = i2;
        new AtomicLong(-1L);
        this.zze = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue();
    }

    private final boolean zzf() {
        if (!this.zze) {
            return false;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfC)).booleanValue() || this.zzj) {
            return ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfD)).booleanValue() && !this.zzk;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzj
    public final int zza(byte[] bArr, int i2, int i3) throws IOException {
        if (this.zzg) {
            InputStream inputStream = this.zzf;
            return inputStream != null ? inputStream.read(bArr, i2, i3) : this.zzb.zza(bArr, i2, i3);
        }
        ho3.h("Attempt to read closed CacheDataSource.");
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    public final long zzb(zzia zziaVar) throws IOException {
        Long l;
        if (this.zzg) {
            ho3.h("Attempt to open an already open CacheDataSource.");
            return 0L;
        }
        this.zzg = true;
        Uri uri = zziaVar.zza;
        this.zzh = uri;
        this.zzl = zziaVar;
        this.zzi = zzbic.zza(uri);
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfz)).booleanValue();
        zzbic zzbicVar = this.zzi;
        zzbhz zzbhzVarZzc = null;
        if (!zBooleanValue) {
            if (zzbicVar != null) {
                this.zzi.zzh = zziaVar.zze;
                this.zzi.zzi = this.zzc;
                this.zzi.zzj = this.zzd;
                zzbhzVarZzc = com.google.android.gms.ads.internal.zzt.zzj().zzc(this.zzi);
            }
            if (zzbhzVarZzc != null && zzbhzVarZzc.zza()) {
                this.zzj = zzbhzVarZzc.zzg();
                this.zzk = zzbhzVarZzc.zze();
                if (!zzf()) {
                    this.zzf = zzbhzVarZzc.zzb();
                    return -1L;
                }
            }
        } else if (zzbicVar != null) {
            this.zzi.zzh = zziaVar.zze;
            this.zzi.zzi = this.zzc;
            this.zzi.zzj = this.zzd;
            if (this.zzi.zzg) {
                l = (Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfB);
            } else {
                l = (Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfA);
            }
            long jLongValue = l.longValue();
            com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();
            com.google.android.gms.ads.internal.zzt.zzz();
            Future futureZza = zzbin.zza(this.zza, this.zzi);
            try {
                try {
                    try {
                        zzbio zzbioVar = (zzbio) futureZza.get(jLongValue, TimeUnit.MILLISECONDS);
                        zzbioVar.zzc();
                        this.zzj = zzbioVar.zzd();
                        this.zzk = zzbioVar.zzf();
                        zzbioVar.zze();
                        if (!zzf()) {
                            this.zzf = zzbioVar.zzb();
                        }
                    } catch (ExecutionException | TimeoutException unused) {
                        futureZza.cancel(false);
                    }
                } catch (InterruptedException unused2) {
                    futureZza.cancel(false);
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable unused3) {
            }
            com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();
            throw null;
        }
        if (this.zzi != null) {
            zzhz zzhzVarZzb = zziaVar.zzb();
            zzhzVarZzb.zza(Uri.parse(this.zzi.zza));
            this.zzl = zzhzVarZzb.zze();
        }
        return this.zzb.zzb(this.zzl);
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    public final Uri zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    public final void zzd() throws IOException {
        if (!this.zzg) {
            ho3.h("Attempt to close an already closed CacheDataSource.");
            return;
        }
        this.zzg = false;
        this.zzh = null;
        InputStream inputStream = this.zzf;
        if (inputStream == null) {
            this.zzb.zzd();
        } else {
            IOUtils.closeQuietly(inputStream);
            this.zzf = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    public final void zze(zziu zziuVar) {
    }
}
