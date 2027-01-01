package com.facebook.react;

import com.facebook.react.bridge.Callback;
import com.facebook.react.modules.permissions.PermissionsModule;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Callback {
    public final /* synthetic */ d a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String[] c;
    public final /* synthetic */ int[] d;

    public /* synthetic */ c(d dVar, int i2, String[] strArr, int[] iArr) {
        this.a = dVar;
        this.b = i2;
        this.c = strArr;
        this.d = iArr;
    }

    @Override // com.facebook.react.bridge.Callback
    public final void invoke(Object[] objArr) {
        d dVar = this.a;
        PermissionsModule permissionsModule = (PermissionsModule) dVar.c;
        if (permissionsModule == null || !permissionsModule.onRequestPermissionsResult(this.b, this.c, this.d)) {
            return;
        }
        dVar.c = null;
    }
}
