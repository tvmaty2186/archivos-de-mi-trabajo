package io.bidmachine.iab.vast.activity;

import android.media.MediaPlayer;
import defpackage.b0b;
import defpackage.uza;
import defpackage.yza;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.VastPlaybackListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ VastView a;

    public e(VastView vastView) {
        this.a = vastView;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        VastView vastView = this.a;
        String str = vastView.a;
        uza.a(str, "MediaPlayer - onPrepared", new Object[0]);
        if (vastView.u.j) {
            return;
        }
        vastView.p(TrackingEvent.creativeView);
        vastView.p(TrackingEvent.fullscreen);
        if (vastView.B()) {
            vastView.K();
        }
        vastView.setLoadingViewVisibility(false);
        vastView.J = true;
        if (!vastView.u.g) {
            mediaPlayer.start();
            vastView.T.clear();
            vastView.U = 0;
            vastView.V = 0.0f;
            b0b b0bVar = vastView.Q;
            vastView.removeCallbacks(b0bVar);
            b0bVar.run();
        }
        vastView.L();
        int i2 = vastView.u.d;
        if (i2 > 0) {
            mediaPlayer.seekTo(i2);
            vastView.p(TrackingEvent.resume);
            VastPlaybackListener vastPlaybackListener = vastView.w;
            if (vastPlaybackListener != null) {
                vastPlaybackListener.onVideoResumed();
            }
        }
        if (!vastView.u.m) {
            vastView.G();
        }
        if (vastView.u.k) {
            return;
        }
        uza.a(str, "handleImpressions", new Object[0]);
        yza yzaVar = vastView.t;
        if (yzaVar != null) {
            vastView.u.k = true;
            vastView.g(yzaVar.d.getImpressionUrlList());
        }
        if (vastView.t.o) {
            vastView.i(false);
        }
    }
}
