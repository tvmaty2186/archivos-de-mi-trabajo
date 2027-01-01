package defpackage;

import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.LandingPageActivity;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.LandingPageInfo;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qn5 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LandingPageActivity b;

    public /* synthetic */ qn5(LandingPageActivity landingPageActivity, int i2) {
        this.a = i2;
        this.b = landingPageActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        LandingPageActivity landingPageActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = LandingPageActivity.N;
                return new sn5(landingPageActivity);
            case 1:
                int i4 = LandingPageActivity.N;
                c cVar = lt8.a;
                LandingPageInfo landingPageInfo = landingPageActivity.F;
                cVar.k0(landingPageInfo != null ? Integer.valueOf(landingPageInfo.getEpisode_source()) : null, "close", "");
                landingPageActivity.finish();
                return Unit.a;
            default:
                LandingPageActivity landingPageActivity2 = this.b;
                int i5 = LandingPageActivity.N;
                try {
                    LandingPageInfo landingPageInfo2 = landingPageActivity2.F;
                    if (landingPageInfo2 != null) {
                        ArrayList<HallBookBean> list = landingPageInfo2.getList();
                        list.getClass();
                        String book_id = list.get(landingPageInfo2.getDefault_choose()).getBook_id();
                        ArrayList<HallBookBean> list2 = landingPageInfo2.getList();
                        list2.getClass();
                        int book_type = list2.get(landingPageInfo2.getDefault_choose()).getBook_type();
                        ArrayList<HallBookBean> list3 = landingPageInfo2.getList();
                        list3.getClass();
                        String chapter_id = list3.get(landingPageInfo2.getDefault_choose()).getChapter_id();
                        LandingPageInfo landingPageInfo3 = landingPageActivity2.F;
                        landingPageInfo3.getClass();
                        String strJ = ji1.j(-1, 10007, landingPageInfo3.getDefault_choose() + 1);
                        ArrayList<HallBookBean> list4 = landingPageInfo2.getList();
                        list4.getClass();
                        StartPlay start_play = list4.get(landingPageInfo2.getDefault_choose()).getStart_play();
                        ArrayList<HallBookBean> list5 = landingPageInfo2.getList();
                        list5.getClass();
                        a.f(landingPageActivity2, book_id, book_type, chapter_id, null, "landing_page", false, 10007, strJ, start_play, null, null, list5.get(landingPageInfo2.getDefault_choose()).getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852824);
                        c cVar2 = lt8.a;
                        ArrayList<HallBookBean> list6 = landingPageInfo2.getList();
                        list6.getClass();
                        String book_id2 = list6.get(landingPageInfo2.getDefault_choose()).getBook_id();
                        LandingPageInfo landingPageInfo4 = landingPageActivity2.F;
                        cVar2.k0(landingPageInfo4 != null ? Integer.valueOf(landingPageInfo4.getEpisode_source()) : null, "help_me_choose_click", book_id2);
                    }
                    landingPageActivity2.finish();
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
        }
    }
}
