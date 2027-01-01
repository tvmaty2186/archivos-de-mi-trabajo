package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaun implements zzatz {
    private final Map zza = new HashMap();

    @Nullable
    private final zzatm zzb;

    @Nullable
    private final BlockingQueue zzc;
    private final zzatr zzd;

    public zzaun(@NonNull zzatm zzatmVar, @NonNull BlockingQueue blockingQueue, zzatr zzatrVar) {
        this.zzd = zzatrVar;
        this.zzb = zzatmVar;
        this.zzc = blockingQueue;
    }

    @Override // com.google.android.gms.internal.ads.zzatz
    public final void zza(zzaua zzauaVar, zzaug zzaugVar) {
        List list;
        zzatj zzatjVar = zzaugVar.zzb;
        if (zzatjVar == null || zzatjVar.zza(System.currentTimeMillis())) {
            zzb(zzauaVar);
            return;
        }
        String strZzi = zzauaVar.zzi();
        synchronized (this) {
            list = (List) this.zza.remove(strZzi);
        }
        if (list != null) {
            if (zzaum.zzb) {
                zzaum.zza("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), strZzi);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.zzd.zza((zzaua) it.next(), zzaugVar, null);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzatz
    public final synchronized void zzb(zzaua zzauaVar) {
        try {
            Map map = this.zza;
            String strZzi = zzauaVar.zzi();
            List list = (List) map.remove(strZzi);
            if (list == null || list.isEmpty()) {
                return;
            }
            if (zzaum.zzb) {
                zzaum.zza("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), strZzi);
            }
            zzaua zzauaVar2 = (zzaua) list.remove(0);
            map.put(strZzi, list);
            zzauaVar2.zzu(this);
            try {
                this.zzc.put(zzauaVar2);
            } catch (InterruptedException e) {
                zzaum.zzc("Couldn't add request to queue. %s", e.toString());
                Thread.currentThread().interrupt();
                this.zzb.zza();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean zzc(zzaua zzauaVar) {
        try {
            Map map = this.zza;
            String strZzi = zzauaVar.zzi();
            if (!map.containsKey(strZzi)) {
                map.put(strZzi, null);
                zzauaVar.zzu(this);
                if (zzaum.zzb) {
                    zzaum.zzb("new request, sending to network %s", strZzi);
                }
                return false;
            }
            List arrayList = (List) map.get(strZzi);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            zzauaVar.zzc("waiting-for-response");
            arrayList.add(zzauaVar);
            map.put(strZzi, arrayList);
            if (zzaum.zzb) {
                zzaum.zzb("Request for cacheKey=%s is in flight, putting on hold.", strZzi);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
