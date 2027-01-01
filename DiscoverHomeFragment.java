package com.newleaf.app.android.victor.hall.discover.fragment;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.lifecycle.b;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipLimitTimePopupConfig;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.c;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.marketing.a;
import defpackage.a86;
import defpackage.bh7;
import defpackage.bia;
import defpackage.hu0;
import defpackage.ki1;
import defpackage.rv;
import defpackage.s2b;
import defpackage.te6;
import defpackage.w7b;
import defpackage.wo4;
import defpackage.x57;
import defpackage.xxa;
import defpackage.yt9;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/fragment/DiscoverHomeFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lw7b;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverHomeFragment extends BaseVMFragment<w7b, x57> {
    public yt9 g;

    public DiscoverHomeFragment() {
        super(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_discover_home;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        w();
        ki1.C(b.a(this), null, null, new DiscoverHomeFragment$initView$1(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        yt9 yt9Var = this.g;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.g = null;
        super.onDestroyView();
        Lazy lazy = bia.b;
        bh7.u().b();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        int popupBundleSwitch;
        super.onResume();
        Context context = getContext();
        if (context != null) {
            Lazy lazy = wo4.r;
            wo4.h(te6.h0(), context, null, null, 14);
        }
        p pVar = p.a;
        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
        vipLimitTimeDiscountManager$DialogShowScene.getClass();
        Integer num = a.d;
        int iE = 0;
        if (num == null || !Intrinsics.b(a.c, xxa.a.A())) {
            UserInfo userInfoB = xxa.a.B();
            popupBundleSwitch = userInfoB != null ? userInfoB.getPopupBundleSwitch() : 0;
        } else {
            popupBundleSwitch = num.intValue();
        }
        if (popupBundleSwitch == 1) {
            Integer numA = hu0.a(new VipLimitTimeDiscountManager$DialogShowScene[]{vipLimitTimeDiscountManager$DialogShowScene});
            if (numA != null) {
                a86.a(numA.intValue());
            }
        } else {
            l lVar = xxa.a;
            VipLimitTimePopupConfig vipLimitTimePopupConfigG = lVar.G();
            if (vipLimitTimePopupConfigG != null) {
                try {
                    if (p.n(vipLimitTimePopupConfigG) && p.o(new VipLimitTimeDiscountManager$DialogShowScene[]{vipLimitTimeDiscountManager$DialogShowScene}, vipLimitTimePopupConfigG.getTriggerScene())) {
                        try {
                            VipLimitTimePopupConfig vipLimitTimePopupConfigG2 = lVar.G();
                            if (vipLimitTimePopupConfigG2 != null) {
                                Lazy lazy2 = s2b.a;
                                iE = s2b.E(vipLimitTimePopupConfigG2.getConfigId());
                            }
                        } catch (Exception unused) {
                        }
                        if (iE >= vipLimitTimePopupConfigG.getPopupStage()) {
                            Lazy lazy3 = s2b.a;
                            s2b.y(vipLimitTimePopupConfigG.getConfigId());
                        }
                        rv.S("VipLimitTimeDiscountManager", "--recordAndCheckTriggerScene  前置条件满足  scene=" + vipLimitTimeDiscountManager$DialogShowScene + "  newCount=" + iE + "  popupStage=" + vipLimitTimePopupConfigG.getPopupStage() + " --");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        c cVar = c.a;
        c.e(1);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        String strS0 = xxa.a.s0();
        return strS0.equals("Home") || strS0.equals("index_guidebar");
    }

    public final DiscoverFirstChannelFragment v() {
        if (isAdded() && getView() != null) {
            Fragment fragmentD = getChildFragmentManager().D("discover_fragment_tag");
            if (fragmentD instanceof DiscoverFirstChannelFragment) {
                DiscoverFirstChannelFragment discoverFirstChannelFragment = (DiscoverFirstChannelFragment) fragmentD;
                if (discoverFirstChannelFragment.isAdded()) {
                    return discoverFirstChannelFragment;
                }
            }
        }
        return null;
    }

    public final void w() {
        DiscoverFirstChannelFragment discoverFirstChannelFragment = new DiscoverFirstChannelFragment();
        w childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
        aVar.d(R.id.fl_container, discoverFirstChannelFragment, "discover_fragment_tag");
        aVar.f(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
    }
}
