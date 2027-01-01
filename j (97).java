package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.mediation.MaxError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ h.b b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(h.b bVar, Object obj, int i2) {
        this.a = i2;
        this.b = bVar;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.c;
        h.b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.j((Bundle) obj);
                break;
            case 1:
                bVar.e((Bundle) obj);
                break;
            case 2:
                bVar.i((Bundle) obj);
                break;
            case 3:
                bVar.a((Bundle) obj);
                break;
            case 4:
                bVar.f((Bundle) obj);
                break;
            case 5:
                bVar.g((Bundle) obj);
                break;
            case 6:
                bVar.h((Bundle) obj);
                break;
            case 7:
                bVar.d((Bundle) obj);
                break;
            case 8:
                bVar.c((Bundle) obj);
                break;
            case 9:
                bVar.b((Bundle) obj);
                break;
            default:
                bVar.a((MaxError) obj);
                break;
        }
    }
}
