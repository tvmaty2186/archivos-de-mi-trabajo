package com.newleaf.app.android.victor.profile.setting.privacy;

import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import defpackage.c78;
import defpackage.d78;
import defpackage.goa;
import defpackage.ix3;
import defpackage.lt8;
import defpackage.o9;
import defpackage.pq1;
import defpackage.rl9;
import defpackage.rz7;
import defpackage.u58;
import defpackage.xw5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/privacy/PrivacySettingsDetailActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lo9;", "Ld78;", "<init>", "()V", "bxb", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PrivacySettingsDetailActivity extends BaseVMActivity<o9, d78> {
    public static final /* synthetic */ int F = 0;
    public xw5 E;

    public PrivacySettingsDetailActivity() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_privacy_settings_detail;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        d78 d78Var = (d78) D();
        d78Var.g.setValue(UIStatus.STATE_SHOW_LOADING);
        d78Var.h(null, new rz7(d78Var, 4), new PrivacySettingsDetailViewModel$getData$2(d78Var, null));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        ((o9) C()).s.v.setText(pq1.getString(this, R.string.settings_privacy_page_title));
        goa.n(new u58(this, 2), ((o9) C()).s.q);
        FrameLayout frameLayout = ((o9) C()).s.r;
        frameLayout.getClass();
        frameLayout.setVisibility(4);
        ((o9) C()).q.setOnClickRefresh(new Function0() { // from class: com.newleaf.app.android.victor.profile.setting.privacy.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = PrivacySettingsDetailActivity.F;
                d78 d78Var = (d78) this.a.D();
                d78Var.g.setValue(UIStatus.STATE_SHOW_LOADING);
                d78Var.h(null, new rz7(d78Var, 4), new PrivacySettingsDetailViewModel$getData$2(d78Var, null));
                return Unit.a;
            }
        });
        ((o9) C()).r.setItemAnimator(null);
        ((o9) C()).r.setLayoutManager(new LinearLayoutManager(this));
        ((o9) C()).r.addItemDecoration(new rl9(0, 0, 0, goa.e(16.0f)));
        RecyclerView recyclerView = ((o9) C()).r;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((d78) D()).f2597h);
        observableListMultiTypeAdapter.register(PrivacySettingsItem.class, (ItemViewDelegate) new c78(this));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return d78.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((d78) D()).f2598i.observe(this, new ix3(9, new rz7(this, 3)));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((d78) D()).g("main_scene", "privacy_setting_detail");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "privacy_setting_detail", this.D, null, false, null, com.newleaf.app.android.victor.fcm.b.d, 56);
        com.newleaf.app.android.victor.fcm.b.d = null;
        lt8.a.s1("privacy_setting_detail");
    }
}
