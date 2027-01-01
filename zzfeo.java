package com.google.android.gms.internal.ads;

import android.util.Base64;
import defpackage.l84;
import defpackage.zu5;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzfeo implements zzhdo {
    static final /* synthetic */ zzfeo zza = new zzfeo();

    private /* synthetic */ zzfeo() {
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final zu5 zza(Object obj) {
        l84 l84Var = (l84) obj;
        if (l84Var == null) {
            return zzheh.zza(new zzfeq("", 1, null));
        }
        zziko zzikoVarZzc = zzikp.zzc();
        Iterator it = l84Var.a.iterator();
        if (!it.hasNext()) {
            return zzheh.zza(new zzfeq(Base64.encodeToString(((zzikp) zzikoVarZzc.zzbu()).zzaN(), 1), 1, null));
        }
        zzikn.zzc();
        throw null;
    }
}
