package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.MobileAds;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzeqm implements zzhed {
    final /* synthetic */ long zza;
    final /* synthetic */ zzflt zzb;
    final /* synthetic */ zzflq zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzftt zze;
    final /* synthetic */ zzfmb zzf;
    final /* synthetic */ zzeqo zzg;

    public zzeqm(zzeqo zzeqoVar, long j, zzflt zzfltVar, zzflq zzflqVar, String str, zzftt zzfttVar, zzfmb zzfmbVar) {
        this.zza = j;
        this.zzb = zzfltVar;
        this.zzc = zzflqVar;
        this.zzd = str;
        this.zze = zzfttVar;
        this.zzf = zzfmbVar;
        Objects.requireNonNull(zzeqoVar);
        this.zzg = zzeqoVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0068, B:33:0x006e, B:35:0x007a, B:39:0x0083, B:40:0x0087, B:42:0x0099, B:43:0x00ba, B:45:0x00c0, B:47:0x00c2, B:55:0x00fa, B:56:0x0101, B:50:0x00df, B:52:0x00e3, B:54:0x00ed), top: B:60:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x007a A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0068, B:33:0x006e, B:35:0x007a, B:39:0x0083, B:40:0x0087, B:42:0x0099, B:43:0x00ba, B:45:0x00c0, B:47:0x00c2, B:55:0x00fa, B:56:0x0101, B:50:0x00df, B:52:0x00e3, B:54:0x00ed), top: B:60:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0099 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0068, B:33:0x006e, B:35:0x007a, B:39:0x0083, B:40:0x0087, B:42:0x0099, B:43:0x00ba, B:45:0x00c0, B:47:0x00c2, B:55:0x00fa, B:56:0x0101, B:50:0x00df, B:52:0x00e3, B:54:0x00ed), top: B:60:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0 A[Catch: all -> 0x0080, DONT_GENERATE, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0068, B:33:0x006e, B:35:0x007a, B:39:0x0083, B:40:0x0087, B:42:0x0099, B:43:0x00ba, B:45:0x00c0, B:47:0x00c2, B:55:0x00fa, B:56:0x0101, B:50:0x00df, B:52:0x00e3, B:54:0x00ed), top: B:60:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0068, B:33:0x006e, B:35:0x007a, B:39:0x0083, B:40:0x0087, B:42:0x0099, B:43:0x00ba, B:45:0x00c0, B:47:0x00c2, B:55:0x00fa, B:56:0x0101, B:50:0x00df, B:52:0x00e3, B:54:0x00ed), top: B:60:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00df A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0068, B:33:0x006e, B:35:0x007a, B:39:0x0083, B:40:0x0087, B:42:0x0099, B:43:0x00ba, B:45:0x00c0, B:47:0x00c2, B:55:0x00fa, B:56:0x0101, B:50:0x00df, B:52:0x00e3, B:54:0x00ed), top: B:60:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        int i2;
        int i3;
        com.google.android.gms.ads.internal.client.zze zzeVarZzb;
        Integer numValueOf;
        com.google.android.gms.ads.internal.client.zze zzeVarZza;
        int i4;
        com.google.android.gms.ads.internal.client.zze zzeVar;
        zzeqo zzeqoVar = this.zzg;
        long jElapsedRealtime = zzeqoVar.zzj().elapsedRealtime() - this.zza;
        if (!(th instanceof TimeoutException)) {
            if (th instanceof zzepw) {
                i2 = 3;
            } else if (th instanceof CancellationException) {
                i3 = 4;
            } else {
                if (!(th instanceof zzfmq)) {
                    if (th instanceof zzefo) {
                        i3 = zzfnl.zza(th).zza == 3 ? 1 : 6;
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcv)).booleanValue() && (th instanceof zzenh) && (zzeVarZzb = ((zzenh) th).zzb()) != null) {
                            numValueOf = Integer.valueOf(zzeVarZzb.zza);
                            i2 = i3;
                        }
                    } else {
                        i2 = 6;
                    }
                    synchronized (zzeqoVar) {
                        try {
                            if (zzeqoVar.zzn()) {
                                zzeqoVar.zzk().zza(this.zzb, this.zzc, i2, th instanceof zzenh ? (zzenh) th : null, jElapsedRealtime);
                                jElapsedRealtime = jElapsedRealtime;
                            }
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjR)).booleanValue()) {
                                zzftx zzftxVarZzl = zzeqoVar.zzl();
                                zzftt zzfttVar = this.zze;
                                zzfmb zzfmbVar = this.zzf;
                                zzflq zzflqVar = this.zzc;
                                zzftxVarZzl.zza(zzfttVar.zza(zzfmbVar, zzflqVar, false, "", "", zzflqVar.zzn, null, null), zzflqVar.zzax);
                            }
                            if (zzeqoVar.zzp()) {
                                return;
                            }
                            LinkedHashMap linkedHashMapZzm = zzeqoVar.zzm();
                            zzflq zzflqVar2 = this.zzc;
                            linkedHashMapZzm.put(zzflqVar2, new zzeqn(this.zzd, zzflqVar2.zzaf, i2, jElapsedRealtime, numValueOf));
                            zzeVarZza = zzfnl.zza(th);
                            i4 = zzeVarZza.zza;
                            if ((i4 != 3 || i4 == 0) && (zzeVar = zzeVarZza.zzd) != null && !zzeVar.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                            }
                            zzeqoVar.zzo().zze(zzflqVar2, jElapsedRealtime, zzeVarZza);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                i3 = 5;
            }
            numValueOf = null;
            synchronized (zzeqoVar) {
                if (zzeqoVar.zzn()) {
                    zzeqoVar.zzk().zza(this.zzb, this.zzc, i2, th instanceof zzenh ? (zzenh) th : null, jElapsedRealtime);
                    jElapsedRealtime = jElapsedRealtime;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjR)).booleanValue()) {
                    zzftx zzftxVarZzl2 = zzeqoVar.zzl();
                    zzftt zzfttVar2 = this.zze;
                    zzfmb zzfmbVar2 = this.zzf;
                    zzflq zzflqVar3 = this.zzc;
                    zzftxVarZzl2.zza(zzfttVar2.zza(zzfmbVar2, zzflqVar3, false, "", "", zzflqVar3.zzn, null, null), zzflqVar3.zzax);
                }
                if (zzeqoVar.zzp()) {
                    return;
                }
                LinkedHashMap linkedHashMapZzm2 = zzeqoVar.zzm();
                zzflq zzflqVar4 = this.zzc;
                linkedHashMapZzm2.put(zzflqVar4, new zzeqn(this.zzd, zzflqVar4.zzaf, i2, jElapsedRealtime, numValueOf));
                zzeVarZza = zzfnl.zza(th);
                i4 = zzeVarZza.zza;
                zzeVarZza = i4 != 3 ? zzfnl.zza(new zzenh(13, zzeVarZza.zzd)) : zzfnl.zza(new zzenh(13, zzeVarZza.zzd));
                zzeqoVar.zzo().zze(zzflqVar4, jElapsedRealtime, zzeVarZza);
            }
        }
        i3 = 2;
        i2 = i3;
        numValueOf = null;
        synchronized (zzeqoVar) {
            if (zzeqoVar.zzn()) {
                zzeqoVar.zzk().zza(this.zzb, this.zzc, i2, th instanceof zzenh ? (zzenh) th : null, jElapsedRealtime);
                jElapsedRealtime = jElapsedRealtime;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjR)).booleanValue()) {
                zzftx zzftxVarZzl3 = zzeqoVar.zzl();
                zzftt zzfttVar3 = this.zze;
                zzfmb zzfmbVar3 = this.zzf;
                zzflq zzflqVar5 = this.zzc;
                zzftxVarZzl3.zza(zzfttVar3.zza(zzfmbVar3, zzflqVar5, false, "", "", zzflqVar5.zzn, null, null), zzflqVar5.zzax);
            }
            if (zzeqoVar.zzp()) {
                return;
            }
            LinkedHashMap linkedHashMapZzm3 = zzeqoVar.zzm();
            zzflq zzflqVar6 = this.zzc;
            linkedHashMapZzm3.put(zzflqVar6, new zzeqn(this.zzd, zzflqVar6.zzaf, i2, jElapsedRealtime, numValueOf));
            zzeVarZza = zzfnl.zza(th);
            i4 = zzeVarZza.zza;
            if (i4 != 3) {
            }
            zzeqoVar.zzo().zze(zzflqVar6, jElapsedRealtime, zzeVarZza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zzb(Object obj) {
        long j;
        zzeqo zzeqoVar = this.zzg;
        long jElapsedRealtime = zzeqoVar.zzj().elapsedRealtime() - this.zza;
        synchronized (zzeqoVar) {
            try {
                if (zzeqoVar.zzn()) {
                    j = jElapsedRealtime;
                    zzeqoVar.zzk().zza(this.zzb, this.zzc, 0, null, j);
                } else {
                    j = jElapsedRealtime;
                }
                if (zzeqoVar.zzp()) {
                    return;
                }
                zzflq zzflqVar = this.zzc;
                if (zzeqoVar.zzi(zzflqVar)) {
                    ((zzeqn) zzeqoVar.zzm().get(zzflqVar)).zzd = j;
                } else {
                    long j2 = j;
                    j = j2;
                    zzeqoVar.zzm().put(zzflqVar, new zzeqn(this.zzd, zzflqVar.zzaf, 0, j2, null));
                }
                zzeqoVar.zzo().zzd(zzflqVar, j, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
