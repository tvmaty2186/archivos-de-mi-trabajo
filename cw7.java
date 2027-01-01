package defpackage;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class cw7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerContainerView2 b;

    public /* synthetic */ cw7(PlayerContainerView2 playerContainerView2, int i2) {
        this.a = i2;
        this.b = playerContainerView2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        to4 to4Var;
        View view;
        int i2 = this.a;
        boolean z = false;
        PlayerContainerView2 playerContainerView2 = this.b;
        switch (i2) {
            case 0:
                int i3 = PlayerContainerView2.m0;
                Context context = playerContainerView2.getContext();
                EpisodePlayerActivity episodePlayerActivity = context instanceof EpisodePlayerActivity ? (EpisodePlayerActivity) context : null;
                if (episodePlayerActivity != null) {
                    episodePlayerActivity.M();
                }
                return Unit.a;
            case 1:
                int i4 = PlayerContainerView2.m0;
                Lazy lazy = wo4.r;
                to4 to4Var2 = te6.h0().j;
                if (to4Var2 != null) {
                    to4Var2.a();
                }
                go4 go4Var = playerContainerView2.N;
                if (go4Var != null && (to4Var = go4Var.k) != null) {
                    to4Var.a();
                }
                EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                if (episodeEntity != null) {
                    Context context2 = playerContainerView2.getContext();
                    context2.getClass();
                    ql4.E((AppCompatActivity) context2, "player", episodeEntity.getT_book_id(), episodeEntity.getBook_id(), episodeEntity.getChapter_id(), Integer.valueOf(episodeEntity.getSerial_number()), 108, playerContainerView2.getMViewModel().R0, episodeEntity.getReport(), playerContainerView2.getMViewModel().l1.getPay_mode(), null, 3072);
                    c cVar = lt8.a;
                    cVar.R("chap_play_scene", "in_stream_ad_vip_entry", episodeEntity.getBook_id(), episodeEntity.getChapter_id(), Integer.valueOf(episodeEntity.getSerial_number()), playerContainerView2.getMViewModel().I, playerContainerView2.getMViewModel().F1);
                    cVar.j1("appEntry_click", "in_stream_ad", null);
                }
                return Unit.a;
            case 2:
                int i5 = PlayerContainerView2.m0;
                rv.S("PlayCommon", "VAudio BecomingNoisyReceiver receive ACTION_AUDIO_BECOMING_NOISY pause Play");
                rp4.a(playerContainerView2, "PlayerContainerView2.audioBecomingNoisy", 6);
                playerContainerView2.R.show();
                return Unit.a;
            case 3:
                return PlayerContainerView2.s(playerContainerView2);
            case 4:
                if (playerContainerView2.R.isPlaying() && !playerContainerView2.c) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                go4 go4Var2 = playerContainerView2.N;
                if ((go4Var2 != null && go4Var2.l.z) || ((view = playerContainerView2.imaPlayLayout) != null && view.getVisibility() == 0)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 6:
                int i6 = PlayerContainerView2.m0;
                playerContainerView2.d1(playerContainerView2.getMViewModel().y);
                return Unit.a;
            case 7:
                int i7 = PlayerContainerView2.m0;
                playerContainerView2.i0(true);
                return Unit.a;
            case 8:
                int i8 = PlayerContainerView2.m0;
                playerContainerView2.d1(true);
                return Unit.a;
            case 9:
                int i9 = PlayerContainerView2.m0;
                PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                if (playletEntity != null) {
                    playletEntity.setRefreshPayWallChapterId(null);
                }
                return Unit.a;
            default:
                return Integer.valueOf(playerContainerView2.getMCurrentPosition());
        }
    }
}
