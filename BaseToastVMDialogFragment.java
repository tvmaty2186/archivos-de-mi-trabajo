package com.newleaf.app.android.victor.base.mvvm;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import android.view.WindowManager;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.a;
import com.newleaf.app.android.victor.dialog.VictorNoticeDialog;
import defpackage.goa;
import defpackage.w7b;
import defpackage.z4;
import defpackage.z69;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/base/mvvm/BaseToastVMDialogFragment;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/base/mvvm/a;", "VM", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "<init>", "()V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseToastVMDialogFragment<B extends w7b, VM extends a> extends BaseVMDialogFragment<B, VM> {
    public final z4 g = new z4(this, 23);

    public int F() {
        return goa.e(10.0f) + goa.e(56.0f) + z69.e();
    }

    /* JADX INFO: renamed from: I */
    public long getN() {
        return 3300L;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public int m() {
        return !(this instanceof VictorNoticeDialog) ? 81 : 49;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int n() {
        return -2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.TransparentDialogTheme);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        AppConfig appConfig = AppConfig.INSTANCE;
        Handler mainHandler = appConfig.getMainHandler();
        z4 z4Var = this.g;
        if (mainHandler != null) {
            mainHandler.removeCallbacks(z4Var);
        }
        Handler mainHandler2 = appConfig.getMainHandler();
        if (mainHandler2 != null) {
            mainHandler2.postDelayed(z4Var, getN());
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        Window window3;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        if (this instanceof VictorNoticeDialog) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = goa.e(18.0f) + z69.b;
            attributes.gravity = 49;
            attributes.height = -2;
            attributes.windowAnimations = R.style.DialogTopAnimation;
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
                window2.setAttributes(attributes);
            }
        } else {
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            attributes2.x = 0;
            attributes2.y = F();
            attributes2.gravity = 81;
            attributes2.height = -2;
            attributes2.windowAnimations = R.style.DialogAnimation2;
            Dialog dialog3 = getDialog();
            if (dialog3 != null && (window3 = dialog3.getWindow()) != null) {
                window3.setAttributes(attributes2);
            }
        }
        window.setFlags(32, 32);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int s() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int t() {
        return -1;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final boolean x() {
        return false;
    }

    public void H() {
    }
}
