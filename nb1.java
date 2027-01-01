package defpackage;

import com.facebook.react.a;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.newleaf.app.android.victor.cmsrn.bridge.appinfo.NativeAppInfoModule;
import com.newleaf.app.android.victor.cmsrn.bridge.appstate.NativeAppStateModule;
import com.newleaf.app.android.victor.cmsrn.bridge.eventbus.NativeEventBusModule;
import com.newleaf.app.android.victor.cmsrn.bridge.loading.NativeLoadingModule;
import com.newleaf.app.android.victor.cmsrn.bridge.network.NativeNetworkModule;
import com.newleaf.app.android.victor.cmsrn.bridge.permission.NativePermissionModule;
import com.newleaf.app.android.victor.cmsrn.bridge.report.NativeTrackModule;
import com.newleaf.app.android.victor.cmsrn.bridge.router.NativeRouterModule;
import com.newleaf.app.android.victor.cmsrn.bridge.shareddata.NativeSharedDataModule;
import com.newleaf.app.android.victor.cmsrn.bridge.storage.NativeStorageModule;
import com.newleaf.app.android.victor.cmsrn.bridge.toast.NativeToastModule;
import com.newleaf.app.android.victor.cmsrn.bridge.userinfo.NativeUserInfoModule;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAccountModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAppInfoModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAppStateModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsEventBusModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsLoadingModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsNetworkModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsPermissionModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsRouterModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsStorageModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsToastModuleSpec;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsTrackModuleSpec;
import com.th3rdwave.safeareacontext.SafeAreaContextModule;
import com.th3rdwave.safeareacontext.SafeAreaProviderManager;
import com.th3rdwave.safeareacontext.SafeAreaViewManager;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nb1 extends a {
    public final /* synthetic */ int a;

    public /* synthetic */ nb1(int i2) {
        this.a = i2;
    }

    @Override // com.facebook.react.a, com.facebook.react.h
    public List a(ReactApplicationContext reactApplicationContext) {
        switch (this.a) {
            case 1:
                return cd1.i(new SafeAreaProviderManager(), new SafeAreaViewManager());
            default:
                return super.a(reactApplicationContext);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.a
    public final NativeModule e(ReactApplicationContext reactApplicationContext, String str) {
        int i2 = this.a;
        str.getClass();
        reactApplicationContext.getClass();
        switch (i2) {
            case 0:
                switch (str.hashCode()) {
                    case -1361108079:
                        if (str.equals(NativeCmsNetworkModuleSpec.NAME)) {
                            return new NativeNetworkModule(reactApplicationContext);
                        }
                        return null;
                    case -1282992048:
                        if (str.equals(NativeCmsAccountModuleSpec.NAME)) {
                            return new NativeUserInfoModule(reactApplicationContext);
                        }
                        return null;
                    case -1130341276:
                        if (str.equals(NativeCmsPermissionModuleSpec.NAME)) {
                            return new NativePermissionModule(reactApplicationContext);
                        }
                        return null;
                    case -1018193234:
                        if (str.equals(NativeCmsTrackModuleSpec.NAME)) {
                            return new NativeTrackModule(reactApplicationContext);
                        }
                        return null;
                    case -1016547618:
                        if (str.equals(NativeCmsRouterModuleSpec.NAME)) {
                            return new NativeRouterModule(reactApplicationContext);
                        }
                        return null;
                    case 61122591:
                        if (str.equals(NativeCmsLoadingModuleSpec.NAME)) {
                            return new NativeLoadingModule(reactApplicationContext);
                        }
                        return null;
                    case 194725147:
                        if (str.equals(NativeCmsEventBusModuleSpec.NAME)) {
                            return new NativeEventBusModule(reactApplicationContext);
                        }
                        return null;
                    case 249245458:
                        if (str.equals(NativeCmsAppInfoModuleSpec.NAME)) {
                            return new NativeAppInfoModule(reactApplicationContext);
                        }
                        return null;
                    case 463832132:
                        if (str.equals(NativeCmsSharedDataModuleSpec.NAME)) {
                            return new NativeSharedDataModule(reactApplicationContext);
                        }
                        return null;
                    case 895893253:
                        if (str.equals(NativeCmsAppStateModuleSpec.NAME)) {
                            return new NativeAppStateModule(reactApplicationContext);
                        }
                        return null;
                    case 1084107402:
                        if (str.equals(NativeCmsToastModuleSpec.NAME)) {
                            return new NativeToastModule(reactApplicationContext);
                        }
                        return null;
                    case 1293934110:
                        if (str.equals(NativeCmsStorageModuleSpec.NAME)) {
                            return new NativeStorageModule(reactApplicationContext);
                        }
                        return null;
                    default:
                        return null;
                }
            default:
                if (str.equals("RNCSafeAreaContext")) {
                    return new SafeAreaContextModule(reactApplicationContext);
                }
                return null;
        }
    }

    @Override // com.facebook.react.a
    public final qj8 f() {
        switch (this.a) {
            case 0:
                return new zg0(25);
            default:
                HashMap map = new HashMap();
                Class cls = new Class[]{SafeAreaContextModule.class}[0];
                pj8 pj8Var = (pj8) cls.getAnnotation(pj8.class);
                if (pj8Var != null) {
                    map.put(pj8Var.name(), new ReactModuleInfo(pj8Var.name(), cls.getName(), true, pj8Var.needsEagerInit(), pj8Var.isCxxModule(), true));
                }
                return new zc(map, 22);
        }
    }
}
