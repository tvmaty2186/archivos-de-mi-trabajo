package com.facebook.react.runtime;

import android.content.res.AssetManager;
import android.os.Trace;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.RuntimeScheduler;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.queue.MessageQueueThread;
import com.facebook.react.bridge.queue.MessageQueueThreadSpec;
import com.facebook.react.bridge.queue.ReactQueueConfigurationImpl;
import com.facebook.react.bridge.queue.ReactQueueConfigurationSpec;
import com.facebook.react.defaults.DefaultReactHostDelegate;
import com.facebook.react.defaults.DefaultTurboModuleManagerDelegate;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.FabricUIManagerBinding;
import com.facebook.react.fabric.SurfaceHandlerBinding;
import com.facebook.react.fabric.events.EventBeatManager;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.NativeMethodCallInvokerHolderImpl;
import com.facebook.react.uimanager.ComponentNameResolverBinding;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.facebook.soloader.SoLoader;
import defpackage.b72;
import defpackage.ci4;
import defpackage.cl8;
import defpackage.cs1;
import defpackage.d12;
import defpackage.d94;
import defpackage.es0;
import defpackage.f82;
import defpackage.fh8;
import defpackage.fj8;
import defpackage.gb6;
import defpackage.gj8;
import defpackage.hd1;
import defpackage.j2b;
import defpackage.jh2;
import defpackage.jr0;
import defpackage.l57;
import defpackage.li8;
import defpackage.mab;
import defpackage.ox2;
import defpackage.rv;
import defpackage.ve9;
import defpackage.xi3;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@ox2
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001:\u0002DEJ\u0010\u0010\u0003\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\rH\u0087 ¢\u0006\u0004\b\u0010\u0010\u0011J\\\u0010$\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0083 ¢\u0006\u0004\b$\u0010%J \u0010(\u001a\u00020\r2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\bH\u0082 ¢\u0006\u0004\b(\u0010)J \u0010-\u001a\u00020\r2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\bH\u0082 ¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020/H\u0082 ¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0005H\u0082 ¢\u0006\u0004\b2\u0010\u0007J\u0010\u00104\u001a\u000203H\u0082 ¢\u0006\u0004\b4\u00105J\u0010\u00107\u001a\u000206H\u0082 ¢\u0006\u0004\b7\u00108J \u0010<\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\bH\u0082 ¢\u0006\u0004\b<\u0010=J\u0018\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u000209H\u0082 ¢\u0006\u0004\b?\u0010@R\u001a\u0010A\u001a\u00020#8\u0002X\u0083\u0004¢\u0006\f\n\u0004\bA\u0010B\u0012\u0004\bC\u0010\u0011¨\u0006F"}, d2 = {"Lcom/facebook/react/runtime/ReactInstance;", "", "Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "getJSCallInvokerHolder", "()Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "Lcom/facebook/react/bridge/RuntimeExecutor;", "getBufferedRuntimeExecutor", "()Lcom/facebook/react/bridge/RuntimeExecutor;", "", "moduleName", "methodName", "Lcom/facebook/react/bridge/NativeArray;", "args", "", "callFunctionOnModule", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/NativeArray;)V", "unregisterFromInspector", "()V", "Lcom/facebook/react/runtime/JSRuntimeFactory;", "jsRuntimeFactory", "Lcom/facebook/react/bridge/queue/MessageQueueThread;", "jsMessageQueueThread", "nativeModulesMessageQueueThread", "Lcom/facebook/react/modules/core/JavaTimerManager;", "timerManager", "Lcom/facebook/react/runtime/JSTimerExecutor;", "jsTimerExecutor", "Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler;", "jReactExceptionsManager", "Lcom/facebook/react/runtime/BindingsInstaller;", "jBindingsInstaller", "", "isProfiling", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "reactHostInspectorTarget", "Lcom/facebook/jni/HybridData;", "initHybrid", "(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler;Lcom/facebook/react/runtime/BindingsInstaller;ZLcom/facebook/react/runtime/ReactHostInspectorTarget;)Lcom/facebook/jni/HybridData;", "fileName", "sourceURL", "loadJSBundleFromFile", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/res/AssetManager;", "assetManager", "assetURL", "loadJSBundleFromAssets", "(Landroid/content/res/AssetManager;Ljava/lang/String;)V", "Lcom/facebook/react/turbomodule/core/NativeMethodCallInvokerHolderImpl;", "getNativeMethodCallInvokerHolder", "()Lcom/facebook/react/turbomodule/core/NativeMethodCallInvokerHolderImpl;", "getUnbufferedRuntimeExecutor", "Lcom/facebook/react/bridge/RuntimeScheduler;", "getRuntimeScheduler", "()Lcom/facebook/react/bridge/RuntimeScheduler;", "", "getJavaScriptContext", "()J", "", "segmentId", "segmentPath", "registerSegmentNative", "(ILjava/lang/String;)V", "pressureLevel", "handleMemoryPressureJs", "(I)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "gj8", "ve9", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactInstance {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f938h = 0;
    public final es0 a;
    public final TurboModuleManager b;
    public final JavaTimerManager c;
    public final ve9 d;
    public final ReactQueueConfigurationImpl e;
    public final FabricUIManager f;
    public final JavaScriptContextHolder g;

    @ox2
    @NotNull
    private final HybridData mHybridData;

    static {
        SoLoader.i("rninstance");
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [ti8] */
    public ReactInstance(es0 es0Var, DefaultReactHostDelegate defaultReactHostDelegate, ComponentFactory componentFactory, jh2 jh2Var, li8 li8Var, ReactHostInspectorTarget reactHostInspectorTarget) {
        defaultReactHostDelegate.getClass();
        componentFactory.getClass();
        jh2Var.getClass();
        this.a = es0Var;
        Trace.beginSection(rv.r0("ReactInstance.initialize"));
        MessageQueueThreadSpec.Companion companion = MessageQueueThreadSpec.INSTANCE;
        ReactQueueConfigurationImpl reactQueueConfigurationImplCreate = ReactQueueConfigurationImpl.INSTANCE.create(new ReactQueueConfigurationSpec(companion.newBackgroundThreadSpec("v_native"), companion.newBackgroundThreadSpec("v_js")), li8Var);
        this.e = reactQueueConfigurationImplCreate;
        xi3.c("ReactInstance", "Calling initializeMessageQueueThreads()");
        es0Var.initializeMessageQueueThreads(reactQueueConfigurationImplCreate);
        MessageQueueThread jSQueueThread = reactQueueConfigurationImplCreate.getJSQueueThread();
        MessageQueueThread nativeModulesQueueThread = reactQueueConfigurationImplCreate.getNativeModulesQueueThread();
        if (fh8.f == null) {
            fh8.f = new fh8();
        }
        JSTimerExecutor jSTimerExecutor = new JSTimerExecutor();
        fh8 fh8Var = fh8.f;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (fh8Var == null) {
            j2b.h("ReactChoreographer needs to be initialized.");
            throw null;
        }
        JavaTimerManager javaTimerManager = new JavaTimerManager(es0Var, jSTimerExecutor, fh8Var, jh2Var);
        this.c = javaTimerManager;
        this.mHybridData = initHybrid(defaultReactHostDelegate.c, jSQueueThread, nativeModulesQueueThread, javaTimerManager, jSTimerExecutor, new gj8(this, li8Var), null, InspectorFlags.getIsProfilingBuild(), reactHostInspectorTarget);
        this.g = new JavaScriptContextHolder(getJavaScriptContext());
        Trace.beginSection(rv.r0("ReactInstance.initialize#initTurboModules"));
        ArrayList arrayList = new ArrayList();
        final ReactHostImpl reactHostImpl = es0Var.a;
        arrayList.add(new cs1(reactHostImpl.f, new f82() { // from class: ti8
            @Override // defpackage.f82
            public final void l() {
                AtomicInteger atomicInteger = ReactHostImpl.z;
                UiThreadUtil.assertOnUiThread();
                f82 f82Var = reactHostImpl.q;
                if (f82Var != null) {
                    f82Var.l();
                }
            }
        }));
        arrayList.addAll(defaultReactHostDelegate.b);
        b72 b72Var = defaultReactHostDelegate.e;
        b72Var.getClass();
        List listQ0 = CollectionsKt.q0(arrayList);
        b72Var.b = listQ0;
        if (listQ0 == null) {
            zg0.p("A set of ReactPackages must be provided to create ReactPackageTurboModuleManagerDelegate");
            throw null;
        }
        ArrayList arrayList2 = (ArrayList) b72Var.c;
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            hd1.s((Iterable) ((Function1) obj).invoke(es0Var), arrayList3);
        }
        DefaultTurboModuleManagerDelegate defaultTurboModuleManagerDelegate = new DefaultTurboModuleManagerDelegate(es0Var, listQ0, arrayList3, defaultConstructorMarker);
        RuntimeExecutor unbufferedRuntimeExecutor = getUnbufferedRuntimeExecutor();
        this.b = new TurboModuleManager(unbufferedRuntimeExecutor, defaultTurboModuleManagerDelegate, getJSCallInvokerHolder(), getNativeMethodCallInvokerHolder());
        Trace.endSection();
        Trace.beginSection(rv.r0("ReactInstance.initialize#initFabric"));
        ve9 ve9Var = new ve9(arrayList, this.a);
        this.d = ve9Var;
        ComponentNameResolverBinding.install(unbufferedRuntimeExecutor, new gb6(this));
        if (d12.c.useNativeViewConfigsInBridgelessMode()) {
            HashMap map = new HashMap();
            UIConstantsProviderBinding.install(unbufferedRuntimeExecutor, new l57(22), new fj8(this, map), new fj8(this, map));
        }
        EventBeatManager eventBeatManager = new EventBeatManager();
        FabricUIManager fabricUIManager = new FabricUIManager(this.a, new mab(ve9Var), eventBeatManager);
        this.f = fabricUIManager;
        d94.y(this.a);
        new FabricUIManagerBinding().b(getBufferedRuntimeExecutor(), getRuntimeScheduler(), fabricUIManager, eventBeatManager, componentFactory);
        fabricUIManager.initialize();
        Trace.endSection();
        Trace.endSection();
    }

    private final native long getJavaScriptContext();

    private final native NativeMethodCallInvokerHolderImpl getNativeMethodCallInvokerHolder();

    private final native RuntimeScheduler getRuntimeScheduler();

    private final native RuntimeExecutor getUnbufferedRuntimeExecutor();

    private final native void handleMemoryPressureJs(int pressureLevel);

    @ox2
    private final native HybridData initHybrid(JSRuntimeFactory jsRuntimeFactory, MessageQueueThread jsMessageQueueThread, MessageQueueThread nativeModulesMessageQueueThread, JavaTimerManager timerManager, JSTimerExecutor jsTimerExecutor, ReactJsExceptionHandler jReactExceptionsManager, BindingsInstaller jBindingsInstaller, boolean isProfiling, ReactHostInspectorTarget reactHostInspectorTarget);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromAssets(AssetManager assetManager, String assetURL);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromFile(String fileName, String sourceURL);

    private final native void registerSegmentNative(int segmentId, String segmentPath);

    public final void c() {
        xi3.c("ReactInstance", "ReactInstance.destroy() is called.");
        this.e.destroy();
        this.b.invalidate();
        this.f.invalidate();
        JavaTimerManager javaTimerManager = this.c;
        javaTimerManager.getClass();
        WeakHashMap weakHashMap = ci4.e;
        ReactApplicationContext reactApplicationContext = javaTimerManager.a;
        jr0.v(reactApplicationContext).a.remove(javaTimerManager);
        reactApplicationContext.removeLifecycleEventListener(javaTimerManager);
        javaTimerManager.b();
        if (javaTimerManager.n) {
            javaTimerManager.c.d(ReactChoreographer$CallbackType.IDLE_EVENT, javaTimerManager.k);
            javaTimerManager.n = false;
        }
        this.mHybridData.resetNative();
        this.g.clear();
    }

    public final native void callFunctionOnModule(@NotNull String moduleName, @NotNull String methodName, @NotNull NativeArray args);

    public final NativeModule d(String str) {
        NativeModule module;
        str.getClass();
        synchronized (this.b) {
            module = this.b.getModule(str);
        }
        return module;
    }

    public final void e(int i2) {
        try {
            handleMemoryPressureJs(i2);
        } catch (NullPointerException unused) {
            ReactSoftExceptionLogger.logSoftException("ReactInstance", new ReactNoCrashSoftException("Native method handleMemoryPressureJs is called earlier than librninstance.so got ready."));
        }
    }

    public final void f(int i2, String str) {
        registerSegmentNative(i2, str);
    }

    public final void g(cl8 cl8Var) {
        cl8Var.getClass();
        SurfaceHandlerBinding surfaceHandlerBinding = cl8Var.a;
        SurfaceHandlerBinding surfaceHandlerBinding2 = cl8Var.a;
        xi3.c("ReactInstance", "startSurface() is called with surface: " + surfaceHandlerBinding.c());
        rv.f("ReactInstance.startSurface");
        ReactSurfaceView reactSurfaceViewD = cl8Var.d();
        if (reactSurfaceViewD == null) {
            j2b.h("Starting surface without a view is not supported, use prerenderSurface instead.");
            return;
        }
        if (reactSurfaceViewD.getId() != -1) {
            ReactSoftExceptionLogger.logSoftException("ReactInstance", new IllegalViewOperationException("surfaceView's is NOT equal to View.NO_ID before calling startSurface."));
            reactSurfaceViewD.setId(-1);
        }
        boolean zE = surfaceHandlerBinding2.e();
        FabricUIManager fabricUIManager = this.f;
        if (zE) {
            fabricUIManager.attachRootView(surfaceHandlerBinding2, reactSurfaceViewD);
        } else {
            fabricUIManager.startSurface(surfaceHandlerBinding2, cl8Var.b, reactSurfaceViewD);
        }
        Trace.endSection();
    }

    @NotNull
    public final native RuntimeExecutor getBufferedRuntimeExecutor();

    @NotNull
    public final native CallInvokerHolderImpl getJSCallInvokerHolder();

    public final void h(cl8 cl8Var) {
        cl8Var.getClass();
        xi3.c("ReactInstance", "stopSurface() is called with surface: " + cl8Var.a.c());
        this.f.stopSurface(cl8Var.a);
    }

    public final native void unregisterFromInspector();
}
