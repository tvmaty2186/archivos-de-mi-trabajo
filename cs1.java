package defpackage;

import com.facebook.react.a;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.devsupport.LogBoxModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ExceptionsManagerModule;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.debug.SourceCodeModule;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.modules.systeminfo.AndroidInfoModule;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class cs1 extends a {
    public final jh2 a;
    public final ti8 b;

    public cs1(jh2 jh2Var, ti8 ti8Var) {
        jh2Var.getClass();
        this.a = jh2Var;
        this.b = ti8Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.a
    public final NativeModule e(ReactApplicationContext reactApplicationContext, String str) {
        str.getClass();
        reactApplicationContext.getClass();
        int iHashCode = str.hashCode();
        jh2 jh2Var = this.a;
        switch (iHashCode) {
            case -2013505529:
                if (str.equals("LogBox")) {
                    return new LogBoxModule(reactApplicationContext, jh2Var);
                }
                return null;
            case -1633589448:
                if (str.equals("DevSettings")) {
                    return new DevSettingsModule(reactApplicationContext, jh2Var);
                }
                return null;
            case -1520650172:
                if (str.equals("DeviceInfo")) {
                    return new DeviceInfoModule(reactApplicationContext);
                }
                return null;
            case -1071344908:
                if (str.equals("DevMenu")) {
                    return new DevMenuModule(reactApplicationContext, jh2Var);
                }
                return null;
            case -1037217463:
                if (str.equals("DeviceEventManager")) {
                    return new DeviceEventManagerModule(reactApplicationContext, this.b);
                }
                return null;
            case -790603268:
                if (str.equals("PlatformConstants")) {
                    return new AndroidInfoModule(reactApplicationContext);
                }
                return null;
            case 512434409:
                if (str.equals("ExceptionsManager")) {
                    return new ExceptionsManagerModule(jh2Var);
                }
                return null;
            case 881516744:
                if (str.equals("SourceCode")) {
                    return new SourceCodeModule(reactApplicationContext);
                }
                return null;
            default:
                return null;
        }
    }

    @Override // com.facebook.react.a
    public final qj8 f() {
        Class[] clsArr = {AndroidInfoModule.class, DeviceInfoModule.class, SourceCodeModule.class, DevMenuModule.class, DevSettingsModule.class, DeviceEventManagerModule.class, LogBoxModule.class, ExceptionsManagerModule.class};
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < 8; i2++) {
            Class cls = clsArr[i2];
            pj8 pj8Var = (pj8) cls.getAnnotation(pj8.class);
            if (pj8Var != null) {
                map.put(pj8Var.name(), new ReactModuleInfo(pj8Var.name(), cls.getName(), pj8Var.canOverrideExistingModule(), pj8Var.needsEagerInit(), pj8Var.isCxxModule(), TurboModule.class.isAssignableFrom(cls)));
            }
        }
        return new zc(map, 22);
    }
}
