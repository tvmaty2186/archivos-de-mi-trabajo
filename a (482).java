package com.facebook.react.views.modal;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.uimanager.UIManagerModule;
import defpackage.qba;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends GuardedRunnable {
    public final /* synthetic */ ReactModalHostView.DialogRootViewGroup a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ReactModalHostView.DialogRootViewGroup dialogRootViewGroup, qba qbaVar) {
        super(qbaVar);
        this.a = dialogRootViewGroup;
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        ReactModalHostView.DialogRootViewGroup dialogRootViewGroup = this.a;
        UIManagerModule uIManagerModule = (UIManagerModule) dialogRootViewGroup.getReactContext().a.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.updateNodeSize(dialogRootViewGroup.getId(), dialogRootViewGroup.x, dialogRootViewGroup.y);
        }
    }
}
