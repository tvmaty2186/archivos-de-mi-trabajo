package io.bidmachine.rendering.internal.adform.video.player.media;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.Surface;
import android.widget.FrameLayout;
import defpackage.a76;
import defpackage.c2c;
import defpackage.si;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public final io.bidmachine.rendering.internal.view.a a;
    public c2c b;
    public MediaPlayer c;
    public Surface d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        context.getClass();
        io.bidmachine.rendering.internal.view.a aVar = new io.bidmachine.rendering.internal.view.a(context);
        aVar.setSurfaceTextureListener(new si(this, 7));
        this.a = aVar;
        addView(aVar, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    public final Unit a(Surface surface) {
        try {
            MediaPlayer mediaPlayer = this.c;
            if (mediaPlayer == null) {
                return null;
            }
            mediaPlayer.setSurface(surface);
            return Unit.a;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public final c2c getListener() {
        return this.b;
    }

    public final void setListener(@Nullable c2c c2cVar) {
        this.b = c2cVar;
    }

    public final void setMediaPlayer(@Nullable MediaPlayer mediaPlayer) {
        a(null);
        this.c = mediaPlayer;
        if (mediaPlayer != null) {
            setVideoAspectRatio(mediaPlayer.getVideoWidth() / mediaPlayer.getVideoHeight());
            mediaPlayer.setOnVideoSizeChangedListener(new a76(this, 2));
        }
        a(this.d);
    }

    public final void setVideoAspectRatio(float f) {
        this.a.setVideoAspectRatio(f);
    }
}
