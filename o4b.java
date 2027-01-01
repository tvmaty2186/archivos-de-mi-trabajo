package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class o4b implements Choreographer.FrameCallback, Handler.Callback {
    public static final o4b e = new o4b();
    public volatile long a = C.TIME_UNSET;
    public final Handler b;
    public Choreographer c;
    public int d;

    public o4b() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        int i2 = iya.a;
        Handler handler = new Handler(looper, this);
        this.b = handler;
        handler.sendEmptyMessage(0);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.a = j;
        Choreographer choreographer = this.c;
        choreographer.getClass();
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == 0) {
            try {
                this.c = Choreographer.getInstance();
                return true;
            } catch (RuntimeException e2) {
                hw6.v0("Vsync sampling disabled due to platform error", e2);
                return true;
            }
        }
        if (i2 == 1) {
            Choreographer choreographer = this.c;
            if (choreographer != null) {
                int i3 = this.d + 1;
                this.d = i3;
                if (i3 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        } else {
            if (i2 != 2) {
                return false;
            }
            Choreographer choreographer2 = this.c;
            if (choreographer2 != null) {
                int i4 = this.d - 1;
                this.d = i4;
                if (i4 == 0) {
                    choreographer2.removeFrameCallback(this);
                    this.a = C.TIME_UNSET;
                    return true;
                }
            }
        }
        return true;
    }
}
