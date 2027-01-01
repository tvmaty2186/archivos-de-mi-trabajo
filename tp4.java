package defpackage;

import android.graphics.Bitmap;
import android.widget.SeekBar;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public interface tp4 {
    static /* synthetic */ void D(tp4 tp4Var, boolean z, boolean z2, int i2) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        tp4Var.J(z, z2, false);
    }

    static /* synthetic */ void b(tp4 tp4Var, Float f, Integer num, int i2) {
        if ((i2 & 1) != 0) {
            f = null;
        }
        tp4Var.m(f);
    }

    void A();

    void B();

    void C();

    void E();

    void F();

    void G();

    void H(int i2);

    void I(int i2, boolean z);

    void J(boolean z, boolean z2, boolean z3);

    void K();

    void L();

    void M(long j);

    void a();

    int c();

    void d();

    void e();

    oq8 f(int i2, long j, boolean z);

    void g();

    boolean getAlreadyBusinessCallBack();

    int getPlayState();

    Boolean getPrepareState();

    int getViewAdMeasurementHeight();

    void h();

    void hide();

    void i();

    boolean isPlaying();

    void j(int i2, int i3);

    void k();

    void l();

    void m(Float f);

    boolean n();

    void o(boolean z);

    void onStopTrackingTouch(SeekBar seekBar);

    void p();

    Boolean q();

    void r(Bitmap bitmap);

    boolean s(String str);

    void seekTo(long j);

    void setCleanScreen(boolean z);

    void setContainerView(PlayerContainerView2 playerContainerView2);

    void setEnableHide(boolean z);

    void setExtSubtitleUrl(String str);

    void setSubtitleViewStatus(boolean z);

    void show();

    void t();

    void u(boolean z);

    void v();

    void w(EpisodeEntity episodeEntity);

    int x(EpisodeEntity episodeEntity, boolean z);

    void y();

    void z();
}
