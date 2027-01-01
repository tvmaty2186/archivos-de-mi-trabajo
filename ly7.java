package defpackage;

import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ly7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerMoreDialog b;

    public /* synthetic */ ly7(PlayerMoreDialog playerMoreDialog, int i2) {
        this.a = i2;
        this.b = playerMoreDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        h viewModel;
        EpisodeEntity episodeEntity;
        PlayerContainerView2 playerContainerView2;
        h viewModel2;
        h viewModel3;
        EpisodeEntity episodeEntity2;
        PlayerContainerView2 playerContainerView3;
        h viewModel4;
        h viewModel5;
        EpisodeEntity episodeEntity3;
        PlayerContainerView2 playerContainerView4;
        h viewModel6;
        int i2 = this.a;
        PlayerMoreDialog playerMoreDialog = this.b;
        switch (i2) {
            case 0:
                PlayerContainerView2 playerContainerView5 = playerMoreDialog.m;
                if (playerContainerView5 != null) {
                    rp4.c(playerContainerView5, false, null, false, 7);
                }
                break;
            case 1:
                playerMoreDialog.dismiss();
                Function0 function0 = playerMoreDialog.g;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 2:
                playerMoreDialog.dismiss();
                Function0 function1 = playerMoreDialog.f2187h;
                if (function1 != null) {
                    function1.invoke();
                }
                Function0 function2 = playerMoreDialog.g;
                if (function2 != null) {
                    function2.invoke();
                }
                break;
            case 3:
                playerMoreDialog.dismiss();
                pe peVar = playerMoreDialog.f2188i;
                if (peVar != null) {
                    peVar.invoke();
                }
                Function0 function3 = playerMoreDialog.g;
                if (function3 != null) {
                    function3.invoke();
                }
                break;
            case 4:
                playerMoreDialog.dismiss();
                PlayerContainerView2 playerContainerView6 = playerMoreDialog.m;
                if (playerContainerView6 == null || (viewModel = playerContainerView6.getViewModel()) == null || (episodeEntity = viewModel.F) == null || episodeEntity.getIs_lock() != 1 || !((playerContainerView2 = playerMoreDialog.m) == null || (viewModel2 = playerContainerView2.getViewModel()) == null || !viewModel2.w(null))) {
                    ev7 ev7Var = playerMoreDialog.k;
                    if (ev7Var != null) {
                        ev7Var.invoke();
                    }
                } else {
                    PlayerContainerView2 playerContainerView7 = playerMoreDialog.m;
                    if (playerContainerView7 != null) {
                        playerContainerView7.a1();
                    }
                }
                break;
            case 5:
                playerMoreDialog.dismiss();
                PlayerContainerView2 playerContainerView8 = playerMoreDialog.m;
                if (playerContainerView8 == null || (viewModel3 = playerContainerView8.getViewModel()) == null || (episodeEntity2 = viewModel3.F) == null || episodeEntity2.getIs_lock() != 1 || !((playerContainerView3 = playerMoreDialog.m) == null || (viewModel4 = playerContainerView3.getViewModel()) == null || !viewModel4.w(null))) {
                    ev7 ev7Var2 = playerMoreDialog.j;
                    if (ev7Var2 != null) {
                        ev7Var2.invoke();
                    }
                } else {
                    PlayerContainerView2 playerContainerView9 = playerMoreDialog.m;
                    if (playerContainerView9 != null) {
                        playerContainerView9.a1();
                    }
                }
                break;
            case 6:
                playerMoreDialog.dismiss();
                PlayerContainerView2 playerContainerView10 = playerMoreDialog.m;
                if (playerContainerView10 == null || (viewModel5 = playerContainerView10.getViewModel()) == null || (episodeEntity3 = viewModel5.F) == null || episodeEntity3.getIs_lock() != 1 || !((playerContainerView4 = playerMoreDialog.m) == null || (viewModel6 = playerContainerView4.getViewModel()) == null || !viewModel6.w(null))) {
                    ev7 ev7Var3 = playerMoreDialog.l;
                    if (ev7Var3 != null) {
                        ev7Var3.invoke();
                    }
                } else {
                    PlayerContainerView2 playerContainerView11 = playerMoreDialog.m;
                    if (playerContainerView11 != null) {
                        playerContainerView11.a1();
                    }
                }
                break;
            default:
                PlayerContainerView2 playerContainerView12 = playerMoreDialog.m;
                if (playerContainerView12 != null) {
                    playerContainerView12.setUserPauseStatus(false);
                }
                break;
        }
        return Unit.a;
    }
}
