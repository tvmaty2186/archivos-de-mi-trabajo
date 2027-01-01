package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.base.UIStatus;
import defpackage.je2;
import defpackage.nd2;
import defpackage.qc4;
import defpackage.wd2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ a(Fragment fragment, int i2) {
        this.a = i2;
        this.b = fragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer num;
        int i2 = this.a;
        Fragment fragment = this.b;
        switch (i2) {
            case 0:
                DeleteAccountConfirmDialog deleteAccountConfirmDialog = (DeleteAccountConfirmDialog) fragment;
                deleteAccountConfirmDialog.f2287i = true;
                deleteAccountConfirmDialog.y();
                b.p("confirm_click", "delete_double_check", "final_confirm_popup", null, null);
                b bVarY = deleteAccountConfirmDialog.y();
                if (!bVarY.C && !bVarY.B && (num = (Integer) bVarY.g.getValue()) != null && num.intValue() == 0) {
                    ArrayList arrayListM = bVarY.m();
                    String json = arrayListM == null ? null : qc4.a.toJson(arrayListM);
                    if (json == null) {
                        bVarY.q.postValue(UIStatus.STATE_REQUEST_ERROR);
                    } else {
                        bVarY.C = true;
                        bVarY.q.postValue(UIStatus.STATE_SHOW_LOADING);
                        bVarY.h("api/video/user/deleteAccount", new je2(bVarY, 1), new DeleteAccountViewModelV2$deleteAccountByDialog$2(bVarY, json, null));
                    }
                }
                deleteAccountConfirmDialog.dismissAllowingStateLoss();
                break;
            default:
                DeleteAccountConfirmFragmentV2 deleteAccountConfirmFragmentV2 = (DeleteAccountConfirmFragmentV2) fragment;
                deleteAccountConfirmFragmentV2.v();
                b.p("confirm_click", "delete_double_check", "main_page", null, null);
                if (deleteAccountConfirmFragmentV2.v().y >= deleteAccountConfirmFragmentV2.v().z) {
                    Context context = deleteAccountConfirmFragmentV2.getContext();
                    if (context != null) {
                        new wd2(context, new nd2(deleteAccountConfirmFragmentV2, 4)).show();
                    }
                } else {
                    b bVarV = deleteAccountConfirmFragmentV2.v();
                    if (!bVarV.B && !bVarV.C) {
                        bVarV.B = true;
                        bVarV.q.postValue(UIStatus.STATE_SHOW_LOADING);
                        bVarV.h("api/video/user/getDeleteAccountInfo,api/video/user/deleteAccount", new je2(bVarV, 2), new DeleteAccountViewModelV2$checkDeleteAccountBeforeSubmit$2(bVarV, null));
                    }
                }
                break;
        }
        return Unit.a;
    }
}
