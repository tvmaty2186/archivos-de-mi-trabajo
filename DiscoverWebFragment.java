package com.newleaf.app.android.victor.hall.discover.newhall;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelTab;
import com.newleaf.app.android.victor.hall.bean.HallWebInfo;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.h;
import defpackage.fb;
import defpackage.ji1;
import defpackage.jx1;
import defpackage.kp2;
import defpackage.ls1;
import defpackage.mr6;
import defpackage.mz3;
import defpackage.qs7;
import defpackage.s2b;
import defpackage.v57;
import defpackage.xa;
import defpackage.z69;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/newhall/DiscoverWebFragment;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/BaseDiscoverFragment;", "Lmz3;", "Lcom/newleaf/app/android/victor/hall/discover/newhall/viewmodel/h;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiscoverWebFragment extends BaseDiscoverFragment<mz3, h> {
    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void D(float f, int i2) {
        isAdded();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_discover_web_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        ArrayList<HallBookShelf> lists;
        HallBookShelf hallBookShelf;
        HallWebInfo webInfo;
        HallSecondChannelTab tab;
        mr6 mr6Var;
        h hVar = (h) l();
        e eVarX = x();
        f fVarY = y();
        Bundle arguments = getArguments();
        hVar.f2033i = eVarX;
        hVar.j = fVarY;
        String jumpUrl = null;
        if (arguments != null) {
            arguments.getInt("hall_content_position");
            hVar.g = arguments.getInt("hall_first_channel_id");
            Serializable serializable = arguments.getSerializable("hall_second_channel_info");
            hVar.f2032h = serializable instanceof HallSecondChannelDetail ? (HallSecondChannelDetail) serializable : null;
        }
        HallSecondChannelDetail hallSecondChannelDetail = hVar.f2032h;
        boolean z = true;
        if (hallSecondChannelDetail != null && (tab = hallSecondChannelDetail.getTab()) != null && tab.isShowRedPoint()) {
            Lazy lazy = s2b.a;
            HallSecondChannelDetail hallSecondChannelDetail2 = hVar.f2032h;
            s2b.t(hallSecondChannelDetail2 != null ? hallSecondChannelDetail2.getRedPointTabMark() : null);
            e eVar = hVar.f2033i;
            if (eVar != null && (mr6Var = eVar.x) != null) {
                HallSecondChannelDetail hallSecondChannelDetail3 = hVar.f2032h;
                mr6Var.postValue(hallSecondChannelDetail3 != null ? hallSecondChannelDetail3.getRedPointTabMark() : null);
            }
        }
        HallResponse hallResponseP = eVarX != null ? eVarX.p(hVar.g, hVar.f2032h) : null;
        if (hallResponseP != null) {
            ArrayList<HallBookShelf> lists2 = hallResponseP.getLists();
            HallBookShelf hallBookShelf2 = lists2 != null ? (HallBookShelf) CollectionsKt.firstOrNull(lists2) : null;
            if ((hallBookShelf2 != null ? hallBookShelf2.getWebInfo() : null) != null) {
                hallBookShelf2.getBs_id();
                hallResponseP.getShow_session_id();
                Lazy lazy2 = com.newleaf.app.android.victor.webReward.b.d;
                com.newleaf.app.android.victor.webReward.b bVarP = v57.p();
                String jumpUrl2 = hallBookShelf2.getWebInfo().getJumpUrl();
                if (jumpUrl2 == null) {
                    jumpUrl2 = "";
                }
                hVar.m.setValue(bVarP.k(jumpUrl2, "discover", false));
            } else {
                h.k(hVar, RefreshScene.SWITCH_TAB, 2);
            }
        }
        if (hallResponseP == null || !hallResponseP.getIsNetData()) {
            RefreshScene refreshScene = RefreshScene.SWITCH_TAB;
            if (hallResponseP != null && (lists = hallResponseP.getLists()) != null && (hallBookShelf = (HallBookShelf) CollectionsKt.firstOrNull(lists)) != null && (webInfo = hallBookShelf.getWebInfo()) != null) {
                jumpUrl = webInfo.getJumpUrl();
            }
            if (jumpUrl != null && jumpUrl.length() != 0) {
                z = false;
            }
            hVar.j(refreshScene, z);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        if (getContext() == null) {
            return;
        }
        if (isAdded() && q()) {
            ((mz3) k()).r.setBackgroundColor(ji1.g(R.color.transparent));
            View view = ((mz3) k()).r;
            ViewGroup.LayoutParams layoutParams = ((mz3) k()).r.getLayoutParams();
            layoutParams.height = z69.a(10.0f) + A() + z69.b;
            view.setLayoutParams(layoutParams);
        }
        ((mz3) k()).q.setAsyncBackground(true);
        ((mz3) k()).q.setOnClickRefresh(new jx1(this, 8));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (((h) l()).k) {
            h.k((h) l(), RefreshScene.EXIT_PLAYER, 2);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER, qs7.class).observe(this, new xa(this, 11));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return h.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        Bundle arguments = getArguments();
        return (arguments != null ? arguments.getInt("hall_content_position") : 0) == 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        ((h) l()).n.observe(this, new fb(28, new kp2(this, 6)));
        ((h) l()).c.observe(this, new fb(28, new ls1(21)));
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final View v() {
        return ((mz3) k()).r;
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void E() {
    }

    @Override // com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment
    public final void F() {
    }
}
