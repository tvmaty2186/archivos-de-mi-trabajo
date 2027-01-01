package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbgi {
    int zza;
    private final Object zzb = new Object();
    private final List zzc = new LinkedList();

    public final boolean zza(zzbgh zzbghVar) {
        synchronized (this.zzb) {
            try {
                return this.zzc.contains(zzbghVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzb(zzbgh zzbghVar) {
        synchronized (this.zzb) {
            try {
                Iterator it = this.zzc.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    zzbgh zzbghVar2 = (zzbgh) it.next();
                    if (com.google.android.gms.ads.internal.zzt.zzh().zzp().zzc()) {
                        if (!com.google.android.gms.ads.internal.zzt.zzh().zzp().zze() && !zzbghVar.equals(zzbghVar2) && zzbghVar2.zzc().equals(zzbghVar.zzc())) {
                            it.remove();
                            return true;
                        }
                    } else if (!zzbghVar.equals(zzbghVar2) && zzbghVar2.zzb().equals(zzbghVar.zzb())) {
                        it.remove();
                        return true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzc(zzbgh zzbghVar) {
        synchronized (this.zzb) {
            try {
                List list = this.zzc;
                if (list.size() >= 10) {
                    int size = list.size();
                    StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 30);
                    sb.append("Queue is full, current size = ");
                    sb.append(size);
                    String string = sb.toString();
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzd(string);
                    list.remove(0);
                }
                int i3 = this.zza;
                this.zza = i3 + 1;
                zzbghVar.zzk(i3);
                zzbghVar.zzh();
                list.add(zzbghVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
