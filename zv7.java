package defpackage;

import com.newleaf.app.android.victor.player.ad.VideoInsertCardManager$ResetScene;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.statistics.c;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zv7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerContainerView2 b;

    public /* synthetic */ zv7(PlayerContainerView2 playerContainerView2, int i2) {
        this.a = i2;
        this.b = playerContainerView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        PlayerContainerView2 playerContainerView2 = this.b;
        switch (i2) {
            case 0:
                int i3 = PlayerContainerView2.m0;
                playerContainerView2.v0();
                break;
            case 1:
                int i4 = PlayerContainerView2.m0;
                playerContainerView2.T0();
                break;
            case 2:
                PlayerContainerView2.setScreenOrientationForResume$lambda$0(playerContainerView2);
                break;
            case 3:
                int i5 = PlayerContainerView2.m0;
                playerContainerView2.getMViewModel().B();
                playerContainerView2.getMViewModel().W().q(VideoInsertCardManager$ResetScene.DATA_REFRESH);
                playerContainerView2.getMViewModel().W().o("uac_free_privilege", true);
                break;
            case 4:
                playerContainerView2.C0(playerContainerView2.mCurrentPosition);
                break;
            case 5:
                int i6 = PlayerContainerView2.m0;
                playerContainerView2.getMViewModel().J1 = 0L;
                EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                if (episodeEntity != null && episodeEntity.getIs_lock() == 1 && !playerContainerView2.q0()) {
                    playerContainerView2.a1();
                    break;
                }
                break;
            case 6:
                c cVar = playerContainerView2.b;
                if (cVar != null) {
                    cVar.d();
                }
                break;
            default:
                c cVar2 = playerContainerView2.b;
                if (cVar2 != null) {
                    cVar2.d();
                }
                break;
        }
    }
}
