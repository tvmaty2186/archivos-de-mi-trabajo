package com.newleaf.app.android.victor.paylib.dialog;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import defpackage.il2;
import defpackage.jr0;
import defpackage.ks6;
import defpackage.l25;
import defpackage.rv;
import defpackage.u8b;
import defpackage.zo6;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/paylib/dialog/PaymentProtectionDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lil2;", "<init>", "()V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaymentProtectionDialog extends BaseBottomDialog<il2> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ReportBean f2158i;
    public boolean j;

    public PaymentProtectionDialog() {
        this.e = false;
        this.f = true;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        View view;
        Window window;
        WindowManager.LayoutParams attributes;
        il2 il2Var;
        FrameLayout frameLayout;
        rv.Y(this, new ks6(this, 18));
        FragmentActivity activity = getActivity();
        if (activity != null && u8b.m(activity) && (il2Var = (il2) this.c) != null && (frameLayout = il2Var.r) != null) {
            jr0.L(new l25(this, 17), frameLayout);
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.dimAmount = 0.65f;
        }
        il2 il2Var2 = (il2) this.c;
        if (il2Var2 == null || (view = il2Var2.d) == null) {
            return;
        }
        view.post(new zo6(this, 21));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_payment_protection_layout;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
