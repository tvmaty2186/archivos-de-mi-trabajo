package defpackage;

import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailFragment;
import com.crazymaple.reelshort.comic.bookdetails.viewmodel.a;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ye1 extends x3 {
    public final /* synthetic */ ComicBookDetailFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye1(ComicBookDetailFragment comicBookDetailFragment) {
        super(5, false);
        this.c = comicBookDetailFragment;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        ComicBookDetailFragment comicBookDetailFragment = this.c;
        if (((a) comicBookDetailFragment.l()).V.isEmpty() || !(CollectionsKt.R(i2, ((a) comicBookDetailFragment.l()).V) instanceof ze1)) {
            return 1;
        }
        return comicBookDetailFragment.g;
    }
}
