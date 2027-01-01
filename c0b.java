package defpackage;

import android.media.MediaPlayer;
import io.bidmachine.iab.vast.activity.VastView;
import io.bidmachine.rendering.internal.adform.video.player.media.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c0b implements MediaPlayer.OnCompletionListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c0b(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                VastView vastView = (VastView) obj;
                uza.a(vastView.a, "MediaPlayer - onCompletion", new Object[0]);
                VastView.w(vastView);
                break;
            default:
                ((a) obj).b();
                break;
        }
    }
}
