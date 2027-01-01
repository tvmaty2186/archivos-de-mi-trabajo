package com.mbridge.msdk.mbnative.cache;

import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.i;
import defpackage.qub;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b<K, V> {
    public long a() {
        g gVarC = qub.c(i.b());
        if (gVarC == null) {
            gVarC = i.b().a();
        }
        return gVarC.c0() * 1000;
    }

    public abstract V a(K k, int i2);

    public abstract void a(K k, V v);

    public abstract void a(K k, V v, String str);

    public abstract void a(String str, Campaign campaign, String str2);

    public long b() {
        g gVarC = qub.c(i.b());
        if (gVarC == null) {
            gVarC = i.b().a();
        }
        return gVarC.d0() * 1000;
    }

    public V b(K k, int i2) {
        return null;
    }
}
