package com.facebook.react.modules.dialog;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.di;
import defpackage.ef8;
import defpackage.ei;
import defpackage.fi;
import defpackage.rk2;
import defpackage.yzb;
import defpackage.zh;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/facebook/react/modules/dialog/AlertFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroid/content/DialogInterface$OnClickListener;", "<init>", "()V", "fi", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"fragment_subclass_nonempty_constructor"})
public final class AlertFragment extends DialogFragment implements DialogInterface.OnClickListener {
    public final rk2 a;

    public AlertFragment(rk2 rk2Var, Bundle bundle) {
        this.a = rk2Var;
        setArguments(bundle);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        dialogInterface.getClass();
        rk2 rk2Var = this.a;
        if (rk2Var != null) {
            rk2Var.onClick(dialogInterface, i2);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        Bundle bundleRequireArguments = requireArguments();
        bundleRequireArguments.getClass();
        TypedArray typedArrayObtainStyledAttributes = fragmentActivityRequireActivity.obtainStyledAttributes(ef8.k);
        typedArrayObtainStyledAttributes.getClass();
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        if (!zHasValue) {
            AlertDialog.Builder builder = new AlertDialog.Builder(fragmentActivityRequireActivity);
            if (bundleRequireArguments.containsKey("title")) {
                String string = bundleRequireArguments.getString("title");
                yzb.f(string);
                builder.setCustomTitle(fi.a(fragmentActivityRequireActivity, string));
            }
            if (bundleRequireArguments.containsKey("button_positive")) {
                builder.setPositiveButton(bundleRequireArguments.getString("button_positive"), this);
            }
            if (bundleRequireArguments.containsKey("button_negative")) {
                builder.setNegativeButton(bundleRequireArguments.getString("button_negative"), this);
            }
            if (bundleRequireArguments.containsKey("button_neutral")) {
                builder.setNeutralButton(bundleRequireArguments.getString("button_neutral"), this);
            }
            if (bundleRequireArguments.containsKey("message")) {
                builder.setMessage(bundleRequireArguments.getString("message"));
            }
            if (bundleRequireArguments.containsKey("items")) {
                builder.setItems(bundleRequireArguments.getCharSequenceArray("items"), this);
            }
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.getClass();
            return alertDialogCreate;
        }
        di diVar = new di(fragmentActivityRequireActivity);
        boolean zContainsKey = bundleRequireArguments.containsKey("title");
        zh zhVar = diVar.a;
        if (zContainsKey) {
            String string2 = bundleRequireArguments.getString("title");
            yzb.f(string2);
            zhVar.e = fi.a(fragmentActivityRequireActivity, string2);
        }
        if (bundleRequireArguments.containsKey("button_positive")) {
            zhVar.g = bundleRequireArguments.getString("button_positive");
            zhVar.f4737h = this;
        }
        if (bundleRequireArguments.containsKey("button_negative")) {
            zhVar.f4738i = bundleRequireArguments.getString("button_negative");
            zhVar.j = this;
        }
        if (bundleRequireArguments.containsKey("button_neutral")) {
            zhVar.k = bundleRequireArguments.getString("button_neutral");
            zhVar.l = this;
        }
        if (bundleRequireArguments.containsKey("message")) {
            zhVar.f = bundleRequireArguments.getString("message");
        }
        if (bundleRequireArguments.containsKey("items")) {
            zhVar.n = bundleRequireArguments.getCharSequenceArray("items");
            zhVar.p = this;
        }
        ei eiVarCreate = diVar.create();
        eiVarCreate.getClass();
        return eiVarCreate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        rk2 rk2Var = this.a;
        if (rk2Var != null) {
            rk2Var.onDismiss(dialogInterface);
        }
    }

    public AlertFragment() {
        this.a = null;
    }
}
