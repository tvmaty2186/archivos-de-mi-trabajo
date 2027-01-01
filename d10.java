package defpackage;

import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d10 implements k2a {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ d10(int i2, int i3) {
        this.a = i3;
        this.b = i2;
    }

    @Override // defpackage.k2a
    public final Object get() {
        int i2 = this.a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                return new HandlerThread(e10.i(i3, "ExoPlayer:MediaCodecAsyncAdapter:"));
            case 1:
                return new HandlerThread(a17.i(i3, "ExoPlayer:MediaCodecAsyncAdapter:"));
            case 2:
                return new HandlerThread(e10.i(i3, "ExoPlayer:MediaCodecQueueingThread:"));
            default:
                return new HandlerThread(a17.i(i3, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
