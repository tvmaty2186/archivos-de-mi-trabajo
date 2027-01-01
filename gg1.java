package defpackage;

import androidx.recyclerview.widget.ComicLayoutManager;
import com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment;
import com.crazymaple.reelshort.comic.view.refresh.ComicFootRefreshView;
import com.crazymaple.reelshort.comic.view.refresh.ComicHeadRefreshView;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gg1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ComicReadFragment b;

    public /* synthetic */ gg1(ComicReadFragment comicReadFragment, int i2) {
        this.a = i2;
        this.b = comicReadFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        boolean z = true;
        int i3 = 0;
        ComicReadFragment comicReadFragment = this.b;
        switch (i2) {
            case 0:
                ComicHeadRefreshView comicHeadRefreshView = comicReadFragment.f801i;
                if (comicHeadRefreshView != null) {
                    comicHeadRefreshView.j();
                }
                return Unit.a;
            case 1:
                ComicFootRefreshView comicFootRefreshView = comicReadFragment.j;
                if (comicFootRefreshView != null) {
                    comicFootRefreshView.j();
                }
                return Unit.a;
            case 2:
                comicReadFragment.getContext();
                return new ComicLayoutManager();
            case 3:
                ds5 viewLifecycleOwner = comicReadFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                return new zf1(viewLifecycleOwner, comicReadFragment.z(), true);
            case 4:
                return new fg1(comicReadFragment, i3);
            default:
                RefreshState state = ((fz3) comicReadFragment.k()).r.getState();
                state.getClass();
                if (!state.isFinishing && state != RefreshState.Refreshing && state != RefreshState.Loading) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
