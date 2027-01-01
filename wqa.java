package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesBookFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wqa extends q2b {
    @Override // defpackage.q14
    public final Fragment c(int i2) {
        UgcSelectSeriesBookFragment ugcSelectSeriesBookFragment = new UgcSelectSeriesBookFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("arg_tab_type", i2);
        ugcSelectSeriesBookFragment.setArguments(bundle);
        return ugcSelectSeriesBookFragment;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return 2;
    }
}
