package com.newleaf.app.android.victor.hall.discover.newhall;

import defpackage.ds5;
import defpackage.jc7;
import defpackage.ki1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseDiscoverFragment b;

    public /* synthetic */ b(BaseDiscoverFragment baseDiscoverFragment, int i2) {
        this.a = i2;
        this.b = baseDiscoverFragment;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        int i2 = this.a;
        BaseDiscoverFragment baseDiscoverFragment = this.b;
        switch (i2) {
            case 0:
                DiscoverCategoryFragment discoverCategoryFragment = (DiscoverCategoryFragment) baseDiscoverFragment;
                ds5 viewLifecycleOwner = discoverCategoryFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                ki1.C(androidx.lifecycle.b.a(viewLifecycleOwner), null, null, new DiscoverCategoryFragment$observe$8$1(discoverCategoryFragment, (String) obj, null), 3);
                break;
            case 1:
                DiscoverContentFragment discoverContentFragment = (DiscoverContentFragment) baseDiscoverFragment;
                ds5 viewLifecycleOwner2 = discoverContentFragment.getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                ki1.C(androidx.lifecycle.b.a(viewLifecycleOwner2), null, null, new DiscoverContentFragment$observe$13$1(discoverContentFragment, (String) obj, null), 3);
                break;
            case 2:
                DiscoverFilterRankingFragment discoverFilterRankingFragment = (DiscoverFilterRankingFragment) baseDiscoverFragment;
                ds5 viewLifecycleOwner3 = discoverFilterRankingFragment.getViewLifecycleOwner();
                viewLifecycleOwner3.getClass();
                ki1.C(androidx.lifecycle.b.a(viewLifecycleOwner3), null, null, new DiscoverFilterRankingFragment$observe$4$1(discoverFilterRankingFragment, (String) obj, null), 3);
                break;
            default:
                DiscoverSeriesCombineFragment discoverSeriesCombineFragment = (DiscoverSeriesCombineFragment) baseDiscoverFragment;
                ds5 viewLifecycleOwner4 = discoverSeriesCombineFragment.getViewLifecycleOwner();
                viewLifecycleOwner4.getClass();
                ki1.C(androidx.lifecycle.b.a(viewLifecycleOwner4), null, null, new DiscoverSeriesCombineFragment$observe$6$1(discoverSeriesCombineFragment, (String) obj, null), 3);
                break;
        }
    }
}
