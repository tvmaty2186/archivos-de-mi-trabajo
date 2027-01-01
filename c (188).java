package com.newleaf.app.android.victor.hall.discover.newhall;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import defpackage.ds5;
import defpackage.ki1;
import defpackage.op8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements op8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ RecyclerView b;
    public final /* synthetic */ kotlinx.coroutines.channels.a c;
    public final /* synthetic */ BaseDiscoverFragment d;

    public /* synthetic */ c(RecyclerViewAtViewPager2 recyclerViewAtViewPager2, BaseDiscoverFragment baseDiscoverFragment, kotlinx.coroutines.channels.a aVar, int i2) {
        this.a = i2;
        this.b = recyclerViewAtViewPager2;
        this.d = baseDiscoverFragment;
        this.c = aVar;
    }

    @Override // defpackage.op8
    public final void b(View view) {
        int i2 = this.a;
        view.getClass();
    }

    @Override // defpackage.op8
    public final void d(View view) {
        int i2 = this.a;
        RecyclerView recyclerView = this.b;
        kotlinx.coroutines.channels.a aVar = this.c;
        BaseDiscoverFragment baseDiscoverFragment = this.d;
        view.getClass();
        switch (i2) {
            case 0:
                DiscoverCategoryFragment discoverCategoryFragment = (DiscoverCategoryFragment) baseDiscoverFragment;
                ki1.C(androidx.lifecycle.b.a(discoverCategoryFragment), null, null, new DiscoverCategoryFragment$setNeedScrollCallbackFunction$1$1$1(discoverCategoryFragment, aVar, null), 3);
                recyclerView.removeOnChildAttachStateChangeListener(this);
                break;
            case 1:
                DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = (DiscoverCategoryFragmentV2) baseDiscoverFragment;
                ds5 viewLifecycleOwner = discoverCategoryFragmentV2.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                ki1.C(androidx.lifecycle.b.a(viewLifecycleOwner), null, null, new DiscoverCategoryFragmentV2$setNeedScrollCallbackFunction$1$1$1(discoverCategoryFragmentV2, aVar, null), 3);
                recyclerView.removeOnChildAttachStateChangeListener(this);
                break;
            case 2:
                DiscoverContentFragment discoverContentFragment = (DiscoverContentFragment) baseDiscoverFragment;
                ki1.C(androidx.lifecycle.b.a(discoverContentFragment), null, null, new DiscoverContentFragment$setNeedScrollCallbackFunction$1$1$1(discoverContentFragment, aVar, null), 3);
                recyclerView.removeOnChildAttachStateChangeListener(this);
                break;
            default:
                DiscoverSeriesCombineFragment discoverSeriesCombineFragment = (DiscoverSeriesCombineFragment) baseDiscoverFragment;
                ki1.C(androidx.lifecycle.b.a(discoverSeriesCombineFragment), null, null, new DiscoverSeriesCombineFragment$setNeedScrollCallbackFunction$1$1$1(discoverSeriesCombineFragment, aVar, null), 3);
                recyclerView.removeOnChildAttachStateChangeListener(this);
                break;
        }
    }
}
