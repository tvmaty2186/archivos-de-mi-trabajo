package com.newleaf.app.android.victor.profile.myprops.props;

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
import com.newleaf.app.android.victor.profile.myprops.MyPropsManageActivity;
import com.newleaf.app.android.victor.profile.myprops.PropsDetail;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ap3;
import defpackage.bu6;
import defpackage.kw3;
import defpackage.l25;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.o57;
import defpackage.ql9;
import defpackage.xa;
import defpackage.y04;
import defpackage.z69;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/myprops/props/MyPropsFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Ly04;", "Lcom/newleaf/app/android/victor/profile/myprops/props/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyPropsFragment extends BaseVMFragment<y04, a> {
    public MyPropsFragment() {
        super(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_my_props_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        ((a) l()).j(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        String str;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) l()).g);
            observableListMultiTypeAdapter.register(PropsDetail.class, (ItemViewDelegate) new bu6(this, activity));
            observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(this, 4, R.layout.foot_view_no_more_data_layout));
            ((y04) k()).s.B = false;
            ((y04) k()).s.A(true);
            ((y04) k()).s.D(new RefreshFooterView(activity, null));
            ((y04) k()).s.C(new kw3(this, 20));
            RecyclerView recyclerView = ((y04) k()).r;
            recyclerView.getClass();
            lb0.Y(recyclerView, new ql9(0, 0, 0, z69.a(8.0f), 0, 0, null, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
            ((y04) k()).r.setLayoutManager(new LinearLayoutManager(activity));
            ((y04) k()).r.setAdapter(observableListMultiTypeAdapter);
            ((y04) k()).q.setOnClickRefresh(new l25(this, 6));
            ((y04) k()).q.setEmptyErrorMsg(getString(R.string.data_is_empty));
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
        cVar.L0("redemption_show", "props_management", str);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER).observe(this, new xa(this, 28));
    }
}
