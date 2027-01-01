package com.newleaf.app.android.victor.profile.setting.deleteaccount;

import android.content.Intent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import defpackage.b0;
import defpackage.c5;
import defpackage.d5;
import defpackage.f0;
import defpackage.goa;
import defpackage.j6;
import defpackage.kg;
import defpackage.kh;
import defpackage.lh;
import defpackage.lt8;
import defpackage.mh;
import defpackage.rd0;
import defpackage.rl9;
import defpackage.uw4;
import defpackage.z69;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/AffirmDeleteAccountActivity;", "Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/BaseDeleteAccountActivity;", "Lj6;", "Lmh;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AffirmDeleteAccountActivity extends BaseDeleteAccountActivity<j6, mh> {
    public static final /* synthetic */ int H = 0;

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_affirm_delete_account_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        mh mhVar = (mh) D();
        Intent intent = getIntent();
        if (intent != null) {
            mhVar.h(null, null, new AffirmDeleteAccountViewModel$initData$1$1(mhVar, intent, null));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        j6 j6Var = (j6) C();
        uw4 uw4Var = j6Var.r;
        FrameLayout frameLayout = uw4Var.r;
        frameLayout.getClass();
        frameLayout.setVisibility(4);
        uw4Var.v.setText(getString(R.string.attention));
        uw4Var.q.setOnClickListener(new kg(this, 1));
        TextView textView = j6Var.s;
        textView.setEnabled(false);
        goa.n(new a(this, 0), textView);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((mh) D()).l);
        observableListMultiTypeAdapter.register(d5.class, (ItemViewDelegate) new kh(null, 4, R.layout.item_delete_account_vip));
        observableListMultiTypeAdapter.register(c5.class, (ItemViewDelegate) new lh(this));
        RecyclerView recyclerView = j6Var.q;
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.addItemDecoration(new rl9(0, 0, 0, z69.a(16.0f)));
        ((rd0) ((mh) D()).k.getValue()).start();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return mh.class;
    }

    @Override // com.newleaf.app.android.victor.profile.setting.deleteaccount.BaseDeleteAccountActivity, com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        super.J();
        ((mh) D()).g.observe(this, new f0(1, new b0(this, 7)));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((mh) D()).g("main_scene", "delete_double_check");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "delete_double_check", this.D, null, false, null, null, 120);
        lt8.a.s1("delete_double_check");
    }
}
