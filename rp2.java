package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.hall.bean.RankingPageFilterTag;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rp2 extends q2b {
    public final List r;

    public rp2(Fragment fragment, List list) {
        super(fragment);
        this.r = list;
    }

    @Override // defpackage.q14
    public final Fragment c(int i2) {
        DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment = new DiscoverFilterRankingBookFragment();
        Bundle bundle = new Bundle();
        List list = this.r;
        bundle.putInt("ranking_period", ((RankingPageFilterTag) list.get(i2)).getType());
        bundle.putString("ranking_tab_name", ((RankingPageFilterTag) list.get(i2)).getName());
        discoverFilterRankingBookFragment.setArguments(bundle);
        return discoverFilterRankingBookFragment;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.r.size();
    }
}
