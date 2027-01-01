package com.facebook.react.fabric;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.mapbuffer.MapBuffer$DataType;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.events.FabricEventEmitter;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.internal.interop.InteropEventEmitter;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.text.PreparedLayout;
import com.facebook.yoga.YogaMeasureMode;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.util.TTConst;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.aj3;
import defpackage.ao6;
import defpackage.b39;
import defpackage.bj3;
import defpackage.c4a;
import defpackage.d12;
import defpackage.d4a;
import defpackage.d7b;
import defpackage.d94;
import defpackage.dj3;
import defpackage.dv9;
import defpackage.e3a;
import defpackage.e48;
import defpackage.e9a;
import defpackage.eb9;
import defpackage.ej3;
import defpackage.f3a;
import defpackage.f4a;
import defpackage.f6c;
import defpackage.f94;
import defpackage.fh8;
import defpackage.fj3;
import defpackage.fk8;
import defpackage.g3a;
import defpackage.gj3;
import defpackage.gw2;
import defpackage.gz6;
import defpackage.hj3;
import defpackage.hw2;
import defpackage.ii0;
import defpackage.ij6;
import defpackage.iw6;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.jm;
import defpackage.jr0;
import defpackage.jw2;
import defpackage.kh2;
import defpackage.ktb;
import defpackage.l55;
import defpackage.lab;
import defpackage.lh2;
import defpackage.mab;
import defpackage.mq5;
import defpackage.nh2;
import defpackage.nl4;
import defpackage.oz6;
import defpackage.pv9;
import defpackage.qaa;
import defpackage.qba;
import defpackage.rj8;
import defpackage.s5;
import defpackage.s6b;
import defpackage.sa2;
import defpackage.v58;
import defpackage.vo5;
import defpackage.wna;
import defpackage.wy4;
import defpackage.x06;
import defpackage.xi3;
import defpackage.xl8;
import defpackage.xna;
import defpackage.y45;
import defpackage.yn6;
import defpackage.yz4;
import defpackage.yzb;
import defpackage.zg0;
import defpackage.zg2;
import defpackage.zn6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"MissingNativeLoadLibrary"})
public class FabricUIManager implements UIManager, LifecycleEventListener, xna, d4a {
    private static final kh2 FABRIC_PERF_LOGGER = new dj3();
    public static final boolean IS_DEVELOPMENT_ENVIRONMENT = false;
    public static final String TAG = "FabricUIManager";
    private final ii0 mBatchEventDispatchedListener;

    @Nullable
    private FabricUIManagerBinding mBinding;

    @Nullable
    public nh2 mDevToolsReactPerfLogger;
    private final hj3 mDispatchUIFrameCallback;
    private final bj3 mEventDispatcher;

    @Nullable
    private y45 mInteropUIBlockListener;
    private final yn6 mMountItemDispatcher;
    private final zn6 mMountItemExecutor;
    private final ao6 mMountingManager;
    private final ReactApplicationContext mReactApplicationContext;
    private final mab mViewManagerRegistry;
    private final List<UIManagerListener> mListeners = new CopyOnWriteArrayList();
    private boolean mMountNotificationScheduled = false;
    private List<Integer> mSurfaceIdsWithPendingMountNotification = new ArrayList();
    private final Set<c4a> mSynchronousEvents = new HashSet();
    private volatile boolean mDestroyed = false;
    private boolean mDriveCxxAnimations = false;
    private long mDispatchViewUpdatesTime = 0;
    private long mCommitStartTime = 0;
    private long mLayoutTime = 0;
    private long mFinishTransactionTime = 0;
    private long mFinishTransactionCPPTime = 0;
    private int mCurrentSynchronousCommitNumber = 10000;

    static {
        iw6.Y();
    }

    public FabricUIManager(ReactApplicationContext reactApplicationContext, mab mabVar, ii0 ii0Var) {
        gz6 gz6Var = new gz6(this, 22);
        this.mMountItemExecutor = gz6Var;
        this.mDispatchUIFrameCallback = new hj3(this, reactApplicationContext);
        this.mReactApplicationContext = reactApplicationContext;
        ao6 ao6Var = new ao6(mabVar, gz6Var);
        this.mMountingManager = ao6Var;
        this.mMountItemDispatcher = new yn6(ao6Var, new oz6(this, 27));
        this.mEventDispatcher = new bj3(reactApplicationContext, new FabricEventEmitter(this));
        this.mBatchEventDispatchedListener = ii0Var;
        reactApplicationContext.addLifecycleEventListener(this);
        this.mViewManagerRegistry = mabVar;
        reactApplicationContext.registerComponentCallbacks(mabVar);
    }

    private MountItem createIntBufferBatchMountItem(int i2, @Nullable int[] iArr, @Nullable Object[] objArr, int i3) {
        if (iArr == null) {
            iArr = new int[0];
        }
        if (objArr == null) {
            objArr = new Object[0];
        }
        return new yz4(i2, iArr, objArr, i3);
    }

    private void destroyUnmountedView(int i2, int i3) {
        yn6 yn6Var = this.mMountItemDispatcher;
        yn6Var.d.add(new zg2(i2, i3));
    }

