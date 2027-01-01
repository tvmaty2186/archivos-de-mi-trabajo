package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.fragment.NovelReadFragment;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class da7 extends rp8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelReadFragment b;

    public /* synthetic */ da7(NovelReadFragment novelReadFragment, int i2) {
        this.a = i2;
        this.b = novelReadFragment;
    }

    @Override // defpackage.rp8
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        BookChapterEntity bookChapterEntity;
        int i3;
        v layoutManager;
        View viewFindViewByPosition;
        int i4 = this.a;
        NovelReadFragment novelReadFragment = this.b;
        switch (i4) {
            case 0:
                int iFindFirstVisibleItemPosition = novelReadFragment.w().findFirstVisibleItemPosition();
                novelReadFragment.y().j0 = novelReadFragment.w().findLastVisibleItemPosition();
                if (iFindFirstVisibleItemPosition != -1 && novelReadFragment.y().X().size() > iFindFirstVisibleItemPosition) {
                    tf0 tf0Var = (tf0) novelReadFragment.y().X().get(iFindFirstVisibleItemPosition);
                    if (tf0Var instanceof fa7) {
                        fa7 fa7Var = (fa7) tf0Var;
                        bookChapterEntity = fa7Var.e;
                        i3 = fa7Var.f;
                    } else {
                        bookChapterEntity = tf0Var instanceof ka7 ? ((ka7) tf0Var).d : null;
                        i3 = 0;
                    }
                    if (bookChapterEntity != null) {
                        novelReadFragment.y().Y.setValue(new Pair(Boolean.FALSE, Integer.valueOf(i3)));
                        novelReadFragment.y().c0.setValue(new tg1(false, iFindFirstVisibleItemPosition, (i2 != 0 || (layoutManager = recyclerView.getLayoutManager()) == null || (viewFindViewByPosition = layoutManager.findViewByPosition(iFindFirstVisibleItemPosition)) == null) ? 0 : viewFindViewByPosition.getTop()));
                    }
                    break;
                }
                break;
            default:
                novelReadFragment.y().W.setValue(Boolean.FALSE);
                Object value = novelReadFragment.y().o().getValue();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.b(value, bool)) {
                    novelReadFragment.y().o().setValue(bool);
                }
                break;
        }
    }
}
