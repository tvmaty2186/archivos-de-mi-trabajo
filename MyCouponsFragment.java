package com.newleaf.app.android.victor.profile.myprops.coupons;

import android.content.Context;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.bean.CouponBean;
import com.newleaf.app.android.victor.profile.myprops.MyPropsManageActivity;
import com.newleaf.app.android.victor.profile.myprops.coupons.MyCouponsFragment;
import com.newleaf.app.android.victor.profile.myprops.coupons.a;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.aa;
import defpackage.ap3;
import defpackage.c94;
import defpackage.ca;
import defpackage.ed8;
import defpackage.fd8;
import defpackage.is6;
import defpackage.ix3;
import defpackage.js6;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.nd4;
import defpackage.o57;
import defpackage.rl9;
import defpackage.v04;
import defpackage.xa;
import defpackage.z69;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/myprops/coupons/MyCouponsFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lv04;", "Lcom/newleaf/app/android/victor/profile/myprops/coupons/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyCouponsFragment extends BaseVMFragment<v04, a> {
    public final ca g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ca f2265h;

    public MyCouponsFragment() {
        super(true);
        ca caVarRegisterForActivityResult = registerForActivityResult(new aa(1), new is6(this, 1));
        caVarRegisterForActivityResult.getClass();
        this.g = caVarRegisterForActivityResult;
        ca caVarRegisterForActivityResult2 = registerForActivityResult(new aa(2), new is6(this, 2));
        caVarRegisterForActivityResult2.getClass();
        this.f2265h = caVarRegisterForActivityResult2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_my_coupons_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        Context context = getContext();
        if (context != null && !c94.b(context)) {
            ((a) l()).f2267i.add(ed8.a);
        }
        ((a) l()).f2266h = "";
        ((a) l()).j(((a) l()).f2266h);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        String str;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) l()).f2267i);
            final int i2 = 0;
            observableListMultiTypeAdapter.register(ed8.class, (ItemViewDelegate) new fd8(this, "scene_coupons", new Function0(this) { // from class: hs6
                public final /* synthetic */ MyCouponsFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    MyCouponsFragment myCouponsFragment = this.b;
                    switch (i3) {
                        case 0:
                            if (Build.VERSION.SDK_INT < 33) {
                                FragmentActivity activity2 = myCouponsFragment.getActivity();
                                if (activity2 != null) {
                                    myCouponsFragment.f2265h.b(c94.p(activity2));
                                }
                            } else {
                                myCouponsFragment.g.b("android.permission.POST_NOTIFICATIONS");
                            }
                            break;
                        default:
                            ((a) myCouponsFragment.l()).j(((a) myCouponsFragment.l()).f2266h);
                            break;
                    }
                    return Unit.a;
                }
            }));
            observableListMultiTypeAdapter.register(CouponBean.class, (ItemViewDelegate) new js6(this, activity));
            observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(this, 4, R.layout.foot_view_no_more_data_layout));
            ((v04) k()).s.B = false;
            final int i3 = 1;
            ((v04) k()).s.A(true);
            ((v04) k()).s.D(new RefreshFooterView(activity, null));
            ((v04) k()).s.C(new is6(this, i2));
            RecyclerView recyclerView = ((v04) k()).r;
            recyclerView.getClass();
            lb0.Y(recyclerView, new rl9(0, 0, 0, z69.a(8.0f)));
            ((v04) k()).r.setLayoutManager(new LinearLayoutManager(activity));
            ((v04) k()).r.setAdapter(observableListMultiTypeAdapter);
            ((v04) k()).q.setOnClickRefresh(new Function0(this) { // from class: hs6
                public final /* synthetic */ MyCouponsFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    MyCouponsFragment myCouponsFragment = this.b;
                    switch (i4) {
                        case 0:
                            if (Build.VERSION.SDK_INT < 33) {
                                FragmentActivity activity2 = myCouponsFragment.getActivity();
                                if (activity2 != null) {
                                    myCouponsFragment.f2265h.b(c94.p(activity2));
                                }
                            } else {
                                myCouponsFragment.g.b("android.permission.POST_NOTIFICATIONS");
                            }
                            break;
                        default:
                            ((a) myCouponsFragment.l()).j(((a) myCouponsFragment.l()).f2266h);
                            break;
                    }
                    return Unit.a;
                }
            });
            ((v04) k()).q.setEmptyErrorMsg(getString(R.string.data_is_empty));
        }
        c cVar = lt8.a;
        try {
            FragmentActivity activity2 = getActivity();
            MyPropsManageActivity myPropsManageActivity = activity2 instanceof MyPropsManageActivity ? (MyPropsManageActivity) activity2 : null;
            if (myPropsManageActivity == null || (str = myPropsManageActivity.D) == null) {
                str = "";
            }
        } catch (Exception e) {
            FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
            if (firebaseCrashlyticsC != null) {
                firebaseCrashlyticsC.recordException(e);
            }
            str = lt8.a.a;
        }
        cVar.L0("coupons_show", "props_management", str);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        ((a) l()).m.observe(this, new ix3(3, new nd4(this, 29)));
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER).observe(this, new xa(this, 26));
    }
}
