package com.google.android.gms.internal.ads;

import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfnz implements zzfny {
    private final ConcurrentHashMap zza;
    private final zzfof zzb;
    private final zzfob zzc = new zzfob();

    public zzfnz(zzfof zzfofVar) {
        this.zza = new ConcurrentHashMap(zzfofVar.zzd);
        this.zzb = zzfofVar;
    }

    private final void zzf() {
        Parcelable.Creator<zzfof> creator = zzfof.CREATOR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhA)).booleanValue()) {
            StringBuilder sb = new StringBuilder();
            zzfof zzfofVar = this.zzb;
            sb.append(zzfofVar.zzb);
            sb.append(" PoolCollection");
            sb.append(this.zzc.zzg());
            int i2 = 0;
            for (Map.Entry entry : this.zza.entrySet()) {
                i2++;
                sb.append(i2);
                sb.append(". ");
                sb.append(entry.getValue());
                sb.append(SubSlotAdStatusManager.SPLIT_S);
                sb.append(((zzfoi) entry.getKey()).hashCode());
                sb.append("    ");
                for (int i3 = 0; i3 < ((zzfnx) entry.getValue()).zzc(); i3++) {
                    sb.append("[O]");
                }
                for (int iZzc = ((zzfnx) entry.getValue()).zzc(); iZzc < zzfofVar.zzd; iZzc++) {
                    sb.append("[ ]");
                }
                sb.append("\n");
                sb.append(((zzfnx) entry.getValue()).zzg());
                sb.append("\n");
            }
            while (i2 < zzfofVar.zzc) {
                i2++;
                sb.append(i2);
                sb.append(".\n");
            }
            String string = sb.toString();
            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd(string);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfny
    @Nullable
    public final synchronized zzfoh zza(zzfoi zzfoiVar) {
        zzfoh zzfohVarZzb;
        try {
            zzfnx zzfnxVar = (zzfnx) this.zza.get(zzfoiVar);
            if (zzfnxVar != null) {
                zzfohVarZzb = zzfnxVar.zzb();
                if (zzfohVarZzb == null) {
                    this.zzc.zzb();
                }
                zzfov zzfovVarZzh = zzfnxVar.zzh();
                if (zzfohVarZzb != null) {
                    zzbiw.zzb.zzc zzcVarZzs = zzbiw.zzb.zzs();
                    zzbiw.zzb.zza.C0161zza c0161zzaZzs = zzbiw.zzb.zza.zzs();
                    c0161zzaZzs.zzc(zzbiw.zzb.zzd.IN_MEMORY);
                    zzbiw.zzb.zze.zza zzaVarZzq = zzbiw.zzb.zze.zzq();
                    zzaVarZzq.zzc(zzfovVarZzh.zza);
                    zzaVarZzq.zzg(zzfovVarZzh.zzb);
                    c0161zzaZzs.zzh(zzaVarZzq);
                    zzcVarZzs.zzh(c0161zzaZzs);
                    zzfohVarZzb.zza.zza().zzd().zzj(zzcVarZzs.zzbu());
                }
                zzf();
            } else {
                this.zzc.zza();
                zzf();
                zzfohVarZzb = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzfohVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfny
    public final synchronized boolean zzb(zzfoi zzfoiVar, zzfoh zzfohVar) {
        boolean zZza;
        try {
            ConcurrentHashMap concurrentHashMap = this.zza;
            zzfnx zzfnxVar = (zzfnx) concurrentHashMap.get(zzfoiVar);
            zzfohVar.zzd = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
            if (zzfnxVar == null) {
                zzfof zzfofVar = this.zzb;
                zzfnx zzfnxVar2 = new zzfnx(zzfofVar.zzd, zzfofVar.zze * 1000);
                if (concurrentHashMap.size() == zzfofVar.zzc) {
                    int i2 = zzfofVar.zzg;
                    int i3 = i2 - 1;
                    zzfoi zzfoiVar2 = null;
                    if (i2 == 0) {
                        throw null;
                    }
                    long jZzd = Long.MAX_VALUE;
                    if (i3 == 0) {
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            if (((zzfnx) entry.getValue()).zzd() < jZzd) {
                                jZzd = ((zzfnx) entry.getValue()).zzd();
                                zzfoiVar2 = (zzfoi) entry.getKey();
                            }
                        }
                        if (zzfoiVar2 != null) {
                            concurrentHashMap.remove(zzfoiVar2);
                        }
                    } else if (i3 == 1) {
                        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                            if (((zzfnx) entry2.getValue()).zze() < jZzd) {
                                jZzd = ((zzfnx) entry2.getValue()).zze();
                                zzfoiVar2 = (zzfoi) entry2.getKey();
                            }
                        }
                        if (zzfoiVar2 != null) {
                            concurrentHashMap.remove(zzfoiVar2);
                        }
                    } else if (i3 == 2) {
                        int iZzf = Integer.MAX_VALUE;
                        for (Map.Entry entry3 : concurrentHashMap.entrySet()) {
                            if (((zzfnx) entry3.getValue()).zzf() < iZzf) {
                                iZzf = ((zzfnx) entry3.getValue()).zzf();
                                zzfoiVar2 = (zzfoi) entry3.getKey();
                            }
                        }
                        if (zzfoiVar2 != null) {
                            concurrentHashMap.remove(zzfoiVar2);
                        }
                    }
                    this.zzc.zzd();
                }
                concurrentHashMap.put(zzfoiVar, zzfnxVar2);
                this.zzc.zzc();
                zzfnxVar = zzfnxVar2;
            }
            zZza = zzfnxVar.zza(zzfohVar);
            zzfob zzfobVar = this.zzc;
            zzfobVar.zze();
            zzfoa zzfoaVarZzf = zzfobVar.zzf();
            zzfov zzfovVarZzh = zzfnxVar.zzh();
            zzbiw.zzb.zzc zzcVarZzs = zzbiw.zzb.zzs();
            zzbiw.zzb.zza.C0161zza c0161zzaZzs = zzbiw.zzb.zza.zzs();
            c0161zzaZzs.zzc(zzbiw.zzb.zzd.IN_MEMORY);
            zzbiw.zzb.zzg.zza zzaVarZzs = zzbiw.zzb.zzg.zzs();
            zzaVarZzs.zzc(zzfoaVarZzf.zza);
            zzaVarZzs.zzg(zzfoaVarZzf.zzb);
            zzaVarZzs.zzk(zzfovVarZzh.zzb);
            c0161zzaZzs.zzn(zzaVarZzs);
            zzcVarZzs.zzh(c0161zzaZzs);
            zzfohVar.zza.zza().zzd().zzk(zzcVarZzs.zzbu());
            zzf();
        } catch (Throwable th) {
            throw th;
        }
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzfny
    public final synchronized boolean zzc(zzfoi zzfoiVar) {
        zzfnx zzfnxVar = (zzfnx) this.zza.get(zzfoiVar);
        if (zzfnxVar == null) {
            return true;
        }
        return zzfnxVar.zzc() < this.zzb.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzfny
    @Deprecated
    public final zzfoi zzd(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, com.google.android.gms.ads.internal.client.zzx zzxVar) {
        zzfof zzfofVar = this.zzb;
        return new zzfoj(zzmVar, str, new zzcck(zzfofVar.zza).zza().zzj, zzfofVar.zzf, zzxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfny
    public final zzfof zze() {
        return this.zzb;
    }
}
