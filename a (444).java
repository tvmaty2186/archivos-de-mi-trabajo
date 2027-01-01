package com.newleaf.app.android.victor.profile.setting.deleteaccount;

import com.newleaf.app.android.victor.R;
import defpackage.b0;
import defpackage.ie2;
import defpackage.mh;
import defpackage.op0;
import defpackage.rea;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseDeleteAccountActivity b;

    public /* synthetic */ a(BaseDeleteAccountActivity baseDeleteAccountActivity, int i2) {
        this.a = i2;
        this.b = baseDeleteAccountActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BaseDeleteAccountActivity baseDeleteAccountActivity = this.b;
        switch (i2) {
            case 0:
                AffirmDeleteAccountActivity affirmDeleteAccountActivity = (AffirmDeleteAccountActivity) baseDeleteAccountActivity;
                int i3 = AffirmDeleteAccountActivity.H;
                mh mhVar = (mh) affirmDeleteAccountActivity.D();
                mhVar.b.setValue(1);
                mhVar.h("api/video/user/deleteAccount", new b0(mhVar, 8), new AffirmDeleteAccountViewModel$startDeleteAccount$2(mhVar, null));
                b.k("confirm_click", "delete_double_check", ((mh) affirmDeleteAccountActivity.D()).n);
                break;
            default:
                DeleteAccountActivity deleteAccountActivity = (DeleteAccountActivity) baseDeleteAccountActivity;
                int i4 = DeleteAccountActivity.H;
                if (((ie2) deleteAccountActivity.D()).m) {
                    ie2 ie2Var = (ie2) deleteAccountActivity.D();
                    ie2Var.b.setValue(1);
                    ie2Var.h("api/video/user/deleteUserConfirm,api/video/user/deleteAccount", new op0(ie2Var, 28), new DeleteAccountViewModel$checkAndDelete$2(ie2Var, null));
                } else {
                    rea.i(deleteAccountActivity, deleteAccountActivity.getString(R.string.agree_check));
                }
                b.k("confirm_click", "delete_check", null);
                break;
        }
        return Unit.a;
    }
}
