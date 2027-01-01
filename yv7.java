package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.dialog.a;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yv7 implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerContainerView2 b;

    public /* synthetic */ yv7(PlayerContainerView2 playerContainerView2, int i2) {
        this.a = i2;
        this.b = playerContainerView2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String chapter_id;
        oq8 oq8Var;
        String chapter_id2;
        String book_id;
        String chapter_id3;
        String book_id2;
        h hVar;
        int i2 = this.a;
        String str = "";
        PlayerContainerView2 playerContainerView2 = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                int i3 = PlayerContainerView2.m0;
                playerContainerView2.getMViewModel().q1 = false;
                if (iIntValue != 1 || zBooleanValue) {
                    h mViewModel = playerContainerView2.getMViewModel();
                    EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                    if (episodeEntity != null && (chapter_id = episodeEntity.getChapter_id()) != null) {
                        str = chapter_id;
                    }
                    Integer num = (Integer) playerContainerView2.getMViewModel().x.getValue();
                    h.i0(mViewModel, null, str, 1, num != null ? num.intValue() : 0, null, 433);
                }
                break;
            default:
                Integer num2 = (Integer) obj;
                Integer num3 = (Integer) obj2;
                int i4 = PlayerContainerView2.m0;
                EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                if (episodeEntity2 != null) {
                    episodeEntity2.setHdExperienceStatus(2);
                }
                rv.S("PlayCommon", "showHdExperienceLayout su result " + num3 + " " + num2);
                if (num3 != null && num3.intValue() == 0) {
                    if (playerContainerView2.getMViewModel().e1 == 0) {
                        a aVar = playerContainerView2.f2248i;
                        if (aVar != null && (hVar = aVar.b) != null && !hVar.b0()) {
                            oq7 oq7Var = hVar.w1;
                            AtomicBoolean atomicBoolean = oq7.o;
                            if (!oq7Var.e(null)) {
                                aVar.f();
                                aVar.n = 1;
                                EpisodeEntity episodeEntity3 = hVar.F;
                                if ((episodeEntity3 != null ? episodeEntity3.getLottery_prop() : null) == null) {
                                    Context context = aVar.a;
                                    context.getClass();
                                    String strO = ji1.o(R.string.hd_switch_begin);
                                    strO.getClass();
                                    aVar.k = kl4.w((AppCompatActivity) context, strO, 1, false, new ev7(aVar, 11), new fv7(aVar, 7), null, 200);
                                }
                            }
                        }
                        c cVar = lt8.a;
                        EpisodeEntity episodeEntity4 = playerContainerView2.getMViewModel().F;
                        String str2 = (episodeEntity4 == null || (book_id2 = episodeEntity4.getBook_id()) == null) ? "" : book_id2;
                        EpisodeEntity episodeEntity5 = playerContainerView2.getMViewModel().F;
                        String str3 = (episodeEntity5 == null || (chapter_id3 = episodeEntity5.getChapter_id()) == null) ? "" : chapter_id3;
                        EpisodeEntity episodeEntity6 = playerContainerView2.getMViewModel().F;
                        cVar.C0("count_down", "", str2, episodeEntity6 != null ? episodeEntity6.getSerial_number() : 0, str3, playerContainerView2.getReportVideoRealQuality(), playerContainerView2.getMViewModel().R0);
                    }
                    if ((playerContainerView2.getMViewModel().e1 == 0 || !playerContainerView2.getMViewModel().h1) && ((oq8Var = playerContainerView2.T) == null || oq8Var.k != 1080)) {
                        playerContainerView2.I = 4;
                        playerContainerView2.h1(1080);
                    }
                    playerContainerView2.getMViewModel().e1 = 1;
                    g gVar = g.a;
                    g.q0(playerContainerView2.getMViewModel().e1);
                    if (num2 != null && num2.intValue() == 1) {
                        h mViewModel2 = playerContainerView2.getMViewModel();
                        EpisodeEntity episodeEntity7 = playerContainerView2.getMViewModel().F;
                        mViewModel2.i1 = episodeEntity7 != null ? episodeEntity7.getChapter_id() : null;
                        g.q0(2);
                        c cVar2 = lt8.a;
                        EpisodeEntity episodeEntity8 = playerContainerView2.getMViewModel().F;
                        String str4 = (episodeEntity8 == null || (book_id = episodeEntity8.getBook_id()) == null) ? "" : book_id;
                        EpisodeEntity episodeEntity9 = playerContainerView2.getMViewModel().F;
                        String str5 = (episodeEntity9 == null || (chapter_id2 = episodeEntity9.getChapter_id()) == null) ? "" : chapter_id2;
                        EpisodeEntity episodeEntity10 = playerContainerView2.getMViewModel().F;
                        cVar2.C0("trial_end", "", str4, episodeEntity10 != null ? episodeEntity10.getSerial_number() : 0, str5, playerContainerView2.getReportVideoRealQuality(), playerContainerView2.getMViewModel().R0);
                    }
                } else if (num3 != null && num3.intValue() == 6200202) {
                    playerContainerView2.f0();
                    a aVar2 = playerContainerView2.f2248i;
                    if (aVar2 != null) {
                        aVar2.l();
                    }
                } else if (num3 != null && num3.intValue() == 6200201) {
                    playerContainerView2.getMViewModel().e1 = 0;
                    g gVar2 = g.a;
                    g.q0(playerContainerView2.getMViewModel().e1);
                } else {
                    playerContainerView2.getMViewModel().e1 = 0;
                    g gVar3 = g.a;
                    g.q0(playerContainerView2.getMViewModel().e1);
                }
                break;
        }
        return Unit.a;
    }
}
