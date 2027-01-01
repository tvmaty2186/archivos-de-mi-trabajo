package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import com.newleaf.app.android.victor.player.report.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xe3 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExitRecommendV3Dialog b;

    public /* synthetic */ xe3(ExitRecommendV3Dialog exitRecommendV3Dialog, int i2) {
        this.a = i2;
        this.b = exitRecommendV3Dialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        lo8 lo8Var;
        String chapter_id;
        String book_id;
        String book_id2;
        int i2 = this.a;
        ExitRecommendV3Dialog exitRecommendV3Dialog = this.b;
        switch (i2) {
            case 0:
                RecommendBook recommendBook = exitRecommendV3Dialog.p;
                String str = (recommendBook == null || (book_id2 = recommendBook.getBook_id()) == null) ? "" : book_id2;
                BaseEpisodeEntity baseEpisodeEntity = exitRecommendV3Dialog.l;
                String str2 = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
                BaseEpisodeEntity baseEpisodeEntity2 = exitRecommendV3Dialog.l;
                String str3 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                BaseEpisodeEntity baseEpisodeEntity3 = exitRecommendV3Dialog.l;
                int serial_number = baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0;
                no8 no8Var = exitRecommendV3Dialog.q;
                int iA = no8Var != null ? no8Var.a(exitRecommendV3Dialog.r) : 0;
                String str4 = exitRecommendV3Dialog.m;
                RecommendBook recommendBook2 = exitRecommendV3Dialog.p;
                String report = recommendBook2 != null ? recommendBook2.getReport() : null;
                RecommendBook recommendBook3 = exitRecommendV3Dialog.p;
                a.b("exit", str, str2, str3, serial_number, iA, null, null, null, str4, report, recommendBook3 != null ? recommendBook3.getEarnRewardTag() : 0, 9088);
                if (exitRecommendV3Dialog.p != null && (lo8Var = exitRecommendV3Dialog.o) != null) {
                    lo8Var.n(false, false);
                }
                Function0 function0 = exitRecommendV3Dialog.j;
                if (function0 != null) {
                    function0.invoke();
                } else {
                    exitRecommendV3Dialog.dismissAllowingStateLoss();
                    FragmentActivity activity = exitRecommendV3Dialog.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
                break;
            case 1:
                exitRecommendV3Dialog.B("play_click");
                break;
            case 2:
                exitRecommendV3Dialog.B("complete_play");
                break;
            case 3:
                lo8 lo8Var2 = exitRecommendV3Dialog.o;
                if (lo8Var2 != null) {
                    wi wiVar = lo8Var2.f;
                    if (wiVar != null) {
                        wiVar.o();
                    }
                    RecommendBook recommendBookF = lo8Var2.f(lo8Var2.d);
                    if (recommendBookF != null) {
                        lo8Var2.k(recommendBookF, "pause_on");
                    }
                }
                break;
            default:
                exitRecommendV3Dialog.dismissAllowingStateLoss();
                break;
        }
        return Unit.a;
    }
}
