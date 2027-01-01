package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzepz {
    private final zzhfd zzc;
    private zzeqp zzf;
    private final String zzh;
    private final int zzi;
    private final zzeqo zzj;
    private zzflq zzk;
    private final Map zza = new HashMap();
    private final List zzb = new ArrayList();
    private final List zzd = new ArrayList();
    private final Set zze = new HashSet();
    private int zzg = Integer.MAX_VALUE;
    private boolean zzl = false;

    public zzepz(zzfmb zzfmbVar, zzeqo zzeqoVar, zzhfd zzhfdVar) {
        this.zzi = zzfmbVar.zzb.zzb.zzr;
        this.zzj = zzeqoVar;
        this.zzc = zzhfdVar;
        this.zzh = zzeqv.zzb(zzfmbVar);
        List list = zzfmbVar.zzb.zza;
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.put((zzflq) list.get(i2), Integer.valueOf(i2));
        }
        this.zzb.addAll(list);
    }

    private final synchronized boolean zze() {
        if (this.zzl) {
            return false;
        }
        List list = this.zzb;
        if (!list.isEmpty() && ((zzflq) list.get(0)).zzav && !this.zzd.isEmpty()) {
            return false;
        }
        if (!zzd()) {
            List list2 = this.zzd;
            if (list2.size() < this.zzi && zzf(false)) {
                return true;
            }
        }
        return false;
    }

    private final synchronized boolean zzf(boolean z) {
        try {
            Iterator it = this.zzb.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                zzflq zzflqVar = (zzflq) it.next();
                Integer num = (Integer) this.zza.get(zzflqVar);
                int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                if (z || !this.zze.contains(zzflqVar.zzat)) {
                    int i2 = this.zzg;
                    if (iIntValue < i2) {
                        return true;
                    }
                    if (iIntValue > i2) {
                        break;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized boolean zzg() {
        try {
            Iterator it = this.zzd.iterator();
            while (true) {
                if (!it.hasNext()) {
                    return false;
                }
                Integer num = (Integer) this.zza.get((zzflq) it.next());
                if ((num != null ? num.intValue() : Integer.MAX_VALUE) < this.zzg) {
                    return true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized boolean zzh() {
        return zzf(true) || zzg();
    }

    private final synchronized void zzi() {
        this.zzj.zzd(this.zzk);
        zzeqp zzeqpVar = this.zzf;
        zzhfd zzhfdVar = this.zzc;
        if (zzeqpVar != null) {
            zzhfdVar.zza(zzeqpVar);
        } else {
            zzhfdVar.zzb(new zzeqs(3, this.zzh));
        }
    }

    public final synchronized zzflq zza() {
        try {
            if (zze()) {
                int i2 = 0;
                while (true) {
                    List list = this.zzb;
                    if (i2 >= list.size()) {
                        break;
                    }
                    zzflq zzflqVar = (zzflq) list.get(i2);
                    String str = zzflqVar.zzat;
                    Set set = this.zze;
                    if (!set.contains(str)) {
                        if (zzflqVar.zzav) {
                            this.zzl = true;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            set.add(str);
                        }
                        this.zzd.add(zzflqVar);
                        return (zzflq) list.remove(i2);
                    }
                    i2++;
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzb(zzeqp zzeqpVar, zzflq zzflqVar) {
        this.zzl = false;
        this.zzd.remove(zzflqVar);
        if (zzd()) {
            zzeqpVar.zzm();
            return;
        }
        Integer num = (Integer) this.zza.get(zzflqVar);
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        if (iIntValue > this.zzg) {
            this.zzj.zzf(zzflqVar);
            return;
        }
        if (this.zzf != null) {
            this.zzj.zzf(this.zzk);
        }
        this.zzg = iIntValue;
        this.zzf = zzeqpVar;
        this.zzk = zzflqVar;
        if (zzh()) {
            return;
        }
        zzi();
    }

    public final synchronized void zzc(Throwable th, zzflq zzflqVar) {
        this.zzl = false;
        this.zzd.remove(zzflqVar);
        this.zze.remove(zzflqVar.zzat);
        if (zzd() || zzh()) {
            return;
        }
        zzi();
    }

    public final synchronized boolean zzd() {
        return this.zzc.isDone();
    }
}
