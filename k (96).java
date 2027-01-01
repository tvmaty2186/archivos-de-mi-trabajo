package com.mbridge.msdk.out.strategy.component;

import com.mbridge.msdk.out.MBridgeIds;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.mbridge.msdk.config.manager.callback.c b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;

    public /* synthetic */ k(com.mbridge.msdk.config.manager.callback.c cVar, Object obj, int i2, int i3) {
        this.a = i3;
        this.b = cVar;
        this.c = obj;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        int i3 = this.d;
        Object obj = this.c;
        com.mbridge.msdk.config.manager.callback.c cVar = this.b;
        switch (i2) {
            case 0:
                ((SplashComponentStrategy.AnonymousClass1) cVar).lambda$onAdCallback$0((MBridgeIds) obj, i3);
                break;
            case 1:
                ((SplashComponentStrategy.AnonymousClass1) cVar).lambda$onAdCallback$5((MBridgeIds) obj, i3);
                break;
            default:
                ((NativeComponentStrategy.AnonymousClass1) cVar).lambda$onAdCallback$1((List) obj, i3);
                break;
        }
    }
}
