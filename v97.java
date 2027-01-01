package defpackage;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.dialog.ExitRecommendDialog;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.newleaf.app.android.victor.player.bean.RecommendBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import com.newleaf.app.android.victor.util.g;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class v97 extends vd7 {
    public final /* synthetic */ NovelControlPanelFragment d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v97(NovelControlPanelFragment novelControlPanelFragment) {
        super(true);
        this.d = novelControlPanelFragment;
    }

    @Override // defpackage.vd7
    public final void b() {
        NovelControlPanelFragment novelControlPanelFragment = this.d;
        BookChapterEntity bookChapterEntityK = novelControlPanelFragment.A().k();
        if (bookChapterEntityK == null) {
            bookChapterEntityK = novelControlPanelFragment.A().F;
        }
        RecommendBean recommendBean = novelControlPanelFragment.A().T;
        RecommendData exitRecommend = recommendBean != null ? recommendBean.getExitRecommend() : null;
        if (bookChapterEntityK != null) {
            List<RecommendBook> books = exitRecommend != null ? exitRecommend.getBooks() : null;
            if (books != null && !books.isEmpty()) {
                int trigger_times = exitRecommend.getTrigger_times();
                g gVar = g.a;
                if (trigger_times > 0) {
                    int iF = g.f();
                    Pair pairP = g.p();
                    if ((((Number) pairP.getFirst()).intValue() == iF ? ((Number) pairP.getSecond()).intValue() : 0) >= trigger_times) {
                        novelControlPanelFragment.C();
                        FragmentActivity activity = novelControlPanelFragment.getActivity();
                        if (activity != null) {
                            activity.finish();
                            return;
                        }
                        return;
                    }
                }
                ExitRecommendDialog exitRecommendDialog = novelControlPanelFragment.o;
                if (exitRecommendDialog == null || !exitRecommendDialog.d) {
                    String str = novelControlPanelFragment.A().l;
                    ExitRecommendDialog exitRecommendDialog2 = new ExitRecommendDialog();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("key_recommend_data", exitRecommend);
                    bundle.putString("key_referrer_story_id", bookChapterEntityK.getBook_id());
                    bundle.putString("key_referrer_chap_id", bookChapterEntityK.getChapter_id());
                    bundle.putInt("key_referrer_chap_order_id", bookChapterEntityK.getSequence());
                    bundle.putString("key_play_trace_id", str);
                    exitRecommendDialog2.setArguments(bundle);
                    exitRecommendDialog2.f811i = new q97(novelControlPanelFragment, 12);
                    exitRecommendDialog2.f810h = new fe(novelControlPanelFragment, 7);
                    novelControlPanelFragment.o = exitRecommendDialog2;
                    w parentFragmentManager = novelControlPanelFragment.getParentFragmentManager();
                    parentFragmentManager.getClass();
                    exitRecommendDialog2.x(parentFragmentManager);
                    return;
                }
                return;
            }
        }
        novelControlPanelFragment.C();
        FragmentActivity activity2 = novelControlPanelFragment.getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }
}
