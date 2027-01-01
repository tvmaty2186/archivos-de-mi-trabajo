package com.facebook.react.devsupport;

import defpackage.fx8;
import defpackage.upb;
import defpackage.vpb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends vpb {
    public final /* synthetic */ CxxInspectorPackagerConnection.DelegateImpl a;
    public final /* synthetic */ CxxInspectorPackagerConnection.WebSocketDelegate b;

    public e(CxxInspectorPackagerConnection.DelegateImpl delegateImpl, CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate) {
        this.a = delegateImpl;
        this.b = webSocketDelegate;
    }

    @Override // defpackage.vpb
    public final void onClosed(upb upbVar, int i2, String str) {
        str.getClass();
        this.a.scheduleCallback(new d(this.b, 0), 0L);
    }

    @Override // defpackage.vpb
    public final void onFailure(upb upbVar, Throwable th, fx8 fx8Var) {
        th.getClass();
        this.a.scheduleCallback(new c(th, this.b), 0L);
    }

    @Override // defpackage.vpb
    public final void onMessage(upb upbVar, String str) {
        upbVar.getClass();
        str.getClass();
        this.a.scheduleCallback(new c(str, this.b), 0L);
    }

    @Override // defpackage.vpb
    public final void onOpen(upb upbVar, fx8 fx8Var) {
        upbVar.getClass();
        fx8Var.getClass();
        this.a.scheduleCallback(new d(this.b, 1), 0L);
    }
}
