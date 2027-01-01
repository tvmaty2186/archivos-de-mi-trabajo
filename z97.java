package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.crazymaple.reelshort.novel.read.fragment.NovelReadFragment;
import com.crazymaple.reelshort.novel.widget.refresh.NovelFootRefreshView;
import com.crazymaple.reelshort.novel.widget.refresh.NovelHeadRefreshView;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z97 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelReadFragment b;

    public /* synthetic */ z97(NovelReadFragment novelReadFragment, int i2) {
        this.a = i2;
        this.b = novelReadFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        boolean z = true;
        int i3 = 0;
        NovelReadFragment novelReadFragment = this.b;
        switch (i2) {
            case 0:
                return new LinearLayoutManager(novelReadFragment.getContext(), 1, false);
            case 1:
                NovelHeadRefreshView novelHeadRefreshView = novelReadFragment.j;
                if (novelHeadRefreshView != null) {
                    novelHeadRefreshView.j();
                }
                return Unit.a;
            case 2:
                ds5 viewLifecycleOwner = novelReadFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                return new y97(viewLifecycleOwner, novelReadFragment.y(), true);
            case 3:
                NovelFootRefreshView novelFootRefreshView = novelReadFragment.k;
                if (novelFootRefreshView != null) {
                    novelFootRefreshView.j();
                }
                return Unit.a;
            case 4:
                return new ca7(novelReadFragment, i3);
            default:
                RefreshState state = ((f14) novelReadFragment.k()).r.getState();
                state.getClass();
                if (!state.isFinishing && state != RefreshState.Refreshing && state != RefreshState.Loading) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
