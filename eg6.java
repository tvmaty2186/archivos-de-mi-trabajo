package defpackage;

import io.bidmachine.nativead.b;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.nativead.view.NativeState;
import java.util.Timer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class eg6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MediaView b;

    public /* synthetic */ eg6(MediaView mediaView, int i2) {
        this.a = i2;
        this.b = mediaView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yza yzaVar;
        int i2 = this.a;
        MediaView mediaView = this.b;
        switch (i2) {
            case 0:
                int i3 = MediaView.C;
                try {
                    mediaView.r = false;
                    mediaView.a();
                    mediaView.l(NativeState.Image);
                    Timer timer = mediaView.k;
                    if (timer != null) {
                        timer.cancel();
                    }
                    mediaView.k = null;
                    mediaView.t = true;
                    mediaView.s = false;
                    lw6 lw6Var = mediaView.nativeMediaData;
                    if (lw6Var != null && (yzaVar = ((b) lw6Var).n) != null) {
                        yzaVar.i(a0b.j);
                        break;
                    }
                } catch (Exception e) {
                    az5.i(e);
                    return;
                }
                break;
            case 1:
                int i4 = MediaView.C;
                mediaView.getClass();
                mediaView.a();
                break;
            case 2:
                mediaView.f();
                if (mediaView.u) {
                    Timer timer2 = mediaView.k;
                    if (timer2 != null) {
                        timer2.cancel();
                    }
                    mediaView.k = null;
                }
                break;
            default:
                mediaView.i();
                break;
        }
    }
}
