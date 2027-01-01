package defpackage;

import android.media.MediaPlayer;
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.newleaf.app.android.victor.ad.ima.IMAPlayerAdapterWithPreload$PlayerState;
import com.vungle.ads.internal.ui.view.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ho4 implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ho4(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        AdMediaInfo adMediaInfo;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                jo4 jo4Var = (jo4) obj;
                mediaPlayer.getClass();
                jo4Var.v = IMAPlayerAdapterWithPreload$PlayerState.PREPARED;
                jo4Var.o = mediaPlayer.getDuration();
                AdMediaInfo adMediaInfo2 = jo4Var.p;
                if (adMediaInfo2 != null) {
                    jo4Var.C0(adMediaInfo2);
                }
                break;
            case 1:
                no4 no4Var = (no4) obj;
                mediaPlayer.getClass();
                no4Var.k.u();
                no4Var.v = IMAPlayerAdapterWithPreload$PlayerState.PREPARED;
                no4Var.o = mediaPlayer.getDuration();
                if (no4Var.t && (adMediaInfo = no4Var.p) != null) {
                    no4Var.C0(adMediaInfo);
                    if (no4Var.z) {
                        no4Var.A0();
                    }
                    break;
                }
                break;
            default:
                d.a((d) obj, mediaPlayer);
                break;
        }
    }
}
