package com.newleaf.app.android.victor.profile.record;

import android.content.Intent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.da8;
import defpackage.goa;
import defpackage.lt8;
import defpackage.o57;
import defpackage.r9;
import defpackage.uo8;
import defpackage.uw4;
import defpackage.xo8;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/record/RecordListActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lr9;", "Lcom/newleaf/app/android/victor/profile/record/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RecordListActivity extends BaseVMActivity<r9, a> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public RecordListActivity() {
        super(0);
        this.E = kotlin.a.b(new uo8(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_record_list;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        Intent intent = getIntent();
        if (intent != null) {
            ((a) D()).k = intent.getIntExtra("display_type", 1);
        }
        ((a) D()).j(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        String string;
        String string2;
        r9 r9Var = (r9) C();
        LoadFailView loadFailView = r9Var.q;
        uw4 uw4Var = r9Var.t;
        uw4Var.r.setVisibility(4);
        AppCompatTextView appCompatTextView = uw4Var.v;
        int i2 = ((a) D()).k;
        if (i2 != 2) {
            string = i2 != 3 ? getString(R.string.transaction_history) : getString(R.string.bonus_history);
        } else {
            string = getString(R.string.episodes_unlocked);
        }
        appCompatTextView.setText(string);
        goa.n(new uo8(this, 1), uw4Var.q);
        int i3 = ((a) D()).k;
        if (i3 != 2) {
            string2 = i3 != 3 ? getString(R.string.empty_patment_record_des) : getString(R.string.empty_bonus_record_des);
        } else {
            string2 = getString(R.string.empty_unlock_record_des);
        }
        loadFailView.setEmptyErrorMsg(string2);
        loadFailView.setOnClickRefresh(new uo8(this, 2));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) D()).g);
        observableListMultiTypeAdapter.register(RecordDetail.class, (ItemViewDelegate) new xo8(this, ((a) D()).k));
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) this.E.getValue());
        ((r9) C()).s.setAdapter(observableListMultiTypeAdapter);
        ((r9) C()).s.setLayoutManager(new LinearLayoutManager(this));
        ((r9) C()).r.B = false;
        ((r9) C()).r.A(true);
        ((r9) C()).r.D(new RefreshFooterView(this, null));
        ((r9) C()).r.C(new da8(this, 7));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((a) D()).g("main_scene", ((a) D()).k == 1 ? "transaction_history" : "episodes_unlocked");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", ((a) D()).k == 1 ? "transaction_history" : "episodes_unlocked", this.D, null, false, null, null, 120);
        lt8.a.s1(((a) D()).k == 1 ? "transaction_history" : "episodes_unlocked");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
