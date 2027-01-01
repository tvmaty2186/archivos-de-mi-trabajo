package com.newleaf.app.android.victor.profile.wallet;

import android.os.Build;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.profile.wallet.BonusValidityRecordActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.aa;
import defpackage.b0;
import defpackage.c94;
import defpackage.ca;
import defpackage.ed8;
import defpackage.f0;
import defpackage.fd8;
import defpackage.goa;
import defpackage.lt8;
import defpackage.mf9;
import defpackage.o57;
import defpackage.to0;
import defpackage.uo0;
import defpackage.v6;
import defpackage.vo0;
import defpackage.xxa;
import defpackage.y9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/wallet/BonusValidityRecordActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lv6;", "Lvo0;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BonusValidityRecordActivity extends BaseVMActivity<v6, vo0> {
    public static final /* synthetic */ int H = 0;
    public final ca E;
    public final ca F;
    public boolean G;

    public BonusValidityRecordActivity() {
        super(0);
        final int i2 = 0;
        this.E = registerForActivityResult(new aa(1), new y9(this) { // from class: so0
            public final /* synthetic */ BonusValidityRecordActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int i3 = i2;
                ed8 ed8Var = ed8.a;
                BonusValidityRecordActivity bonusValidityRecordActivity = this.b;
                switch (i3) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        int i4 = BonusValidityRecordActivity.H;
                        if (Build.VERSION.SDK_INT >= 33) {
                            boolean zH = i7.h(bonusValidityRecordActivity, "android.permission.POST_NOTIFICATIONS");
                            if (zBooleanValue) {
                                ((vo0) bonusValidityRecordActivity.D()).g.remove(ed8Var);
                            } else if (!zH) {
                                bonusValidityRecordActivity.F.b(c94.p(bonusValidityRecordActivity));
                            }
                        }
                        break;
                    default:
                        int i5 = BonusValidityRecordActivity.H;
                        ((ActivityResult) obj).getClass();
                        if (c94.b(bonusValidityRecordActivity)) {
                            ((vo0) bonusValidityRecordActivity.D()).g.remove(ed8Var);
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        this.F = registerForActivityResult(new aa(2), new y9(this) { // from class: so0
            public final /* synthetic */ BonusValidityRecordActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.y9
            public final void onActivityResult(Object obj) {
                int i4 = i3;
                ed8 ed8Var = ed8.a;
                BonusValidityRecordActivity bonusValidityRecordActivity = this.b;
                switch (i4) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        int i5 = BonusValidityRecordActivity.H;
                        if (Build.VERSION.SDK_INT >= 33) {
                            boolean zH = i7.h(bonusValidityRecordActivity, "android.permission.POST_NOTIFICATIONS");
                            if (zBooleanValue) {
                                ((vo0) bonusValidityRecordActivity.D()).g.remove(ed8Var);
                            } else if (!zH) {
                                bonusValidityRecordActivity.F.b(c94.p(bonusValidityRecordActivity));
                            }
                        }
                        break;
                    default:
                        int i6 = BonusValidityRecordActivity.H;
                        ((ActivityResult) obj).getClass();
                        if (c94.b(bonusValidityRecordActivity)) {
                            ((vo0) bonusValidityRecordActivity.D()).g.remove(ed8Var);
                        }
                        break;
                }
            }
        });
        this.G = true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_bonus_validity_record;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        if (!c94.b(this)) {
            ((vo0) D()).g.add(ed8.a);
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((vo0) D()).g);
        observableListMultiTypeAdapter.register(ed8.class, (ItemViewDelegate) new fd8(this, "scene_coins_validity", new to0(this, 1)));
        observableListMultiTypeAdapter.register(Account.WillExpireBonusInfo.class, (ItemViewDelegate) new uo0(this, observableListMultiTypeAdapter));
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(this, 4, R.layout.foot_view_no_more_data_layout));
        ((v6) C()).r.setLayoutManager(new LinearLayoutManager(this));
        ((v6) C()).r.setAdapter(observableListMultiTypeAdapter);
        vo0 vo0Var = (vo0) D();
        vo0Var.b.setValue(1);
        vo0Var.h("api/comm/profile/rewardCoins", new b0(vo0Var, 29), new BonusValidityRecordModel$refreshUserInfo$2(vo0Var, null));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        ImageView imageView = ((v6) C()).s.r;
        imageView.getClass();
        imageView.setVisibility(4);
        goa.n(new to0(this, 0), ((v6) C()).s.q);
        TextView textView = ((v6) C()).s.w;
        l lVar = xxa.a;
        textView.setText(lVar.n0() ? getString(R.string.bonus_validity) : getString(R.string.bonus_validity_record));
        ((v6) C()).q.setShowButtonToEmpty(true);
        ((v6) C()).q.setEmptyButtonText(getString(lVar.n0() ? R.string.btn_text_earn_bonus : R.string.btn_text_earn_rewards));
        ((v6) C()).q.setEmptyErrorMsg(getString(lVar.n0() ? R.string.empty_bonus_error_msg : R.string.empty_coins_error_msg));
        ((v6) C()).q.setOnClickRefresh(new Function0() { // from class: com.newleaf.app.android.victor.profile.wallet.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = BonusValidityRecordActivity.H;
                BonusValidityRecordActivity bonusValidityRecordActivity = this.a;
                if (((v6) bonusValidityRecordActivity.C()).q.getAndroidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String() == LoadFailView.Status.EMPTY) {
                    int i3 = EarnRewardsActivity.H;
                    mf9.m(bonusValidityRecordActivity, "coins_history", null, 28);
                    lt8.a.T("earn_bonus_click");
                } else {
                    vo0 vo0Var = (vo0) bonusValidityRecordActivity.D();
                    vo0Var.b.setValue(1);
                    vo0Var.h("api/comm/profile/rewardCoins", new b0(vo0Var, 29), new BonusValidityRecordModel$refreshUserInfo$2(vo0Var, null));
                }
                return Unit.a;
            }
        });
        lt8.a.T("bonus_show");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return vo0.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((vo0) D()).b.observe(this, new f0(8, new b0(this, 28)));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        c cVar = lt8.a;
        cVar.s1("bonus_validity_record");
        cVar.a0("main_scene", "bonus_validity_record", 0, this.G ? this.D : "", "", null, null);
        this.G = false;
    }
}
