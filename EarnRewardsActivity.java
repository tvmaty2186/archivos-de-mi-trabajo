package com.newleaf.app.android.victor.profile.rewards;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.rewards.WrapperEarnRewardsFragment;
import defpackage.h6;
import defpackage.xa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/rewards/EarnRewardsActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lh6;", "<init>", "()V", "mf9", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EarnRewardsActivity extends BaseActivity<h6> {
    public static final /* synthetic */ int H = 0;
    public boolean E;
    public int F;
    public WrapperEarnRewardsFragment G;

    public EarnRewardsActivity() {
        super(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_earn_rewards;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
        Intent intent = getIntent();
        this.E = intent != null ? intent.getBooleanExtra("fromPlayerFloating", false) : false;
        Intent intent2 = getIntent();
        this.F = intent2 != null ? intent2.getIntExtra("select_tab_index", 0) : 0;
        I();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void F() {
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new xa(this, 12));
    }

    public final void H() {
        try {
            WrapperEarnRewardsFragment wrapperEarnRewardsFragment = this.G;
            if (wrapperEarnRewardsFragment != null) {
                wrapperEarnRewardsFragment.v();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void I() {
        try {
            int i2 = this.F == 1 ? 1 : 0;
            Intent intent = getIntent();
            Parcelable parcelableExtra = intent != null ? intent.getParcelableExtra("argument_extra") : null;
            if (parcelableExtra == null) {
                parcelableExtra = null;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("argument_extra", parcelableExtra);
            bundle.putString("_pre_page_name", this.D);
            bundle.putBoolean("fromPlayerFloating", this.E);
            bundle.putInt("select_tab_index", i2);
            WrapperEarnRewardsFragment wrapperEarnRewardsFragment = new WrapperEarnRewardsFragment();
            wrapperEarnRewardsFragment.setArguments(bundle);
            this.G = wrapperEarnRewardsFragment;
            w supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            a aVar = new a(supportFragmentManager);
            WrapperEarnRewardsFragment wrapperEarnRewardsFragment2 = this.G;
            wrapperEarnRewardsFragment2.getClass();
            aVar.d(R.id.fl_container, wrapperEarnRewardsFragment2, null);
            aVar.f(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        setResult(105);
        super.finish();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
    }
}
