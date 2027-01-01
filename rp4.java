package defpackage;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.v;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.player.ad.VideoInsertCardManager$ResetScene;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendDialog;
import com.newleaf.app.android.victor.player.statistics.c;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public interface rp4 {
    static void a(rp4 rp4Var, String str, int i2) {
        EpisodeEntity episodeEntity;
        String str2 = (i2 & 4) != 0 ? "pause_on" : "iaa";
        PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) rp4Var;
        playerContainerView2.getClass();
        c cVar = playerContainerView2.b;
        if (cVar != null) {
            cVar.c();
        }
        c cVar2 = playerContainerView2.b;
        if (cVar2 != null) {
            cVar2.d();
        }
        if (playerContainerView2.getMViewModel().F == null || (episodeEntity = playerContainerView2.getMViewModel().F) == null || episodeEntity.getViewType() != 0) {
            rv.S("PlayCommon", "pausePlay trigger curEpisodeEntity=null sessionId=" + playerContainerView2.getMViewModel().u1 + ",source=" + str);
            return;
        }
        playerContainerView2.R.s(str);
        rv.S("PlayCommon", "pausePlay su sessionId=" + playerContainerView2.getMViewModel().u1 + ",source=" + str + ",t=" + str2);
        if (playerContainerView2.getMViewModel().v1.w) {
            playerContainerView2.getMViewModel().p1 = false;
            try {
                playerContainerView2.G0(playerContainerView2.getMViewModel().F, str2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static void b(rp4 rp4Var, String str, StartPlay startPlay, int i2) {
        String str2 = str;
        StartPlay startPlay2 = (i2 & 4) != 0 ? null : startPlay;
        boolean z = (i2 & 8) != 0;
        PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) rp4Var;
        playerContainerView2.getClass();
        str2.getClass();
        playerContainerView2.I0(str2);
        c cVar = playerContainerView2.b;
        if (cVar != null) {
            cVar.c();
        }
        playerContainerView2.c = false;
        LiveEventBus.get("reload_book_data").post(str2);
        playerContainerView2.getMViewModel().A1 = 0L;
        playerContainerView2.Q = false;
        playerContainerView2.isUserPause = false;
        playerContainerView2.P = false;
        Lazy lazy = wo4.r;
        te6.h0().g();
        go4 go4Var = playerContainerView2.N;
        if (go4Var != null) {
            go4Var.b();
        }
        if (z) {
            playerContainerView2.getMViewModel().w0(false);
        } else {
            h mViewModel = playerContainerView2.getMViewModel();
            mViewModel.u.set(ConcurrentHashMap.newKeySet());
            mViewModel.v.clear();
        }
        playerContainerView2.f1(false, true);
        playerContainerView2.R.y();
        playerContainerView2.getMViewModel().C();
        playerContainerView2.getMViewModel().H1.f();
        playerContainerView2.getMViewModel().G1.a();
        playerContainerView2.getMViewModel().z0(null, "reset");
        h mViewModel2 = playerContainerView2.getMViewModel();
        mViewModel2.getClass();
        mViewModel2.K = "";
        playerContainerView2.getMViewModel().G = null;
        playerContainerView2.getMViewModel().I1.clear();
        playerContainerView2.H0(true);
        playerContainerView2.getMViewModel().getClass();
        h mViewModel3 = playerContainerView2.getMViewModel();
        mViewModel3.getClass();
        mViewModel3.w0++;
        mViewModel3.f2257h.setValue(null);
        mViewModel3.k = 0L;
        mViewModel3.g.setValue(null);
        mViewModel3.m = 0L;
        mViewModel3.p.setValue(new ts7(str2, xxa.a.A(), null, SystemClock.elapsedRealtime()));
        mViewModel3.v.clear();
        mViewModel3.U = false;
        mViewModel3.Y1 = false;
        mViewModel3.J0 = false;
        mViewModel3.I0 = false;
        mViewModel3.W().q(VideoInsertCardManager$ResetScene.SWITCH_BOOK);
        mViewModel3.I().setValue(null);
        mViewModel3.H().setValue(null);
        mr6 mr6Var = mViewModel3.r;
        EmptyList emptyList = EmptyList.INSTANCE;
        mr6Var.setValue(emptyList);
        mViewModel3.b0.setValue(Boolean.FALSE);
        mViewModel3.c0 = false;
        mViewModel3.d0 = "";
        mViewModel3.e0 = "";
        mViewModel3.f0 = null;
        mViewModel3.g0 = emptyList;
        mViewModel3.E = null;
        mViewModel3.y0(null);
        mViewModel3.D("");
        mViewModel3.x0();
        mViewModel3.B();
        mViewModel3.t.clear();
        mViewModel3.A = true;
        mViewModel3.y = true;
        mViewModel3.F0 = false;
        try {
            mViewModel3.c2.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
        mViewModel3.d2 = null;
        mViewModel3.e2 = null;
        mViewModel3.l1 = new UnlockModelBean(false, false, 0, 0, false, 0, 0, null, null, null, null, 0, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, null, null, 0, null, 0, 0, null, null, null, null, false, null, null, null, null, -1, 131071, null);
        mViewModel3.n1 = false;
        if (startPlay2 != null) {
            mViewModel3.G(str2, startPlay2.getChapter_id(), startPlay2);
        } else {
            h.g0(mViewModel3, str2, null, null, 0, 30);
            str2 = str2;
        }
        playerContainerView2.getMViewModel().q1 = false;
        rv.S("PlayCommon", "loadNextPlaylet stopPlay sessionId=" + playerContainerView2.getMViewModel().u1 + " bookId=" + str2);
    }

    static /* synthetic */ void c(rp4 rp4Var, boolean z, String str, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            str = "pause_off";
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        ((PlayerContainerView2) rp4Var).L0(str, z, z2);
    }

    /* JADX INFO: renamed from: getCurrentPosition */
    int getMCurrentPosition();

    /* JADX INFO: renamed from: getEarnRewardDialog */
    fea getT();

    v getFacebookLoginCallback();

    /* JADX INFO: renamed from: getImaManager */
    go4 getN();

    /* JADX INFO: renamed from: getInitDataStatus */
    boolean getA();

    /* JADX INFO: renamed from: getPlayControl */
    tp4 getR();

    /* JADX INFO: renamed from: getPlayProperty */
    oq8 getT();

    RecyclerView getPlayerListView();

    long getPlayerPositionTime();

    ExitRecommendDialog getRecommendFragment();

    String getReportVideoRealQuality();

    /* JADX INFO: renamed from: getUserPauseStatus */
    boolean getIsUserPause();

    Pair getVideoDimensions();

    h getViewModel();

    /* JADX INFO: renamed from: getViewStrategy */
    int getJ();

    Boolean getVipSubscribeDialogStatus();

    /* JADX INFO: renamed from: getVoteDialog */
    EpisodeVoteDialog getU();

    void setSwitchQualityType(int i2);

    void setUserPauseStatus(boolean z);

    void setViewModel(h hVar);

    void setViewStrategy(int i2);
}
