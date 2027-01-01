package defpackage;

import android.media.MediaPlayer;
import io.bidmachine.rendering.internal.adform.video.player.media.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class eyb implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ a a;

    public eyb(a aVar) {
        this.a = aVar;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        mediaPlayer.getClass();
        mediaPlayer.seekTo(1);
        this.a.x();
    }
}
