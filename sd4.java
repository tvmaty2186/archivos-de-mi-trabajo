package defpackage;

import android.media.MediaPlayer;
import com.newleaf.app.android.victor.hall.b;
import com.newleaf.app.android.victor.player.media.ExoTextureView;
import io.bidmachine.iab.vast.activity.VastView;
import io.bidmachine.rendering.internal.adform.video.player.media.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class sd4 implements MediaPlayer.OnErrorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sd4(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        iqb iqbVar;
        switch (this.a) {
            case 0:
                b bVar = (b) this.b;
                ExoTextureView exoTextureView = bVar.c;
                if (exoTextureView != null) {
                    exoTextureView.setVisibility(8);
                }
                bVar.a(false);
                rv.C("HallAutoPlayerHelper", "onPlayerError : " + i2);
                return false;
            case 1:
                VastView vastView = (VastView) this.b;
                yq4 yq4VarA = yq4.a("MediaPlayer - onError: what - " + i2 + ", extra - " + i3);
                int i4 = VastView.i0;
                vastView.o(yq4VarA);
                return true;
            default:
                a aVar = (a) this.b;
                eb3 eb3Var = new eb3("MediaPlayer - onError (what - " + i2 + ", extra - " + i3 + ')');
                if (aVar.f4430i) {
                    aVar.j(eb3Var);
                } else if (!aVar.f.get() && (iqbVar = aVar.f4429h) != null) {
                    ((uyb) iqbVar.b).E(eb3Var);
                }
                return true;
        }
    }
}
