package com.facebook.react.uimanager;

import android.os.Trace;
import android.util.SparseBooleanArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.d;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.OnBatchCompleteListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.yoga.YogaDirection;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.e;
import defpackage.aoa;
import defpackage.bl8;
import defpackage.boa;
import defpackage.coa;
import defpackage.d94;
import defpackage.doa;
import defpackage.dv9;
import defpackage.e94;
import defpackage.ec3;
import defpackage.eoa;
import defpackage.f94;
import defpackage.fh8;
import defpackage.fk8;
import defpackage.h67;
import defpackage.ij6;
import defpackage.ioa;
import defpackage.j2b;
import defpackage.joa;
import defpackage.jr0;
import defpackage.lab;
import defpackage.loa;
import defpackage.lu0;
import defpackage.mab;
import defpackage.mh8;
import defpackage.mq5;
import defpackage.mx6;
import defpackage.nab;
import defpackage.noa;
import defpackage.nx6;
import defpackage.pj8;
import defpackage.poa;
import defpackage.qba;
import defpackage.qoa;
import defpackage.roa;
import defpackage.rv;
import defpackage.s34;
import defpackage.s62;
import defpackage.soa;
import defpackage.toa;
import defpackage.uoa;
import defpackage.vg9;
import defpackage.vna;
import defpackage.xi3;
import defpackage.xoa;
import defpackage.y5b;
import defpackage.y7a;
import defpackage.yk8;
import defpackage.yzb;
import defpackage.zk8;
import defpackage.zna;
import defpackage.zoa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@pj8(name = UIManagerModule.NAME)
@Deprecated(since = "This class is part of Legacy Architecture and will be removed in a future release")
public class UIManagerModule extends ReactContextBaseJavaModule implements OnBatchCompleteListener, LifecycleEventListener, UIManager {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEBUG;
    public static final String NAME = "UIManager";
    public static final String TAG;
    private int mBatchId;
    private final Map<String, Object> mCustomDirectEvents;
    private final EventDispatcher mEventDispatcher;
    private final doa mMemoryTrimCallback;
    private final Map<String, Object> mModuleConstants;
    private final zna mUIImplementation;
    private final CopyOnWriteArrayList<UIManagerListener> mUIManagerListeners;
    private final mab mViewManagerRegistry;

    static {
        LegacyArchitectureLogLevel.ERROR.getClass();
        TAG = "UIManagerModule";
        mh8.c.getClass();
        DEBUG = false;
    }

    public UIManagerModule(ReactApplicationContext reactApplicationContext, List<ViewManager> list, int i2) {
        super(reactApplicationContext);
        this.mMemoryTrimCallback = new doa();
        this.mUIManagerListeners = new CopyOnWriteArrayList<>();
        this.mBatchId = 0;
        d94.y(reactApplicationContext);
        ec3 ec3Var = new ec3(reactApplicationContext);
        this.mEventDispatcher = ec3Var;
        HashMap map = new HashMap();
        this.mCustomDirectEvents = map;
        this.mModuleConstants = createConstants(list, null, map);
        mab mabVar = new mab(list);
        this.mViewManagerRegistry = mabVar;
        this.mUIImplementation = new zna(reactApplicationContext, mabVar, ec3Var, i2);
        reactApplicationContext.addLifecycleEventListener(this);
    }

