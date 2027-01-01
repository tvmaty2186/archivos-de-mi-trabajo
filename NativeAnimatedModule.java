package com.facebook.react.animated;

import com.facebook.fbreact.specs.NativeAnimatedModuleSpec;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;
import com.facebook.react.uimanager.UIManagerModule;
import defpackage.e94;
import defpackage.fh8;
import defpackage.hn;
import defpackage.iv6;
import defpackage.j2b;
import defpackage.jr0;
import defpackage.ks6;
import defpackage.kv6;
import defpackage.l2c;
import defpackage.lv6;
import defpackage.mv6;
import defpackage.mx6;
import defpackage.nv6;
import defpackage.ov6;
import defpackage.pj8;
import defpackage.pv6;
import defpackage.qv6;
import defpackage.rv6;
import defpackage.sv6;
import defpackage.tv6;
import defpackage.uv6;
import defpackage.vna;
import defpackage.vv6;
import defpackage.wv6;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\b\f*\u0001v\b\u0007\u0018\u0000 ~2\u00020\u00012\u00020\u00022\u00020\u0003:\u0005\u007fR_\u0080\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u000eJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b&\u0010$J\u001f\u0010(\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001cH\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001cH\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010+\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b+\u0010$J\u0017\u0010,\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b,\u0010$J/\u00102\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u001cH\u0016¢\u0006\u0004\b4\u0010$J\u001f\u00107\u001a\u00020\n2\u0006\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u00020\u001cH\u0016¢\u0006\u0004\b7\u0010)J\u001f\u00108\u001a\u00020\n2\u0006\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u00020\u001cH\u0016¢\u0006\u0004\b8\u0010)J\u001f\u0010:\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u001cH\u0016¢\u0006\u0004\b:\u0010)J\u001f\u0010;\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u001cH\u0016¢\u0006\u0004\b;\u0010)J\u0017\u0010<\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u001cH\u0016¢\u0006\u0004\b<\u0010$J'\u0010@\u001a\u00020\n2\u0006\u00109\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u001eH\u0016¢\u0006\u0004\b@\u0010AJ'\u0010C\u001a\u00020\n2\u0006\u00109\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020=2\u0006\u0010B\u001a\u00020\u001cH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\n2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u001cH\u0016¢\u0006\u0004\bH\u0010$J\u001f\u0010K\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u001c2\u0006\u0010J\u001a\u000200H\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\nH\u0016¢\u0006\u0004\bM\u0010\u000eJ\u0017\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u001b\u0010T\u001a\u00020\n2\n\u0010S\u001a\u00060RR\u00020\u0000H\u0002¢\u0006\u0004\bT\u0010UJ\u001b\u0010V\u001a\u00020\n2\n\u0010S\u001a\u00060RR\u00020\u0000H\u0002¢\u0006\u0004\bV\u0010UJ\u001b\u0010W\u001a\u00020\n2\n\u0010S\u001a\u00060RR\u00020\u0000H\u0002¢\u0006\u0004\bW\u0010UJ\u000f\u0010X\u001a\u00020\nH\u0002¢\u0006\u0004\bX\u0010\u000eJ\u000f\u0010Y\u001a\u00020\nH\u0002¢\u0006\u0004\bY\u0010\u000eJ\u0017\u0010Z\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bZ\u0010\fJ\u0017\u0010[\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b[\u0010\fR\u0014\u0010]\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010`\u001a\u00060_R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010b\u001a\u00060_R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010aR\u001c\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010d0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010k\u001a\u00020j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010lR\u0016\u0010n\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010iR\u0016\u0010o\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010iR\u001c\u0010p\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bp\u0010q\u0012\u0004\br\u0010\u000eR\u0016\u0010s\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010qR\u0016\u0010t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010qR\u0016\u0010u\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010iR\u0014\u0010w\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR(\u0010y\u001a\u0004\u0018\u00010d2\b\u0010y\u001a\u0004\u0018\u00010d8F@GX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}¨\u0006\u0081\u0001"}, d2 = {"Lcom/facebook/react/animated/NativeAnimatedModule;", "Lcom/facebook/fbreact/specs/NativeAnimatedModuleSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/UIManagerListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "viewTag", "", "userDrivenScrollEnded", "(I)V", "initialize", "()V", "onHostResume", "Lcom/facebook/react/bridge/UIManager;", "uiManager", "didScheduleMountItems", "(Lcom/facebook/react/bridge/UIManager;)V", "willMountItems", "didMountItems", "didDispatchMountItems", "willDispatchViewUpdates", "onHostPause", "onHostDestroy", "startOperationBatch", "finishOperationBatch", "", "tagDouble", "Lcom/facebook/react/bridge/ReadableMap;", "config", "createAnimatedNode", "(DLcom/facebook/react/bridge/ReadableMap;)V", "updateAnimatedNodeConfig", "startListeningToAnimatedNodeValue", "(D)V", "stopListeningToAnimatedNodeValue", "dropAnimatedNode", "value", "setAnimatedNodeValue", "(DD)V", "setAnimatedNodeOffset", "flattenAnimatedNodeOffset", "extractAnimatedNodeOffset", "animationIdDouble", "animatedNodeTagDouble", "animationConfig", "Lcom/facebook/react/bridge/Callback;", "endCallback", "startAnimatingNode", "(DDLcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;)V", "stopAnimation", "parentNodeTagDouble", "childNodeTagDouble", "connectAnimatedNodes", "disconnectAnimatedNodes", "viewTagDouble", "connectAnimatedNodeToView", "disconnectAnimatedNodeFromView", "restoreDefaultValues", "", "eventName", "eventMapping", "addAnimatedEventToView", "(DLjava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V", "animatedValueTagDouble", "removeAnimatedEventFromView", "(DLjava/lang/String;D)V", "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "animatedValueNodeTagDouble", "callback", "getValue", "(DLcom/facebook/react/bridge/Callback;)V", "invalidate", "Lcom/facebook/react/bridge/ReadableArray;", "opsAndArgs", "queueAndExecuteBatchedOperations", "(Lcom/facebook/react/bridge/ReadableArray;)V", "Lmv6;", "operation", "addOperation", "(Lmv6;)V", "addUnbatchedOperation", "addPreOperation", "clearFrameCallback", "enqueueFrameCallback", "initializeLifecycleEventListenersForViewTag", "decrementInFlightAnimationsForViewTag", "Lfh8;", "reactChoreographer", "Lfh8;", "Llv6;", "operations", "Llv6;", "preOperations", "Ljava/util/concurrent/atomic/AtomicReference;", "Lwv6;", "nodesManagerRef", "Ljava/util/concurrent/atomic/AtomicReference;", "", "batchingControlledByJS", "Z", "", "currentFrameNumber", "J", "currentBatchNumber", "initializedForFabric", "initializedForNonFabric", "uiManagerType", "I", "getUiManagerType$annotations", "numFabricAnimations", "numNonFabricAnimations", "enqueuedAnimationOnFrame", "ov6", "animatedFrameCallback", "Lov6;", "nodesManager", "getNodesManager", "()Lwv6;", "setNodesManager", "(Lwv6;)V", "Companion", "BatchExecutionOpCodes", "kv6", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = "NativeAnimatedModule")
public final class NativeAnimatedModule extends NativeAnimatedModuleSpec implements LifecycleEventListener, UIManagerListener {
    public static final boolean ANIMATED_MODULE_DEBUG = false;

    @NotNull
    public static final kv6 Companion = new kv6();

    @NotNull
    public static final String NAME = "NativeAnimatedModule";

    @NotNull
    private final ov6 animatedFrameCallback;
    private boolean batchingControlledByJS;
    private volatile long currentBatchNumber;
    private volatile long currentFrameNumber;
    private boolean enqueuedAnimationOnFrame;
    private boolean initializedForFabric;
    private boolean initializedForNonFabric;

    @NotNull
    private final AtomicReference<wv6> nodesManagerRef;
    private int numFabricAnimations;
    private int numNonFabricAnimations;

    @NotNull
    private final lv6 operations;

    @NotNull
    private final lv6 preOperations;

    @NotNull
    private final fh8 reactChoreographer;
    private int uiManagerType;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0018\b\u0082\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/facebook/react/animated/NativeAnimatedModule$BatchExecutionOpCodes;", "", "Companion", "com/facebook/react/animated/c", "OP_CODE_CREATE_ANIMATED_NODE", "OP_CODE_UPDATE_ANIMATED_NODE_CONFIG", "OP_CODE_GET_VALUE", "OP_START_LISTENING_TO_ANIMATED_NODE_VALUE", "OP_STOP_LISTENING_TO_ANIMATED_NODE_VALUE", "OP_CODE_CONNECT_ANIMATED_NODES", "OP_CODE_DISCONNECT_ANIMATED_NODES", "OP_CODE_START_ANIMATING_NODE", "OP_CODE_STOP_ANIMATION", "OP_CODE_SET_ANIMATED_NODE_VALUE", "OP_CODE_SET_ANIMATED_NODE_OFFSET", "OP_CODE_FLATTEN_ANIMATED_NODE_OFFSET", "OP_CODE_EXTRACT_ANIMATED_NODE_OFFSET", "OP_CODE_CONNECT_ANIMATED_NODE_TO_VIEW", "OP_CODE_DISCONNECT_ANIMATED_NODE_FROM_VIEW", "OP_CODE_RESTORE_DEFAULT_VALUES", "OP_CODE_DROP_ANIMATED_NODE", "OP_CODE_ADD_ANIMATED_EVENT_TO_VIEW", "OP_CODE_REMOVE_ANIMATED_EVENT_FROM_VIEW", "OP_CODE_ADD_LISTENER", "OP_CODE_REMOVE_LISTENERS", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BatchExecutionOpCodes {

        @NotNull
        public static final c Companion;
        public static final BatchExecutionOpCodes OP_CODE_ADD_ANIMATED_EVENT_TO_VIEW;
        public static final BatchExecutionOpCodes OP_CODE_ADD_LISTENER;
        public static final BatchExecutionOpCodes OP_CODE_CONNECT_ANIMATED_NODES;
        public static final BatchExecutionOpCodes OP_CODE_CONNECT_ANIMATED_NODE_TO_VIEW;
        public static final BatchExecutionOpCodes OP_CODE_CREATE_ANIMATED_NODE;
        public static final BatchExecutionOpCodes OP_CODE_DISCONNECT_ANIMATED_NODES;
        public static final BatchExecutionOpCodes OP_CODE_DISCONNECT_ANIMATED_NODE_FROM_VIEW;
        public static final BatchExecutionOpCodes OP_CODE_DROP_ANIMATED_NODE;
        public static final BatchExecutionOpCodes OP_CODE_EXTRACT_ANIMATED_NODE_OFFSET;
        public static final BatchExecutionOpCodes OP_CODE_FLATTEN_ANIMATED_NODE_OFFSET;
        public static final BatchExecutionOpCodes OP_CODE_GET_VALUE;
        public static final BatchExecutionOpCodes OP_CODE_REMOVE_ANIMATED_EVENT_FROM_VIEW;
        public static final BatchExecutionOpCodes OP_CODE_REMOVE_LISTENERS;
        public static final BatchExecutionOpCodes OP_CODE_RESTORE_DEFAULT_VALUES;
        public static final BatchExecutionOpCodes OP_CODE_SET_ANIMATED_NODE_OFFSET;
        public static final BatchExecutionOpCodes OP_CODE_SET_ANIMATED_NODE_VALUE;
        public static final BatchExecutionOpCodes OP_CODE_START_ANIMATING_NODE;
        public static final BatchExecutionOpCodes OP_CODE_STOP_ANIMATION;
        public static final BatchExecutionOpCodes OP_CODE_UPDATE_ANIMATED_NODE_CONFIG;
        public static final BatchExecutionOpCodes OP_START_LISTENING_TO_ANIMATED_NODE_VALUE;
        public static final BatchExecutionOpCodes OP_STOP_LISTENING_TO_ANIMATED_NODE_VALUE;
        public static BatchExecutionOpCodes[] a;
        public static final /* synthetic */ BatchExecutionOpCodes[] b;
        public static final /* synthetic */ EnumEntries c;

        static {
            BatchExecutionOpCodes batchExecutionOpCodes = new BatchExecutionOpCodes("OP_CODE_CREATE_ANIMATED_NODE", 0);
            OP_CODE_CREATE_ANIMATED_NODE = batchExecutionOpCodes;
            BatchExecutionOpCodes batchExecutionOpCodes2 = new BatchExecutionOpCodes("OP_CODE_UPDATE_ANIMATED_NODE_CONFIG", 1);
            OP_CODE_UPDATE_ANIMATED_NODE_CONFIG = batchExecutionOpCodes2;
            BatchExecutionOpCodes batchExecutionOpCodes3 = new BatchExecutionOpCodes("OP_CODE_GET_VALUE", 2);
            OP_CODE_GET_VALUE = batchExecutionOpCodes3;
            BatchExecutionOpCodes batchExecutionOpCodes4 = new BatchExecutionOpCodes("OP_START_LISTENING_TO_ANIMATED_NODE_VALUE", 3);
            OP_START_LISTENING_TO_ANIMATED_NODE_VALUE = batchExecutionOpCodes4;
            BatchExecutionOpCodes batchExecutionOpCodes5 = new BatchExecutionOpCodes("OP_STOP_LISTENING_TO_ANIMATED_NODE_VALUE", 4);
            OP_STOP_LISTENING_TO_ANIMATED_NODE_VALUE = batchExecutionOpCodes5;
            BatchExecutionOpCodes batchExecutionOpCodes6 = new BatchExecutionOpCodes("OP_CODE_CONNECT_ANIMATED_NODES", 5);
            OP_CODE_CONNECT_ANIMATED_NODES = batchExecutionOpCodes6;
            BatchExecutionOpCodes batchExecutionOpCodes7 = new BatchExecutionOpCodes("OP_CODE_DISCONNECT_ANIMATED_NODES", 6);
            OP_CODE_DISCONNECT_ANIMATED_NODES = batchExecutionOpCodes7;
            BatchExecutionOpCodes batchExecutionOpCodes8 = new BatchExecutionOpCodes("OP_CODE_START_ANIMATING_NODE", 7);
            OP_CODE_START_ANIMATING_NODE = batchExecutionOpCodes8;
            BatchExecutionOpCodes batchExecutionOpCodes9 = new BatchExecutionOpCodes("OP_CODE_STOP_ANIMATION", 8);
            OP_CODE_STOP_ANIMATION = batchExecutionOpCodes9;
            BatchExecutionOpCodes batchExecutionOpCodes10 = new BatchExecutionOpCodes("OP_CODE_SET_ANIMATED_NODE_VALUE", 9);
            OP_CODE_SET_ANIMATED_NODE_VALUE = batchExecutionOpCodes10;
            BatchExecutionOpCodes batchExecutionOpCodes11 = new BatchExecutionOpCodes("OP_CODE_SET_ANIMATED_NODE_OFFSET", 10);
            OP_CODE_SET_ANIMATED_NODE_OFFSET = batchExecutionOpCodes11;
            BatchExecutionOpCodes batchExecutionOpCodes12 = new BatchExecutionOpCodes("OP_CODE_FLATTEN_ANIMATED_NODE_OFFSET", 11);
            OP_CODE_FLATTEN_ANIMATED_NODE_OFFSET = batchExecutionOpCodes12;
            BatchExecutionOpCodes batchExecutionOpCodes13 = new BatchExecutionOpCodes("OP_CODE_EXTRACT_ANIMATED_NODE_OFFSET", 12);
            OP_CODE_EXTRACT_ANIMATED_NODE_OFFSET = batchExecutionOpCodes13;
            BatchExecutionOpCodes batchExecutionOpCodes14 = new BatchExecutionOpCodes("OP_CODE_CONNECT_ANIMATED_NODE_TO_VIEW", 13);
            OP_CODE_CONNECT_ANIMATED_NODE_TO_VIEW = batchExecutionOpCodes14;
            BatchExecutionOpCodes batchExecutionOpCodes15 = new BatchExecutionOpCodes("OP_CODE_DISCONNECT_ANIMATED_NODE_FROM_VIEW", 14);
            OP_CODE_DISCONNECT_ANIMATED_NODE_FROM_VIEW = batchExecutionOpCodes15;
            BatchExecutionOpCodes batchExecutionOpCodes16 = new BatchExecutionOpCodes("OP_CODE_RESTORE_DEFAULT_VALUES", 15);
            OP_CODE_RESTORE_DEFAULT_VALUES = batchExecutionOpCodes16;
            BatchExecutionOpCodes batchExecutionOpCodes17 = new BatchExecutionOpCodes("OP_CODE_DROP_ANIMATED_NODE", 16);
            OP_CODE_DROP_ANIMATED_NODE = batchExecutionOpCodes17;
            BatchExecutionOpCodes batchExecutionOpCodes18 = new BatchExecutionOpCodes("OP_CODE_ADD_ANIMATED_EVENT_TO_VIEW", 17);
            OP_CODE_ADD_ANIMATED_EVENT_TO_VIEW = batchExecutionOpCodes18;
            BatchExecutionOpCodes batchExecutionOpCodes19 = new BatchExecutionOpCodes("OP_CODE_REMOVE_ANIMATED_EVENT_FROM_VIEW", 18);
            OP_CODE_REMOVE_ANIMATED_EVENT_FROM_VIEW = batchExecutionOpCodes19;
            BatchExecutionOpCodes batchExecutionOpCodes20 = new BatchExecutionOpCodes("OP_CODE_ADD_LISTENER", 19);
            OP_CODE_ADD_LISTENER = batchExecutionOpCodes20;
            BatchExecutionOpCodes batchExecutionOpCodes21 = new BatchExecutionOpCodes("OP_CODE_REMOVE_LISTENERS", 20);
            OP_CODE_REMOVE_LISTENERS = batchExecutionOpCodes21;
            BatchExecutionOpCodes[] batchExecutionOpCodesArr = {batchExecutionOpCodes, batchExecutionOpCodes2, batchExecutionOpCodes3, batchExecutionOpCodes4, batchExecutionOpCodes5, batchExecutionOpCodes6, batchExecutionOpCodes7, batchExecutionOpCodes8, batchExecutionOpCodes9, batchExecutionOpCodes10, batchExecutionOpCodes11, batchExecutionOpCodes12, batchExecutionOpCodes13, batchExecutionOpCodes14, batchExecutionOpCodes15, batchExecutionOpCodes16, batchExecutionOpCodes17, batchExecutionOpCodes18, batchExecutionOpCodes19, batchExecutionOpCodes20, batchExecutionOpCodes21};
            b = batchExecutionOpCodesArr;
            c = kotlin.enums.a.a(batchExecutionOpCodesArr);
            Companion = new c();
        }

        @NotNull
        public static final BatchExecutionOpCodes fromId(int i2) {
            Companion.getClass();
            return c.a(i2);
        }

        @NotNull
        public static EnumEntries getEntries() {
            return c;
        }

        public static BatchExecutionOpCodes valueOf(String str) {
            return (BatchExecutionOpCodes) Enum.valueOf(BatchExecutionOpCodes.class, str);
        }

        public static BatchExecutionOpCodes[] values() {
            return (BatchExecutionOpCodes[]) b.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAnimatedModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        fh8 fh8Var = fh8.f;
        if (fh8Var == null) {
            j2b.h("ReactChoreographer needs to be initialized.");
            throw null;
        }
        this.reactChoreographer = fh8Var;
        this.operations = new lv6();
        this.preOperations = new lv6();
        this.nodesManagerRef = new AtomicReference<>();
        this.uiManagerType = 1;
        this.animatedFrameCallback = new ov6(reactApplicationContext, this);
    }

    private final void addOperation(mv6 operation) {
        operation.a = this.currentBatchNumber;
        this.operations.a.add(operation);
    }

    private final void addPreOperation(mv6 operation) {
        operation.a = this.currentBatchNumber;
        this.preOperations.a.add(operation);
    }

    private final void addUnbatchedOperation(mv6 operation) {
        operation.a = -1L;
        this.operations.a.add(operation);
    }

    private final void clearFrameCallback() {
        this.reactChoreographer.d(ReactChoreographer$CallbackType.NATIVE_ANIMATED_MODULE, this.animatedFrameCallback);
        this.enqueuedAnimationOnFrame = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void decrementInFlightAnimationsForViewTag(int viewTag) {
        if (e94.x(viewTag) == 2) {
            this.numFabricAnimations--;
        } else {
            this.numNonFabricAnimations--;
        }
        int i2 = this.numNonFabricAnimations;
        if (i2 == 0 && this.numFabricAnimations > 0 && this.uiManagerType != 2) {
            this.uiManagerType = 2;
        } else {
            if (this.numFabricAnimations != 0 || i2 <= 0 || this.uiManagerType == 1) {
                return;
            }
            this.uiManagerType = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enqueueFrameCallback() {
        if (this.enqueuedAnimationOnFrame) {
            return;
        }
        this.reactChoreographer.b(ReactChoreographer$CallbackType.NATIVE_ANIMATED_MODULE, this.animatedFrameCallback);
        this.enqueuedAnimationOnFrame = true;
    }

    private final void initializeLifecycleEventListenersForViewTag(int viewTag) {
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        UIManager uIManagerZ;
        UIManager uIManagerZ2;
        int iX = e94.x(viewTag);
        this.uiManagerType = iX;
        if (iX == 2) {
            this.numFabricAnimations++;
        } else {
            this.numNonFabricAnimations++;
        }
        wv6 nodesManager = getNodesManager();
        if (nodesManager != null) {
            int i2 = this.uiManagerType;
            if (!(i2 == 2 ? nodesManager.f4520h : nodesManager.f4521i) && (uIManagerZ2 = jr0.z(nodesManager.a, i2, true)) != null) {
                uIManagerZ2.getEventDispatcher().f(nodesManager);
                if (i2 == 2) {
                    nodesManager.f4520h = true;
                } else {
                    nodesManager.f4521i = true;
                }
            }
        } else {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedModule", new RuntimeException("initializeLifecycleEventListenersForViewTag could not get NativeAnimatedNodesManager"));
        }
        if ((this.uiManagerType == 2 ? this.initializedForFabric : this.initializedForNonFabric) || (reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn()) == null || (uIManagerZ = jr0.z(reactApplicationContextIfActiveOrWarn, this.uiManagerType, true)) == null) {
            return;
        }
        uIManagerZ.addUIManagerEventListener(this);
        if (this.uiManagerType == 2) {
            this.initializedForFabric = true;
        } else {
            this.initializedForNonFabric = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startListeningToAnimatedNodeValue$lambda$6(NativeAnimatedModule nativeAnimatedModule, int i2, double d, double d2) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("tag", i2);
        readableMapBuilder.put("value", d);
        readableMapBuilder.put("offset", d2);
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = nativeAnimatedModule.getReactApplicationContextIfActiveOrWarn();
        if (reactApplicationContextIfActiveOrWarn != null) {
            reactApplicationContextIfActiveOrWarn.emitDeviceEvent("onAnimatedValueUpdate", writableMapCreateMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit userDrivenScrollEnded$lambda$2$lambda$1(Set set, ReadableArrayBuilder readableArrayBuilder) {
        readableArrayBuilder.getClass();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            readableArrayBuilder.add(((Number) it.next()).intValue());
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void willDispatchViewUpdates$lambda$3(NativeAnimatedModule nativeAnimatedModule, long j, mx6 mx6Var) {
        mx6Var.getClass();
        nativeAnimatedModule.preOperations.a(j, nativeAnimatedModule.getNodesManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void willDispatchViewUpdates$lambda$4(NativeAnimatedModule nativeAnimatedModule, long j, mx6 mx6Var) {
        mx6Var.getClass();
        nativeAnimatedModule.operations.a(j, nativeAnimatedModule.getNodesManager());
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void addAnimatedEventToView(double viewTagDouble, @NotNull String eventName, @NotNull ReadableMap eventMapping) {
        eventName.getClass();
        eventMapping.getClass();
        int i2 = (int) viewTagDouble;
        initializeLifecycleEventListenersForViewTag(i2);
        addOperation(new nv6(i2, eventName, eventMapping));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void addListener(@NotNull String eventName) {
        eventName.getClass();
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void connectAnimatedNodeToView(double animatedNodeTagDouble, double viewTagDouble) {
        int i2 = (int) viewTagDouble;
        initializeLifecycleEventListenersForViewTag(i2);
        addOperation(new pv6((int) animatedNodeTagDouble, i2, 0));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void connectAnimatedNodes(double parentNodeTagDouble, double childNodeTagDouble) {
        addOperation(new pv6((int) parentNodeTagDouble, (int) childNodeTagDouble, 1));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void createAnimatedNode(double tagDouble, @NotNull ReadableMap config) {
        config.getClass();
        addOperation(new qv6((int) tagDouble, config, 0));
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(@NotNull UIManager uiManager) {
        uiManager.getClass();
        if (this.uiManagerType != 2) {
            return;
        }
        long j = this.currentBatchNumber - 1;
        if (!this.batchingControlledByJS) {
            this.currentFrameNumber++;
            if (this.currentFrameNumber - this.currentBatchNumber > 2) {
                this.currentBatchNumber = this.currentFrameNumber;
                j = this.currentBatchNumber;
            }
        }
        this.preOperations.a(j, getNodesManager());
        this.operations.a(j, getNodesManager());
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didMountItems(@NotNull UIManager uiManager) {
        uiManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(@NotNull UIManager uiManager) {
        uiManager.getClass();
        this.currentFrameNumber++;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void disconnectAnimatedNodeFromView(double animatedNodeTagDouble, double viewTagDouble) {
        int i2 = (int) viewTagDouble;
        decrementInFlightAnimationsForViewTag(i2);
        addOperation(new pv6((int) animatedNodeTagDouble, i2, 2));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void disconnectAnimatedNodes(double parentNodeTagDouble, double childNodeTagDouble) {
        addOperation(new pv6((int) parentNodeTagDouble, (int) childNodeTagDouble, 3));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void dropAnimatedNode(double tagDouble) {
        addOperation(new rv6((int) tagDouble, 0));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void extractAnimatedNodeOffset(double tagDouble) {
        addOperation(new rv6((int) tagDouble, 1));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void finishOperationBatch() {
        this.batchingControlledByJS = false;
        this.currentBatchNumber++;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void flattenAnimatedNodeOffset(double tagDouble) {
        addOperation(new rv6((int) tagDouble, 2));
    }

    @Nullable
    public final wv6 getNodesManager() {
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        if (this.nodesManagerRef.get() == null && (reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn()) != null) {
            AtomicReference<wv6> atomicReference = this.nodesManagerRef;
            wv6 wv6Var = new wv6(reactApplicationContextIfActiveOrWarn);
            while (!atomicReference.compareAndSet(null, wv6Var) && atomicReference.get() == null) {
            }
        }
        return this.nodesManagerRef.get();
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void getValue(double animatedValueNodeTagDouble, @NotNull Callback callback) {
        callback.getClass();
        addOperation(new sv6((int) animatedValueNodeTagDouble, callback, 0));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        getReactApplicationContext().addLifecycleEventListener(this);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        getReactApplicationContext().removeLifecycleEventListener(this);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        clearFrameCallback();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        clearFrameCallback();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        enqueueFrameCallback();
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void queueAndExecuteBatchedOperations(@NotNull ReadableArray opsAndArgs) {
        opsAndArgs.getClass();
        int size = opsAndArgs.size();
        int i2 = 0;
        while (i2 < size) {
            c cVar = BatchExecutionOpCodes.Companion;
            int i3 = i2 + 1;
            int i4 = opsAndArgs.getInt(i2);
            cVar.getClass();
            switch (d.$EnumSwitchMapping$0[c.a(i4).ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    i2 += 2;
                    continue;
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                    i2 += 3;
                    continue;
                case 18:
                case 19:
                    break;
                case 20:
                    int i5 = i2 + 2;
                    i2 += 3;
                    initializeLifecycleEventListenersForViewTag(opsAndArgs.getInt(i5));
                    continue;
                case 21:
                    initializeLifecycleEventListenersForViewTag(opsAndArgs.getInt(i3));
                    break;
                default:
                    l2c.g();
                    return;
            }
            i2 += 4;
        }
        startOperationBatch();
        addUnbatchedOperation(new f(this, size, opsAndArgs));
        finishOperationBatch();
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void removeAnimatedEventFromView(double viewTagDouble, @NotNull String eventName, double animatedValueTagDouble) {
        eventName.getClass();
        int i2 = (int) viewTagDouble;
        decrementInFlightAnimationsForViewTag(i2);
        addOperation(new tv6(i2, eventName, (int) animatedValueTagDouble));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void restoreDefaultValues(double animatedNodeTagDouble) {
        addPreOperation(new rv6((int) animatedNodeTagDouble, 3));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void setAnimatedNodeOffset(double tagDouble, double value) {
        addOperation(new uv6((int) tagDouble, 0, value));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void setAnimatedNodeValue(double tagDouble, double value) {
        addOperation(new uv6((int) tagDouble, 1, value));
    }

    public final void setNodesManager(@Nullable wv6 wv6Var) {
        this.nodesManagerRef.set(wv6Var);
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void startAnimatingNode(double animationIdDouble, double animatedNodeTagDouble, @NotNull ReadableMap animationConfig, @NotNull Callback endCallback) {
        animationConfig.getClass();
        endCallback.getClass();
        addUnbatchedOperation(new vv6((int) animationIdDouble, (int) animatedNodeTagDouble, animationConfig, endCallback));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void startListeningToAnimatedNodeValue(double tagDouble) {
        int i2 = (int) tagDouble;
        addOperation(new sv6(i2, new iv6(this, i2, 0), 1));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void startOperationBatch() {
        this.batchingControlledByJS = true;
        this.currentBatchNumber++;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void stopAnimation(double animationIdDouble) {
        addOperation(new rv6((int) animationIdDouble, 4));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void stopListeningToAnimatedNodeValue(double tagDouble) {
        addOperation(new rv6((int) tagDouble, 5));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void updateAnimatedNodeConfig(double tagDouble, @NotNull ReadableMap config) {
        config.getClass();
        addOperation(new qv6((int) tagDouble, config, 1));
    }

    public final void userDrivenScrollEnded(int viewTag) {
        int i2;
        wv6 wv6Var = this.nodesManagerRef.get();
        if (wv6Var == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = wv6Var.e;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) obj;
            if ("topScrollEnded".equals(eventAnimationDriver.eventName) && viewTag == (i2 = eventAnimationDriver.viewTag)) {
                hashSet.add(Integer.valueOf(i2));
                ArrayList arrayList2 = eventAnimationDriver.valueNode.a;
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList2.get(i4);
                        i4++;
                        hashSet.add(Integer.valueOf(((hn) obj2).d));
                    }
                }
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        new ReadableMapBuilder(writableMapCreateMap).putArray("tags", new ks6(hashSet, 5));
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        if (reactApplicationContextIfActiveOrWarn != null) {
            reactApplicationContextIfActiveOrWarn.emitDeviceEvent("onUserDrivenAnimationEnded", writableMapCreateMap);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(@NotNull UIManager uiManager) {
        uiManager.getClass();
        if ((this.operations.b() && this.preOperations.b()) || this.uiManagerType == 2) {
            return;
        }
        final long j = this.currentBatchNumber;
        this.currentBatchNumber = 1 + j;
        final int i2 = 0;
        vna vnaVar = new vna(this) { // from class: jv6
            public final /* synthetic */ NativeAnimatedModule b;

            {
                this.b = this;
            }

            @Override // defpackage.vna
            public final void a(mx6 mx6Var) {
                int i3 = i2;
                long j2 = j;
                NativeAnimatedModule nativeAnimatedModule = this.b;
                switch (i3) {
                    case 0:
                        NativeAnimatedModule.willDispatchViewUpdates$lambda$3(nativeAnimatedModule, j2, mx6Var);
                        break;
                    default:
                        NativeAnimatedModule.willDispatchViewUpdates$lambda$4(nativeAnimatedModule, j2, mx6Var);
                        break;
                }
            }
        };
        final int i3 = 1;
        vna vnaVar2 = new vna(this) { // from class: jv6
            public final /* synthetic */ NativeAnimatedModule b;

            {
                this.b = this;
            }

            @Override // defpackage.vna
            public final void a(mx6 mx6Var) {
                int i4 = i3;
                long j2 = j;
                NativeAnimatedModule nativeAnimatedModule = this.b;
                switch (i4) {
                    case 0:
                        NativeAnimatedModule.willDispatchViewUpdates$lambda$3(nativeAnimatedModule, j2, mx6Var);
                        break;
                    default:
                        NativeAnimatedModule.willDispatchViewUpdates$lambda$4(nativeAnimatedModule, j2, mx6Var);
                        break;
                }
            }
        };
        UIManagerModule uIManagerModule = (UIManagerModule) uiManager;
        uIManagerModule.prependUIBlock(vnaVar);
        uIManagerModule.addUIBlock(vnaVar2);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willMountItems(@NotNull UIManager uiManager) {
        uiManager.getClass();
    }

    private static /* synthetic */ void getUiManagerType$annotations() {
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void removeListeners(double count) {
    }
}
