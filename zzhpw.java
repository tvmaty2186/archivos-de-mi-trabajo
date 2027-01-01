package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhpw {
    private final Map zza = new HashMap();

    public final zzhpw zza(zzidx zzidxVar, Object obj) throws GeneralSecurityException {
        List list;
        if (zzidxVar.zzd() != 0 && zzidxVar.zzd() != 5) {
            j2b.m("PrefixMap only supports 0 and 5 byte prefixes");
            return null;
        }
        Map map = this.zza;
        if (map.containsKey(zzidxVar)) {
            list = (List) map.get(zzidxVar);
        } else {
            ArrayList arrayList = new ArrayList();
            map.put(zzidxVar, arrayList);
            list = arrayList;
        }
        list.add(obj);
        return this;
    }

    public final zzhpy zzb() {
        return new zzhpy(this.zza, null);
    }
}