    private static Map<String, Object> createConstants(nab nabVar) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        new ArrayList().add("Lazy: " + Boolean.TRUE.toString());
        Trace.beginSection(rv.r0("CreateUIManagerConstants"));
        try {
            return lu0.Q(nabVar);
        } finally {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public <T extends View> int addRootView(T t, WritableMap writableMap) {
        Trace.beginSection(rv.r0("UIManagerModule.addRootView"));
        int iD = mq5.D();
        qba qbaVar = new qba(getReactApplicationContext(), t.getContext(), ((fk8) t).getSurfaceID(), -1);
        zna znaVar = this.mUIImplementation;
        synchronized (znaVar.a) {
            zk8 zk8Var = new zk8();
            if (f94.A(znaVar.c)) {
                YogaNative.jni_YGNodeStyleSetDirectionJNI(zk8Var.u.f, YogaDirection.RTL.intValue());
            }
            zk8Var.b = "Root";
            zk8Var.a = iD;
            zk8Var.d = qbaVar;
            qbaVar.runOnNativeModulesQueueThread(new y7a(znaVar, 2, zk8Var, false));
            mx6 mx6Var = znaVar.f.b;
            synchronized (mx6Var) {
                mx6Var.a(iD, t);
            }
        }
        Trace.endSection();
        return iD;
    }

    public void addUIBlock(vna vnaVar) {
        zoa zoaVar = this.mUIImplementation.f;
        zoaVar.f4751h.add(new uoa(zoaVar, vnaVar));
    }

    @Override // com.facebook.react.bridge.UIManager
    public void addUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mUIManagerListeners.add(uIManagerListener);
    }

    @ReactMethod
    public void clearJSResponder() {
        zoa zoaVar = this.mUIImplementation.f;
        zoaVar.f4751h.add(new ioa(zoaVar, 0, 0, true, false));
    }

    @ReactMethod
    public void configureNextLayoutAnimation(ReadableMap readableMap, Callback callback, Callback callback2) {
        zoa zoaVar = this.mUIImplementation.f;
        zoaVar.f4751h.add(new joa(zoaVar, readableMap, callback));
    }

