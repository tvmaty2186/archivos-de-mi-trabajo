package com.newleaf.app.android.victor.cmsrn.bridge.toast;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsToastModuleSpec;
import defpackage.e0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bridge/toast/NativeToastModule;", "Lcom/newleaf/app/android/victor/cmsrn/spec/NativeCmsToastModuleSpec;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "toast", "", "message", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeToastModule extends NativeCmsToastModuleSpec {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeToastModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsToastModuleSpec
    public void toast(@Nullable String message) {
        UiThreadUtil.runOnUiThread(new e0(message, 3));
    }
}
