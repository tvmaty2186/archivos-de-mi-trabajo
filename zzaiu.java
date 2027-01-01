package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaiu extends zzaga {
    public zzaiu(final zzahb zzahbVar, int i2, long j, long j2) {
        long j3;
        Objects.requireNonNull(zzahbVar);
        zzafx zzafxVar = new zzafx() { // from class: com.google.android.gms.internal.ads.zzais
            @Override // com.google.android.gms.internal.ads.zzafx
            public final /* synthetic */ long zza(long j4) {
                return zzahbVar.zzb(j4);
            }
        };
        zzait zzaitVar = new zzait(zzahbVar, i2, null);
        long jZza = zzahbVar.zza();
        long j4 = zzahbVar.zzj;
        int i3 = zzahbVar.zzd;
        if (i3 > 0) {
            j3 = ((((long) i3) + ((long) zzahbVar.zzc)) / 2) + 1;
        } else {
            int i4 = zzahbVar.zza;
            int i5 = zzahbVar.zzb;
            long j5 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            if (i4 == i5 && i4 > 0) {
                j5 = i4;
            }
            j3 = 64 + (((j5 * ((long) zzahbVar.zzg)) * ((long) zzahbVar.zzh)) / 8);
        }
        super(zzafxVar, zzaitVar, jZza, 0L, j4, j, j2, j3, Math.max(6, zzahbVar.zzc));
    }
}
