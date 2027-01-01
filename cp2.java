package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class cp2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverContentFragment b;

    public /* synthetic */ cp2(DiscoverContentFragment discoverContentFragment, int i2) {
        this.a = i2;
        this.b = discoverContentFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        DiscoverContentFragment discoverContentFragment = this.b;
        switch (i2) {
            case 0:
                Context contextRequireContext = discoverContentFragment.requireContext();
                contextRequireContext.getClass();
                return new xw5(contextRequireContext);
            default:
                discoverContentFragment.K(RefreshScene.OTHER);
                return Unit.a;
        }
    }
}
