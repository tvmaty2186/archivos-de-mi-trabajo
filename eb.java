package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.actor.ActorSeriesFragment;
import com.newleaf.app.android.victor.hall.bean.RankingPageFilterTag;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class eb extends q14 {
    public final /* synthetic */ int r;
    public final List s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb(Fragment fragment, List list) {
        super(fragment);
        this.r = 0;
        list.getClass();
        this.s = list;
    }

    @Override // defpackage.q14
    public final Fragment c(int i2) {
        int i3 = this.r;
        List list = this.s;
        switch (i3) {
            case 0:
                ActorSeriesFragment actorSeriesFragment = new ActorSeriesFragment();
                Bundle bundle = new Bundle();
                bundle.putString("channel_tag", (String) list.get(i2));
                actorSeriesFragment.setArguments(bundle);
                return actorSeriesFragment;
            case 1:
                FilterRankingBookFragment filterRankingBookFragment = new FilterRankingBookFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("ranking_rule", ((RankingPageFilterTag) list.get(i2)).getRankingRule());
                bundle2.putInt("ranking_period", ((RankingPageFilterTag) list.get(i2)).getType());
                bundle2.putString("ranking_tab_name", ((RankingPageFilterTag) list.get(i2)).getName());
                filterRankingBookFragment.setArguments(bundle2);
                return filterRankingBookFragment;
            default:
                SeriesSecondaryListFragment seriesSecondaryListFragment = new SeriesSecondaryListFragment();
                Bundle bundle3 = new Bundle();
                bundle3.putInt("extra_sort_type", ((ie9) list.get(i2)).a);
                seriesSecondaryListFragment.setArguments(bundle3);
                return seriesSecondaryListFragment;
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        switch (this.r) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.s.size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eb(FragmentActivity fragmentActivity, List list, int i2) {
        super(fragmentActivity);
        this.r = i2;
        this.s = list;
    }
}
