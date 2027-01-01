package com.newleaf.app.android.victor.cmsrn.bridge.appinfo;

import android.os.Process;
import com.appsflyer.AppsFlyerProperties;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAppInfoModuleSpec;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.manager.l;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.gx;
import defpackage.ji1;
import defpackage.r32;
import defpackage.xxa;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bridge/appinfo/NativeAppInfoModule;", "Lcom/newleaf/app/android/victor/cmsrn/spec/NativeCmsAppInfoModuleSpec;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "getAppInfo", "Lcom/facebook/react/bridge/WritableMap;", "isAppInstalled", "", "pkg", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeAppInfoModule extends NativeCmsAppInfoModuleSpec {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppInfoModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAppInfoModuleSpec
    @NotNull
    public WritableMap getAppInfo() {
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(AppsFlyerProperties.APP_ID, AppConstants.APPID);
        writableMapCreateMap.putString("ver", AppConstants.INSTANCE.getVER());
        l lVar = xxa.a;
        writableMapCreateMap.putDouble("uid", lVar.z());
        writableMapCreateMap.putDouble("sid", lVar.w());
        writableMapCreateMap.putString("time", strValueOf);
        writableMapCreateMap.putString("channelId", AppConstants.CHANNEL_ID);
        writableMapCreateMap.putString("clientVer", gx.f());
        writableMapCreateMap.putString(Keys.WebAuth.QUERY_LANGUAGE, r32.s());
        writableMapCreateMap.putString("apiVersion", AppConstants.API_VERSION);
        writableMapCreateMap.putString("devId", gx.g());
        writableMapCreateMap.putString("devModel", gx.h());
        writableMapCreateMap.putString("processId", String.valueOf(Process.myPid()));
        return writableMapCreateMap;
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAppInfoModuleSpec
    public boolean isAppInstalled(@Nullable String pkg) {
        return ji1.c(pkg);
    }
}
