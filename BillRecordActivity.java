package com.newleaf.app.android.victor.profile.wallet.bill;

import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.BillRecordFirstContentModel;
import com.newleaf.app.android.victor.bean.BillRecordLastContentModel;
import com.newleaf.app.android.victor.bean.BillRecordMiddleContentModel;
import com.newleaf.app.android.victor.bean.BillRecordTitleModel;
import com.newleaf.app.android.victor.profile.wallet.bill.BillRecordActivity;
import com.newleaf.app.android.victor.profile.wallet.bill.viewmodel.a;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.aa;
import defpackage.al0;
import defpackage.bl0;
import defpackage.c0;
import defpackage.c94;
import defpackage.ca;
import defpackage.cl0;
import defpackage.dl0;
import defpackage.ed8;
import defpackage.el0;
import defpackage.fb;
import defpackage.fd8;
import defpackage.goa;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.o57;
import defpackage.o6;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.uw4;
import defpackage.xxa;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/wallet/bill/BillRecordActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lo6;", "Lcom/newleaf/app/android/victor/profile/wallet/bill/viewmodel/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BillRecordActivity extends BaseVMActivity<o6, a> {
    public static final /* synthetic */ int H = 0;
    public final Lazy E;
    public final ca F;
    public final ca G;

    public BillRecordActivity() {
        super(0);
        this.E = kotlin.a.b(new tk0(this, 2));
        this.F = registerForActivityResult(new aa(1), new sk0(this, 1));
        this.G = registerForActivityResult(new aa(2), new sk0(this, 2));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_bill_record_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        if (!c94.b(this)) {
            ((a) D()).f2310h.add(ed8.a);
        }
        ((a) D()).j((3 & 1) != 0, false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        o6 o6Var = (o6) C();
        uw4 uw4Var = o6Var.u;
        FrameLayout frameLayout = uw4Var.r;
        frameLayout.getClass();
        frameLayout.setVisibility(4);
        uw4Var.v.setText(getString(xxa.a.n0() ? R.string.coins_bonus_history : R.string.coins_history));
        goa.n(new tk0(this, 1), uw4Var.q);
        goa.n(new c0(12, this, o6Var), o6Var.w);
        ((o6) C()).r.setEmptyErrorMsg(getString(R.string.no_transaction_records));
        ((o6) C()).r.setOnClickRefresh(new tk0(this, 3));
        SmartRefreshLayout smartRefreshLayout = ((o6) C()).s;
        smartRefreshLayout.D(new RefreshFooterView(this, null));
        smartRefreshLayout.B = false;
        smartRefreshLayout.A(true);
        smartRefreshLayout.L = false;
        smartRefreshLayout.K = false;
        smartRefreshLayout.C(new sk0(this, 0));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((a) D()).f2310h);
        observableListMultiTypeAdapter.register(BillRecordTitleModel.class, (ItemViewDelegate) new el0(this, 4, R.layout.item_bill_record_title_layout));
        observableListMultiTypeAdapter.register(BillRecordFirstContentModel.class, (ItemViewDelegate) new al0(this, 4, R.layout.item_bill_record_first_content));
        observableListMultiTypeAdapter.register(BillRecordMiddleContentModel.class, (ItemViewDelegate) new dl0(this, 4, R.layout.item_bill_record_middle_content));
        observableListMultiTypeAdapter.register(BillRecordLastContentModel.class, (ItemViewDelegate) new cl0(this, 4, R.layout.item_bill_record_last_content));
        observableListMultiTypeAdapter.register(ed8.class, (ItemViewDelegate) new fd8(this, "scene_coins_history", new tk0(this, 0)));
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) this.E.getValue());
        ((o6) C()).t.setNestedScrollingEnabled(false);
        ((o6) C()).t.setItemAnimator(null);
        ((o6) C()).t.setAdapter(observableListMultiTypeAdapter);
        ((o6) C()).t.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = ((o6) C()).t;
        recyclerView.getClass();
        lb0.Y(recyclerView, new bl0((a) D(), 0));
        lt8.a.T("coins_show");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 0;
        ((a) D()).j.observe(this, new fb(6, new Function1(this) { // from class: uk0
            public final /* synthetic */ BillRecordActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                BillRecordActivity billRecordActivity = this.b;
                switch (i3) {
                    case 0:
                        UIStatus uIStatus = (UIStatus) obj;
                        int i4 = BillRecordActivity.H;
                        int i5 = uIStatus == null ? -1 : vk0.$EnumSwitchMapping$0[uIStatus.ordinal()];
                        if (i5 == 1) {
                            ((o6) billRecordActivity.C()).r.k();
                        } else if (i5 == 2) {
                            ((o6) billRecordActivity.C()).r.f();
                        } else if (i5 == 3) {
                            ((o6) billRecordActivity.C()).r.h();
                        } else if (i5 != 4) {
                            ((o6) billRecordActivity.C()).r.i();
                        } else {
                            ((o6) billRecordActivity.C()).r.i();
                        }
                        break;
                    case 1:
                        int i6 = BillRecordActivity.H;
                        ((o6) billRecordActivity.C()).s.r(true);
                        break;
                    default:
                        int i7 = BillRecordActivity.H;
                        if (((Boolean) obj).booleanValue()) {
                            ((o6) billRecordActivity.C()).s.A(true);
                        } else {
                            ((o6) billRecordActivity.C()).s.A(false);
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        final int i3 = 1;
        ((a) D()).k.observe(this, new fb(6, new Function1(this) { // from class: uk0
            public final /* synthetic */ BillRecordActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                BillRecordActivity billRecordActivity = this.b;
                switch (i4) {
                    case 0:
                        UIStatus uIStatus = (UIStatus) obj;
                        int i5 = BillRecordActivity.H;
                        int i6 = uIStatus == null ? -1 : vk0.$EnumSwitchMapping$0[uIStatus.ordinal()];
                        if (i6 == 1) {
                            ((o6) billRecordActivity.C()).r.k();
                        } else if (i6 == 2) {
                            ((o6) billRecordActivity.C()).r.f();
                        } else if (i6 == 3) {
                            ((o6) billRecordActivity.C()).r.h();
                        } else if (i6 != 4) {
                            ((o6) billRecordActivity.C()).r.i();
                        } else {
                            ((o6) billRecordActivity.C()).r.i();
                        }
                        break;
                    case 1:
                        int i7 = BillRecordActivity.H;
                        ((o6) billRecordActivity.C()).s.r(true);
                        break;
                    default:
                        int i8 = BillRecordActivity.H;
                        if (((Boolean) obj).booleanValue()) {
                            ((o6) billRecordActivity.C()).s.A(true);
                        } else {
                            ((o6) billRecordActivity.C()).s.A(false);
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        final int i4 = 2;
        ((a) D()).l.observe(this, new fb(6, new Function1(this) { // from class: uk0
            public final /* synthetic */ BillRecordActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                BillRecordActivity billRecordActivity = this.b;
                switch (i5) {
                    case 0:
                        UIStatus uIStatus = (UIStatus) obj;
                        int i6 = BillRecordActivity.H;
                        int i7 = uIStatus == null ? -1 : vk0.$EnumSwitchMapping$0[uIStatus.ordinal()];
                        if (i7 == 1) {
                            ((o6) billRecordActivity.C()).r.k();
                        } else if (i7 == 2) {
                            ((o6) billRecordActivity.C()).r.f();
                        } else if (i7 == 3) {
                            ((o6) billRecordActivity.C()).r.h();
                        } else if (i7 != 4) {
                            ((o6) billRecordActivity.C()).r.i();
                        } else {
                            ((o6) billRecordActivity.C()).r.i();
                        }
                        break;
                    case 1:
                        int i8 = BillRecordActivity.H;
                        ((o6) billRecordActivity.C()).s.r(true);
                        break;
                    default:
                        int i9 = BillRecordActivity.H;
                        if (((Boolean) obj).booleanValue()) {
                            ((o6) billRecordActivity.C()).s.A(true);
                        } else {
                            ((o6) billRecordActivity.C()).s.A(false);
                        }
                        break;
                }
                return Unit.a;
            }
        }));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((a) D()).g("main_scene", "coins_history");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "coins_history", this.D, null, false, null, null, 120);
        lt8.a.s1("coins_history");
    }
}
