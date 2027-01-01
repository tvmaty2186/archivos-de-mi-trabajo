package com.tapjoy.internal;

import com.tapjoy.TJConnectListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x1 extends TJConnectListener {
    public final /* synthetic */ t1 a;

    public x1(t1 t1Var) {
        this.a = t1Var;
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectFailure(int i2, String str) {
        this.a.c(i2, str);
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectSuccess() {
        this.a.a(5);
        this.a.c();
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectWarning(int i2, String str) {
        this.a.a(6);
        this.a.b(i2, str);
    }
}
