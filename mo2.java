package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class mo2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverCategoryFragment b;

    public /* synthetic */ mo2(DiscoverCategoryFragment discoverCategoryFragment, int i2) {
        this.a = i2;
        this.b = discoverCategoryFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        DiscoverCategoryFragment discoverCategoryFragment = this.b;
        switch (i2) {
            case 0:
                DiscoverCategoryFragment.L(discoverCategoryFragment, null, 1);
                return Unit.a;
            default:
                Context contextRequireContext = discoverCategoryFragment.requireContext();
                contextRequireContext.getClass();
                return new xw5(contextRequireContext);
        }
    }
}
