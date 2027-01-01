package com.newleaf.app.android.victor.profile.actor;

import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.fcm.b;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.goa;
import defpackage.ix3;
import defpackage.ks6;
import defpackage.kw3;
import defpackage.ls6;
import defpackage.lt8;
import defpackage.n8;
import defpackage.ns6;
import defpackage.o57;
import defpackage.ob;
import defpackage.pq1;
import defpackage.rl9;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/actor/MyFollowedActorActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ln8;", "Lcom/newleaf/app/android/victor/profile/actor/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyFollowedActorActivity extends BaseVMActivity<n8, a> {
    public static final /* synthetic */ int G = 0;
    public final Lazy E;
    public boolean F;

    public MyFollowedActorActivity() {
        super(0);
        this.E = kotlin.a.b(new ls6(this, 0));
        this.F = true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_my_followed_actor;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        ((a) D()).j(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        FrameLayout frameLayout = ((n8) C()).t.r;
        frameLayout.getClass();
        frameLayout.setVisibility(4);
        ((n8) C()).t.v.setText(pq1.getString(this, R.string.actor_follow_manager_page_title));
        goa.n(new ls6(this, 1), ((n8) C()).t.q);
        ((n8) C()).q.setEmptyErrorMsg(getString(R.string.common_no_data));
        ((n8) C()).q.setOnClickRefresh(new ls6(this, 2));
        ((n8) C()).s.D(new RefreshFooterView(this, null));
        ((n8) C()).s.B = false;
        ((n8) C()).s.A(true);
        ((n8) C()).s.L = false;
        ((n8) C()).s.K = true;
        ((n8) C()).s.C(new kw3(this, 19));
        ((n8) C()).r.setItemAnimator(null);
        ((n8) C()).r.setLayoutManager((LinearLayoutManager) this.E.getValue());
        ((n8) C()).r.addItemDecoration(new rl9(0, 0, 0, goa.e(16.0f)));
        RecyclerView recyclerView = ((n8) C()).r;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) D()).g);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(this, 4, R.layout.foot_view_no_more_data_layout));
        observableListMultiTypeAdapter.register(FollowedActorEntity.class, (ItemViewDelegate) new ns6(this));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        ((n8) C()).r.addOnScrollListener(new ob(this, 18));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((a) D()).f2262i.observe(this, new ix3(4, new ks6(this, 0)));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((a) D()).g("main_scene", "my_follows");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "my_follows", this.D, null, false, null, b.d, 56);
        b.d = null;
        lt8.a.s1("my_follows");
    }
}
