package defpackage;

import android.media.MediaPlayer;
import android.view.TextureView;
import com.vungle.ads.internal.ui.view.d;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class do4 implements MediaPlayer.OnVideoSizeChangedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ do4(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i2, int i3) {
        int i4 = this.a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                Lazy lazy = wo4.r;
                wo4 wo4VarH0 = te6.h0();
                TextureView textureView = ((go4) obj).j;
                wo4VarH0.getClass();
                wo4.a(textureView, i2, i3);
                break;
            case 1:
                TextureView textureView2 = ((wo4) obj).f4506h;
                if (textureView2 != null) {
                    wo4.a(textureView2, i2, i3);
                }
                break;
            default:
                d.a((d) obj, mediaPlayer, i2, i3);
                break;
        }
    }
}
