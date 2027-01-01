package com.newleaf.app.android.victor.hall.discover.newhall;

import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.a04;
import defpackage.ds5;
import defpackage.ki1;
import defpackage.uz3;
import defpackage.vz3;
import defpackage.xz3;
import defpackage.yt9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseDiscoverFragment b;

    public /* synthetic */ a(BaseDiscoverFragment baseDiscoverFragment, int i2) {
        this.a = i2;
        this.b = baseDiscoverFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        BaseDiscoverFragment baseDiscoverFragment = this.b;
        switch (i2) {
            case 0:
                DiscoverCategoryFragment discoverCategoryFragment = (DiscoverCategoryFragment) baseDiscoverFragment;
                Boolean bool = (Boolean) obj;
                SmartRefreshLayout smartRefreshLayout = ((vz3) discoverCategoryFragment.k()).u;
                bool.getClass();
                smartRefreshLayout.A(bool.booleanValue());
                yt9 yt9Var = discoverCategoryFragment.k;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                discoverCategoryFragment.k = ki1.C(androidx.lifecycle.b.a(discoverCategoryFragment), null, null, new DiscoverCategoryFragment$observe$5$1(discoverCategoryFragment, null), 3);
                break;
            case 1:
                DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = (DiscoverCategoryFragmentV2) baseDiscoverFragment;
                Boolean bool2 = (Boolean) obj;
                SmartRefreshLayout smartRefreshLayout2 = ((uz3) discoverCategoryFragmentV2.O().k()).s;
                smartRefreshLayout2.getClass();
                bool2.getClass();
                smartRefreshLayout2.A(bool2.booleanValue());
                yt9 yt9Var2 = discoverCategoryFragmentV2.k;
                if (yt9Var2 != null) {
                    yt9Var2.h(null);
                }
                ds5 viewLifecycleOwner = discoverCategoryFragmentV2.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                discoverCategoryFragmentV2.k = ki1.C(androidx.lifecycle.b.a(viewLifecycleOwner), null, null, new DiscoverCategoryFragmentV2$observe$7$1(discoverCategoryFragmentV2, null), 3);
                break;
            case 2:
                DiscoverContentFragment discoverContentFragment = (DiscoverContentFragment) baseDiscoverFragment;
                Boolean bool3 = (Boolean) obj;
                SmartRefreshLayout smartRefreshLayout3 = ((xz3) discoverContentFragment.k()).t;
                bool3.getClass();
                smartRefreshLayout3.A(bool3.booleanValue());
                yt9 yt9Var3 = discoverContentFragment.k;
                if (yt9Var3 != null) {
                    yt9Var3.h(null);
                }
                discoverContentFragment.k = ki1.C(androidx.lifecycle.b.a(discoverContentFragment), null, null, new DiscoverContentFragment$observe$3$1(discoverContentFragment, null), 3);
                break;
            default:
                DiscoverSeriesCombineFragment discoverSeriesCombineFragment = (DiscoverSeriesCombineFragment) baseDiscoverFragment;
                Boolean bool4 = (Boolean) obj;
                SmartRefreshLayout smartRefreshLayout4 = ((a04) discoverSeriesCombineFragment.k()).t;
                bool4.getClass();
                smartRefreshLayout4.A(bool4.booleanValue());
                yt9 yt9Var4 = discoverSeriesCombineFragment.k;
                if (yt9Var4 != null) {
                    yt9Var4.h(null);
                }
                discoverSeriesCombineFragment.k = ki1.C(androidx.lifecycle.b.a(discoverSeriesCombineFragment), null, null, new DiscoverSeriesCombineFragment$observe$2$1(discoverSeriesCombineFragment, null), 3);
                break;
        }
        return Unit.a;
    }
}
