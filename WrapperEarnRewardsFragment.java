package com.newleaf.app.android.victor.rewards;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.rewards.WrapperEarnRewardsFragment;
import defpackage.jc7;
import defpackage.nk2;
import defpackage.qr5;
import defpackage.t24;
import defpackage.x57;
import defpackage.y02;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/WrapperEarnRewardsFragment;", "Lcom/newleaf/app/android/victor/rewards/BaseEarnRewardsFragment;", "Lt24;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WrapperEarnRewardsFragment extends BaseEarnRewardsFragment<t24, x57> {
    public EarnRewardsWebFragment g;

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_wrapper_earn_rewards_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        y();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            try {
                List<Fragment> listF = getChildFragmentManager().c.f();
                listF.getClass();
                for (Fragment fragment : listF) {
                    w childFragmentManager = getChildFragmentManager();
                    childFragmentManager.getClass();
                    androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
                    aVar.k(fragment);
                    aVar.g();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        HashMap map = nk2.a;
        com.newleaf.app.android.victor.common.b bVarA = nk2.a(TabType.REWARDS);
        qr5 lifecycle = getLifecycle();
        lifecycle.getClass();
        bVarA.j(lifecycle, null, null);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: yvb
            public final /* synthetic */ WrapperEarnRewardsFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                WrapperEarnRewardsFragment wrapperEarnRewardsFragment = this.b;
                switch (i3) {
                    case 0:
                        try {
                            if (wrapperEarnRewardsFragment.g == null) {
                                w childFragmentManager = wrapperEarnRewardsFragment.getChildFragmentManager();
                                childFragmentManager.getClass();
                                a aVar = new a(childFragmentManager);
                                aVar.d(R.id.fragment_container, new Fragment(), null);
                                aVar.f(true);
                                wrapperEarnRewardsFragment.g = null;
                                wrapperEarnRewardsFragment.y();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            rv.C("WrapperEarnRewardsFragment", "uid change replace blank fragment exception=" + e);
                        }
                        break;
                    default:
                        try {
                            if (wrapperEarnRewardsFragment.g == null) {
                                w childFragmentManager2 = wrapperEarnRewardsFragment.getChildFragmentManager();
                                childFragmentManager2.getClass();
                                a aVar2 = new a(childFragmentManager2);
                                aVar2.d(R.id.fragment_container, new Fragment(), null);
                                aVar2.f(true);
                                wrapperEarnRewardsFragment.g = null;
                                wrapperEarnRewardsFragment.y();
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            rv.C("WrapperEarnRewardsFragment", "uid change replace blank fragment exception=" + e2);
                            return;
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(this, new jc7(this) { // from class: yvb
            public final /* synthetic */ WrapperEarnRewardsFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                WrapperEarnRewardsFragment wrapperEarnRewardsFragment = this.b;
                switch (i4) {
                    case 0:
                        try {
                            if (wrapperEarnRewardsFragment.g == null) {
                                w childFragmentManager = wrapperEarnRewardsFragment.getChildFragmentManager();
                                childFragmentManager.getClass();
                                a aVar = new a(childFragmentManager);
                                aVar.d(R.id.fragment_container, new Fragment(), null);
                                aVar.f(true);
                                wrapperEarnRewardsFragment.g = null;
                                wrapperEarnRewardsFragment.y();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            rv.C("WrapperEarnRewardsFragment", "uid change replace blank fragment exception=" + e);
                        }
                        break;
                    default:
                        try {
                            if (wrapperEarnRewardsFragment.g == null) {
                                w childFragmentManager2 = wrapperEarnRewardsFragment.getChildFragmentManager();
                                childFragmentManager2.getClass();
                                a aVar2 = new a(childFragmentManager2);
                                aVar2.d(R.id.fragment_container, new Fragment(), null);
                                aVar2.f(true);
                                wrapperEarnRewardsFragment.g = null;
                                wrapperEarnRewardsFragment.y();
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            rv.C("WrapperEarnRewardsFragment", "uid change replace blank fragment exception=" + e2);
                            return;
                        }
                        break;
                }
            }
        });
    }

    @Override // com.newleaf.app.android.victor.rewards.BaseEarnRewardsFragment
    public final void v() {
        EarnRewardsWebFragment earnRewardsWebFragment = this.g;
        if (earnRewardsWebFragment != null) {
            earnRewardsWebFragment.v();
        }
    }

    @Override // com.newleaf.app.android.victor.rewards.BaseEarnRewardsFragment
    public final void w() {
        EarnRewardsWebFragment earnRewardsWebFragment = this.g;
        if (earnRewardsWebFragment != null) {
            earnRewardsWebFragment.w();
        }
    }

    @Override // com.newleaf.app.android.victor.rewards.BaseEarnRewardsFragment
    public final void x(boolean z) {
        EarnRewardsWebFragment earnRewardsWebFragment = this.g;
        if (earnRewardsWebFragment != null) {
            earnRewardsWebFragment.x(z);
        }
    }

    public final void y() {
        if (this.g != null) {
            return;
        }
        Bundle arguments = getArguments();
        EarnRewardsWebFragment earnRewardsWebFragment = new EarnRewardsWebFragment();
        earnRewardsWebFragment.setArguments(arguments);
        this.g = earnRewardsWebFragment;
        w childFragmentManager = getChildFragmentManager();
        androidx.fragment.app.a aVarG = y02.g(childFragmentManager, childFragmentManager);
        EarnRewardsWebFragment earnRewardsWebFragment2 = this.g;
        earnRewardsWebFragment2.getClass();
        aVarG.d(R.id.fragment_container, earnRewardsWebFragment2, null);
        aVarG.f(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
    }
}
