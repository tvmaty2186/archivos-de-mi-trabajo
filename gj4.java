package defpackage;

import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gj4 extends x3 {
    public final /* synthetic */ HistoryNewFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj4(HistoryNewFragment historyNewFragment) {
        super(5, false);
        this.c = historyNewFragment;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        HistoryNewFragment historyNewFragment = this.c;
        if (((a) historyNewFragment.l()).g.isEmpty() || !(CollectionsKt.R(i2, ((a) historyNewFragment.l()).g) instanceof o57)) {
            return 1;
        }
        return historyNewFragment.k;
    }
}
