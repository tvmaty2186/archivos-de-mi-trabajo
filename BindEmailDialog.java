package com.newleaf.app.android.victor.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.w;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.bean.PaymentProcessEmailBindSwitch;
import com.newleaf.app.android.victor.bean.UserInfo;
import defpackage.dm0;
import defpackage.em0;
import defpackage.fb;
import defpackage.fm0;
import defpackage.goa;
import defpackage.lt8;
import defpackage.w34;
import defpackage.xi0;
import defpackage.xxa;
import defpackage.z4;
import defpackage.zi2;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/BindEmailDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Lzi2;", "Lcom/newleaf/app/android/victor/rewards/a;", "<init>", "()V", "hw6", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BindEmailDialog extends BaseVMDialogFragment<zi2, com.newleaf.app.android.victor.rewards.a> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f1948h;
    public boolean k;
    public final Lazy g = kotlin.a.b(new dm0(this, 0));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1949i = "";
    public String j = "";

    public static final void F(BindEmailDialog bindEmailDialog, w wVar) {
        wVar.getClass();
        try {
            Field declaredField = BindEmailDialog.class.getDeclaredField("mDismissed");
            declaredField.getClass();
            declaredField.setAccessible(true);
            declaredField.set(bindEmailDialog, Boolean.FALSE);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
        try {
            Field declaredField2 = BindEmailDialog.class.getDeclaredField("mShownByMe");
            declaredField2.getClass();
            declaredField2.setAccessible(true);
            declaredField2.set(bindEmailDialog, Boolean.TRUE);
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
        } catch (NoSuchFieldException e4) {
            e4.printStackTrace();
        }
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(wVar);
        aVar.c(0, bindEmailDialog, "BindEmailDialog", 1);
        aVar.f(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void C() {
        ((com.newleaf.app.android.victor.rewards.a) p()).g.observe(this, new fb(8, new fm0(this, 1)));
        ((com.newleaf.app.android.victor.rewards.a) p()).f2317h.observe(this, new fb(8, new fm0(this, 2)));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int m() {
        return 17;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int n() {
        return -2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Function0 function0 = this.f1948h;
        if (function0 != null) {
            function0.invoke();
        }
        this.f1948h = null;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.dialog_bind_email;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int s() {
        return R.style.commonDialog;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int t() {
        return -2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("_scene_name", "");
            string.getClass();
            this.f1949i = string;
            String string2 = arguments.getString("_page_name", "");
            string2.getClass();
            this.j = string2;
        }
        lt8.a.e(null, "show", this.f1949i, this.j);
        Dialog dialog = getDialog();
        int i2 = 0;
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        UserInfo userInfoB = xxa.a.B();
        int bonus = (userInfoB == null || (paymentProcessEmailBindSwitch = userInfoB.getPaymentProcessEmailBindSwitch()) == null) ? 0 : paymentProcessEmailBindSwitch.getBonus();
        Locale locale = Locale.ENGLISH;
        String string3 = getString(R.string.d_bonus);
        string3.getClass();
        int i3 = 1;
        List listSplit$default = StringsKt__StringsKt.split$default(String.format(locale, string3, Arrays.copyOf(new Object[]{Integer.valueOf(bonus)}, 1)), new String[]{String.valueOf(bonus)}, false, 0, 6, null);
        AppCompatTextView appCompatTextView = ((zi2) o()).x;
        appCompatTextView.getClass();
        w34.k(appCompatTextView, new em0(listSplit$default, bonus));
        AppCompatEditText appCompatEditText = ((zi2) o()).r;
        appCompatEditText.getClass();
        goa.a(appCompatEditText, new fm0(this, i2));
        goa.n(new dm0(this, i3), ((zi2) o()).w);
        goa.n(new dm0(this, 2), ((zi2) o()).s);
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnCancelListener(new xi0(this, i3));
        }
        ((zi2) o()).r.postDelayed(new z4(this, 24), 350L);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final Class w() {
        return com.newleaf.app.android.victor.rewards.a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void u() {
    }
}
