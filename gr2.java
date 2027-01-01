package defpackage;

import androidx.recyclerview.widget.GridLayoutManager;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.h;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gr2 extends x3 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gr2(Object obj, int i2) {
        super(5, false);
        this.c = i2;
        this.d = obj;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        int i3 = this.c;
        Object obj = this.d;
        switch (i3) {
            case 0:
                return CollectionsKt.R(i2, ((ObservableListMultiTypeAdapter) obj).getItems()) instanceof s58 ? 2 : 1;
            default:
                SameTagDialog sameTagDialog = (SameTagDialog) obj;
                if (!(((h) sameTagDialog.p()).f2058i.get(i2) instanceof o57)) {
                    return 1;
                }
                GridLayoutManager gridLayoutManager = sameTagDialog.k;
                if (gridLayoutManager != null) {
                    return gridLayoutManager.b;
                }
                Intrinsics.h("layoutManager");
                throw null;
        }
    }
}
