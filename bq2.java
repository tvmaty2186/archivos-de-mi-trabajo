package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bq2 extends q2b {
    public final List r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq2(Fragment fragment, List list) {
        super(fragment);
        list.getClass();
        this.r = list;
    }

    @Override // defpackage.q14
    public final Fragment c(int i2) {
        try {
            HallChannelDetail hallChannelDetail = (HallChannelDetail) CollectionsKt.R(i2, this.r);
            int tab_id = hallChannelDetail != null ? hallChannelDetail.getTab_id() : 0;
            DiscoverSecondChannelFragment discoverSecondChannelFragment = new DiscoverSecondChannelFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("hall_first_channel_id", tab_id);
            bundle.putInt("hall_channel_position", i2);
            discoverSecondChannelFragment.setArguments(bundle);
            return discoverSecondChannelFragment;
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
