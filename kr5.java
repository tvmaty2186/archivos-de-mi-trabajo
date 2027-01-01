package defpackage;

import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.bean.LibraryVipSubBean;
import com.newleaf.app.android.victor.library.fragment.LibraryFragment;
import com.newleaf.app.android.victor.library.viewmodel.b;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kr5 extends x3 {
    public final /* synthetic */ LibraryFragment c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr5(LibraryFragment libraryFragment) {
        super(5, false);
        this.c = libraryFragment;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        LibraryFragment libraryFragment = this.c;
        if (((b) libraryFragment.l()).f2118h.isEmpty()) {
            return 1;
        }
        Object objR = CollectionsKt.R(i2, ((b) libraryFragment.l()).f2118h);
        if (!(objR instanceof LibraryBookBean) && (objR instanceof LibraryVipSubBean)) {
            return libraryFragment.k;
        }
        return 1;
    }
}
