package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgzq extends zzgwz {
    final /* synthetic */ Iterator zza;
    final /* synthetic */ zzgwa zzb;

    public zzgzq(Iterator it, zzgwa zzgwaVar) {
        this.zza = it;
        this.zzb = zzgwaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgwz
    public final Object zza() {
        zzgwa zzgwaVar;
        Object next;
        do {
            Iterator it = this.zza;
            if (!it.hasNext()) {
                zzb();
                return null;
            }
            zzgwaVar = this.zzb;
            next = it.next();
        } while (!zzgwaVar.zza(next));
        return next;
    }
}
