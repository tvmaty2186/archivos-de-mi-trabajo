package defpackage;

import android.media.MediaPlayer;
import io.bidmachine.rendering.internal.adform.video.player.media.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fyb implements MediaPlayer.OnSeekCompleteListener {
    public final /* synthetic */ a a;

    public fyb(a aVar) {
        this.a = aVar;
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        Long lValueOf;
        a aVar = this.a;
        try {
            lValueOf = Long.valueOf(aVar.c());
        } catch (Exception unused) {
            lValueOf = null;
        }
        aVar.l(lValueOf);
    }
}
