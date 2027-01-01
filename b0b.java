package defpackage;

import io.bidmachine.iab.vast.activity.VastView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b0b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ VastView b;

    public /* synthetic */ b0b(VastView vastView, int i2) {
        this.a = i2;
        this.b = vastView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        VastView vastView = this.b;
        switch (i2) {
            case 0:
                if (vastView.C()) {
                    vastView.q();
                }
                break;
            default:
                String str = vastView.a;
                try {
                    if (vastView.C() && vastView.n.isPlaying()) {
                        int duration = vastView.n.getDuration();
                        int currentPosition = vastView.n.getCurrentPosition();
                        if (currentPosition > 0) {
                            float f = (currentPosition * 100.0f) / duration;
                            vastView.R.a(f, duration, currentPosition);
                            vastView.S.a(f, duration, currentPosition);
                            vastView.W.l(f, duration, currentPosition);
                            if (f > 105.0f) {
                                uza.b(str, "Playback tracking: video hang detected", new Object[0]);
                                VastView.w(vastView);
                            }
                        }
                    }
                } catch (Exception e) {
                    uza.b(str, "Playback tracking exception: %s", e.getMessage());
                }
                vastView.postDelayed(this, 16L);
                break;
        }
    }
}
