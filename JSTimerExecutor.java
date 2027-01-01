package com.facebook.react.runtime;

import com.facebook.jni.HybridClassBase;
import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.soloader.SoLoader;
import defpackage.th5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@DoNotStrip
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0004J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/facebook/react/runtime/JSTimerExecutor;", "Lcom/facebook/jni/HybridClassBase;", "Lth5;", "<init>", "()V", "", "initHybrid", "Lcom/facebook/react/bridge/WritableNativeArray;", "timerIDs", "callTimers", "(Lcom/facebook/react/bridge/WritableNativeArray;)V", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JSTimerExecutor extends HybridClassBase implements th5 {
    static {
        SoLoader.i("rninstance");
    }

    public JSTimerExecutor() {
        initHybrid();
    }

    private final native void callTimers(WritableNativeArray timerIDs);

    private final native void initHybrid();

    @Override // defpackage.th5
    public final void callTimers(WritableArray writableArray) {
        writableArray.getClass();
        callTimers((WritableNativeArray) writableArray);
    }

    @Override // defpackage.th5
    public final void callIdleCallbacks(double d) {
    }

    @Override // defpackage.th5
    public final void emitTimeDriftWarning(String str) {
    }
}
