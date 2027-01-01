package defpackage;

import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.actor.ActorSeriesFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ub implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ActorSeriesFragment b;

    public /* synthetic */ ub(ActorSeriesFragment actorSeriesFragment, int i2) {
        this.a = i2;
        this.b = actorSeriesFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        ActorSeriesFragment actorSeriesFragment = this.b;
        switch (i2) {
            case 0:
                Fragment fragmentRequireParentFragment = actorSeriesFragment.requireParentFragment();
                fragmentRequireParentFragment.getClass();
                return fragmentRequireParentFragment;
            default:
                actorSeriesFragment.w().j(actorSeriesFragment.j);
                return Unit.a;
        }
    }
}
