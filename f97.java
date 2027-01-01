package defpackage;

import com.crazymaple.reelshort.novel.bookdetails.NovelBookDetailFragment;
import com.crazymaple.reelshort.novel.bookdetails.viewmodel.a;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class f97 extends x3 {
    public final /* synthetic */ NovelBookDetailFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f97(NovelBookDetailFragment novelBookDetailFragment) {
        super(5, false);
        this.c = novelBookDetailFragment;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        NovelBookDetailFragment novelBookDetailFragment = this.c;
        if (((a) novelBookDetailFragment.l()).V.isEmpty() || !(CollectionsKt.R(i2, ((a) novelBookDetailFragment.l()).V) instanceof g97)) {
            return 1;
        }
        return novelBookDetailFragment.g;
    }
}
