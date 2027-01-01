package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.g3;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxReward;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ h.b b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m(h.b bVar, Object obj, Object obj2, Object obj3, int i2) {
        this.a = i2;
        this.b = bVar;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        h.b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.a((g3) obj3, (MaxReward) obj2, (Bundle) obj);
                break;
            default:
                bVar.a((Runnable) obj3, (MaxAdListener) obj2, (String) obj);
                break;
        }
    }
}
