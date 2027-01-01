package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverWebFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gs2 extends q2b {
    public final List r;
    public final /* synthetic */ DiscoverSecondChannelFragment s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs2(DiscoverSecondChannelFragment discoverSecondChannelFragment, Fragment fragment, List list) {
        super(fragment);
        list.getClass();
        this.s = discoverSecondChannelFragment;
        this.r = list;
    }

    @Override // defpackage.q14
    public final Fragment c(int i2) {
        try {
            HallChannelDetail hallChannelDetail = ((f) this.s.l()).j;
            int tab_id = hallChannelDetail != null ? hallChannelDetail.getTab_id() : 0;
            HallSecondChannelDetail hallSecondChannelDetail = (HallSecondChannelDetail) CollectionsKt.R(i2, this.r);
            if (hallSecondChannelDetail == null) {
                return new Fragment();
            }
            int tabCategory = hallSecondChannelDetail.getTabCategory();
            if (tabCategory == 1) {
                DiscoverWebFragment discoverWebFragment = new DiscoverWebFragment();
                Bundle bundle = new Bundle();
                bundle.putInt("hall_content_position", i2);
                bundle.putInt("hall_first_channel_id", tab_id);
                bundle.putSerializable("hall_second_channel_info", hallSecondChannelDetail);
                discoverWebFragment.setArguments(bundle);
                return discoverWebFragment;
            }
            if (tabCategory == 2) {
                DiscoverFilterRankingFragment discoverFilterRankingFragment = new DiscoverFilterRankingFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("hall_content_position", i2);
                bundle2.putInt("hall_first_channel_id", tab_id);
                bundle2.putSerializable("hall_second_channel_info", hallSecondChannelDetail);
                discoverFilterRankingFragment.setArguments(bundle2);
                return discoverFilterRankingFragment;
            }
            if (tabCategory == 3) {
                if (!xxa.a.R() || hallSecondChannelDetail.getIsFilterResultPage()) {
                    DiscoverCategoryFragment discoverCategoryFragment = new DiscoverCategoryFragment();
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt("hall_content_position", i2);
                    bundle3.putInt("hall_first_channel_id", tab_id);
                    bundle3.putSerializable("hall_second_channel_info", hallSecondChannelDetail);
                    discoverCategoryFragment.setArguments(bundle3);
                    return discoverCategoryFragment;
                }
                DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = new DiscoverCategoryFragmentV2();
                Bundle bundle4 = new Bundle();
                bundle4.putInt("hall_content_position", i2);
                bundle4.putInt("hall_first_channel_id", tab_id);
                bundle4.putSerializable("hall_second_channel_info", hallSecondChannelDetail);
                discoverCategoryFragmentV2.setArguments(bundle4);
                return discoverCategoryFragmentV2;
            }
            if (tabCategory == 4) {
                EpisodeVoteChannelFragment episodeVoteChannelFragment = new EpisodeVoteChannelFragment();
                Bundle bundle5 = new Bundle();
                bundle5.putInt("hall_content_position", i2);
                bundle5.putInt("hall_first_channel_id", tab_id);
                bundle5.putSerializable("hall_second_channel_info", hallSecondChannelDetail);
                Arguments arguments = new Arguments(false, null, null, 0, null, false, false, 0, 0, false, null, 0, 4095, null);
                arguments.setHall(true);
                arguments.setAppEntry("discover");
                Unit unit = Unit.a;
                bundle5.putParcelable("argument_extra", arguments);
                episodeVoteChannelFragment.setArguments(bundle5);
                return episodeVoteChannelFragment;
            }
            if (tabCategory != 5) {
                DiscoverContentFragment discoverContentFragment = new DiscoverContentFragment();
                Bundle bundle6 = new Bundle();
                bundle6.putInt("hall_content_position", i2);
                bundle6.putInt("hall_first_channel_id", tab_id);
                bundle6.putSerializable("hall_second_channel_info", hallSecondChannelDetail);
                discoverContentFragment.setArguments(bundle6);
                return discoverContentFragment;
            }
            DiscoverSeriesCombineFragment discoverSeriesCombineFragment = new DiscoverSeriesCombineFragment();
            Bundle bundle7 = new Bundle();
            bundle7.putInt("hall_content_position", i2);
            bundle7.putInt("hall_first_channel_id", tab_id);
            bundle7.putSerializable("hall_second_channel_info", hallSecondChannelDetail);
            discoverSeriesCombineFragment.setArguments(bundle7);
            return discoverSeriesCombineFragment;
        } catch (Exception e) {
            e.fillInStackTrace();
            return new Fragment();
        }
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.r.size();
    }
}
