package defpackage;

import android.view.Choreographer;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class rc4 implements Choreographer.FrameCallback {
    public final JSExceptionHandler a;

    public rc4(ReactContext reactContext) {
        reactContext.getClass();
        JSExceptionHandler exceptionHandler = reactContext.getExceptionHandler();
        exceptionHandler.getClass();
        exceptionHandler.getClass();
        this.a = exceptionHandler;
    }

    public abstract void a(long j);

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        try {
            a(j);
        } catch (RuntimeException e) {
            this.a.handleException(e);
        }
    }
}
