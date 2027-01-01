package defpackage;

import android.view.View;
import androidx.recyclerview.widget.ComicLayoutManager;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.newleaf.app.android.victor.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dg1 implements ve7, ne7 {
    public final /* synthetic */ ComicReadFragment a;

    public /* synthetic */ dg1(ComicReadFragment comicReadFragment) {
        this.a = comicReadFragment;
    }

    @Override // defpackage.ve7
    public void a(fr8 fr8Var) {
        ComicReadFragment comicReadFragment = this.a;
        int i2 = 0;
        if (!comicReadFragment.z().Q().isEmpty() && comicReadFragment.x().findFirstVisibleItemPosition() == 0) {
            BookChapterEntity bookChapterEntityK = comicReadFragment.z().k();
            String prev_chapter_id = bookChapterEntityK != null ? bookChapterEntityK.getPrev_chapter_id() : null;
            if (prev_chapter_id == null || prev_chapter_id.length() == 0) {
                ((SmartRefreshLayout) fr8Var).t(0, true, Boolean.FALSE);
                return;
            }
        }
        comicReadFragment.z().a0(false, new gg1(comicReadFragment, i2), new eg1(comicReadFragment, 6), new hg1(fr8Var, 0), new hg1(fr8Var, 1));
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        ComicReadFragment comicReadFragment = this.a;
        int i2 = 1;
        if (!comicReadFragment.z().Q().isEmpty()) {
            ComicLayoutManager comicLayoutManagerX = comicReadFragment.x();
            View viewFindOneVisibleChild = comicLayoutManagerX.findOneVisibleChild(comicLayoutManagerX.getChildCount() - 1, -1, false, true);
            if ((viewFindOneVisibleChild != null ? comicLayoutManagerX.getPosition(viewFindOneVisibleChild) : -1) == cd1.h(comicReadFragment.z().Q())) {
                BookChapterEntity bookChapterEntityK = comicReadFragment.z().k();
                String next_chapter_id = bookChapterEntityK != null ? bookChapterEntityK.getNext_chapter_id() : null;
                if (next_chapter_id == null || next_chapter_id.length() == 0) {
                    BookChapterEntity bookChapterEntityK2 = comicReadFragment.z().k();
                    if (bookChapterEntityK2 != null && bookChapterEntityK2.isReadEnable()) {
                        c cVarZ = comicReadFragment.z();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - cVarZ.P >= 3000) {
                            cVarZ.P = jCurrentTimeMillis;
                            rea.g(R.string.complete_read_in_last_chapter);
                        }
                    }
                    ((SmartRefreshLayout) fr8Var).p(0);
                    return;
                }
            }
        }
        comicReadFragment.z().a0(true, new gg1(comicReadFragment, i2), new eg1(comicReadFragment, 7), new hg1(fr8Var, 2), new hg1(fr8Var, 3));
    }
}
