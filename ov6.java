package defpackage;

import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ov6 extends rc4 {
    public final /* synthetic */ NativeAnimatedModule b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov6(ReactApplicationContext reactApplicationContext, NativeAnimatedModule nativeAnimatedModule) {
        super(reactApplicationContext);
        this.b = nativeAnimatedModule;
    }

    @Override // defpackage.rc4
    public final void a(long j) {
        NativeAnimatedModule nativeAnimatedModule = this.b;
        try {
            nativeAnimatedModule.enqueuedAnimationOnFrame = false;
            wv6 nodesManager = nativeAnimatedModule.getNodesManager();
            if (nodesManager == null) {
                return;
            }
            if (nodesManager.c.size() > 0 || nodesManager.d.size() > 0) {
                nodesManager.n(j);
            }
            nativeAnimatedModule.enqueueFrameCallback();
        } catch (Exception e) {
            kd4.k(e);
        }
    }
}
