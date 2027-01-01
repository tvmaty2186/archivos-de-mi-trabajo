package com.newleaf.app.android.victor.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseToastVMDialogFragment;
import defpackage.goa;
import defpackage.ik2;
import defpackage.x57;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/ToastDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseToastVMDialogFragment;", "Lik2;", "Lx57;", "<init>", "()V", "mf9", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ToastDialog extends BaseToastVMDialogFragment<ik2, x57> {
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseToastVMDialogFragment
    public final int F() {
        Bundle arguments = getArguments();
        int i2 = arguments != null ? arguments.getInt("key_toast_margin_bottom", -1) : -1;
        return i2 >= 0 ? i2 : super.F();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseToastVMDialogFragment
    /* JADX INFO: renamed from: I */
    public final long getN() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getLong("key_toast_duration", 3300L);
        }
        return 3300L;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseToastVMDialogFragment, com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int m() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("key_toast_centered")) {
            return super.m();
        }
        return 17;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseToastVMDialogFragment, com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Dialog dialog;
        Window window;
        super.onStart();
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("key_toast_centered") || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.gravity = 17;
        attributes.windowAnimations = 0;
        window.setAttributes(attributes);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.dialog_fragment_toast;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        ImageView imageView;
        Bundle arguments = getArguments();
        int i2 = arguments != null ? arguments.getInt("key_toast_layout", 0) : 0;
        if (i2 == 0) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                ik2 ik2Var = (ik2) o();
                AppCompatImageView appCompatImageView = ik2Var.q;
                int i3 = arguments2.getInt("key_toast_icon", 0);
                if (i3 > 0) {
                    appCompatImageView.getClass();
                    goa.s(appCompatImageView);
                    appCompatImageView.setImageResource(i3);
                }
                ik2Var.r.setText(arguments2.getString("key_toast_msg", ""));
                return;
            }
            return;
        }
        View view = ((ik2) o()).d;
        view.getClass();
        ViewGroup viewGroup = (ViewGroup) view;
        View viewInflate = getLayoutInflater().inflate(i2, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(android.R.id.message);
        if (textView != null) {
            Bundle arguments3 = getArguments();
            textView.setText(arguments3 != null ? arguments3.getString("key_toast_msg", "") : null);
        }
        Bundle arguments4 = getArguments();
        int i4 = arguments4 != null ? arguments4.getInt("key_toast_icon", 0) : 0;
        if (i4 > 0 && (imageView = (ImageView) viewInflate.findViewById(R.id.img_icon)) != null) {
            imageView.setVisibility(0);
            imageView.setImageResource(i4);
        }
        viewGroup.removeAllViews();
        viewGroup.addView(viewInflate);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final Class w() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void C() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void u() {
    }
}
