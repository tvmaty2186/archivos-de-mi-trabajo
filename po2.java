package defpackage;

import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.database.HistoryRepository;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2$observe$lambda$9$$inlined$withOnResumed$1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class po2 implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverCategoryFragmentV2 b;

    public /* synthetic */ po2(DiscoverCategoryFragmentV2 discoverCategoryFragmentV2, int i2) {
        this.a = i2;
        this.b = discoverCategoryFragmentV2;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        int i2 = this.a;
        DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                if (discoverCategoryFragmentV2.isAdded() && discoverCategoryFragmentV2.getLifecycle().b() != Lifecycle$State.RESUMED) {
                    discoverCategoryFragmentV2.L(str, true);
                    break;
                }
                break;
            case 1:
                String str2 = (String) obj;
                if (discoverCategoryFragmentV2.isAdded() && discoverCategoryFragmentV2.getLifecycle().b() != Lifecycle$State.RESUMED) {
                    discoverCategoryFragmentV2.L(str2, false);
                    break;
                }
                break;
            case 2:
                String str3 = (String) obj;
                CollectRepository.INSTANCE.getInstance().delCollectData(str3);
                HistoryRepository.INSTANCE.getInstance().delete(str3);
                ki1.C(b.a(discoverCategoryFragmentV2), null, null, new DiscoverCategoryFragmentV2$observe$lambda$9$$inlined$withOnResumed$1(discoverCategoryFragmentV2, null, discoverCategoryFragmentV2), 3);
                break;
            default:
                if (((qs7) obj).e && !((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) discoverCategoryFragmentV2.l()).f2035i.isEmpty()) {
                    ((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b) discoverCategoryFragmentV2.l()).H = true;
                    break;
                }
                break;
        }
    }
}
