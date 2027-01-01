package com.facebook.react.runtime;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.inspector.FrameTimingSequence;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.devsupport.inspector.TracingStateListener;
import com.facebook.soloader.SoLoader;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.pcc;
import defpackage.s;
import defpackage.yn7;
import defpackage.zi8;
import defpackage.zn7;
import java.io.Closeable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0006\b\u0001\u0018\u0000 42\u00020\u0001:\u000256B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0086 ¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0086 ¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013H\u0096 ¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0018H\u0086 ¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0086 ¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\u0010J\u000f\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010\rJ\u000f\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010\rJ\u0015\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010\rJ\r\u0010-\u001a\u00020\u000e¢\u0006\u0004\b-\u0010\u0010R\u001a\u0010.\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b.\u0010/\u0012\u0004\b0\u0010\rR\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\"018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "Ljava/io/Closeable;", "Lcom/facebook/react/runtime/ReactHostImpl;", "reactHostImpl", "<init>", "(Lcom/facebook/react/runtime/ReactHostImpl;)V", "Ljava/util/concurrent/Executor;", "executor", "Lcom/facebook/jni/HybridData;", "initHybrid", "(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/util/concurrent/Executor;)Lcom/facebook/jni/HybridData;", "", "sendDebuggerResumeCommand", "()V", "", "startBackgroundTrace", "()Z", "stopAndMaybeEmitBackgroundTrace", "stopAndDiscardBackgroundTrace", "Lcom/facebook/react/devsupport/inspector/TracingState;", "getTracingState", "()Lcom/facebook/react/devsupport/inspector/TracingState;", "Lcom/facebook/react/devsupport/inspector/TracingStateListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "registerTracingStateListener", "(Lcom/facebook/react/devsupport/inspector/TracingStateListener;)J", "subscriptionId", "unregisterTracingStateListener", "(J)V", "Lcom/facebook/react/devsupport/inspector/FrameTimingSequence;", "frameTimingSequence", "recordFrameTimings", "(Lcom/facebook/react/devsupport/inspector/FrameTimingSequence;)V", "Lzn7;", "addPerfMonitorListener", "(Lzn7;)V", "pauseAndAnalyzeBackgroundTrace", "resumeBackgroundTrace", "stopBackgroundTrace", "", "name", "handleNativePerfIssueAdded", "(Ljava/lang/String;)V", "close", "isValid", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "", "perfMonitorListeners", "Ljava/util/Set;", "Companion", "zi8", "pcc", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactHostInspectorTarget implements Closeable {

    @NotNull
    private static final zi8 Companion = new zi8();

    @NotNull
    private final HybridData mHybridData;

    @NotNull
    private final Set<zn7> perfMonitorListeners;

    static {
        SoLoader.i("rninstance");
    }

    public ReactHostInspectorTarget(@NotNull ReactHostImpl reactHostImpl) {
        reactHostImpl.getClass();
        this.mHybridData = initHybrid(reactHostImpl, new pcc(7));
        this.perfMonitorListeners = new LinkedHashSet();
    }

    private final native HybridData initHybrid(ReactHostImpl reactHostImpl, Executor executor);

    public void addPerfMonitorListener(@NotNull zn7 listener) {
        listener.getClass();
        this.perfMonitorListeners.add(listener);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mHybridData.resetNative();
    }

    @NotNull
    public native TracingState getTracingState();

    public final void handleNativePerfIssueAdded(@NotNull String name) {
        name.getClass();
        Iterator<T> it = this.perfMonitorListeners.iterator();
        while (it.hasNext()) {
            yn7 yn7Var = (yn7) ((zn7) it.next());
            yn7Var.getClass();
            UiThreadUtil.runOnUiThread(new s(yn7Var, 27));
        }
    }

    public final boolean isValid() {
        return this.mHybridData.isValid();
    }

    public boolean pauseAndAnalyzeBackgroundTrace() {
        boolean zStopAndMaybeEmitBackgroundTrace = stopAndMaybeEmitBackgroundTrace();
        Iterator<T> it = this.perfMonitorListeners.iterator();
        while (it.hasNext()) {
            ((yn7) ((zn7) it.next())).a(TracingState.DISABLED);
        }
        return zStopAndMaybeEmitBackgroundTrace;
    }

    public final native void recordFrameTimings(@NotNull FrameTimingSequence frameTimingSequence);

    public final native long registerTracingStateListener(@NotNull TracingStateListener listener);

    public void resumeBackgroundTrace() {
        startBackgroundTrace();
        Iterator<T> it = this.perfMonitorListeners.iterator();
        while (it.hasNext()) {
            ((yn7) ((zn7) it.next())).a(TracingState.ENABLED_IN_BACKGROUND_MODE);
        }
    }

    public final native void sendDebuggerResumeCommand();

    public final native boolean startBackgroundTrace();

    public final native void stopAndDiscardBackgroundTrace();

    public final native boolean stopAndMaybeEmitBackgroundTrace();

    public void stopBackgroundTrace() {
        stopAndDiscardBackgroundTrace();
        Iterator<T> it = this.perfMonitorListeners.iterator();
        while (it.hasNext()) {
            ((yn7) ((zn7) it.next())).a(TracingState.DISABLED);
        }
    }

    public final native void unregisterTracingStateListener(long subscriptionId);

    private static /* synthetic */ void getMHybridData$annotations() {
    }
}