    private long getEncodedScreenSizeWithoutVerticalInsets(int i2) {
        Window window;
        View decorView;
        qba qbaVar = this.mMountingManager.b(i2, "getEncodedScreenSizeWithoutVerticalInsets").c;
        if (qbaVar == null) {
            xi3.p(TAG, "Couldn't get context from SurfaceMountingManager for surfaceId %d", Integer.valueOf(i2));
            return 0L;
        }
        Activity currentActivity = qbaVar.a.getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            WeakHashMap weakHashMap = d7b.a;
            ktb ktbVarA = s6b.a(decorView);
            if (ktbVarA != null) {
                wy4 wy4VarF = ktbVarA.a.f(Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE);
                wy4VarF.getClass();
                int i3 = wy4VarF.b + wy4VarF.d;
                DisplayMetrics displayMetrics = d94.g;
                if (displayMetrics != null) {
                    float fS = jr0.S(displayMetrics.widthPixels);
                    DisplayMetrics displayMetrics2 = d94.g;
                    if (displayMetrics2 != null) {
                        return ((long) Float.floatToRawIntBits(jr0.S(displayMetrics2.heightPixels - i3))) | (((long) Float.floatToRawIntBits(fS)) << 32);
                    }
                    j2b.h("Required value was null.");
                    return 0L;
                }
                j2b.h("Required value was null.");
            }
        }
        return 0L;
    }

    private y45 getInteropUIBlockListener() {
        if (this.mInteropUIBlockListener == null) {
            y45 y45Var = new y45();
            this.mInteropUIBlockListener = y45Var;
            addUIManagerEventListener(y45Var);
        }
        return this.mInteropUIBlockListener;
    }

    @SuppressLint({"NotInvokedPrivateMethod"})
    private boolean isOnMainThread() {
        return UiThreadUtil.isOnUiThread();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$static$0(lh2 lh2Var) {
        lh2Var.getClass();
        long jA = lh2Var.a(ReactMarkerConstants.FABRIC_COMMIT_END) - lh2Var.a(ReactMarkerConstants.FABRIC_COMMIT_START);
        long jA2 = lh2Var.a(ReactMarkerConstants.FABRIC_LAYOUT_END) - lh2Var.a(ReactMarkerConstants.FABRIC_LAYOUT_START);
        long jA3 = lh2Var.a(ReactMarkerConstants.FABRIC_DIFF_END) - lh2Var.a(ReactMarkerConstants.FABRIC_DIFF_START);
        long jA4 = lh2Var.a(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_END) - lh2Var.a(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_START);
        long jA5 = lh2Var.a(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END) - lh2Var.a(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START);
        x06 x06Var = nh2.c;
        x06Var.a(jA);
        x06 x06Var2 = nh2.d;
        x06Var2.a(jA2);
        x06 x06Var3 = nh2.e;
        x06Var3.a(jA3);
        x06 x06Var4 = nh2.f;
        x06Var4.a(jA4);
        x06 x06Var5 = nh2.g;
        x06Var5.a(jA5);
        String str = TAG;
        Object[] objArr = {Long.valueOf(lh2Var.a), Long.valueOf(jA), Double.valueOf(x06Var.c), Double.valueOf(x06Var.b()), Long.valueOf(x06Var.e), Long.valueOf(jA2), Double.valueOf(x06Var2.c), Double.valueOf(x06Var2.b()), Long.valueOf(x06Var2.e), Long.valueOf(jA3), Double.valueOf(x06Var3.c), Double.valueOf(x06Var3.b()), Long.valueOf(x06Var3.e), Long.valueOf(jA4), Double.valueOf(x06Var4.c), Double.valueOf(x06Var4.b()), Long.valueOf(x06Var4.e), Long.valueOf(jA5), Double.valueOf(x06Var5.c), Double.valueOf(x06Var5.b()), Long.valueOf(x06Var5.e)};
        xi3.a.getClass();
        if (nl4.z(4)) {
            nl4.C(4, str, String.format(null, "Statistics of Fabric commit #%d:\n - Total commit time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Layout time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Diffing time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - FinishTransaction (Diffing + JNI serialization): %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Mounting: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n", objArr));
        }
    }

    private NativeArray measureLines(ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, float f2) {
        NativeModule nativeModuleA = this.mViewManagerRegistry.a("RCTText");
        ReactApplicationContext reactApplicationContext = this.mReactApplicationContext;
        float fU = jr0.U(f);
        float fU2 = jr0.U(f2);
        xl8 xl8Var = nativeModuleA instanceof xl8 ? (xl8) nativeModuleA : null;
        jm jmVar = qaa.a;
        reactApplicationContext.getClass();
        readableMapBuffer.getClass();
        readableMapBuffer2.getClass();
        YogaMeasureMode yogaMeasureMode = YogaMeasureMode.EXACTLY;
        Layout layoutF = qaa.f(reactApplicationContext, readableMapBuffer, readableMapBuffer2, fU, yogaMeasureMode, fU2, yogaMeasureMode, xl8Var);
        CharSequence text = layoutF.getText();
        text.getClass();
        return (NativeArray) sa2.z(text, layoutF, reactApplicationContext);
    }

    private void preallocateView(int i2, int i3, String str, @Nullable Object obj, @Nullable Object obj2, boolean z) {
        g3a g3aVarA;
        yn6 yn6Var = this.mMountItemDispatcher;
        str.getClass();
        e48 e48Var = new e48(i2, i3, str, (ReadableMap) obj, (pv9) obj2, z);
        yn6Var.getClass();
        ao6 ao6Var = yn6Var.a;
        if (!ao6Var.d.contains(Integer.valueOf(i2)) && ((g3aVarA = ao6Var.a(i2)) == null || !g3aVarA.a)) {
            yn6Var.e.add(e48Var);
        } else if (IS_DEVELOPMENT_ENVIRONMENT) {
            xi3.h("MountItemDispatcher", "Not queueing PreAllocateMountItem: surfaceId stopped: [%d] - %s", Integer.valueOf(i2), e48Var.toString());
        }
    }

    private void scheduleMountItem(@Nullable MountItem mountItem, int i2, long j, long j2, long j3, long j4, long j5, long j6, long j7, int i3) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z = mountItem instanceof yz4;
        boolean z2 = z ? !(((yz4) mountItem).e == 0) : mountItem != null;
        for (Iterator<UIManagerListener> it = this.mListeners.iterator(); it.hasNext(); it = it) {
            it.next().didScheduleMountItems(this);
        }
        if (z) {
            this.mCommitStartTime = j;
            this.mLayoutTime = j5 - j4;
            this.mFinishTransactionCPPTime = j7 - j6;
            this.mFinishTransactionTime = jUptimeMillis - j6;
            this.mDispatchViewUpdatesTime = SystemClock.uptimeMillis();
        }
        if (z2) {
            yzb.g(mountItem, "MountItem is null");
            this.mMountItemDispatcher.d.add(mountItem);
            if (UiThreadUtil.isOnUiThread()) {
                new ej3(this, this.mReactApplicationContext, 0).run();
            }
        }
        if (z) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_COMMIT_START, null, i2, j);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_START, null, i2, j6);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_END, null, i2, j7);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_DIFF_START, null, i2, j2);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_DIFF_END, null, i2, j3);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_START, null, i2, j4);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_END, null, i2, j5);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_AFFECTED_NODES, null, i2, j5, i3);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_COMMIT_END, null, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public <T extends View> int addRootView(T t, @Nullable WritableMap writableMap) {
        String str = TAG;
        ReactSoftExceptionLogger.logSoftException(str, new IllegalViewOperationException("Do not call addRootView in Fabric; it is unsupported. Call startSurface instead."));
        fk8 fk8Var = (fk8) t;
        int rootViewTag = fk8Var.getRootViewTag();
        this.mMountingManager.e(rootViewTag, new qba(this.mReactApplicationContext, t.getContext(), fk8Var.getSurfaceID(), rootViewTag), t);
        String jSModuleName = fk8Var.getJSModuleName();
        if (d12.c.enableFabricLogs()) {
            xi3.b(jSModuleName, str, "Starting surface for module: %s and reactTag: %d", Integer.valueOf(rootViewTag));
        }
        yzb.g(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurface(rootViewTag, jSModuleName, (NativeMap) writableMap);
        return rootViewTag;
    }

    public void addUIBlock(wna wnaVar) {
        if (d12.c.useFabricInterop()) {
            y45 interopUIBlockListener = getInteropUIBlockListener();
            synchronized (interopUIBlockListener) {
                wnaVar.getClass();
                interopUIBlockListener.b.add(wnaVar);
            }
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void addUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mListeners.add(uIManagerListener);
    }

    public void attachRootView(SurfaceHandlerBinding surfaceHandlerBinding, View view) {
        qba qbaVar = new qba(this.mReactApplicationContext, view.getContext(), surfaceHandlerBinding.b(), surfaceHandlerBinding.c());
        g3a g3aVarB = this.mMountingManager.b(surfaceHandlerBinding.c(), "attachView");
        if (g3aVarB.a) {
            ReactSoftExceptionLogger.logSoftException("ao6", new IllegalStateException("Trying to attach a view to a stopped surface"));
        } else {
            g3aVarB.a(qbaVar, view);
        }
        surfaceHandlerBinding.i();
    }

    public void clearJSResponder() {
        yn6 yn6Var = this.mMountItemDispatcher;
        yn6Var.d.add(new gj3());
    }

    public gw2 createDispatchCommandMountItemForInterop(int i2, int i3, String str, @Nullable ReadableArray readableArray) {
        try {
            int i4 = Integer.parseInt(str);
            readableArray.getClass();
            return new hw2(i2, i3, i4, readableArray);
        } catch (NumberFormatException unused) {
            str.getClass();
            readableArray.getClass();
            return new jw2(i2, i3, str, readableArray);
        }
    }

    public void dispatchCommand(int i2, int i3, String str, @Nullable ReadableArray readableArray) {
        boolean zUseFabricInterop = d12.c.useFabricInterop();
        yn6 yn6Var = this.mMountItemDispatcher;
        if (zUseFabricInterop) {
            yn6Var.a(createDispatchCommandMountItemForInterop(i2, i3, str, readableArray));
            return;
        }
        str.getClass();
        readableArray.getClass();
        yn6Var.a(new jw2(i2, i3, str, readableArray));
    }

    public void experimental_prefetchResources(int i2, String str, ReadableMapBuffer readableMapBuffer) {
        if (d12.c.enableImagePrefetchingOnUiThreadAndroid()) {
            yn6 yn6Var = this.mMountItemDispatcher;
            yn6Var.d.add(new v58(i2, str, readableMapBuffer));
            return;
        }
        g3a g3aVarA = this.mMountingManager.a(i2);
        if (g3aVarA == null || g3aVarA.a) {
            return;
        }
        ViewManager viewManagerA = g3aVarA.g.a(str);
        qba qbaVar = g3aVarA.c;
        yzb.f(qbaVar);
        viewManagerA.experimental_prefetchResources(i2, qbaVar, readableMapBuffer);
    }

    @Nullable
    public Integer findNextFocusableElement(int i2, int i3, int i4) {
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding == null) {
            return null;
        }
        int i5 = 1;
        if (i4 == 1) {
            i5 = 5;
        } else if (i4 == 2) {
            i5 = 4;
        } else if (i4 == 17) {
            i5 = 3;
        } else if (i4 != 33) {
            if (i4 == 66) {
                i5 = 2;
            } else {
                if (i4 != 130) {
                    return null;
                }
                i5 = 0;
            }
        }
        int iFindNextFocusableElement = fabricUIManagerBinding.findNextFocusableElement(i2, i3, i5);
        if (iFindNextFocusableElement == -1) {
            return null;
        }
        return Integer.valueOf(iFindNextFocusableElement);
    }

    public int getColor(int i2, String[] strArr) {
        qba qbaVar = this.mMountingManager.b(i2, "getColor").c;
        if (qbaVar == null) {
            return 0;
        }
        for (String str : strArr) {
            Integer numResolveResourcePath = ColorPropConverter.resolveResourcePath(qbaVar, str);
            if (numResolveResourcePath != null) {
                return numResolveResourcePath.intValue();
            }
        }
        return 0;
    }

    @Override // com.facebook.react.bridge.UIManager
    public EventDispatcher getEventDispatcher() {
        return this.mEventDispatcher;
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public Map<String, Long> getPerformanceCounters() {
        HashMap map = new HashMap();
        map.put("CommitStartTime", Long.valueOf(this.mCommitStartTime));
        map.put("LayoutTime", Long.valueOf(this.mLayoutTime));
        map.put("DispatchViewUpdatesTime", Long.valueOf(this.mDispatchViewUpdatesTime));
        map.put("RunStartTime", Long.valueOf(this.mMountItemDispatcher.f4647h));
        map.put("BatchedExecutionTime", Long.valueOf(this.mMountItemDispatcher.g));
        map.put("FinishFabricTransactionTime", Long.valueOf(this.mFinishTransactionTime));
        map.put("FinishFabricTransactionCPPTime", Long.valueOf(this.mFinishTransactionCPPTime));
        return map;
    }

    @Nullable
    public int[] getRelativeAncestorList(int i2, int i3) {
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            return fabricUIManagerBinding.getRelativeAncestorList(i2, i3);
        }
        return null;
    }

    public boolean getThemeData(int i2, float[] fArr) {
        g3a g3aVarA = this.mMountingManager.a(i2);
        qba qbaVar = g3aVarA != null ? g3aVarA.c : null;
        if (qbaVar == null) {
            xi3.p(TAG, "Couldn't get context for surfaceId %d in getThemeData", Integer.valueOf(i2));
            return false;
        }
        EditText editText = new EditText(qbaVar);
        WeakHashMap weakHashMap = d7b.a;
        float[] fArr2 = {jr0.S(editText.getPaddingStart()), jr0.S(editText.getPaddingEnd()), jr0.S(editText.getPaddingTop()), jr0.S(editText.getPaddingBottom())};
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
        fArr[3] = fArr2[3];
        return true;
    }

    @Override // com.facebook.react.bridge.UIManager
    public void initialize() {
        bj3 bj3Var = this.mEventDispatcher;
        ii0 ii0Var = this.mBatchEventDispatchedListener;
        bj3Var.getClass();
        ii0Var.getClass();
        bj3Var.d.add(ii0Var);
        rj8 rj8Var = d12.c;
        if (rj8Var.enableFabricLogs()) {
            nh2 nh2Var = new nh2();
            this.mDevToolsReactPerfLogger = nh2Var;
            kh2 kh2Var = FABRIC_PERF_LOGGER;
            kh2Var.getClass();
            nh2Var.b.add(kh2Var);
            ReactMarker.addFabricListener(this.mDevToolsReactPerfLogger);
        }
        if (rj8Var.useFabricInterop()) {
            this.mReactApplicationContext.internal_registerInteropModule(RCTEventEmitter.class, new InteropEventEmitter(this.mReactApplicationContext));
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void invalidate() {
        String str = TAG;
        xi3.a.getClass();
        if (nl4.z(4)) {
            nl4.C(4, str, "FabricUIManager.invalidate");
        }
        nh2 nh2Var = this.mDevToolsReactPerfLogger;
        if (nh2Var != null) {
            kh2 kh2Var = FABRIC_PERF_LOGGER;
            kh2Var.getClass();
            nh2Var.b.remove(kh2Var);
            ReactMarker.removeFabricListener(this.mDevToolsReactPerfLogger);
        }
        if (this.mDestroyed) {
            ReactSoftExceptionLogger.logSoftException(str, new IllegalStateException("Cannot double-destroy FabricUIManager"));
            return;
        }
        this.mDestroyed = true;
        bj3 bj3Var = this.mEventDispatcher;
        ii0 ii0Var = this.mBatchEventDispatchedListener;
        bj3Var.getClass();
        ii0Var.getClass();
        bj3Var.d.remove(ii0Var);
        bj3 bj3Var2 = this.mEventDispatcher;
        bj3Var2.b.registerFabricEventEmitter(null);
        UiThreadUtil.runOnUiThread(new aj3(bj3Var2, 0));
        this.mReactApplicationContext.unregisterComponentCallbacks(this.mViewManagerRegistry);
        this.mViewManagerRegistry.c();
        this.mReactApplicationContext.removeLifecycleEventListener(this);
        onHostPause();
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            fabricUIManagerBinding.c();
        }
        this.mBinding = null;
        lab.a();
    }

    @Override // com.facebook.react.bridge.UIManager
    public void markActiveTouchForTag(int i2, int i3) {
        g3a g3aVarA = this.mMountingManager.a(i2);
        if (g3aVarA != null) {
            g3aVarA.k.add(Integer.valueOf(i3));
        }
    }

    public long measure(int i2, String str, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f, float f2, float f3, float f4) {
        Context context;
        if (i2 > 0) {
            g3a g3aVarB = this.mMountingManager.b(i2, "measure");
            if (g3aVarB.a) {
                return 0L;
            }
            context = g3aVarB.c;
            yzb.g(context, "Context in SurfaceMountingManager is null. surfaceId: " + i2);
        } else {
            context = this.mReactApplicationContext;
        }
        Context context2 = context;
        ao6 ao6Var = this.mMountingManager;
        float fD = vo5.d(f, f2);
        YogaMeasureMode yogaMeasureModeB = vo5.b(f, f2);
        float fD2 = vo5.d(f3, f4);
        YogaMeasureMode yogaMeasureModeB2 = vo5.b(f3, f4);
        mab mabVar = ao6Var.a;
        if (str != null) {
            return mabVar.a(str).measure(context2, readableMap, readableMap2, readableMap3, fD, yogaMeasureModeB, fD2, yogaMeasureModeB2, null);
        }
        j2b.h("Required value was null.");
        return 0L;
    }

    public float[] measurePreparedLayout(PreparedLayout preparedLayout, float f, float f2, float f3, float f4) {
        float fD = vo5.d(f, f2);
        YogaMeasureMode yogaMeasureModeB = vo5.b(f, f2);
        float fD2 = vo5.d(f3, f4);
        YogaMeasureMode yogaMeasureModeB2 = vo5.b(f3, f4);
        jm jmVar = qaa.a;
        preparedLayout.getClass();
        yogaMeasureModeB.getClass();
        yogaMeasureModeB2.getClass();
        Layout layout = preparedLayout.a;
        CharSequence text = layout.getText();
        text.getClass();
        Spanned spanned = (Spanned) text;
        int iC = qaa.c(layout, preparedLayout.b);
        if (yogaMeasureModeB != YogaMeasureMode.EXACTLY) {
            fD = layout.getWidth();
        }
        float f5 = fD;
        float fB = qaa.b(layout, fD2, yogaMeasureModeB2, iC);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Float.valueOf(jr0.S(f5)));
        arrayList.add(Float.valueOf(jr0.S(fB)));
        b39 b39Var = new b39();
        int iM = 0;
        while (iM < spanned.length()) {
            iM = qaa.m(layout, spanned, f5, iC, iM, preparedLayout.c, b39Var);
            if (b39Var.a) {
                arrayList.add(Float.valueOf(jr0.S(b39Var.b)));
                arrayList.add(Float.valueOf(jr0.S(b39Var.c)));
                arrayList.add(Float.valueOf(jr0.S(b39Var.d)));
                arrayList.add(Float.valueOf(jr0.S(b39Var.e)));
            }
        }
        float[] fArr = new float[arrayList.size()];
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            obj.getClass();
            fArr[i2] = ((Number) obj).floatValue();
        }
        return fArr;
    }

    public long measureText(int i2, ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, float f2, float f3, float f4, @Nullable float[] fArr) {
        Context context;
        if (i2 > 0) {
            g3a g3aVarB = this.mMountingManager.b(i2, "measureText");
            if (g3aVarB.a) {
                return 0L;
            }
            context = g3aVarB.c;
            yzb.g(context, "Context in SurfaceMountingManager is null. surfaceId: " + i2);
        } else {
            context = this.mReactApplicationContext;
        }
        Context context2 = context;
        NativeModule nativeModuleA = this.mViewManagerRegistry.a("RCTText");
        float fD = vo5.d(f, f2);
        YogaMeasureMode yogaMeasureModeB = vo5.b(f, f2);
        float fD2 = vo5.d(f3, f4);
        YogaMeasureMode yogaMeasureModeB2 = vo5.b(f3, f4);
        xl8 xl8Var = nativeModuleA instanceof xl8 ? (xl8) nativeModuleA : null;
        jm jmVar = qaa.a;
        context2.getClass();
        readableMapBuffer.getClass();
        readableMapBuffer2.getClass();
        yogaMeasureModeB.getClass();
        yogaMeasureModeB2.getClass();
        Layout layoutF = qaa.f(context2, readableMapBuffer, readableMapBuffer2, fD, yogaMeasureModeB, fD2, yogaMeasureModeB2, xl8Var);
        int i3 = 0;
        int i4 = readableMapBuffer2.h(0) ? readableMapBuffer2.getInt(0) : -1;
        CharSequence text = layoutF.getText();
        text.getClass();
        Spanned spanned = (Spanned) text;
        int iC = qaa.c(layoutF, i4);
        if (yogaMeasureModeB != YogaMeasureMode.EXACTLY) {
            fD = layoutF.getWidth();
        }
        float fB = qaa.b(layoutF, fD2, yogaMeasureModeB2, iC);
        if (fArr != null) {
            b39 b39Var = new b39();
            int iM = 0;
            while (iM < spanned.length()) {
                b39 b39Var2 = b39Var;
                Spanned spanned2 = spanned;
                float f5 = fD;
                iM = qaa.m(layoutF, spanned2, f5, iC, iM, 0.0f, b39Var2);
                if (b39Var2.a) {
                    fArr[i3] = jr0.S(b39Var2.b);
                    fArr[i3 + 1] = jr0.S(b39Var2.c);
                    i3 += 2;
                }
                fD = f5;
                spanned = spanned2;
                b39Var = b39Var2;
            }
        }
        return h1.u(jr0.S(fD), jr0.S(fB));
    }

    public void onAllAnimationsComplete() {
        this.mDriveCxxAnimations = false;
    }

    public void onAnimationStarted() {
        this.mDriveCxxAnimations = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        hj3 hj3Var = this.mDispatchUIFrameCallback;
        hj3Var.getClass();
        fh8 fh8Var = fh8.f;
        if (fh8Var == null) {
            j2b.h("ReactChoreographer needs to be initialized.");
            return;
        }
        fh8Var.d(ReactChoreographer$CallbackType.DISPATCH_UI, hj3Var);
        hj3Var.c = false;
        hj3Var.d = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        hj3 hj3Var = this.mDispatchUIFrameCallback;
        hj3Var.c = true;
        hj3Var.b();
    }

    public void onRequestEventBeat() {
        this.mEventDispatcher.b();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public PreparedLayout prepareTextLayout(int i2, ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, float f2, float f3, float f4) {
        g3a g3aVarB = this.mMountingManager.b(i2, "prepareTextLayout");
        NativeModule nativeModuleA = this.mViewManagerRegistry.a("RCTText");
        qba qbaVar = g3aVarB.c;
        qbaVar.getClass();
        float fD = vo5.d(f, f2);
        YogaMeasureMode yogaMeasureModeB = vo5.b(f, f2);
        float fD2 = vo5.d(f3, f4);
        YogaMeasureMode yogaMeasureModeB2 = vo5.b(f3, f4);
        xl8 xl8Var = nativeModuleA instanceof xl8 ? (xl8) nativeModuleA : null;
        jm jmVar = qaa.a;
        readableMapBuffer.getClass();
        readableMapBuffer2.getClass();
        yogaMeasureModeB.getClass();
        yogaMeasureModeB2.getClass();
        MapBuffer$DataType mapBuffer$DataType = MapBuffer$DataType.MAP;
        ReadableMapBuffer readableMapBufferF = readableMapBuffer.f(readableMapBuffer.e(2, mapBuffer$DataType));
        int[] iArr = new int[readableMapBufferF.c];
        Spannable spannableG = qaa.g(qbaVar, readableMapBufferF, xl8Var, iArr);
        e9a e9aVarO = f6c.o(readableMapBuffer.f(readableMapBuffer.e(4, mapBuffer$DataType)));
        TextPaint textPaint = new TextPaint(1);
        qaa.n(textPaint, e9aVarO, qbaVar);
        Layout layoutE = qaa.e(spannableG, textPaint, readableMapBuffer, readableMapBuffer2, fD, yogaMeasureModeB, fD2, yogaMeasureModeB2);
        int i3 = readableMapBuffer2.h(0) ? readableMapBuffer2.getInt(0) : -1;
        String string = readableMapBuffer2.h(8) ? readableMapBuffer2.getString(8) : null;
        float f5 = 0.0f;
        if (string != null) {
            int height = layoutE.getHeight();
            float fB = qaa.b(layoutE, fD2, yogaMeasureModeB2, qaa.c(layoutE, i3));
            float f6 = height;
            if (f6 <= fB) {
                switch (string.hashCode()) {
                    case -1383228885:
                        if (!string.equals("bottom")) {
                            xi3.o("ReactNative", "Invalid textAlignVertical: ".concat(string));
                        } else {
                            f5 = fB - f6;
                        }
                        break;
                    case -1364013995:
                        if (!string.equals(TtmlNode.CENTER)) {
                            xi3.o("ReactNative", "Invalid textAlignVertical: ".concat(string));
                        } else {
                            f5 = (fB - f6) / 2.0f;
                        }
                        break;
                    case 115029:
                        if (!string.equals("top")) {
                            xi3.o("ReactNative", "Invalid textAlignVertical: ".concat(string));
                        }
                        break;
                    case 3005871:
                        if (!string.equals(TTConst.TRACK_TYPE_AUTO)) {
                            xi3.o("ReactNative", "Invalid textAlignVertical: ".concat(string));
                        }
                        break;
                    default:
                        xi3.o("ReactNative", "Invalid textAlignVertical: ".concat(string));
                        break;
                }
            }
        }
        return new PreparedLayout(layoutE, i3, f5, iArr);
    }

    public void prependUIBlock(wna wnaVar) {
        if (d12.c.useFabricInterop()) {
            y45 interopUIBlockListener = getInteropUIBlockListener();
            synchronized (interopUIBlockListener) {
                wnaVar.getClass();
                interopUIBlockListener.a.add(wnaVar);
            }
        }
    }

    @Override // defpackage.d4a
    public void receiveEvent(int i2, int i3, String str, boolean z, @Nullable WritableMap writableMap, int i4, boolean z2) {
        f3a f3aVar;
        f3a f3aVarD;
        if (this.mDestroyed) {
            xi3.f(TAG, "Attempted to receiveEvent after destruction");
            return;
        }
        ao6 ao6Var = this.mMountingManager;
        g3a g3aVarC = i2 == -1 ? ao6Var.c(i3) : ao6Var.a(i2);
        EventEmitterWrapper eventEmitterWrapper = null;
        if (g3aVarC != null && (f3aVarD = g3aVarC.d(i3)) != null) {
            eventEmitterWrapper = f3aVarD.g;
        }
        if (eventEmitterWrapper != null) {
            if (z2) {
                UiThreadUtil.assertOnUiThread();
                if (this.mSynchronousEvents.add(new c4a(i2, i3, str))) {
                    eventEmitterWrapper.dispatchEventSynchronously(str, writableMap);
                    return;
                }
                return;
            }
            if (z) {
                eventEmitterWrapper.dispatchUnique(str, writableMap);
                return;
            } else {
                eventEmitterWrapper.dispatch(str, writableMap, i4);
                return;
            }
        }
        if (this.mMountingManager.c(i3) != null) {
            ao6 ao6Var2 = this.mMountingManager;
            g3a g3aVarC2 = i2 == -1 ? ao6Var2.c(i3) : ao6Var2.a(i2);
            if (g3aVarC2 == null) {
                xi3.b(Integer.valueOf(i3), "ao6", "Cannot queue event without valid surface mounting manager for tag: %d, surfaceId: %d", Integer.valueOf(i2));
                return;
            }
            ConcurrentHashMap concurrentHashMap = g3aVarC2.d;
            if (concurrentHashMap == null || (f3aVar = (f3a) concurrentHashMap.get(Integer.valueOf(i3))) == null) {
                return;
            }
            UiThreadUtil.runOnUiThread(new s5(f3aVar, 27, new e3a(str, writableMap, i4, z), false));
            return;
        }
        String str2 = TAG;
        String str3 = "Unable to invoke event: " + str + " for reactTag: " + i3;
        xi3.a.getClass();
        if (nl4.z(4)) {
            nl4.C(4, str2, str3);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void removeUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mListeners.remove(uIManagerListener);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Nullable
    @Deprecated
    public String resolveCustomDirectEventName(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return str.startsWith("top") ? TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON.concat(str.substring(3)) : str;
    }

    @Override // com.facebook.react.bridge.UIManager
    @Nullable
    public View resolveView(int i2) {
        UiThreadUtil.assertOnUiThread();
        g3a g3aVarC = this.mMountingManager.c(i2);
        if (g3aVarC == null) {
            return null;
        }
        f3a f3aVarD = g3aVarC.d(i2);
        View view = f3aVarD != null ? f3aVarD.a : null;
        if (view != null) {
            return view;
        }
        throw new IllegalViewOperationException(ij6.k(i2, "Trying to resolve view with tag ", " which doesn't exist"));
    }

    public PreparedLayout reusePreparedLayoutWithNewReactTags(PreparedLayout preparedLayout, int[] iArr) {
        return new PreparedLayout(preparedLayout.a, preparedLayout.b, preparedLayout.c, iArr);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sendAccessibilityEvent(int i2, int i3) {
        yn6 yn6Var = this.mMountItemDispatcher;
        yn6Var.d.add(new eb9(-1, i2, i3));
    }

    public void sendAccessibilityEventFromJS(int i2, int i3, String str) {
        int i4;
        if ("focus".equals(str)) {
            i4 = 8;
        } else if ("windowStateChange".equals(str)) {
            i4 = 32;
        } else if ("click".equals(str)) {
            i4 = 1;
        } else {
            if (!"viewHoverEnter".equals(str)) {
                zg0.p(jl5.h("sendAccessibilityEventFromJS: invalid eventType ", str));
                return;
            }
            i4 = 128;
        }
        yn6 yn6Var = this.mMountItemDispatcher;
        yn6Var.d.add(new eb9(i2, i3, i4));
    }

    public void setBinding(FabricUIManagerBinding fabricUIManagerBinding) {
        this.mBinding = fabricUIManagerBinding;
    }

    public void setJSResponder(int i2, int i3, int i4, boolean z) {
        yn6 yn6Var = this.mMountItemDispatcher;
        yn6Var.d.add(new fj3(i2, i3, i4, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    public <T extends View> int startSurface(T t, String str, @Nullable WritableMap writableMap, int i2, int i3) {
        int rootViewTag = ((fk8) t).getRootViewTag();
        Context context = t.getContext();
        qba qbaVar = new qba(this.mReactApplicationContext, context, str, rootViewTag);
        if (d12.c.enableFabricLogs()) {
            xi3.b(str, TAG, "Starting surface for module: %s and reactTag: %d", Integer.valueOf(rootViewTag));
        }
        this.mMountingManager.e(rootViewTag, qbaVar, t);
        Point pointK = UiThreadUtil.isOnUiThread() ? l55.K(t) : new Point(0, 0);
        yzb.g(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurfaceWithConstraints(rootViewTag, str, (NativeMap) writableMap, vo5.a(i2), vo5.c(i2), vo5.a(i3), vo5.c(i3), pointK.x, pointK.y, f94.A(context), context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true));
        return rootViewTag;
    }

    public void stopSurface(SurfaceHandlerBinding surfaceHandlerBinding) {
        if (!surfaceHandlerBinding.e()) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Trying to stop surface that hasn't started yet"));
            return;
        }
        this.mMountingManager.f(surfaceHandlerBinding.c());
        yzb.g(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.stopSurfaceWithSurfaceHandler(surfaceHandlerBinding);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sweepActiveTouchForTag(int i2, int i3) {
        g3a g3aVarA = this.mMountingManager.a(i2);
        if (g3aVarA != null) {
            g3aVarA.k.remove(Integer.valueOf(i3));
            HashSet hashSet = g3aVarA.l;
            if (hashSet.contains(Integer.valueOf(i3))) {
                hashSet.remove(Integer.valueOf(i3));
                g3aVarA.c(i3);
            }
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void synchronouslyUpdateViewOnUIThread(int i2, ReadableMap readableMap) {
        UiThreadUtil.assertOnUiThread();
        int i3 = this.mCurrentSynchronousCommitNumber;
        this.mCurrentSynchronousCommitNumber = i3 + 1;
        f4a f4aVar = new f4a(i2, readableMap);
        if (this.mMountingManager.c(i2) == null) {
            this.mMountItemDispatcher.d.add(f4aVar);
            return;
        }
        ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_START, null, i3);
        if (d12.c.enableFabricLogs()) {
            xi3.b(Integer.valueOf(i2), TAG, "SynchronouslyUpdateViewOnUIThread for tag %d: %s", IS_DEVELOPMENT_ENVIRONMENT ? readableMap.toHashMap().toString() : "<hidden>");
        }
        f4aVar.execute(this.mMountingManager);
        ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_END, null, i3);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void updateRootLayoutSpecs(int i2, int i3, int i4, int i5, int i6) {
        boolean z;
        boolean z2;
        if (d12.c.enableFabricLogs()) {
            xi3.a(Integer.valueOf(i2), TAG, "Updating Root Layout Specs for [%d]");
        }
        g3a g3aVarA = this.mMountingManager.a(i2);
        if (g3aVarA == null) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalViewOperationException(dv9.h("Cannot updateRootLayoutSpecs on surfaceId that does not exist: ", i2)));
            return;
        }
        qba qbaVar = g3aVarA.c;
        if (qbaVar != null) {
            boolean zA = f94.A(qbaVar);
            z2 = qbaVar.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true);
            z = zA;
        } else {
            z = false;
            z2 = false;
        }
        yzb.g(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.setConstraints(i2, vo5.a(i3), vo5.c(i3), vo5.a(i4), vo5.c(i4), i5, i6, z, z2);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public void profileNextBatch() {
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i2, int i3, @Nullable ReadableArray readableArray) {
        throw new UnsupportedOperationException("dispatchCommand called without surfaceId - Fabric dispatchCommand must be called through Fabric JSI API");
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i2, String str, @Nullable ReadableArray readableArray) {
        throw new UnsupportedOperationException("dispatchCommand called without surfaceId - Fabric dispatchCommand must be called through Fabric JSI API");
    }

    @Deprecated
    public void dispatchCommand(int i2, int i3, int i4, @Nullable ReadableArray readableArray) {
        yn6 yn6Var = this.mMountItemDispatcher;
        readableArray.getClass();
        yn6Var.a(new hw2(i2, i3, i4, readableArray));
    }

    @Override // com.facebook.react.bridge.UIManager
    public void stopSurface(int i2) {
        this.mMountingManager.f(i2);
        yzb.g(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.stopSurface(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startSurface(SurfaceHandlerBinding surfaceHandlerBinding, Context context, @Nullable View view) {
        int iD;
        if (view instanceof fk8) {
            iD = ((fk8) view).getRootViewTag();
        } else {
            iD = mq5.D();
        }
        this.mMountingManager.e(iD, new qba(this.mReactApplicationContext, context, surfaceHandlerBinding.b(), iD), view);
        yzb.g(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurfaceWithSurfaceHandler(iD, surfaceHandlerBinding, view != 0);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void receiveEvent(int i2, int i3, String str, @Nullable WritableMap writableMap) {
        receiveEvent(i2, i3, str, false, writableMap, 2);
    }

    public void receiveEvent(int i2, int i3, String str, boolean z, @Nullable WritableMap writableMap, int i4) {
        receiveEvent(i2, i3, str, z, writableMap, i4, false);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void receiveEvent(int i2, String str, @Nullable WritableMap writableMap) {
        receiveEvent(-1, i2, str, false, writableMap, 2);
    }
}