    @ReactMethod
    public void createView(int i2, String str, int i3, ReadableMap readableMap) {
        bl8 bl8Var;
        if (DEBUG) {
            StringBuilder sbN = dv9.n(i2, "(UIManager.createView) tag: ", ", class: ", str, ", props: ");
            sbN.append(readableMap);
            xi3.c("ReactNative", sbN.toString());
            mh8.c.getClass();
        }
        zna znaVar = this.mUIImplementation;
        if (znaVar.j) {
            synchronized (znaVar.a) {
                try {
                    yk8 yk8VarCreateShadowNodeInstance = znaVar.e.a(str).createShadowNodeInstance(znaVar.c);
                    yk8 yk8VarA = znaVar.d.a(i3);
                    yzb.g(yk8VarA, "Root node with tag " + i3 + " doesn't exist");
                    ((zk8) yk8VarCreateShadowNodeInstance).a = i2;
                    ((zk8) yk8VarCreateShadowNodeInstance).b = str;
                    ((zk8) yk8VarCreateShadowNodeInstance).c = ((zk8) yk8VarA).a;
                    qba qbaVar = ((zk8) yk8VarA).d;
                    yzb.f(qbaVar);
                    yk8VarCreateShadowNodeInstance.b(qbaVar);
                    vg9 vg9Var = znaVar.d;
                    vg9Var.getClass();
                    vg9Var.c.w();
                    vg9Var.a.put(((zk8) yk8VarCreateShadowNodeInstance).a, yk8VarCreateShadowNodeInstance);
                    if (readableMap != null) {
                        bl8Var = new bl8(readableMap);
                        ((zk8) yk8VarCreateShadowNodeInstance).G(bl8Var);
                    } else {
                        bl8Var = null;
                    }
                    znaVar.g(yk8VarCreateShadowNodeInstance, bl8Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i2, int i3, @Nullable ReadableArray readableArray) {
        zna znaVar = this.mUIImplementation;
        znaVar.getClass();
        if (znaVar.d(i2, "dispatchViewManagerCommand: " + i3)) {
            zoa zoaVar = znaVar.f;
            zoaVar.getClass();
            zoaVar.g.add(new loa(zoaVar, i2, i3, readableArray));
        }
    }

    @ReactMethod
    public void dispatchViewManagerCommand(int i2, Dynamic dynamic, @Nullable ReadableArray readableArray) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        int iX = e94.x(i2);
        reactApplicationContext.getClass();
        UIManager uIManagerZ = jr0.z(reactApplicationContext, iX, true);
        if (uIManagerZ == null) {
            return;
        }
        if (dynamic.getType() == ReadableType.Number) {
            uIManagerZ.dispatchCommand(i2, dynamic.asInt(), readableArray);
        } else if (dynamic.getType() == ReadableType.String) {
            uIManagerZ.dispatchCommand(i2, dynamic.asString(), readableArray);
        }
    }

    @ReactMethod
    public void findSubviewIn(int i2, ReadableArray readableArray, Callback callback) {
        zna znaVar = this.mUIImplementation;
        float fRound = Math.round(jr0.U((float) readableArray.getDouble(0)));
        float fRound2 = Math.round(jr0.U((float) readableArray.getDouble(1)));
        zoa zoaVar = znaVar.f;
        zoaVar.f4751h.add(new poa(zoaVar, i2, fRound, fRound2, callback));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return this.mModuleConstants;
    }

    @Nullable
    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getConstantsForViewManager(String str) {
        ViewManager viewManagerB;
        mab mabVar = this.mUIImplementation.e;
        synchronized (mabVar) {
            str.getClass();
            viewManagerB = (ViewManager) mabVar.a.get(str);
            if (viewManagerB == null) {
                viewManagerB = mabVar.b != null ? mabVar.b(str) : null;
            }
        }
        if (viewManagerB == null) {
            return null;
        }
        return getConstantsForViewManager(viewManagerB, this.mCustomDirectEvents);
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getDefaultEventTypes() {
        return Arguments.makeNativeMap((Map<String, ? extends Object>) b.h(new Pair("bubblingEventTypes", eoa.a), new Pair("directEventTypes", eoa.b)));
    }

    @Deprecated
    public coa getDirectEventNamesResolver() {
        return new s62(17);
    }

    @Override // com.facebook.react.bridge.UIManager
    public EventDispatcher getEventDispatcher() {
        return this.mEventDispatcher;
    }

    @Override // com.facebook.react.bridge.NativeModule
    @NonNull
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public Map<String, Long> getPerformanceCounters() {
        zoa zoaVar = this.mUIImplementation.f;
        zoaVar.getClass();
        HashMap map = new HashMap();
        map.put("CommitStartTime", Long.valueOf(zoaVar.o));
        map.put("CommitEndTime", Long.valueOf(zoaVar.p));
        map.put("LayoutTime", Long.valueOf(zoaVar.q));
        map.put("DispatchViewUpdatesTime", Long.valueOf(zoaVar.r));
        map.put("RunStartTime", Long.valueOf(zoaVar.s));
        map.put("RunEndTime", Long.valueOf(zoaVar.t));
        map.put("BatchedExecutionTime", Long.valueOf(zoaVar.u));
        map.put("NonBatchedExecutionTime", Long.valueOf(zoaVar.v));
        map.put("NativeModulesThreadCpuTime", Long.valueOf(zoaVar.w));
        map.put("CreateViewCount", Long.valueOf(zoaVar.x));
        map.put("UpdatePropsCount", Long.valueOf(zoaVar.y));
        return map;
    }

    @Deprecated
    public zna getUIImplementation() {
        return this.mUIImplementation;
    }

    @Deprecated
    public mab getViewManagerRegistry_DO_NOT_USE() {
        return this.mViewManagerRegistry;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        getReactApplicationContext().registerComponentCallbacks(this.mMemoryTrimCallback);
        getReactApplicationContext().registerComponentCallbacks(this.mViewManagerRegistry);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        this.mEventDispatcher.c();
        zna znaVar = this.mUIImplementation;
        znaVar.j = false;
        znaVar.e.c();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.unregisterComponentCallbacks(this.mMemoryTrimCallback);
        reactApplicationContext.unregisterComponentCallbacks(this.mViewManagerRegistry);
        lab.a();
    }

    public void invalidateNodeLayout(int i2) {
        yk8 yk8VarA = this.mUIImplementation.d.a(i2);
        if (yk8VarA != null) {
            ((zk8) yk8VarA).i();
            this.mUIImplementation.e(-1);
        } else {
            xi3.o("ReactNative", "Warning : attempted to dirty a non-existent react shadow node. reactTag=" + i2);
        }
    }

    @ReactMethod
    public void manageChildren(int i2, @Nullable ReadableArray readableArray, @Nullable ReadableArray readableArray2, @Nullable ReadableArray readableArray3, @Nullable ReadableArray readableArray4, @Nullable ReadableArray readableArray5) {
        boolean z;
        ReadableArray readableArray6 = readableArray;
        if (DEBUG) {
            xi3.c("ReactNative", "(UIManager.manageChildren) tag: " + i2 + ", moveFrom: " + readableArray6 + ", moveTo: " + readableArray2 + ", addTags: " + readableArray3 + ", atIndices: " + readableArray4 + ", removeFrom: " + readableArray5);
            mh8.c.getClass();
        }
        zna znaVar = this.mUIImplementation;
        if (znaVar.j) {
            synchronized (znaVar.a) {
                try {
                    yk8 yk8VarA = znaVar.d.a(i2);
                    int size = readableArray6 == null ? 0 : readableArray6.size();
                    int size2 = readableArray3 == null ? 0 : readableArray3.size();
                    int size3 = readableArray5 == null ? 0 : readableArray5.size();
                    if (size != 0 && (readableArray2 == null || size != readableArray2.size())) {
                        throw new IllegalViewOperationException("Size of moveFrom != size of moveTo!");
                    }
                    if (size2 != 0 && (readableArray4 == null || size2 != readableArray4.size())) {
                        throw new IllegalViewOperationException("Size of addChildTags != size of addAtIndices!");
                    }
                    int i3 = size + size2;
                    y5b[] y5bVarArr = new y5b[i3];
                    int i4 = size + size3;
                    int[] iArr = new int[i4];
                    int[] iArr2 = new int[i4];
                    int[] iArr3 = new int[size3];
                    if (size > 0) {
                        yzb.f(readableArray6);
                        yzb.f(readableArray2);
                        int i5 = 0;
                        while (i5 < size) {
                            int i6 = size;
                            int i7 = readableArray6.getInt(i5);
                            int i8 = ((zk8) yk8VarA).j(i7).a;
                            y5bVarArr[i5] = new y5b(i8, readableArray2.getInt(i5));
                            iArr[i5] = i7;
                            iArr2[i5] = i8;
                            i5++;
                            readableArray6 = readableArray;
                            size = i6;
                            yk8VarA = yk8VarA;
                        }
                    }
                    yk8 yk8Var = yk8VarA;
                    int i9 = size;
                    if (size2 > 0) {
                        yzb.f(readableArray3);
                        yzb.f(readableArray4);
                        for (int i10 = 0; i10 < size2; i10++) {
                            y5bVarArr[i9 + i10] = new y5b(readableArray3.getInt(i10), readableArray4.getInt(i10));
                        }
                    }
                    if (size3 > 0) {
                        yzb.f(readableArray5);
                        for (int i11 = 0; i11 < size3; i11++) {
                            int i12 = readableArray5.getInt(i11);
                            int i13 = ((zk8) yk8Var).j(i12).a;
                            int i14 = i9 + i11;
                            iArr[i14] = i12;
                            iArr2[i14] = i13;
                            iArr3[i11] = i13;
                        }
                    }
                    Arrays.sort(y5bVarArr, y5b.c);
                    Arrays.sort(iArr);
                    int i15 = -1;
                    for (int i16 = i4 - 1; i16 >= 0; i16--) {
                        int i17 = iArr[i16];
                        if (i17 == i15) {
                            throw new IllegalViewOperationException("Repeated indices in Removal list for view tag: " + i2);
                        }
                        ((zk8) yk8Var).t(i17);
                        i15 = iArr[i16];
                    }
                    for (int i18 = 0; i18 < i3; i18++) {
                        y5b y5bVar = y5bVarArr[i18];
                        yk8 yk8VarA2 = znaVar.d.a(y5bVar.a);
                        if (yk8VarA2 == null) {
                            throw new IllegalViewOperationException("Trying to add unknown view tag: " + y5bVar.a);
                        }
                        ((zk8) yk8Var).g(yk8VarA2, y5bVar.b);
                    }
                    nx6 nx6Var = znaVar.g;
                    vg9 vg9Var = nx6Var.b;
                    for (int i19 = 0; i19 < i4; i19++) {
                        int i20 = iArr2[i19];
                        int i21 = 0;
                        while (true) {
                            if (i21 >= size3) {
                                z = false;
                                break;
                            } else {
                                if (iArr3[i21] == i20) {
                                    z = true;
                                    break;
                                }
                                i21++;
                            }
                        }
                        nx6Var.g(vg9Var.a(i20), z);
                    }
                    int i22 = 0;
                    while (i22 < i3) {
                        y5b y5bVar2 = y5bVarArr[i22];
                        yk8 yk8Var2 = yk8Var;
                        nx6Var.c(yk8Var2, vg9Var.a(y5bVar2.a), y5bVar2.b);
                        i22++;
                        yk8Var = yk8Var2;
                    }
                    for (int i23 = 0; i23 < size3; i23++) {
                        yk8 yk8VarA3 = znaVar.d.a(iArr3[i23]);
                        znaVar.j(yk8VarA3);
                        e eVar = ((zk8) yk8VarA3).u;
                        if (eVar != null) {
                            eVar.l();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @ReactMethod
    public void measure(int i2, Callback callback) {
        zna znaVar = this.mUIImplementation;
        if (znaVar.j) {
            zoa zoaVar = znaVar.f;
            zoaVar.f4751h.add(new qoa(zoaVar, i2, callback, 1));
        }
    }

    @ReactMethod
    public void measureInWindow(int i2, Callback callback) {
        zna znaVar = this.mUIImplementation;
        if (znaVar.j) {
            zoa zoaVar = znaVar.f;
            zoaVar.f4751h.add(new qoa(zoaVar, i2, callback, 0));
        }
    }

    @ReactMethod
    public void measureLayout(int i2, int i3, Callback callback, Callback callback2) {
        zna znaVar = this.mUIImplementation;
        if (znaVar.j) {
            try {
                znaVar.h(i2, i3, znaVar.f4749h);
                callback2.invoke(Float.valueOf(jr0.S(znaVar.f4749h[0])), Float.valueOf(jr0.S(znaVar.f4749h[1])), Float.valueOf(jr0.S(znaVar.f4749h[2])), Float.valueOf(jr0.S(znaVar.f4749h[3])));
            } catch (IllegalViewOperationException e) {
                callback.invoke(e.getMessage());
            }
        }
    }

    @Override // com.facebook.react.bridge.OnBatchCompleteListener
    public void onBatchComplete() {
        int size;
        int i2 = this.mBatchId;
        this.mBatchId = i2 + 1;
        new ArrayList().add("BatchId: " + String.valueOf(i2));
        StringBuilder sb = new StringBuilder();
        sb.append("onBatchCompleteUI");
        sb.append("");
        rv.f(sb.toString());
        Iterator<UIManagerListener> it = this.mUIManagerListeners.iterator();
        while (it.hasNext()) {
            it.next().willDispatchViewUpdates(this);
        }
        try {
            mx6 mx6Var = this.mUIImplementation.f.b;
            synchronized (mx6Var) {
                size = mx6Var.c.size();
            }
            if (size > 0) {
                this.mUIImplementation.e(i2);
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        this.mUIImplementation.getClass();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        zoa zoaVar = this.mUIImplementation.f;
        zoaVar.k = false;
        fh8 fh8Var = fh8.f;
        if (fh8Var == null) {
            j2b.h("ReactChoreographer needs to be initialized.");
        } else {
            fh8Var.d(ReactChoreographer$CallbackType.DISPATCH_UI, zoaVar.e);
            zoaVar.c();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        zoa zoaVar = this.mUIImplementation.f;
        zoaVar.k = true;
        fh8 fh8Var = fh8.f;
        if (fh8Var != null) {
            fh8Var.b(ReactChoreographer$CallbackType.DISPATCH_UI, zoaVar.e);
        } else {
            j2b.h("ReactChoreographer needs to be initialized.");
        }
    }

    public void prependUIBlock(vna vnaVar) {
        zoa zoaVar = this.mUIImplementation.f;
        zoaVar.f4751h.add(0, new uoa(zoaVar, vnaVar));
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public void profileNextBatch() {
        zoa zoaVar = this.mUIImplementation.f;
        zoaVar.m = true;
        zoaVar.o = 0L;
        zoaVar.x = 0L;
        zoaVar.y = 0L;
    }

    @Override // com.facebook.react.bridge.UIManager
    public void receiveEvent(int i2, int i3, String str, @Nullable WritableMap writableMap) {
        ((RCTEventEmitter) getReactApplicationContext().getJSModule(RCTEventEmitter.class)).receiveEvent(i3, str, writableMap);
    }

    @ReactMethod
    public void removeRootView(int i2) {
        zna znaVar = this.mUIImplementation;
        synchronized (znaVar.a) {
            vg9 vg9Var = znaVar.d;
            SparseBooleanArray sparseBooleanArray = vg9Var.b;
            vg9Var.c.w();
            if (i2 != -1) {
                if (!sparseBooleanArray.get(i2)) {
                    throw new IllegalViewOperationException(ij6.k(i2, "View with tag ", " is not registered as a root view"));
                }
                vg9Var.a.remove(i2);
                sparseBooleanArray.delete(i2);
            }
        }
        zoa zoaVar = znaVar.f;
        zoaVar.f4751h.add(new roa(zoaVar, i2));
    }

    @Override // com.facebook.react.bridge.UIManager
    public void removeUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mUIManagerListeners.remove(uIManagerListener);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Nullable
    @Deprecated
    public String resolveCustomDirectEventName(@Nullable String str) {
        Map map;
        return (str == null || (map = (Map) this.mCustomDirectEvents.get(str)) == null) ? str : (String) map.get("registrationName");
    }

    @Deprecated
    public int resolveRootTagFromReactTag(int i2) {
        if (i2 % 10 != 1) {
            vg9 vg9Var = this.mUIImplementation.d;
            vg9Var.c.w();
            if (!vg9Var.b.get(i2)) {
                yk8 yk8VarA = vg9Var.a(i2);
                if (yk8VarA != null) {
                    zk8 zk8Var = (zk8) yk8VarA;
                    yzb.d(zk8Var.c != 0);
                    return zk8Var.c;
                }
                xi3.o("ReactNative", "Warning : attempted to resolve a non-existent react shadow node. reactTag=" + i2);
                return 0;
            }
        }
        return i2;
    }

    @Override // com.facebook.react.bridge.UIManager
    public View resolveView(int i2) {
        UiThreadUtil.assertOnUiThread();
        return this.mUIImplementation.f.b.k(i2);
    }

    @Override // com.facebook.react.bridge.UIManager
    @ReactMethod
    public void sendAccessibilityEvent(int i2, int i3) {
        int iX = e94.x(i2);
        if (iX != 2) {
            zoa zoaVar = this.mUIImplementation.f;
            zoaVar.f4751h.add(new soa(zoaVar, i2, i3));
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        UIManager uIManagerZ = jr0.z(reactApplicationContext, iX, true);
        if (uIManagerZ != null) {
            uIManagerZ.sendAccessibilityEvent(i2, i3);
        }
    }

    @ReactMethod
    public void setChildren(int i2, ReadableArray readableArray) {
        if (DEBUG) {
            xi3.c("ReactNative", "(UIManager.setChildren) tag: " + i2 + ", children: " + readableArray);
            mh8.c.getClass();
        }
        zna znaVar = this.mUIImplementation;
        if (znaVar.j) {
            synchronized (znaVar.a) {
                try {
                    yk8 yk8VarA = znaVar.d.a(i2);
                    for (int i3 = 0; i3 < readableArray.size(); i3++) {
                        yk8 yk8VarA2 = znaVar.d.a(readableArray.getInt(i3));
                        if (yk8VarA2 == null) {
                            throw new IllegalViewOperationException("Trying to add unknown view tag: " + readableArray.getInt(i3));
                        }
                        ((zk8) yk8VarA).g(yk8VarA2, i3);
                    }
                    nx6 nx6Var = znaVar.g;
                    nx6Var.getClass();
                    for (int i4 = 0; i4 < readableArray.size(); i4++) {
                        nx6Var.c(yk8VarA, nx6Var.b.a(readableArray.getInt(i4)), i4);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @ReactMethod
    public void setJSResponder(int i2, boolean z) {
        zna znaVar = this.mUIImplementation;
        yk8 yk8VarA = znaVar.d.a(i2);
        if (yk8VarA == null) {
            return;
        }
        while (true) {
            zk8 zk8Var = (zk8) yk8VarA;
            if (zk8Var.l() != NativeKind.NONE) {
                zoa zoaVar = znaVar.f;
                zoaVar.f4751h.add(new ioa(zoaVar, zk8Var.a, i2, false, z));
                return;
            }
            yk8VarA = zk8Var.f4744h;
        }
    }

    @ReactMethod
    public void setLayoutAnimationEnabledExperimental(boolean z) {
        zoa zoaVar = this.mUIImplementation.f;
        zoaVar.f4751h.add(new toa(zoaVar, z));
    }

    public void setViewHierarchyUpdateDebugListener(@Nullable h67 h67Var) {
        this.mUIImplementation.f.getClass();
    }

    public void setViewLocalData(int i2, Object obj) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.assertOnUiQueueThread();
        reactApplicationContext.runOnNativeModulesQueueThread(new aoa(this, reactApplicationContext, i2, obj));
    }

    @Override // com.facebook.react.bridge.UIManager
    public <T extends View> int startSurface(T t, String str, WritableMap writableMap, int i2, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.facebook.react.bridge.UIManager
    public void stopSurface(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.facebook.react.bridge.UIManager
    public void synchronouslyUpdateViewOnUIThread(int i2, ReadableMap readableMap) {
        zna znaVar = this.mUIImplementation;
        bl8 bl8Var = new bl8(readableMap);
        znaVar.getClass();
        UiThreadUtil.assertOnUiThread();
        znaVar.f.b.n(i2, bl8Var);
    }

    public void updateInsetsPadding(int i2, int i3, int i4, int i5, int i6) {
        getReactApplicationContext().assertOnNativeModulesQueueThread();
        zna znaVar = this.mUIImplementation;
        yk8 yk8VarA = znaVar.d.a(i2);
        if (yk8VarA == null) {
            xi3.o("ReactNative", "Tried to update size of non-existent tag: " + i2);
        } else {
            yk8VarA.c(i4, 4);
            yk8VarA.c(i3, 1);
            yk8VarA.c(i6, 5);
            yk8VarA.c(i5, 3);
            znaVar.f();
        }
    }

    public void updateNodeSize(int i2, int i3, int i4) {
        getReactApplicationContext().assertOnNativeModulesQueueThread();
        zna znaVar = this.mUIImplementation;
        yk8 yk8VarA = znaVar.d.a(i2);
        if (yk8VarA == null) {
            xi3.o("ReactNative", "Tried to update size of non-existent tag: " + i2);
        } else {
            float f = i3;
            e eVar = ((zk8) yk8VarA).u;
            YogaNative.jni_YGNodeStyleSetWidthJNI(eVar.f, f);
            YogaNative.jni_YGNodeStyleSetHeightJNI(eVar.f, i4);
            znaVar.f();
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void updateRootLayoutSpecs(int i2, int i3, int i4, int i5, int i6) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.runOnNativeModulesQueueThread(new boa(this, reactApplicationContext, i2, i3, i4));
    }

    @ReactMethod
    public void updateView(int i2, String str, ReadableMap readableMap) {
        if (DEBUG) {
            StringBuilder sbN = dv9.n(i2, "(UIManager.updateView) tag: ", ", class: ", str, ", props: ");
            sbN.append(readableMap);
            xi3.c("ReactNative", sbN.toString());
            mh8.c.getClass();
        }
        zna znaVar = this.mUIImplementation;
        if (znaVar.j) {
            znaVar.e.a(str);
            yk8 yk8VarA = znaVar.d.a(i2);
            if (yk8VarA == null) {
                throw new IllegalViewOperationException(dv9.h("Trying to update non-existent view with tag ", i2));
            }
            if (readableMap != null) {
                bl8 bl8Var = new bl8(readableMap);
                zk8 zk8Var = (zk8) yk8VarA;
                zk8Var.G(bl8Var);
                if (zk8Var instanceof s34) {
                    return;
                }
                nx6 nx6Var = znaVar.g;
                nx6Var.getClass();
                if (zk8Var.j && !nx6.f(bl8Var)) {
                    nx6Var.h(yk8VarA, bl8Var);
                } else {
                    if (zk8Var.j) {
                        return;
                    }
                    zoa zoaVar = nx6Var.a;
                    int i3 = zk8Var.a;
                    zoaVar.y++;
                    zoaVar.f4751h.add(new xoa(zoaVar, i3, bl8Var, 0));
                }
            }
        }
    }

    @ReactMethod
    @Deprecated
    public void viewIsDescendantOf(int i2, int i3, Callback callback) {
        boolean z;
        vg9 vg9Var = this.mUIImplementation.d;
        yk8 yk8VarA = vg9Var.a(i2);
        yk8 yk8VarA2 = vg9Var.a(i3);
        if (yk8VarA == null || yk8VarA2 == null) {
            callback.invoke(Boolean.FALSE);
            return;
        }
        zk8 zk8Var = (zk8) yk8VarA2;
        for (zk8 zk8Var2 = ((zk8) yk8VarA).f4744h; zk8Var2 != null; zk8Var2 = zk8Var2.f4744h) {
            if (zk8Var2 == zk8Var) {
                z = true;
                callback.invoke(Boolean.valueOf(z));
            }
        }
        z = false;
        callback.invoke(Boolean.valueOf(z));
    }

    @Override // com.facebook.react.bridge.UIManager
    public void receiveEvent(int i2, String str, @Nullable WritableMap writableMap) {
        receiveEvent(-1, i2, str, writableMap);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void dispatchCommand(int i2, String str, @Nullable ReadableArray readableArray) {
        zna znaVar = this.mUIImplementation;
        znaVar.getClass();
        if (znaVar.d(i2, "dispatchViewManagerCommand: " + str)) {
            zoa zoaVar = znaVar.f;
            zoaVar.getClass();
            zoaVar.g.add(new noa(zoaVar, i2, str, readableArray));
        }
    }

    @Nullable
    public static WritableMap getConstantsForViewManager(ViewManager viewManager, Map<String, Object> map) {
        d dVar = new d("UIManagerModule.getConstantsForViewManager");
        dVar.i(viewManager.getName(), "ViewManager");
        dVar.i(Boolean.TRUE, "Lazy");
        dVar.j();
        try {
            return Arguments.makeNativeMap(lu0.S(viewManager, null, map));
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void markActiveTouchForTag(int i2, int i3) {
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sweepActiveTouchForTag(int i2, int i3) {
    }

    public UIManagerModule(ReactApplicationContext reactApplicationContext, nab nabVar, int i2) {
        super(reactApplicationContext);
        this.mMemoryTrimCallback = new doa();
        this.mUIManagerListeners = new CopyOnWriteArrayList<>();
        this.mBatchId = 0;
        d94.y(reactApplicationContext);
        ec3 ec3Var = new ec3(reactApplicationContext);
        this.mEventDispatcher = ec3Var;
        this.mModuleConstants = createConstants(nabVar);
        this.mCustomDirectEvents = eoa.b;
        mab mabVar = new mab(nabVar);
        this.mViewManagerRegistry = mabVar;
        this.mUIImplementation = new zna(reactApplicationContext, mabVar, ec3Var, i2);
        reactApplicationContext.addLifecycleEventListener(this);
    }

    public static Map<String, Object> createConstants(List<ViewManager> list, @Nullable Map<String, Object> map, @Nullable Map<String, Object> map2) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        new ArrayList().add("Lazy: " + Boolean.FALSE.toString());
        Trace.beginSection(rv.r0("CreateUIManagerConstants"));
        try {
            return lu0.R(list, map, map2);
        } finally {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
        }
    }

    public <T extends View> int addRootView(T t) {
        return addRootView(t, null);
    }
}
