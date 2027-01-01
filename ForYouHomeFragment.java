package com.newleaf.app.android.victor.hall.foryou.fragment;

import androidx.fragment.app.w;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import defpackage.nt2;
import defpackage.rz3;
import defpackage.x57;
import defpackage.xxa;
import defpackage.y02;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/foryou/fragment/ForYouHomeFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lrz3;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ForYouHomeFragment extends BaseVMFragment<rz3, x57> {
    public final Lazy g;

    public ForYouHomeFragment() {
        super(true);
        this.g = kotlin.a.b(new nt2(28));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_foryou_home;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        w childFragmentManager = getChildFragmentManager();
        androidx.fragment.app.a aVarG = y02.g(childFragmentManager, childFragmentManager);
        aVarG.d(((rz3) k()).q.getId(), (ForYouChannelFragment) this.g.getValue(), "ForYouChannelFragment");
        aVarG.f(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        return xxa.a.r0();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
    }
}
