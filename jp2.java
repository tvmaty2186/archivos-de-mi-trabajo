package defpackage;

import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class jp2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverFilterRankingBookFragment b;

    public /* synthetic */ jp2(DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment, int i2) {
        this.a = i2;
        this.b = discoverFilterRankingBookFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment = this.b;
        switch (i2) {
            case 0:
                Fragment fragmentRequireParentFragment = discoverFilterRankingBookFragment.requireParentFragment();
                fragmentRequireParentFragment.getClass();
                return fragmentRequireParentFragment;
            case 1:
                d.n((d) discoverFilterRankingBookFragment.l(), 3);
                return Unit.a;
            case 2:
                return Integer.valueOf(discoverFilterRankingBookFragment.w().g);
            default:
                LinkedHashMap linkedHashMap = discoverFilterRankingBookFragment.w().o;
                Integer numValueOf = Integer.valueOf(((d) discoverFilterRankingBookFragment.l()).x);
                Object lbVar = linkedHashMap.get(numValueOf);
                if (lbVar == null) {
                    lbVar = new lb();
                    linkedHashMap.put(numValueOf, lbVar);
                }
                return (lb) lbVar;
        }
    }
}
