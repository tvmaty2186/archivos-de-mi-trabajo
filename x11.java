package defpackage;

import androidx.recyclerview.widget.GridLayoutManager;
import com.newleaf.app.android.victor.hall.category.CategoryFilterFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryBookListFragmentV2;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.hall.seeall.a;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x11 extends x3 {
    public final /* synthetic */ int c;
    public final /* synthetic */ GridLayoutManager d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x11(Object obj, GridLayoutManager gridLayoutManager, int i2) {
        super(5, false);
        this.c = i2;
        this.e = obj;
        this.d = gridLayoutManager;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        int i3 = this.c;
        GridLayoutManager gridLayoutManager = this.d;
        Object obj = this.e;
        switch (i3) {
            case 0:
                if (CollectionsKt.R(i2, ((CategoryFilterFragment) obj).v().q) instanceof ff4) {
                    return 1;
                }
                return gridLayoutManager.b;
            case 1:
                if (CollectionsKt.R(i2, ((DiscoverCategoryBookListFragmentV2) obj).v().f2035i) instanceof ff4) {
                    return 1;
                }
                return gridLayoutManager.b;
            default:
                int i4 = SeeAllActivity.M;
                if (((a) ((SeeAllActivity) obj).D()).f2065i.get(i2) instanceof o57) {
                    return gridLayoutManager.b;
                }
                return 1;
        }
    }
}
