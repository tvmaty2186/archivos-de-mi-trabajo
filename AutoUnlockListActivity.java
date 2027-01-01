package com.newleaf.app.android.victor.profile.autounlock;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.b0;
import defpackage.db;
import defpackage.f0;
import defpackage.goa;
import defpackage.lt8;
import defpackage.n6;
import defpackage.o60;
import defpackage.pq1;
import defpackage.q60;
import defpackage.r60;
import defpackage.ts9;
import defpackage.u8b;
import defpackage.uw4;
import defpackage.xw5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/autounlock/AutoUnlockListActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ln6;", "Lr60;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AutoUnlockListActivity extends BaseVMActivity<n6, r60> {
    public static final /* synthetic */ int G = 0;
    public boolean E;
    public xw5 F;

    public AutoUnlockListActivity() {
        super(0);
        this.E = true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_auto_unlock_list;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        r60 r60Var = (r60) D();
        r60Var.f4016h.setValue(UIStatus.STATE_SHOW_LOADING);
        r60Var.h("api/comm/profile/getAutoUnlock", new b0(r60Var, 19), new AutoUnlockListViewModel$getAutoUnlock$2(r60Var, null));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        n6 n6Var = (n6) C();
        uw4 uw4Var = n6Var.s;
        uw4Var.v.setText(getString(R.string.setting_auto_unlock));
        uw4Var.r.setVisibility(4);
        goa.n(new db(this, 28), uw4Var.q);
        n6Var.q.setOnClickRefresh(new Function0() { // from class: com.newleaf.app.android.victor.profile.autounlock.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = AutoUnlockListActivity.G;
                r60 r60Var = (r60) this.a.D();
                r60Var.f4016h.setValue(UIStatus.STATE_SHOW_LOADING);
                r60Var.h("api/comm/profile/getAutoUnlock", new b0(r60Var, 19), new AutoUnlockListViewModel$getAutoUnlock$2(r60Var, null));
                return Unit.a;
            }
        });
        q60 q60Var = new q60(this);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((r60) D()).g);
        observableListMultiTypeAdapter.register(o60.class, (ItemViewDelegate) q60Var);
        RecyclerView recyclerView = n6Var.r;
        recyclerView.setItemAnimator(null);
        u8b.r(goa.e(4.0f), recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        float fE = goa.e(16.0f);
        recyclerView.addItemDecoration(new ts9(pq1.getColor(this, R.color.line_divider), goa.e(0.5f), fE, fE));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return r60.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((r60) D()).f4017i.observe(this, new f0(2, new b0(this, 18)));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((r60) D()).g("main_scene", "auto_unlock");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        c cVar = lt8.a;
        cVar.a0("main_scene", "auto_unlock", 0, this.E ? this.D : "", "", null, null);
        cVar.s1("auto_unlock");
        this.E = false;
    }
}
