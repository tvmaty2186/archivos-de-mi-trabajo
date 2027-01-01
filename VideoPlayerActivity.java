package io.bidmachine.nativead.view;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import defpackage.az5;
import defpackage.ci2;
import defpackage.eya;
import defpackage.g00;
import defpackage.h5c;
import defpackage.lb0;
import defpackage.m96;
import defpackage.rz9;
import defpackage.sz9;
import io.bidmachine.iab.vast.view.CircleCountdownView;
import io.bidmachine.rendering.internal.AdActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lio/bidmachine/nativead/view/VideoPlayerActivity;", "Lio/bidmachine/rendering/internal/AdActivity;", "Landroid/media/MediaPlayer$OnCompletionListener;", "Landroid/media/MediaPlayer$OnErrorListener;", "Landroid/media/MediaPlayer$OnPreparedListener;", "<init>", "()V", "io/bidmachine/nativead/view/MediaView", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VideoPlayerActivity extends AdActivity implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener {
    public static MediaView e;
    public static h5c f;
    public int b;
    public VideoView c;
    public MediaView d;

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        MediaView mediaView = this.d;
        if (mediaView != null) {
            mediaView.n(0, true);
        }
        e = null;
        runOnUiThread(new rz9(this, 20));
        finish();
    }

    @Override // io.bidmachine.rendering.internal.AdActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(128);
        Intent intent = getIntent();
        intent.getClass();
        String stringExtra = intent.getStringExtra("io.bidmachine.fileUri");
        this.b = intent.getIntExtra("io.bidmachine.seekTo", 0);
        az5.a(new eya(this, 3));
        if (stringExtra == null) {
            return;
        }
        this.d = e;
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setLayoutParams(ci2.a());
        VideoView videoView = new VideoView(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        videoView.setLayoutParams(layoutParams);
        videoView.setOnCompletionListener(this);
        videoView.setOnPreparedListener(this);
        videoView.setVideoPath(stringExtra);
        this.c = videoView;
        relativeLayout.addView(videoView);
        float f2 = ci2.e(this).density;
        int iC = m96.c(24.0f * f2);
        int iC2 = m96.c(8.0f * f2);
        CircleCountdownView circleCountdownView = new CircleCountdownView(this);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iC, iC);
        layoutParams2.addRule(11, -1);
        layoutParams2.addRule(10, -1);
        layoutParams2.setMargins(iC2, iC2, iC2, iC2);
        circleCountdownView.setLayoutParams(layoutParams2);
        int i2 = g00.a;
        int i3 = g00.b;
        circleCountdownView.c = i2;
        circleCountdownView.d = i3;
        circleCountdownView.b();
        circleCountdownView.setImage(g00.a("iVBORw0KGgoAAAANSUhEUgAAAJAAAACQCAYAAADnRuK4AAACY0lEQVR4Ae3aAWRbURTH4YNiKIqggKEYCiiKYQQABQAMARRBAVAADEEBUAAEAADBAMMwBADFADAURXYQoZdoOLie+338PQK4fnmJ5wUAAAAAAAAAAAAAAAAAAAAAAHACrnJ3uWVunpvFuM5zX3Pf99fz4KiL3HNu1+w195A7i3Gc5R5zb81ZvO0/b86CWe6ljafZZpBv4GXu9wdn8UtE761zuxP2sxrRBOLZnngWjznSbXs4g0Z0Sjztz9lFEPe5XT2iIeJp9y2IVW5Xj2iMeJotguYOVIlogHiazYO4ye3qEQ0VT/MfiPUAEZXjafYjDpjl/k41og7x/Ml9inf4MsWIOsSzzV0G40QkHhGJR0Ti6U9E4hGRePoTkXhEJJ7+RCQeEYmnPxGJR0TiqROReOpEJJ46EYmnTkTiqROReMpEJJ4CEYmnQETiKRGReEpEJJ4kIvH0JyLxiEg8/YlIPCIST38iEo+IxEP9ZbA+L6UhHhGJR0T9iUdE4hFRf+IRkXhE1It4RNQQz7bysFFE4rksPLEWkXj2RFQgHhGViUdEZeIRUZl4RFQmHhGViUdEZeIRkXjqRCQeEXUnHhGJR0T9iUdE4hFRf+IRkXhEJJ5uRCQeEYlHROM47x/PpCLa5M7igKf+8Uwuoodc4rp/PJOM6DU3i2DRP57JRjSPYNU/nslGtIxgOXA81YjuIpgPHk8loqtcYjNqPIWInuOAz7l/o8VTiOgldxENER2/Ez0N9vR1llsfOYt1bhZHMc8tc6vcIncd47rJ3edW++ttAAAAAAAAAAAAAAAAAAAAAAAAfOA/5Zwc/aYfb7AAAAAASUVORK5CYII="));
        circleCountdownView.setOnClickListener(new sz9(this, 8));
        relativeLayout.addView(circleCountdownView);
        h5c h5cVar = f;
        if (h5cVar != null) {
            View viewB = lb0.b(this, h5cVar, relativeLayout);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams3.addRule(12);
            viewB.setLayoutParams(layoutParams3);
            relativeLayout.addView(viewB);
        }
        setContentView(relativeLayout);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        e = null;
        runOnUiThread(new rz9(this, 20));
        finish();
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        VideoView videoView = this.c;
        if (videoView == null || !videoView.canSeekForward()) {
            return;
        }
        videoView.seekTo(this.b);
        videoView.start();
    }
}
