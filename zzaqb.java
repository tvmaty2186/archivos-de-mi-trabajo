package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzaqb implements Comparator {
    static final /* synthetic */ zzaqb zza = new zzaqb();

    private /* synthetic */ zzaqb() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return Long.compare(((zzaps) obj).zzb, ((zzaps) obj2).zzb);
    }
}
