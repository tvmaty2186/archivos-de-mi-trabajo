package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzela implements zzfqw {
    private final zzeko zza;
    private final zzeks zzb;

    public zzela(zzeko zzekoVar, zzeks zzeksVar) {
        this.zza = zzekoVar;
        this.zzb = zzeksVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfqw
    public final void zzdN(zzfqp zzfqpVar, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhu)).booleanValue()) {
            if (zzfqp.RENDERER == zzfqpVar) {
                this.zza.zzg(com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime());
                return;
            }
            if (zzfqp.PRELOADED_LOADER == zzfqpVar || zzfqp.SERVER_TRANSACTION == zzfqpVar) {
                zzeko zzekoVar = this.zza;
                zzekoVar.zza(com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime());
                final zzeks zzeksVar = this.zzb;
                final long jZzb = zzekoVar.zzb();
                zzeksVar.zza.zza(new zzfpv() { // from class: com.google.android.gms.internal.ads.zzekr
                    @Override // com.google.android.gms.internal.ads.zzfpv
                    public final /* synthetic */ Object zza(Object obj) {
                        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                        if (zzeksVar.zzf()) {
                            return null;
                        }
                        long j = jZzb;
                        zzbiw.zzaf.zza.C0160zza c0160zzaZzz = zzbiw.zzaf.zza.zzz();
                        c0160zzaZzz.zzad(j);
                        byte[] bArrZzaN = c0160zzaZzz.zzbu().zzaN();
                        zzekz.zzf(sQLiteDatabase, false, false);
                        zzekz.zze(sQLiteDatabase, j, bArrZzaN);
                        return null;
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfqw
    public final void zzdO(zzfqp zzfqpVar, String str, Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhu)).booleanValue() && zzfqp.RENDERER == zzfqpVar) {
            zzeko zzekoVar = this.zza;
            if (zzekoVar.zzh() != 0) {
                zzekoVar.zzi(com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - zzekoVar.zzh());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfqw
    public final void zzdP(zzfqp zzfqpVar, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhu)).booleanValue() && zzfqp.RENDERER == zzfqpVar) {
            zzeko zzekoVar = this.zza;
            if (zzekoVar.zzh() != 0) {
                zzekoVar.zzi(com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - zzekoVar.zzh());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfqw
    public final void zzdM(zzfqp zzfqpVar, String str) {
    }
}
