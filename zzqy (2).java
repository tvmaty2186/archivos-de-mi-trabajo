package com.google.android.gms.internal.ads;

import android.media.AudioDescriptor;
import android.os.Build;
import defpackage.k5c;
import defpackage.mhc;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzqy {
    public static zzgzb zza(List list) {
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            return zzgzb.zzi();
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(zzqx.zza).reversed());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor audioDescriptorB = mhc.b(it.next());
            if (audioDescriptorB.getStandard() == 1) {
                byte[] descriptor = audioDescriptorB.getDescriptor();
                int length = descriptor.length;
                if (length != 3) {
                    k5c.v(new StringBuilder(String.valueOf(length).length() + 20), "Invalid SAD length: ", length, "AudioDescriptorUtil");
                } else {
                    byte b = descriptor[0];
                    int i2 = (b & 7) + 1;
                    if (((b >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(zzfq.zzG(i2)));
                    }
                }
            }
        }
        return zzgzb.zzp(treeSet);
    }
}
