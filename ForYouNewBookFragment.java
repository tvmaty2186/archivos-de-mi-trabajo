package com.newleaf.app.android.victor.hall.foryou.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.c0;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;
import com.newleaf.app.android.victor.hall.foryou.view.RecyclerViewAtForYou;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.c;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.d;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.profile.myprops.MyPropsManageActivity;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.aa;
import defpackage.bh7;
import defpackage.bia;
import defpackage.ca;
import defpackage.cw3;
import defpackage.dw3;
import defpackage.e15;
import defpackage.e94;
import defpackage.ej;
import defpackage.ez9;
import defpackage.goa;
import defpackage.gz6;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.ob;
import defpackage.pf0;
import defpackage.qf0;
import defpackage.r17;
import defpackage.rl9;
import defpackage.rq8;
import defpackage.sz3;
import defpackage.t17;
import defpackage.tf5;
import defpackage.va3;
import defpackage.xa;
import defpackage.xxa;
import defpackage.zv3;
import defpackage.zy5;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/foryou/fragment/ForYouNewBookFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lsz3;", "Lcom/newleaf/app/android/victor/hall/foryou/viewmodel/d;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ForYouNewBookFragment extends BaseVMFragment<sz3, d> {
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2043i;
    public LinearLayoutManager j;
    public ca k;

    public ForYouNewBookFragment() {
        super(true);
        this.f2043i = true;
    }

    public static final tf5 v(ForYouNewBookFragment forYouNewBookFragment, int i2) {
        c0 c0VarFindViewHolderForLayoutPosition = ((sz3) forYouNewBookFragment.k()).u.findViewHolderForLayoutPosition(i2);
        if (c0VarFindViewHolderForLayoutPosition instanceof r17) {
            return (tf5) ((r17) c0VarFindViewHolderForLayoutPosition).getDataBinding();
        }
        return null;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_foryou_newbook_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        ((d) l()).H = (com.newleaf.app.android.victor.hall.foryou.viewmodel.a) e94.v(this, com.newleaf.app.android.victor.hall.foryou.viewmodel.a.class);
        d dVar = (d) l();
        Bundle arguments = getArguments();
        dVar.f2049h = arguments != null ? arguments.getInt("tabIndex") : 0;
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable("tabId") : null;
        ForYouChannelInfo forYouChannelInfo = serializable instanceof ForYouChannelInfo ? (ForYouChannelInfo) serializable : null;
        if (forYouChannelInfo != null) {
            ((d) l()).f2050i = forYouChannelInfo;
        }
        c cVar = ((d) l()).I;
        Lazy lazy = bia.b;
        bh7.u().a(cVar);
        Context context = getContext();
        if (context != null) {
            d dVar2 = (d) l();
            Map map = rq8.a;
            ej ejVar = xxa.a.U() ? new ej(context) : new ej(context);
            Controller controller = Controller.YOU;
            controller.getClass();
            ejVar.o = ez9.K(1, controller.toString());
            ejVar.x = dVar2.J;
            ejVar.k().setPreloadCount(3);
            ejVar.d().setOnClickListener(new e15(ejVar, 22));
            g gVar = g.a;
            ejVar.k().setMute(!g.j());
            dVar2.q = ejVar;
        }
        ForYouChannelInfo forYouChannelInfo2 = ((d) l()).f2050i;
        if (forYouChannelInfo2 != null) {
            ((d) l()).k(forYouChannelInfo2, true);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ((sz3) k()).r.setEmptyButtonText(ji1.o(R.string.try_again));
        ((sz3) k()).r.setEmptyErrorMsg(getString(R.string.data_is_empty));
        final int i2 = 0;
        ((sz3) k()).r.setShowButtonToEmpty(false);
        ((sz3) k()).r.setOnClickRefresh(new Function0(this) { // from class: aw3
            public final /* synthetic */ ForYouNewBookFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                ForYouNewBookFragment forYouNewBookFragment = this.b;
                switch (i3) {
                    case 0:
                        ForYouChannelInfo forYouChannelInfo = ((d) forYouNewBookFragment.l()).f2050i;
                        if (forYouChannelInfo != null) {
                            ((d) forYouNewBookFragment.l()).k(forYouChannelInfo, true);
                        }
                        break;
                    default:
                        Context context = forYouNewBookFragment.getContext();
                        if (context != null) {
                            ca caVar = forYouNewBookFragment.k;
                            if (caVar != null) {
                                int i4 = MyPropsManageActivity.E;
                                Intent intent = new Intent(context, (Class<?>) MyPropsManageActivity.class);
                                intent.putExtra("_pre_page_name", "for_you");
                                if (!(context instanceof Activity)) {
                                    intent.addFlags(268435456);
                                }
                                caVar.b(intent);
                            }
                            d.r(-1, "my_coupons", "", "");
                        }
                        break;
                }
                return Unit.a;
            }
        });
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: aw3
            public final /* synthetic */ ForYouNewBookFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                ForYouNewBookFragment forYouNewBookFragment = this.b;
                switch (i4) {
                    case 0:
                        ForYouChannelInfo forYouChannelInfo = ((d) forYouNewBookFragment.l()).f2050i;
                        if (forYouChannelInfo != null) {
                            ((d) forYouNewBookFragment.l()).k(forYouChannelInfo, true);
                        }
                        break;
                    default:
                        Context context = forYouNewBookFragment.getContext();
                        if (context != null) {
                            ca caVar = forYouNewBookFragment.k;
                            if (caVar != null) {
                                int i5 = MyPropsManageActivity.E;
                                Intent intent = new Intent(context, (Class<?>) MyPropsManageActivity.class);
                                intent.putExtra("_pre_page_name", "for_you");
                                if (!(context instanceof Activity)) {
                                    intent.addFlags(268435456);
                                }
                                caVar.b(intent);
                            }
                            d.r(-1, "my_coupons", "", "");
                        }
                        break;
                }
                return Unit.a;
            }
        }, ((sz3) k()).q);
        Context context = getContext();
        if (context != null) {
            ((sz3) k()).v.D(new RefreshFooterView(context, null));
            ((sz3) k()).v.B = false;
            ((sz3) k()).v.A(true);
            ((sz3) k()).v.L = false;
            ((sz3) k()).v.K = true;
            ((sz3) k()).v.C(new zv3(this));
        }
        ((sz3) k()).t.setVictorRefresh(new gz6(this, 23));
        Context context2 = getContext();
        if (context2 != null) {
            RecyclerViewAtForYou recyclerViewAtForYou = ((sz3) k()).u;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context2);
            this.j = linearLayoutManager;
            recyclerViewAtForYou.setLayoutManager(linearLayoutManager);
            ((sz3) k()).u.addItemDecoration(new rl9(0, 0, 0, goa.e(16.0f)));
            cw3 cw3Var = new cw3(this, ((d) l()).k);
            cw3Var.register(pf0.class, (ItemViewDelegate) new t17(this, (d) l()));
            cw3Var.register(qf0.class, (ItemViewDelegate) new dw3(this, 4, R.layout.foot_view_no_more_data_layout_2));
            ((sz3) k()).u.setAdapter(cw3Var);
            ((sz3) k()).u.addOnScrollListener(new ob(this, 15));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.k = registerForActivityResult(new aa(2), new zv3(this));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        d dVar = (d) l();
        ej ejVar = dVar.q;
        if (ejVar != null) {
            ejVar.b();
        }
        zy5.a.f("ForYouNewBookFragment", "onDestroyPlay=su,sid=" + dVar.t);
        c cVar = ((d) l()).I;
        Lazy lazy = bia.b;
        bh7.u().e(cVar);
        ((d) l()).G.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((d) l()).l(true);
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - ((d) l()).j) / 1000);
        d dVar = (d) l();
        ForYouChannelInfo forYouChannelInfo = ((d) l()).f2050i;
        dVar.m(forYouChannelInfo != null ? forYouChannelInfo.getTabId() : 0, iCurrentTimeMillis, "sub_page_exit");
        ((d) l()).n(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((d) l()).p(false);
        ((d) l()).j = System.currentTimeMillis();
        d dVar = (d) l();
        ForYouChannelInfo forYouChannelInfo = ((d) l()).f2050i;
        dVar.m(forYouChannelInfo != null ? forYouChannelInfo.getTabId() : 0, 0, "sub_page_enter");
        if (this.f2042h) {
            this.f2042h = false;
            ForYouChannelInfo forYouChannelInfo2 = ((d) l()).f2050i;
            if (forYouChannelInfo2 != null) {
                ((d) l()).k(forYouChannelInfo2, true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ((d) l()).q(false);
        if (q()) {
            ((sz3) k()).t.a();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return d.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        Bundle arguments = getArguments();
        return (arguments != null ? arguments.getInt("tabIndex") : 0) == 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new xa(this, 17));
        ki1.C(b.a(this), null, null, new ForYouNewBookFragment$observe$2(this, null), 3);
        final int i2 = 0;
        ((d) l()).g.observe(this, new va3(2, new Function1(this) { // from class: yv3
            public final /* synthetic */ ForYouNewBookFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Handler mainHandler;
                int i3 = i2;
                ForYouNewBookFragment forYouNewBookFragment = this.b;
                UIStatus uIStatus = (UIStatus) obj;
                switch (i3) {
                    case 0:
                        if (UIStatus.STATE_HIDE_LOADING == uIStatus && (mainHandler = AppConfig.INSTANCE.getMainHandler()) != null) {
                            mainHandler.postDelayed(new qo2(forYouNewBookFragment, 29), 200L);
                        }
                        break;
                    default:
                        int i4 = uIStatus == null ? -1 : bw3.$EnumSwitchMapping$0[uIStatus.ordinal()];
                        if (i4 == 1) {
                            forYouNewBookFragment.f2043i = true;
                            ((sz3) forYouNewBookFragment.k()).v.A(true);
                        } else if (i4 != 2) {
                            Unit unit = Unit.a;
                        } else {
                            forYouNewBookFragment.f2043i = false;
                            ((sz3) forYouNewBookFragment.k()).v.r(true);
                            ((sz3) forYouNewBookFragment.k()).v.A(false);
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        final int i3 = 1;
        ((d) l()).D.observe(this, new va3(2, new Function1(this) { // from class: yv3
            public final /* synthetic */ ForYouNewBookFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Handler mainHandler;
                int i4 = i3;
                ForYouNewBookFragment forYouNewBookFragment = this.b;
                UIStatus uIStatus = (UIStatus) obj;
                switch (i4) {
                    case 0:
                        if (UIStatus.STATE_HIDE_LOADING == uIStatus && (mainHandler = AppConfig.INSTANCE.getMainHandler()) != null) {
                            mainHandler.postDelayed(new qo2(forYouNewBookFragment, 29), 200L);
                        }
                        break;
                    default:
                        int i5 = uIStatus == null ? -1 : bw3.$EnumSwitchMapping$0[uIStatus.ordinal()];
                        if (i5 == 1) {
                            forYouNewBookFragment.f2043i = true;
                            ((sz3) forYouNewBookFragment.k()).v.A(true);
                        } else if (i5 != 2) {
                            Unit unit = Unit.a;
                        } else {
                            forYouNewBookFragment.f2043i = false;
                            ((sz3) forYouNewBookFragment.k()).v.r(true);
                            ((sz3) forYouNewBookFragment.k()).v.A(false);
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        ki1.C(b.a(this), null, null, new ForYouNewBookFragment$observe$5(this, null), 3);
        ki1.C(b.a(this), null, null, new ForYouNewBookFragment$observe$6(this, null), 3);
    }
}
