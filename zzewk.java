package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzewk implements zzfdv {
    private final Set zza;

    public zzewk(Set set) {
        this.zza = set;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return zzheh.zza(new zzewj(arrayList, null));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 8;
    }
}
