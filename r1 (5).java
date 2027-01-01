package com.tapjoy.internal;

import com.tapjoy.TJConnectListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r1 extends TJConnectListener {
    public final /* synthetic */ x1 a;

    public r1(x1 x1Var) {
        this.a = x1Var;
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectFailure(int i2, String str) {
        x1 x1Var = this.a;
        if (x1Var != null) {
            x1Var.a.c(i2, str);
        }
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectSuccess() {
        x1 x1Var = this.a;
        if (x1Var != null) {
            x1Var.onConnectSuccess();
        }
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectWarning(int i2, String str) {
        x1 x1Var = this.a;
        if (x1Var != null) {
            x1Var.onConnectWarning(i2, str);
        }
    }
}
