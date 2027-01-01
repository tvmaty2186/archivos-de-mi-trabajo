package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class zzhdr extends zzhdi {
    private List zza;

    public zzhdr(zzgyx zzgyxVar, boolean z) {
        super(zzgyxVar, z, true);
        List listZzb = zzgyxVar.isEmpty() ? Collections.EMPTY_LIST : zzhab.zzb(zzgyxVar.size());
        for (int i2 = 0; i2 < zzgyxVar.size(); i2++) {
            listZzb.add(null);
        }
        this.zza = listZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhdi
    public final void zzA(int i2) {
        super.zzA(i2);
        this.zza = null;
    }

    public abstract Object zzD(List list);

    @Override // com.google.android.gms.internal.ads.zzhdi
    public final void zzw(int i2, Object obj) {
        List list = this.zza;
        if (list != null) {
            list.set(i2, new zzhdq(obj));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhdi
    public final void zzx() {
        List list = this.zza;
        if (list != null) {
            zza(zzD(list));
        }
    }
}
