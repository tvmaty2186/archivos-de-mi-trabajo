package com.newleaf.app.android.victor.cmsrn.bridge.permission;

import android.app.Activity;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsPermissionModuleSpec;
import com.newleaf.app.android.victor.rewards.bean.RewardConstant$PermissionName;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.ax6;
import defpackage.ee1;
import defpackage.h63;
import defpackage.j91;
import defpackage.lm4;
import defpackage.m91;
import defpackage.pq1;
import defpackage.qx3;
import defpackage.so7;
import defpackage.tv;
import defpackage.ug3;
import defpackage.ww6;
import defpackage.xw6;
import defpackage.yw6;
import defpackage.zw6;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\r\u001a\u00020\f2$\u0010\u000b\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\n0\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00072\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u001dH\u0002¢\u0006\u0004\b\u001b\u0010\u001eJ\u001f\u0010!\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#*\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010'J#\u0010+\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010\u001f2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J#\u0010-\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010\u001f2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b-\u0010,¨\u00060"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bridge/permission/NativePermissionModule;", "Lcom/newleaf/app/android/victor/cmsrn/spec/NativeCmsPermissionModuleSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lkotlin/Function2;", "", "Lkotlin/Function1;", "", "", "permissionRequester", "Lww6;", "createController", "(Lkotlin/jvm/functions/Function2;)Lww6;", "permission", "isPermissionGranted", "(Ljava/lang/String;)Z", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "callback", "requestAndroidPermission", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "requestPhotoPermission", "(Landroidx/appcompat/app/AppCompatActivity;Lkotlin/jvm/functions/Function1;)V", "Lzw6;", "Lcom/facebook/react/bridge/WritableMap;", "toWritableMap", "(Lzw6;)Lcom/facebook/react/bridge/WritableMap;", "Lax6;", "(Lax6;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/facebook/react/bridge/ReadableMap;", TJKeyValueStorageKt.KEY, "readString", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/lang/String;", "", "readStringArray", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/util/List;", "getName", "()Ljava/lang/String;", TJAdUnitConstants.String.BEACON_PARAMS, "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "queryPermissions", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "requestPermission", "Companion", "yw6", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativePermissionModule extends NativeCmsPermissionModuleSpec {

    @NotNull
    public static final yw6 Companion = new yw6();

    @NotNull
    private static final String ERROR_INVALID_ACTIVITY = "ERR_INVALID_ACTIVITY";

    @NotNull
    private static final String ERROR_INVALID_PARAMS = "ERR_INVALID_PARAMS";

    @NotNull
    private static final String ERROR_NOT_SUPPORT = "ERR_NOT_SUPPORT";

    @NotNull
    private static final String KEY_PERMISSION = "permission";

    @NotNull
    private static final String KEY_PERMISSIONS = "permissions";

    @NotNull
    private static final String KEY_RESULT = "result";

    @NotNull
    private static final String KEY_STATUS = "status";

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.cmsrn.bridge.permission.NativePermissionModule$createController$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        public AnonymousClass1(Object obj) {
            super(1, obj, NativePermissionModule.class, "isPermissionGranted", "isPermissionGranted(Ljava/lang/String;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String str) {
            str.getClass();
            return Boolean.valueOf(((NativePermissionModule) this.receiver).isPermissionGranted(str));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativePermissionModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
    }

    private final ww6 createController(Function2<? super String, ? super Function1<? super Boolean, Unit>, Unit> permissionRequester) {
        return new ww6(new AnonymousClass1(this), permissionRequester);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPermissionGranted(String permission) {
        if (Intrinsics.b(permission, RewardConstant$PermissionName.PUSH.getValue())) {
            return tv.f(getReactApplicationContext());
        }
        return Intrinsics.b(permission, RewardConstant$PermissionName.CALENDAR.getValue()) && pq1.checkSelfPermission(getReactApplicationContext(), "android.permission.READ_CALENDAR") == 0 && pq1.checkSelfPermission(getReactApplicationContext(), "android.permission.WRITE_CALENDAR") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit queryPermissions$lambda$0(String str, Function1 function1) {
        str.getClass();
        function1.getClass();
        return Unit.a;
    }

    private final String readString(ReadableMap readableMap, String str) {
        if (readableMap != null && readableMap.hasKey(str) && readableMap.getType(str) == ReadableType.String) {
            return readableMap.getString(str);
        }
        return null;
    }

    private final List<String> readStringArray(ReadableMap readableMap, String str) {
        ReadableArray array;
        String string;
        if (readableMap == null || !readableMap.hasKey(str) || readableMap.getType(str) != ReadableType.Array || (array = readableMap.getArray(str)) == null) {
            return null;
        }
        ListBuilder listBuilderA = a.a();
        int size = array.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (array.getType(i2) == ReadableType.String && (string = array.getString(i2)) != null) {
                listBuilderA.add(string);
            }
        }
        return listBuilderA.build();
    }

    private final void requestAndroidPermission(AppCompatActivity activity, String permission, Function1<? super Boolean, Unit> callback) {
        if (Intrinsics.b(permission, RewardConstant$PermissionName.PUSH.getValue())) {
            so7 so7VarE0 = tv.E(activity).e0("android.permission.POST_NOTIFICATIONS");
            if (Build.VERSION.SDK_INT >= 33) {
                so7VarE0.p = new xw6(activity, 5);
            } else {
                so7VarE0.o = new xw6(activity, 0);
            }
            so7VarE0.f(new j91(16, callback));
            return;
        }
        if (Intrinsics.b(permission, RewardConstant$PermissionName.CALENDAR.getValue())) {
            so7 so7VarE1 = tv.E(activity).e0("android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR");
            so7VarE1.p = new xw6(activity, 1);
            so7VarE1.f(new j91(17, callback));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestAndroidPermission$lambda$0(AppCompatActivity appCompatActivity, qx3 qx3Var, List list) {
        qx3Var.getClass();
        list.getClass();
        String string = appCompatActivity.getString(R.string.notice_notification_permission_desc);
        string.getClass();
        String string2 = appCompatActivity.getString(R.string.setting);
        string2.getClass();
        qx3Var.a(string, string2, appCompatActivity.getString(R.string.cancel), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestAndroidPermission$lambda$1(AppCompatActivity appCompatActivity, ug3 ug3Var, List list) {
        ug3Var.getClass();
        list.getClass();
        String string = appCompatActivity.getString(R.string.notice_notification_permission_desc);
        string.getClass();
        String string2 = appCompatActivity.getString(R.string.agree);
        string2.getClass();
        ug3Var.a(string, string2, appCompatActivity.getString(R.string.cancel), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestAndroidPermission$lambda$2(Function1 function1, boolean z, List list, List list2) {
        list.getClass();
        list2.getClass();
        function1.invoke(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestAndroidPermission$lambda$3(AppCompatActivity appCompatActivity, qx3 qx3Var, List list) {
        qx3Var.getClass();
        list.getClass();
        String string = appCompatActivity.getString(R.string.notice_calendar_permission_desc);
        string.getClass();
        String string2 = appCompatActivity.getString(R.string.setting);
        string2.getClass();
        qx3Var.a(string, string2, appCompatActivity.getString(R.string.cancel), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestAndroidPermission$lambda$4(Function1 function1, boolean z, List list, List list2) {
        list.getClass();
        list2.getClass();
        function1.invoke(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestPermission$lambda$0(String str, Function1 function1) {
        str.getClass();
        function1.getClass();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermission$lambda$1(NativePermissionModule nativePermissionModule, String str, Promise promise, AppCompatActivity appCompatActivity) {
        ww6 ww6VarCreateController = nativePermissionModule.createController(new ee1(8, nativePermissionModule, appCompatActivity));
        h63 h63Var = new h63(22, promise, nativePermissionModule);
        ww6VarCreateController.getClass();
        str.getClass();
        if (ww6.c.contains(str)) {
            ww6VarCreateController.b.invoke(str, new h63(h63Var, str, ww6VarCreateController));
        } else {
            promise.reject(ERROR_NOT_SUPPORT, "permission not support");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestPermission$lambda$1$0(NativePermissionModule nativePermissionModule, AppCompatActivity appCompatActivity, String str, Function1 function1) {
        str.getClass();
        function1.getClass();
        nativePermissionModule.requestAndroidPermission(appCompatActivity, str, function1);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestPermission$lambda$1$1(Promise promise, NativePermissionModule nativePermissionModule, ax6 ax6Var) {
        ax6Var.getClass();
        promise.resolve(nativePermissionModule.toWritableMap(ax6Var));
        return Unit.a;
    }

    private final void requestPhotoPermission(AppCompatActivity activity, Function1<? super Boolean, Unit> callback) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            so7 so7VarE0 = tv.E(activity).e0("android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            so7VarE0.p = new xw6(activity, 2);
            so7VarE0.f(new j91(18, callback));
        } else if (i2 == 33) {
            so7 so7VarE1 = tv.E(activity).e0("android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES");
            so7VarE1.p = new xw6(activity, 3);
            so7VarE1.f(new j91(19, callback));
        } else {
            so7 so7VarE2 = tv.E(activity).e0("android.permission.READ_EXTERNAL_STORAGE");
            so7VarE2.p = new xw6(activity, 4);
            so7VarE2.f(new j91(20, callback));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPhotoPermission$lambda$0(AppCompatActivity appCompatActivity, qx3 qx3Var, List list) {
        qx3Var.getClass();
        list.getClass();
        String string = appCompatActivity.getString(R.string.album_permission_granted_desc);
        string.getClass();
        String string2 = appCompatActivity.getString(R.string.setting);
        string2.getClass();
        qx3Var.a(string, string2, appCompatActivity.getString(R.string.cancel), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPhotoPermission$lambda$1(Function1 function1, boolean z, List list, List list2) {
        list.getClass();
        list2.getClass();
        function1.invoke(Boolean.valueOf(!list.isEmpty()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPhotoPermission$lambda$2(AppCompatActivity appCompatActivity, qx3 qx3Var, List list) {
        qx3Var.getClass();
        list.getClass();
        String string = appCompatActivity.getString(R.string.notice_calendar_permission_desc);
        string.getClass();
        String string2 = appCompatActivity.getString(R.string.setting);
        string2.getClass();
        qx3Var.a(string, string2, appCompatActivity.getString(R.string.cancel), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPhotoPermission$lambda$3(Function1 function1, boolean z, List list, List list2) {
        list.getClass();
        list2.getClass();
        function1.invoke(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPhotoPermission$lambda$4(AppCompatActivity appCompatActivity, qx3 qx3Var, List list) {
        qx3Var.getClass();
        list.getClass();
        String string = appCompatActivity.getString(R.string.notice_calendar_permission_desc);
        string.getClass();
        String string2 = appCompatActivity.getString(R.string.setting);
        string2.getClass();
        qx3Var.a(string, string2, appCompatActivity.getString(R.string.cancel), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPhotoPermission$lambda$5(Function1 function1, boolean z, List list, List list2) {
        list.getClass();
        list2.getClass();
        function1.invoke(Boolean.valueOf(z));
    }

    private final WritableMap toWritableMap(zw6 zw6Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        ArrayList arrayList = zw6Var.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            writableArrayCreateArray.pushMap(toWritableMap((ax6) obj));
        }
        writableMapCreateMap.putArray(KEY_RESULT, writableArrayCreateArray);
        return writableMapCreateMap;
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsPermissionModuleSpec, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return NativeCmsPermissionModuleSpec.NAME;
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsPermissionModuleSpec
    public void queryPermissions(@Nullable ReadableMap params, @Nullable Promise promise) {
        if (promise == null) {
            return;
        }
        List<String> stringArray = readStringArray(params, KEY_PERMISSIONS);
        if (stringArray == null) {
            promise.reject(ERROR_INVALID_PARAMS, "missing permission params");
            return;
        }
        ww6 ww6VarCreateController = createController(new lm4(6));
        ww6VarCreateController.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            str.getClass();
            ax6 ax6Var = ww6.c.contains(str) ? new ax6(str, ((Boolean) ww6VarCreateController.a.invoke(str)).booleanValue() ? "1" : "2") : null;
            if (ax6Var != null) {
                arrayList.add(ax6Var);
            }
        }
        promise.resolve(toWritableMap(new zw6(arrayList)));
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsPermissionModuleSpec
    public void requestPermission(@Nullable ReadableMap params, @Nullable Promise promise) {
        if (promise == null) {
            return;
        }
        String string = readString(params, "permission");
        if (string == null || string.length() == 0) {
            promise.reject(ERROR_INVALID_PARAMS, "missing permission params");
            return;
        }
        createController(new lm4(5)).getClass();
        if (!ww6.c.contains(string)) {
            promise.reject(ERROR_NOT_SUPPORT, "permission not support");
            return;
        }
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        AppCompatActivity appCompatActivity = currentActivity instanceof AppCompatActivity ? (AppCompatActivity) currentActivity : null;
        if (appCompatActivity == null || appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
            promise.reject(ERROR_INVALID_ACTIVITY, "activity is unavailable");
        } else {
            UiThreadUtil.runOnUiThread(new m91(15, string, this, promise, appCompatActivity));
        }
    }

    private final WritableMap toWritableMap(ax6 ax6Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("permission", ax6Var.a);
        writableMapCreateMap.putString("status", ax6Var.b);
        return writableMapCreateMap;
    }
}
