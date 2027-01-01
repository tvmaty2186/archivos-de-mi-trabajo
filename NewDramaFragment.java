package com.newleaf.app.android.victor.profile.message.newdrama;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.profile.message.common.BaseMessageFragment;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.u04;
import defpackage.z17;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/profile/message/newdrama/NewDramaFragment;", "Lcom/newleaf/app/android/victor/profile/message/common/BaseMessageFragment;", "Lz17;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewDramaFragment extends BaseMessageFragment<z17> {
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return z17.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        return true;
    }

    @Override // com.newleaf.app.android.victor.profile.message.common.BaseMessageFragment
    public final LoadFailView w() {
        LoadFailView loadFailView = ((u04) k()).q;
        loadFailView.getClass();
        return loadFailView;
    }

    @Override // com.newleaf.app.android.victor.profile.message.common.BaseMessageFragment
    public final RecyclerViewAtViewPager2 x() {
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((u04) k()).r;
        recyclerViewAtViewPager2.getClass();
        return recyclerViewAtViewPager2;
    }

    @Override // com.newleaf.app.android.victor.profile.message.common.BaseMessageFragment
    public final SmartRefreshLayout y() {
        SmartRefreshLayout smartRefreshLayout = ((u04) k()).s;
        smartRefreshLayout.getClass();
        return smartRefreshLayout;
    }
}
