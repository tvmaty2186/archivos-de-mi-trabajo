package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbgw {
    private final int zza;
    private final zzbgt zzb = new zzbgy();

    public zzbgw(int i2) {
        this.zza = i2;
    }

    public final String zza(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append(((String) arrayList.get(i2)).toLowerCase(Locale.US));
            sb.append('\n');
        }
        String[] strArrSplit = sb.toString().split("\n");
        if (strArrSplit.length == 0) {
            return "";
        }
        zzbgv zzbgvVar = new zzbgv();
        int i3 = this.zza;
        PriorityQueue priorityQueue = new PriorityQueue(i3, new zzbgu(this));
        for (String str : strArrSplit) {
            String[] strArrZzb = zzbgx.zzb(str, false);
            if (strArrZzb.length != 0) {
                zzbha.zza(strArrZzb, i3, 6, priorityQueue);
            }
        }
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                zzbgvVar.zzb.write(this.zzb.zza(((zzbgz) it.next()).zzb));
            } catch (IOException e) {
                int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Error while writing hash to byteStream", e);
            }
        }
        return zzbgvVar.toString();
    }
}
