package defpackage;

import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class no2 implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverCategoryFragment b;

    public /* synthetic */ no2(DiscoverCategoryFragment discoverCategoryFragment, int i2) {
        this.a = i2;
        this.b = discoverCategoryFragment;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        int i2 = this.a;
        DiscoverCategoryFragment discoverCategoryFragment = this.b;
        switch (i2) {
            case 0:
                if (((qs7) obj).e && !((a) discoverCategoryFragment.l()).f2035i.isEmpty()) {
                    ((a) discoverCategoryFragment.l()).F = true;
                    break;
                }
                break;
            case 1:
                String str = (String) obj;
                if (discoverCategoryFragment.isAdded() && discoverCategoryFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                    discoverCategoryFragment.I(str, true);
                    break;
                }
                break;
            default:
                String str2 = (String) obj;
                if (discoverCategoryFragment.isAdded() && discoverCategoryFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                    discoverCategoryFragment.I(str2, false);
                    break;
                }
                break;
        }
    }
}
