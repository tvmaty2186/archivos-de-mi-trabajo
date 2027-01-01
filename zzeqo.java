package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeqo {
    private final Clock zza;
    private final zzeqq zzb;
    private final zzftx zzc;
    private final LinkedHashMap zzd = new LinkedHashMap();
    private final boolean zze = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzia)).booleanValue();
    private final zzeni zzf;
    private boolean zzg;
    private long zzh;
    private long zzi;

    public zzeqo(Clock clock, zzeqq zzeqqVar, zzeni zzeniVar, zzftx zzftxVar) {
        this.zza = clock;
        this.zzb = zzeqqVar;
        this.zzf = zzeniVar;
        this.zzc = zzftxVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzq, reason: merged with bridge method [inline-methods] */
    public final synchronized boolean zzi(zzflq zzflqVar) {
        zzeqn zzeqnVar = (zzeqn) this.zzd.get(zzflqVar);
        if (zzeqnVar == null) {
            return false;
        }
        return zzeqnVar.zzc == 8;
    }

    public final synchronized void zza() {
        this.zzi = this.zza.elapsedRealtime();
    }

    public final synchronized void zzb() {
        this.zzh = this.zza.elapsedRealtime() - this.zzi;
    }

    public final synchronized void zzc(List list) {
        this.zzi = this.zza.elapsedRealtime();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzflq zzflqVar = (zzflq) it.next();
            String str = zzflqVar.zzw;
            if (!TextUtils.isEmpty(str)) {
                this.zzd.put(zzflqVar, new zzeqn(str, zzflqVar.zzaf, Integer.MAX_VALUE, 0L, null));
            }
        }
    }

    public final synchronized void zzd(@Nullable zzflq zzflqVar) {
        try {
            this.zzh = this.zza.elapsedRealtime() - this.zzi;
            if (zzflqVar != null) {
                this.zzf.zzi(zzflqVar);
            }
            this.zzg = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized zu5 zze(zzfmb zzfmbVar, zzflq zzflqVar, zu5 zu5Var, zzftt zzfttVar) {
        zzflt zzfltVar = zzfmbVar.zzb.zzb;
        long jElapsedRealtime = this.zza.elapsedRealtime();
        String str = zzflqVar.zzw;
        if (str != null) {
            this.zzd.put(zzflqVar, new zzeqn(str, zzflqVar.zzaf, 9, 0L, null));
            zzheh.zzs(zu5Var, new zzeqm(this, jElapsedRealtime, zzfltVar, zzflqVar, str, zzfttVar, zzfmbVar), zzcgv.zzh);
        }
        return zu5Var;
    }

    public final synchronized void zzf(zzflq zzflqVar) {
        zzeqn zzeqnVar = (zzeqn) this.zzd.get(zzflqVar);
        if (zzeqnVar == null || this.zzg) {
            return;
        }
        zzeqnVar.zzc = 8;
    }

    public final synchronized String zzg() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.zzd.entrySet().iterator();
            while (it.hasNext()) {
                zzeqn zzeqnVar = (zzeqn) ((Map.Entry) it.next()).getValue();
                if (zzeqnVar.zzc != Integer.MAX_VALUE) {
                    arrayList.add(zzeqnVar.toString());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return TextUtils.join("_", arrayList);
    }

    public final synchronized long zzh() {
        return this.zzh;
    }

    public final /* synthetic */ Clock zzj() {
        return this.zza;
    }

    public final /* synthetic */ zzeqq zzk() {
        return this.zzb;
    }

    public final /* synthetic */ zzftx zzl() {
        return this.zzc;
    }

    public final /* synthetic */ LinkedHashMap zzm() {
        return this.zzd;
    }

    public final /* synthetic */ boolean zzn() {
        return this.zze;
    }

    public final /* synthetic */ zzeni zzo() {
        return this.zzf;
    }

    public final /* synthetic */ boolean zzp() {
        return this.zzg;
    }
}
