package defpackage;

import android.media.MediaPlayer;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.ad.mapleAd.MapleAdActivity;
import io.bidmachine.iab.vast.activity.VastView;
import io.bidmachine.rendering.internal.adform.video.player.media.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a76 implements MediaPlayer.OnVideoSizeChangedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ a76(KeyEvent.Callback callback, int i2) {
        this.a = i2;
        this.b = callback;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i2, int i3) {
        int i4 = this.a;
        KeyEvent.Callback callback = this.b;
        switch (i4) {
            case 0:
                MapleAdActivity mapleAdActivity = (MapleAdActivity) callback;
                int videoWidth = ((f76) mapleAdActivity.D()).j().getVideoWidth();
                int videoHeight = ((f76) mapleAdActivity.D()).j().getVideoHeight();
                float f = videoWidth;
                float fI = f / z69.i();
                float f2 = videoHeight;
                float fH = f2 / z69.h();
                if (fI < fH) {
                    fI = fH;
                }
                int iCeil = (int) Math.ceil(f / fI);
                int iCeil2 = (int) Math.ceil(f2 / fI);
                ViewGroup.LayoutParams layoutParams = ((l8) mapleAdActivity.C()).s.getLayoutParams();
                layoutParams.getClass();
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = iCeil;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = iCeil2;
                layoutParams2.F = 0.5f;
                layoutParams2.E = 0.5f;
                layoutParams2.t = 0;
                layoutParams2.v = 0;
                layoutParams2.f198i = 0;
                layoutParams2.l = 0;
                ((l8) mapleAdActivity.C()).s.setLayoutParams(layoutParams2);
                break;
            case 1:
                VastView vastView = (VastView) callback;
                uza.a(vastView.a, "onVideoSizeChanged", new Object[0]);
                vastView.C = i2;
                vastView.D = i3;
                vastView.q();
                break;
            default:
                ((b) callback).setVideoAspectRatio(i2 / i3);
                break;
        }
    }
}
