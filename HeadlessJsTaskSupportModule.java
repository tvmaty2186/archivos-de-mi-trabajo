package com.facebook.react.modules.core;

import android.util.SparseArray;
import com.facebook.fbreact.specs.NativeHeadlessJsTaskSupportSpec;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import defpackage.ci4;
import defpackage.ei4;
import defpackage.jr0;
import defpackage.pj8;
import defpackage.s20;
import defpackage.xi3;
import java.util.WeakHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0011\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/facebook/react/modules/core/HeadlessJsTaskSupportModule;", "Lcom/facebook/fbreact/specs/NativeHeadlessJsTaskSupportSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "taskIdDouble", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "", "notifyTaskRetry", "(DLcom/facebook/react/bridge/Promise;)V", "notifyTaskFinished", "(D)V", "Companion", "ei4", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = "HeadlessJsTaskSupport")
public class HeadlessJsTaskSupportModule extends NativeHeadlessJsTaskSupportSpec {

    @NotNull
    public static final ei4 Companion = new ei4();

    @NotNull
    public static final String NAME = "HeadlessJsTaskSupport";

    public HeadlessJsTaskSupportModule(@Nullable ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.fbreact.specs.NativeHeadlessJsTaskSupportSpec
    public void notifyTaskFinished(double taskIdDouble) {
        boolean zContains;
        int i2 = (int) taskIdDouble;
        WeakHashMap weakHashMap = ci4.e;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        ci4 ci4VarV = jr0.v(reactApplicationContext);
        synchronized (ci4VarV) {
            zContains = ci4VarV.b.contains(Integer.valueOf(i2));
        }
        if (!zContains) {
            xi3.l(HeadlessJsTaskSupportModule.class, "Tried to finish non-active task with id %d. Did it time out?", Integer.valueOf(i2));
            return;
        }
        synchronized (ci4VarV) {
            boolean zRemove = ci4VarV.b.remove(Integer.valueOf(i2));
            ci4VarV.c.remove(Integer.valueOf(i2));
            SparseArray sparseArray = ci4VarV.d;
            Runnable runnable = (Runnable) sparseArray.get(i2);
            if (runnable != null) {
                UiThreadUtil.removeOnUiThread(runnable);
                sparseArray.remove(i2);
            }
            if (zRemove) {
                UiThreadUtil.runOnUiThread(new s20(ci4VarV, i2, 11));
            }
        }
    }

    @Override // com.facebook.fbreact.specs.NativeHeadlessJsTaskSupportSpec
    public void notifyTaskRetry(double taskIdDouble, @NotNull Promise promise) {
        boolean zContains;
        promise.getClass();
        int i2 = (int) taskIdDouble;
        WeakHashMap weakHashMap = ci4.e;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        ci4 ci4VarV = jr0.v(reactApplicationContext);
        synchronized (ci4VarV) {
            zContains = ci4VarV.b.contains(Integer.valueOf(i2));
        }
        if (!zContains) {
            xi3.l(HeadlessJsTaskSupportModule.class, "Tried to retry non-active task with id %d. Did it time out?", Integer.valueOf(i2));
            promise.resolve(Boolean.FALSE);
            return;
        }
        synchronized (ci4VarV) {
            throw new IllegalStateException(("Tried to retrieve non-existent task config with id " + i2 + ".").toString());
        }
    }
}
