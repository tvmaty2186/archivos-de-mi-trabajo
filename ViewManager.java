package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.yoga.YogaMeasureMode;
import defpackage.ah6;
import defpackage.bl8;
import defpackage.d12;
import defpackage.hj8;
import defpackage.iab;
import defpackage.j56;
import defpackage.lab;
import defpackage.nh5;
import defpackage.oab;
import defpackage.pv9;
import defpackage.qba;
import defpackage.vab;
import defpackage.xi3;
import defpackage.yk8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ViewManager<T extends View, C extends yk8> extends BaseJavaModule {
    private static final String TAG = "ViewManager";

    @Nullable
    private iab mDelegate;

    @Nullable
    private Map<Integer, Stack<T>> mRecyclableViews;

    public ViewManager() {
        super(null);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }

    private iab getOrCreateViewManagerDelegate() {
        iab iabVar = this.mDelegate;
        if (iabVar != null) {
            return iabVar;
        }
        iab delegate = getDelegate();
        this.mDelegate = delegate;
        return delegate;
    }

    @Nullable
    private Stack<T> getRecyclableViewStack(int i2, boolean z) {
        Map<Integer, Stack<T>> map = this.mRecyclableViews;
        if (map == null) {
            return null;
        }
        if (z && !map.containsKey(Integer.valueOf(i2))) {
            this.mRecyclableViews.put(Integer.valueOf(i2), new Stack<>());
        }
        return this.mRecyclableViews.get(Integer.valueOf(i2));
    }

    public C createShadowNodeInstance() {
        throw new RuntimeException("ViewManager subclasses must implement createShadowNodeInstance()");
    }

    @NonNull
    public T createView(int i2, @NonNull qba qbaVar, @Nullable bl8 bl8Var, @Nullable pv9 pv9Var, nh5 nh5Var) {
        T t = (T) createViewInstance(i2, qbaVar, bl8Var, pv9Var);
        if (t instanceof hj8) {
            ((hj8) t).setOnInterceptTouchEventListener(nh5Var);
        }
        return t;
    }

    @NonNull
    public T createViewInstance(int i2, @NonNull qba qbaVar, @Nullable bl8 bl8Var, @Nullable pv9 pv9Var) {
        T t;
        Object objUpdateState;
        Stack<T> recyclableViewStack = getRecyclableViewStack(qbaVar.b, true);
        if (recyclableViewStack == null || recyclableViewStack.empty()) {
            t = (T) createViewInstance(qbaVar);
        } else {
            T tPop = recyclableViewStack.pop();
            if (d12.c.enableViewRecycling() && tPop.getParent() != null) {
                ((ViewGroup) tPop.getParent()).removeView(tPop);
            }
            t = (T) recycleView(qbaVar, tPop);
        }
        t.setId(i2);
        addEventEmitters(qbaVar, t);
        if (bl8Var != null) {
            updateProperties(t, bl8Var);
        }
        if (pv9Var != null && (objUpdateState = updateState(t, bl8Var, pv9Var)) != null) {
            updateExtraData(t, objUpdateState);
        }
        return t;
    }

    @NonNull
    public abstract T createViewInstance(@NonNull qba qbaVar);

    public boolean experimental_isPrefetchingEnabled() {
        return d12.c.enableImagePrefetchingAndroid();
    }

    @Nullable
    public Map<String, Integer> getCommandsMap() {
        return null;
    }

    public iab getDelegate() {
        if (this instanceof oab) {
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("ViewManager using codegen must override getDelegate method (name: " + getName() + ")."));
        }
        return new ah6(this);
    }

    @Nullable
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return null;
    }

    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return null;
    }

    @Nullable
    public Map<String, Object> getExportedViewConstants() {
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    @NonNull
    public abstract String getName();

    public Map<String, String> getNativeProps() {
        Class<?> cls = getClass();
        Class<? extends C> shadowNodeClass = getShadowNodeClass();
        HashMap map = lab.a;
        HashMap map2 = new HashMap();
        for (vab vabVar : lab.c(cls).a.values()) {
            map2.put(vabVar.a, vabVar.b);
        }
        if (shadowNodeClass != null) {
            for (vab vabVar2 : lab.d(shadowNodeClass).a.values()) {
                map2.put(vabVar2.a, vabVar2.b);
            }
        }
        return map2;
    }

    public abstract Class<? extends C> getShadowNodeClass();

    public long measure(Context context, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2, @Nullable float[] fArr) {
        return 0L;
    }

    public void onDropViewInstance(@NonNull T t) {
        View viewPrepareToRecycleView;
        Context context = t.getContext();
        if (context == null) {
            xi3.f(TAG, "onDropViewInstance: view [" + t.getId() + "] has a null context");
            return;
        }
        if (!(context instanceof qba)) {
            xi3.f(TAG, "onDropViewInstance: view [" + t.getId() + "] has a context that is not a ThemedReactContext: " + context);
            return;
        }
        qba qbaVar = (qba) context;
        Stack<T> recyclableViewStack = getRecyclableViewStack(qbaVar.b, false);
        if (recyclableViewStack == null || (viewPrepareToRecycleView = prepareToRecycleView(qbaVar, t)) == null) {
            return;
        }
        recyclableViewStack.push(viewPrepareToRecycleView);
    }

    public void onSurfaceStopped(int i2) {
        Map<Integer, Stack<T>> map = this.mRecyclableViews;
        if (map != null) {
            map.remove(Integer.valueOf(i2));
        }
    }

    @Nullable
    public abstract T prepareToRecycleView(@NonNull qba qbaVar, @NonNull T t);

    public void receiveCommand(@NonNull T t, String str, ReadableArray readableArray) {
        getOrCreateViewManagerDelegate().r(t, str, readableArray);
    }

    public void setupViewRecycling() {
        if (d12.c.enableViewRecycling()) {
            this.mRecyclableViews = new HashMap();
        }
    }

    public void trimMemory() {
        if (this.mRecyclableViews != null) {
            this.mRecyclableViews = new HashMap();
        }
    }

    public abstract void updateExtraData(@NonNull T t, Object obj);

    public void updateProperties(@NonNull T t, bl8 bl8Var) {
        iab orCreateViewManagerDelegate = getOrCreateViewManagerDelegate();
        Iterator<Map.Entry<String, Object>> entryIterator = bl8Var.a.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            orCreateViewManagerDelegate.n(t, next.getKey(), next.getValue());
        }
        onAfterUpdateTransaction(t);
    }

    @Nullable
    public Object updateState(@NonNull T t, bl8 bl8Var, pv9 pv9Var) {
        return null;
    }

    @NonNull
    public C createShadowNodeInstance(@NonNull ReactApplicationContext reactApplicationContext) {
        return (C) createShadowNodeInstance();
    }

    @Deprecated
    public void receiveCommand(@NonNull T t, int i2, ReadableArray readableArray) {
    }

    public ViewManager(@Nullable ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }

    public void onAfterUpdateTransaction(@NonNull T t) {
    }

    public void addEventEmitters(@NonNull qba qbaVar, @NonNull T t) {
    }

    public T recycleView(@NonNull qba qbaVar, @NonNull T t) {
        return t;
    }

    public void experimental_prefetchResources(int i2, qba qbaVar, j56 j56Var) {
    }

    public void setPadding(T t, int i2, int i3, int i4, int i5) {
    }
}
