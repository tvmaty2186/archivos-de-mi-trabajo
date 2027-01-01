package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ds2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverSecondChannelFragment b;

    public /* synthetic */ ds2(DiscoverSecondChannelFragment discoverSecondChannelFragment, int i2) {
        this.a = i2;
        this.b = discoverSecondChannelFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        DiscoverSecondChannelFragment discoverSecondChannelFragment = this.b;
        switch (i2) {
            case 0:
                View viewA = discoverSecondChannelFragment.A();
                if (viewA != null) {
                    viewA.setBackgroundColor(Color.argb(255, 0, 0, 0));
                }
                return Unit.a;
            case 1:
                View viewA2 = discoverSecondChannelFragment.A();
                if (viewA2 != null) {
                    viewA2.setBackgroundColor(Color.argb(0, 0, 0, 0));
                }
                return Unit.a;
            case 2:
                View viewA3 = discoverSecondChannelFragment.A();
                if (viewA3 != null) {
                    viewA3.setBackgroundColor(Color.argb(255, 0, 0, 0));
                }
                return Unit.a;
            case 3:
                Fragment fragmentRequireParentFragment = discoverSecondChannelFragment.requireParentFragment();
                fragmentRequireParentFragment.getClass();
                return fragmentRequireParentFragment;
            default:
                Context contextRequireContext = discoverSecondChannelFragment.requireContext();
                contextRequireContext.getClass();
                return new xw5(contextRequireContext);
        }
    }
}
