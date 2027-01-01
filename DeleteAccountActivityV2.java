package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.fb;
import defpackage.jd2;
import defpackage.k7;
import defpackage.r34;
import defpackage.xa;
import defpackage.y02;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountActivityV2;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lk7;", "Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/b;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeleteAccountActivityV2 extends BaseVMActivity<k7, b> {
    public static final /* synthetic */ int E = 0;

    public DeleteAccountActivityV2() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_delete_account_v2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        r34.g(getOnBackPressedDispatcher(), this, new jd2(this, 0));
        if (getSupportFragmentManager().C(R.id.delete_account_fragment_container) == null) {
            L();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return b.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(this, new xa(this, 9));
        ((b) D()).s.observe(this, new fb(17, new jd2(this, 1)));
        ((b) D()).f2284h.observe(this, new fb(17, new jd2(this, 2)));
    }

    public final void K() {
        if (isFinishing() || getSupportFragmentManager().N()) {
            return;
        }
        if (getSupportFragmentManager().C(R.id.delete_account_fragment_container) instanceof DeleteAccountConfirmFragmentV2) {
            ((b) D()).v = false;
            return;
        }
        ((b) D()).E = true;
        w supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.a aVarG = y02.g(supportFragmentManager, supportFragmentManager);
        aVarG.d(R.id.delete_account_fragment_container, new DeleteAccountConfirmFragmentV2(), "delete_account_confirm_v2");
        aVarG.f(false);
        ((b) D()).v = false;
    }

    public final void L() {
        if (isFinishing() || getSupportFragmentManager().N() || (getSupportFragmentManager().C(R.id.delete_account_fragment_container) instanceof DeleteAccountReasonFragmentV2)) {
            return;
        }
        w supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.a aVarG = y02.g(supportFragmentManager, supportFragmentManager);
        aVarG.d(R.id.delete_account_fragment_container, new DeleteAccountReasonFragmentV2(), "delete_account_reason_v2");
        aVarG.f(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (((b) D()).v) {
            K();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
    }
}
