package com.newleaf.app.android.victor.cmsrn.bridge.storage;

import com.facebook.react.bridge.ReactApplicationContext;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsStorageModuleSpec;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.kj8;
import defpackage.zy5;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\t\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\f"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bridge/storage/NativeStorageModule;", "Lcom/newleaf/app/android/victor/cmsrn/spec/NativeCmsStorageModuleSpec;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "getString", "", TJKeyValueStorageKt.KEY, "setString", "", "value", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeStorageModule extends NativeCmsStorageModuleSpec {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeStorageModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsStorageModuleSpec
    @Nullable
    public String getString(@Nullable String key) {
        if (key == null || key.length() == 0) {
            return null;
        }
        return (String) kj8.b(key);
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsStorageModuleSpec
    public void setString(@Nullable String key, @Nullable String value) {
        zy5 zy5Var = zy5.a;
        if (key == null || key.length() == 0 || value == null || value.length() == 0) {
            return;
        }
        kj8.a().j(key, value);
    }
}
