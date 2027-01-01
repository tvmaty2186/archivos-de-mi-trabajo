package defpackage;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.crazymaple.reelshort.novel.read.fragment.NovelReadFragment;
import com.newleaf.app.android.victor.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ba7 implements ve7, ne7 {
    public final /* synthetic */ NovelReadFragment a;

    public /* synthetic */ ba7(NovelReadFragment novelReadFragment) {
        this.a = novelReadFragment;
    }

    @Override // defpackage.ve7
    public void a(fr8 fr8Var) {
        NovelReadFragment novelReadFragment = this.a;
        int i2 = 1;
        if (!novelReadFragment.y().X().isEmpty() && novelReadFragment.w().findFirstVisibleItemPosition() == 0) {
            BookChapterEntity bookChapterEntityK = novelReadFragment.y().k();
            String prev_chapter_id = bookChapterEntityK != null ? bookChapterEntityK.getPrev_chapter_id() : null;
            if (prev_chapter_id == null || prev_chapter_id.length() == 0) {
                ((SmartRefreshLayout) fr8Var).t(0, true, Boolean.FALSE);
                return;
            }
        }
        novelReadFragment.y().c0(false, new z97(novelReadFragment, i2), new aa7(novelReadFragment, 5), new hg1(fr8Var, 4), new hg1(fr8Var, 5));
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        NovelReadFragment novelReadFragment = this.a;
        if (!novelReadFragment.y().X().isEmpty() && novelReadFragment.w().findLastVisibleItemPosition() == cd1.h(novelReadFragment.y().X())) {
            BookChapterEntity bookChapterEntityK = novelReadFragment.y().k();
            String next_chapter_id = bookChapterEntityK != null ? bookChapterEntityK.getNext_chapter_id() : null;
            if (next_chapter_id == null || next_chapter_id.length() == 0) {
                BookChapterEntity bookChapterEntityK2 = novelReadFragment.y().k();
                if (bookChapterEntityK2 != null && bookChapterEntityK2.isReadEnable()) {
                    c cVarY = novelReadFragment.y();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - cVarY.P >= 3000) {
                        cVarY.P = jCurrentTimeMillis;
                        rea.g(R.string.complete_read_in_last_chapter);
                    }
                }
                ((SmartRefreshLayout) fr8Var).p(0);
                return;
            }
        }
        novelReadFragment.y().c0(true, new z97(novelReadFragment, 3), new aa7(novelReadFragment, 6), new hg1(fr8Var, 6), new hg1(fr8Var, 7));
    }
}
