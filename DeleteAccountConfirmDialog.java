package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import android.content.DialogInterface;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmDialog;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.b;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.goa;
import defpackage.ld2;
import defpackage.op0;
import defpackage.rv;
import defpackage.tv;
import defpackage.vj2;
import defpackage.wq8;
import defpackage.zab;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountConfirmDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lvj2;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeleteAccountConfirmDialog extends BaseBottomDialog<vj2> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zab f2286h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2287i;
    public boolean j;
    public boolean k;

    public DeleteAccountConfirmDialog() {
        final Function0 function0 = null;
        this.f2286h = new zab(wq8.a(b.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.e = false;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        if (!this.f2287i && !this.k) {
            this.k = true;
            y();
            b.p("close", "delete_double_check", "final_confirm_popup", null, null);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        vj2 vj2Var = (vj2) this.c;
        if (vj2Var == null) {
            return;
        }
        final int i2 = 1;
        if (!this.j) {
            this.j = true;
            y();
            b.p("show", "delete_double_check", "final_confirm_popup", null, null);
        }
        DeleteAccountNoticeInfo deleteAccountNoticeInfo = y().w;
        AppCompatTextView appCompatTextView = vj2Var.v;
        String title = deleteAccountNoticeInfo != null ? deleteAccountNoticeInfo.getTitle() : null;
        if (title == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        AppCompatTextView appCompatTextView2 = vj2Var.u;
        appCompatTextView2.getClass();
        final int i3 = 0;
        tv.g(this, appCompatTextView2, deleteAccountNoticeInfo, new Function0(this) { // from class: kd2
            public final /* synthetic */ DeleteAccountConfirmDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                DeleteAccountConfirmDialog deleteAccountConfirmDialog = this.b;
                switch (i4) {
                    case 0:
                        deleteAccountConfirmDialog.f2287i = true;
                        deleteAccountConfirmDialog.y();
                        b.p("sub_manage_click", "delete_double_check", "final_confirm_popup", null, null);
                        deleteAccountConfirmDialog.dismissAllowingStateLoss();
                        break;
                    case 1:
                        deleteAccountConfirmDialog.dismissAllowingStateLoss();
                        break;
                    default:
                        deleteAccountConfirmDialog.f2287i = true;
                        deleteAccountConfirmDialog.y();
                        b.p("cancel", "delete_double_check", "final_confirm_popup", null, null);
                        deleteAccountConfirmDialog.dismissAllowingStateLoss();
                        break;
                }
                return Unit.a;
            }
        });
        goa.n(new Function0(this) { // from class: kd2
            public final /* synthetic */ DeleteAccountConfirmDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                DeleteAccountConfirmDialog deleteAccountConfirmDialog = this.b;
                switch (i4) {
                    case 0:
                        deleteAccountConfirmDialog.f2287i = true;
                        deleteAccountConfirmDialog.y();
                        b.p("sub_manage_click", "delete_double_check", "final_confirm_popup", null, null);
                        deleteAccountConfirmDialog.dismissAllowingStateLoss();
                        break;
                    case 1:
                        deleteAccountConfirmDialog.dismissAllowingStateLoss();
                        break;
                    default:
                        deleteAccountConfirmDialog.f2287i = true;
                        deleteAccountConfirmDialog.y();
                        b.p("cancel", "delete_double_check", "final_confirm_popup", null, null);
                        deleteAccountConfirmDialog.dismissAllowingStateLoss();
                        break;
                }
                return Unit.a;
            }
        }, vj2Var.q);
        final int i4 = 2;
        goa.n(new Function0(this) { // from class: kd2
            public final /* synthetic */ DeleteAccountConfirmDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                DeleteAccountConfirmDialog deleteAccountConfirmDialog = this.b;
                switch (i5) {
                    case 0:
                        deleteAccountConfirmDialog.f2287i = true;
                        deleteAccountConfirmDialog.y();
                        b.p("sub_manage_click", "delete_double_check", "final_confirm_popup", null, null);
                        deleteAccountConfirmDialog.dismissAllowingStateLoss();
                        break;
                    case 1:
                        deleteAccountConfirmDialog.dismissAllowingStateLoss();
                        break;
                    default:
                        deleteAccountConfirmDialog.f2287i = true;
                        deleteAccountConfirmDialog.y();
                        b.p("cancel", "delete_double_check", "final_confirm_popup", null, null);
                        deleteAccountConfirmDialog.dismissAllowingStateLoss();
                        break;
                }
                return Unit.a;
            }
        }, vj2Var.s);
        goa.n(new a(this, i3), vj2Var.t);
        z(false);
        rv.Y(this, new op0(this, 27));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_delete_account_confirm_v2;
    }

    public final b y() {
        return (b) this.f2286h.getValue();
    }

    public final void z(boolean z) {
        try {
            m(z);
            vj2 vj2Var = (vj2) this.c;
            if (vj2Var == null) {
                return;
            }
            vj2Var.d.post(new ld2(0, vj2Var, this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
