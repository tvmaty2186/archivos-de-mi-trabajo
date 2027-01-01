package com.newleaf.app.android.victor.profile.points;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.profile.record.RecordDetail;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.eya;
import defpackage.goa;
import defpackage.hhb;
import defpackage.khb;
import defpackage.lt8;
import defpackage.o57;
import defpackage.ua;
import defpackage.uw4;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/profile/points/VipPointsHistoryActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lua;", "Lcom/newleaf/app/android/victor/profile/points/a;", "<init>", "()V", "te6", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VipPointsHistoryActivity extends BaseVMActivity<ua, a> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public VipPointsHistoryActivity() {
        super(0);
        this.E = kotlin.a.b(new hhb(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_vip_point_history;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        ((a) D()).j(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        ua uaVar = (ua) C();
        uw4 uw4Var = uaVar.t;
        uw4Var.r.setVisibility(4);
        uw4Var.v.setText(getString(R.string.vip_points_history));
        goa.n(new hhb(this, 1), uw4Var.q);
        LoadFailView loadFailView = uaVar.q;
        loadFailView.setEmptyErrorMsg(getString(R.string.empty_vip_gems_record_des));
        loadFailView.setOnClickRefresh(new hhb(this, 2));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) D()).g);
        observableListMultiTypeAdapter.register(RecordDetail.class, (ItemViewDelegate) new khb(this));
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) this.E.getValue());
        ((ua) C()).s.setAdapter(observableListMultiTypeAdapter);
        ((ua) C()).s.setLayoutManager(new LinearLayoutManager(this));
        ((ua) C()).r.B = false;
        ((ua) C()).r.A(true);
        ((ua) C()).r.D(new RefreshFooterView(this, null));
        ((ua) C()).r.C(new eya(this, 5));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((a) D()).g("main_scene", "points_history");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "points_history", this.D, null, false, null, null, 120);
        lt8.a.s1("points_history");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
