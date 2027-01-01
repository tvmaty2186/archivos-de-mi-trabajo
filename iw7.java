package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.statistics.c;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.view.RecyclerViewAtPlayer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class iw7 implements co4, df7 {
    public final /* synthetic */ PlayerContainerView2 a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ iw7(PlayerContainerView2 playerContainerView2, boolean z) {
        this.a = playerContainerView2;
        this.b = z;
    }

    @Override // defpackage.co4
    public void C() {
        rp4.a(this.a, "PlayerContainerView2.preRollIma.pauseContentForAdPlayback", 2);
    }

    @Override // defpackage.df7
    public void d() {
        PlayerContainerView2 playerContainerView2 = this.a;
        boolean z = playerContainerView2.getMViewModel().y;
        boolean z2 = this.b;
        if (!z || playerContainerView2.getMViewModel().O || playerContainerView2.getMViewModel().W) {
            rv.S("PlayCommon", "onInitComplete curPosition=" + playerContainerView2.getMCurrentPosition() + ",shouldLimit=" + z2);
            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
            playerContainerView2.f1(episodeEntity != null ? episodeEntity.isComplete() : false, true);
            return;
        }
        playerContainerView2.getMViewModel().y = false;
        try {
            playerContainerView2.B0();
            rv.S("PlayCommon", "onInitComplete first do nothing shouldLimit=" + z2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.df7
    public void e(View view, int i2, boolean z) {
        int mCurrentPosition;
        PlayerContainerView2 playerContainerView2 = this.a;
        int mCurrentPosition2 = playerContainerView2.getMCurrentPosition();
        EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
        String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
        StringBuilder sbM = jl5.m(mCurrentPosition2, i2, "onPageRelease curPosition = ", " position = ", ",");
        sbM.append(chapter_id);
        rv.S("PlayCommon", sbM.toString());
        if (view == null || playerContainerView2.getPlayerLayoutManager().getItemViewType(view) != 0 || playerContainerView2.getMCurrentPosition() != i2 || playerContainerView2.getMViewModel().t.size() <= 0 || playerContainerView2.getMViewModel().P().size() <= i2) {
            return;
        }
        CatalogBean catalogBean = (CatalogBean) gf8.z(playerContainerView2.getMViewModel().W().f(i2), playerContainerView2.getMViewModel().t);
        if (catalogBean != null) {
            catalogBean.set_Playing(false);
        }
        playerContainerView2.getActionHandler().removeMessages(1021);
        playerContainerView2.getActionHandler().removeMessages(1020);
        playerContainerView2.b1(false);
        EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
        playerContainerView2.f1(episodeEntity2 != null ? episodeEntity2.isComplete() : false, true);
        RecyclerViewAtPlayer recyclerViewAtPlayer = playerContainerView2.getMBinding().w;
        recyclerViewAtPlayer.getClass();
        k5b k5bVarM = tv.m(recyclerViewAtPlayer, i2);
        if (k5bVarM != null) {
            dz7 dz7Var = k5bVarM.l;
            dz7Var.w.setVisibility(0);
            dz7Var.C.f();
            NewPlayerPanelView newPlayerPanelView = k5bVarM.o;
            if (newPlayerPanelView != null) {
                newPlayerPanelView.setVisibility(8);
            }
            k5bVarM.S();
        }
        if (z) {
            mCurrentPosition = playerContainerView2.getMCurrentPosition() + 1;
        } else {
            int mCurrentPosition3 = playerContainerView2.getMCurrentPosition() - 1;
            mCurrentPosition = mCurrentPosition3 >= 0 ? mCurrentPosition3 : 0;
        }
        playerContainerView2.setMCurrentPosition(mCurrentPosition);
        playerContainerView2.getMViewModel().H1.d(i2);
        playerContainerView2.getMViewModel().z = -1;
    }

    @Override // defpackage.df7
    public void g(int i2) {
        EpisodeEntity episodeEntity;
        PlayerContainerView2 playerContainerView2 = this.a;
        EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
        if (episodeEntity2 == null || !episodeEntity2.isRealServiceData() || (episodeEntity = playerContainerView2.getMViewModel().F) == null || episodeEntity.getIs_lock() != 1 || i2 <= 0 || !ji1.w(playerContainerView2.getContext())) {
            return;
        }
        PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
        if ((playletEntity != null && playletEntity.getLimit_free_status() == 1) || playerContainerView2.getMViewModel().X() || ji1.t() || playerContainerView2.getMViewModel().k0()) {
            return;
        }
        oq7 oq7Var = playerContainerView2.getMViewModel().w1;
        AtomicBoolean atomicBoolean = oq7.o;
        if (oq7Var.e(null)) {
            return;
        }
        playerContainerView2.a1();
    }

    @Override // defpackage.df7
    public void k(int i2) {
        this.a.getMViewModel().v1.k(i2);
    }

    @Override // defpackage.df7
    public void l(int i2) {
        EpisodeEntity episodeEntity;
        go4 go4Var;
        PlayerContainerView2 playerContainerView2 = this.a;
        int playState = playerContainerView2.R.getPlayState();
        if (playState == -1) {
            playState = playerContainerView2.getMViewModel().z;
        }
        rv.C("PlayCommon", "onPageReselected position=" + i2 + "," + playState);
        if (playerContainerView2.getMViewModel().E != null && !playerContainerView2.getMViewModel().P().isEmpty() && playState != 5 && playState != 4 && !playerContainerView2.isUserPause && !playerContainerView2.isCompletionState && (((episodeEntity = playerContainerView2.getMViewModel().F) == null || episodeEntity.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) && (((go4Var = playerContainerView2.N) == null || !go4Var.l.z) && !playerContainerView2.q0() && !playerContainerView2.isUserAlreadyExecutorStart && !Intrinsics.b(playerContainerView2.getMViewModel().N1.getValue(), Boolean.TRUE)))) {
            playerContainerView2.N(i2);
            return;
        }
        EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
        rv.C("PlayCommon", "onPageReselected return " + playState + "," + (episodeEntity2 != null ? Integer.valueOf(episodeEntity2.getIs_lock()) : null));
    }

    @Override // defpackage.df7
    public void onPageSelected(int i2) {
        PlayerContainerView2 playerContainerView2 = this.a;
        rv.S("PlayCommon", "onPageSelected mCurrentPosition=" + playerContainerView2.getMCurrentPosition() + ",position=" + i2);
        playerContainerView2.b0(i2);
    }

    @Override // defpackage.co4
    public void x(float f, boolean z) {
        PlayerContainerView2 playerContainerView2 = this.a;
        View imaPlayLayout = playerContainerView2.getImaPlayLayout();
        if (imaPlayLayout != null) {
            imaPlayLayout.setVisibility(8);
        }
        c cVar = playerContainerView2.b;
        if (cVar != null) {
            cVar.d();
        }
        playerContainerView2.getMBinding().d.post(new zv7(playerContainerView2, 6));
        playerContainerView2.k0(this.b);
    }
}
