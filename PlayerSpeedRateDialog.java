package com.newleaf.app.android.victor.player.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment;
import defpackage.bz7;
import defpackage.gb6;
import defpackage.goa;
import defpackage.h72;
import defpackage.l25;
import defpackage.ql2;
import defpackage.rv;
import defpackage.u8b;
import defpackage.x57;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/PlayerSpeedRateDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BottomSheetVMDialogFragment;", "Lql2;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayerSpeedRateDialog extends BottomSheetVMDialogFragment<ql2, x57> {
    public Function1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f2193h;
    public int j;
    public int l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2194i = 1.0f;
    public boolean k = true;
    public final gb6 m = new gb6(this);

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int m() {
        return 0;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        Function0 function0 = this.f2193h;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setDimAmount(0.0f);
        if (this.j == 1) {
            u8b.l(window);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int s() {
        return R.layout.dialog_player_speed;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void t() {
        FragmentActivity activity = getActivity();
        int i2 = 1;
        if (activity != null && u8b.n(activity)) {
            i2 = 2;
        }
        this.l = i2;
        rv.Y(this, new bz7(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void u() {
        l();
        rv.Y(this, new bz7(this, 1));
        goa.n(new l25(this, 23), ((ql2) o()).q);
        ((ql2) o()).r.setDefaultPosition(this.f2194i);
        ((ql2) o()).r.setOnClickListener(new h72(7));
        ((ql2) o()).r.setChangeCallbackListener(this.m);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final Class v() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void w() {
    }
}
