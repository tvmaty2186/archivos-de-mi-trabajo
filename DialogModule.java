package com.facebook.react.modules.dialog;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.facebook.fbreact.specs.NativeDialogManagerAndroidSpec;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import defpackage.be;
import defpackage.j2b;
import defpackage.nl4;
import defpackage.pj8;
import defpackage.rk2;
import defpackage.sk2;
import defpackage.tk2;
import defpackage.xi3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0003\u001d\"#B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u000eR\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0018\u00010\u001dR\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lcom/facebook/react/modules/dialog/DialogModule;", "Lcom/facebook/fbreact/specs/NativeDialogManagerAndroidSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "", "", "getTypedExportedConstants", "()Ljava/util/Map;", "", "initialize", "()V", "onHostPause", "onHostDestroy", "onHostResume", "Lcom/facebook/react/bridge/ReadableMap;", "options", "Lcom/facebook/react/bridge/Callback;", "errorCallback", "actionCallback", "showAlert", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;Lcom/facebook/react/bridge/Callback;)V", "invalidate", "", "isInForeground", "Z", "Ltk2;", "getFragmentManagerHelper", "()Ltk2;", "fragmentManagerHelper", "Companion", "rk2", "sk2", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = "DialogManagerAndroid")
public final class DialogModule extends NativeDialogManagerAndroidSpec implements LifecycleEventListener {

    @NotNull
    public static final String FRAGMENT_TAG = "com.facebook.catalyst.react.dialog.DialogModule";

    @NotNull
    private static final String KEY_CANCELABLE = "cancelable";

    @NotNull
    private static final String KEY_ITEMS = "items";

    @NotNull
    private static final String KEY_MESSAGE = "message";

    @NotNull
    private static final String KEY_TITLE = "title";

    @NotNull
    public static final String NAME = "DialogManagerAndroid";
    private boolean isInForeground;

    @NotNull
    public static final sk2 Companion = new sk2();

    @NotNull
    public static final String ACTION_BUTTON_CLICKED = "buttonClicked";

    @NotNull
    public static final String ACTION_DISMISSED = "dismissed";

    @NotNull
    private static final String KEY_BUTTON_POSITIVE = "buttonPositive";

    @NotNull
    private static final String KEY_BUTTON_NEGATIVE = "buttonNegative";

    @NotNull
    private static final String KEY_BUTTON_NEUTRAL = "buttonNeutral";

    @NotNull
    private static final Map<String, Object> CONSTANTS = b.h(new Pair(ACTION_BUTTON_CLICKED, ACTION_BUTTON_CLICKED), new Pair(ACTION_DISMISSED, ACTION_DISMISSED), new Pair(KEY_BUTTON_POSITIVE, -1), new Pair(KEY_BUTTON_NEGATIVE, -2), new Pair(KEY_BUTTON_NEUTRAL, -3));

    public DialogModule(@Nullable ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    private final tk2 getFragmentManagerHelper() {
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity)) {
            return null;
        }
        w supportFragmentManager = ((FragmentActivity) currentActivity).getSupportFragmentManager();
        supportFragmentManager.getClass();
        return new tk2(this, supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAlert$lambda$0(tk2 tk2Var, Bundle bundle, Callback callback) {
        w wVar = tk2Var.a;
        DialogModule dialogModule = tk2Var.c;
        bundle.getClass();
        UiThreadUtil.assertOnUiThread();
        tk2Var.a();
        AlertFragment alertFragment = new AlertFragment(callback != null ? new rk2(dialogModule, callback) : null, bundle);
        if (!dialogModule.isInForeground || wVar.N()) {
            tk2Var.b = alertFragment;
            return;
        }
        if (bundle.containsKey(KEY_CANCELABLE)) {
            alertFragment.setCancelable(bundle.getBoolean(KEY_CANCELABLE));
        }
        alertFragment.show(wVar, FRAGMENT_TAG);
    }

    @Override // com.facebook.fbreact.specs.NativeDialogManagerAndroidSpec
    @NotNull
    public Map<String, Object> getTypedExportedConstants() {
        return CONSTANTS;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        getReactApplicationContext().addLifecycleEventListener(this);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        getReactApplicationContext().removeLifecycleEventListener(this);
        super.invalidate();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.isInForeground = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.isInForeground = true;
        tk2 fragmentManagerHelper = getFragmentManagerHelper();
        if (fragmentManagerHelper == null) {
            xi3.a.getClass();
            if (nl4.z(5)) {
                nl4.C(5, "DialogModule", "onHostResume called but no FragmentManager found");
                return;
            }
            return;
        }
        UiThreadUtil.assertOnUiThread();
        SoftAssertions.assertCondition(fragmentManagerHelper.c.isInForeground, "showPendingAlert() called in background");
        AlertFragment alertFragment = fragmentManagerHelper.b;
        if (alertFragment == null) {
            return;
        }
        fragmentManagerHelper.a();
        alertFragment.show(fragmentManagerHelper.a, FRAGMENT_TAG);
        fragmentManagerHelper.b = null;
    }

    @Override // com.facebook.fbreact.specs.NativeDialogManagerAndroidSpec
    public void showAlert(@NotNull ReadableMap options, @NotNull Callback errorCallback, @NotNull Callback actionCallback) {
        options.getClass();
        errorCallback.getClass();
        actionCallback.getClass();
        tk2 fragmentManagerHelper = getFragmentManagerHelper();
        if (fragmentManagerHelper == null) {
            errorCallback.invoke("Tried to show an alert while not attached to an Activity");
            return;
        }
        Bundle bundle = new Bundle();
        if (options.hasKey("title")) {
            bundle.putString("title", options.getString("title"));
        }
        if (options.hasKey("message")) {
            bundle.putString("message", options.getString("message"));
        }
        if (options.hasKey(KEY_BUTTON_POSITIVE)) {
            bundle.putString("button_positive", options.getString(KEY_BUTTON_POSITIVE));
        }
        if (options.hasKey(KEY_BUTTON_NEGATIVE)) {
            bundle.putString("button_negative", options.getString(KEY_BUTTON_NEGATIVE));
        }
        if (options.hasKey(KEY_BUTTON_NEUTRAL)) {
            bundle.putString("button_neutral", options.getString(KEY_BUTTON_NEUTRAL));
        }
        if (options.hasKey(KEY_ITEMS)) {
            ReadableArray array = options.getArray(KEY_ITEMS);
            if (array == null) {
                j2b.h("Required value was null.");
                return;
            }
            CharSequence[] charSequenceArr = new CharSequence[array.size()];
            int size = array.size();
            for (int i2 = 0; i2 < size; i2++) {
                charSequenceArr[i2] = array.getString(i2);
            }
            bundle.putCharSequenceArray(KEY_ITEMS, charSequenceArr);
        }
        if (options.hasKey(KEY_CANCELABLE)) {
            bundle.putBoolean(KEY_CANCELABLE, options.getBoolean(KEY_CANCELABLE));
        }
        UiThreadUtil.runOnUiThread(new be(fragmentManagerHelper, 20, bundle, actionCallback));
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }
}
