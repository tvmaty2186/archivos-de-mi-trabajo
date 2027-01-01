package com.newleaf.app.android.victor.profile.myprops.history;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.profile.myprops.UsePropsDetail;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.da8;
import defpackage.goa;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.o57;
import defpackage.p9;
import defpackage.pq1;
import defpackage.ts9;
import defpackage.uw4;
import defpackage.xa8;
import defpackage.z69;
import defpackage.za8;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/myprops/history/PropsHistoryActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lp9;", "Lcom/newleaf/app/android/victor/profile/myprops/history/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PropsHistoryActivity extends BaseVMActivity<p9, a> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public PropsHistoryActivity() {
        super(0);
        this.E = kotlin.a.b(new xa8(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_props_history_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        ((a) D()).j(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        p9 p9Var = (p9) C();
        uw4 uw4Var = p9Var.t;
        uw4Var.r.setVisibility(4);
        uw4Var.v.setText(getString(R.string.history));
        goa.n(new xa8(this, 1), uw4Var.q);
        LoadFailView loadFailView = p9Var.q;
        loadFailView.setEmptyErrorMsg(getString(R.string.data_is_empty));
        loadFailView.setOnClickRefresh(new xa8(this, 2));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) D()).g);
        observableListMultiTypeAdapter.register(UsePropsDetail.class, (ItemViewDelegate) new za8(this, 4, R.layout.item_props_history_layout));
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) this.E.getValue());
        ((p9) C()).s.setAdapter(observableListMultiTypeAdapter);
        ((p9) C()).s.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = ((p9) C()).s;
        recyclerView.getClass();
        lb0.Y(recyclerView, new ts9(z69.a(1.0f), pq1.getColor(this, R.color.line_divider)));
        ((p9) C()).r.B = false;
        ((p9) C()).r.A(true);
        ((p9) C()).r.D(new RefreshFooterView(this, null));
        ((p9) C()).r.C(new da8(this, 1));
        lt8.a.L0("props_history_show", "props_history", this.D);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((a) D()).g("main_scene", "props_history");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "props_history", this.D, null, false, null, null, 120);
        lt8.a.s1("props_history");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
