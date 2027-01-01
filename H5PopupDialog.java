package com.newleaf.app.android.victor.dialog.web;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.web.H5PopupDialog;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import defpackage.abc;
import defpackage.ds5;
import defpackage.fu;
import defpackage.goa;
import defpackage.ki1;
import defpackage.kk2;
import defpackage.ld4;
import defpackage.sd0;
import defpackage.u8b;
import defpackage.x57;
import defpackage.y02;
import defpackage.yt9;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/web/H5PopupDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Lkk2;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class H5PopupDialog extends BaseVMDialogFragment<kk2, x57> {
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WebFragment2 f1980h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public yt9 f1981i;
    public final Handler j = new Handler(Looper.getMainLooper());

    /* JADX WARN: Code duplicated, block: B:63:0x0191  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01ce, code lost:
    
        if (defpackage.lb0.d0(r4, r4, r7, r6, r11, r8) == r2) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object F(final com.newleaf.app.android.victor.dialog.web.H5PopupDialog r38, kotlin.coroutines.jvm.internal.ContinuationImpl r39) {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.web.H5PopupDialog.F(com.newleaf.app.android.victor.dialog.web.H5PopupDialog, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final boolean A() {
        return false;
    }

    public final void H() {
        J();
        if (isAdded()) {
            dismissAllowingStateLoss();
        }
    }

    public final void I() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        abc.H(window, false);
        window.addFlags(256);
        window.clearFlags(512);
        WindowManager.LayoutParams attributes = window.getAttributes();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            attributes.layoutInDisplayCutoutMode = 3;
            attributes.setFitInsetsTypes(0);
        } else if (i2 >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
    }

    public final void J() {
        yt9 yt9Var = this.f1981i;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.f1981i = null;
        this.j.removeCallbacksAndMessages(null);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int m() {
        return 17;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int n() {
        return -1;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Window window;
        configuration.getClass();
        if (y()) {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setLayout(-1, -1);
                window.setGravity(17);
                FragmentActivity activity = getActivity();
                if (activity == null || !u8b.m(activity)) {
                    u8b.x(window);
                } else {
                    u8b.j(window, true);
                }
            }
            I();
            View view = ((kk2) o()).d;
            ViewGroup.LayoutParams layoutParams = ((kk2) o()).d.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.b = true;
            w childFragmentManager = getChildFragmentManager();
            a aVarG = y02.g(childFragmentManager, childFragmentManager);
            List listF = getChildFragmentManager().c.f();
            listF.getClass();
            Iterator it = listF.iterator();
            while (it.hasNext()) {
                aVarG.k((Fragment) it.next());
            }
            aVarG.h();
            dismissAllowingStateLoss();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        fu fuVar = (fu) super.onCreateDialog(bundle);
        b bVar = fuVar.c;
        sd0 sd0Var = new sd0(this, 6);
        bVar.getClass();
        bVar.b(sd0Var);
        return fuVar;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        J();
        this.f1980h = null;
        this.a = false;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        J();
        super.onDismiss(dialogInterface);
        if (this.g) {
            this.g = false;
            LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY, Integer.TYPE).post(0);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        I();
        if (this.b || this.g) {
            return;
        }
        if ((getActivity() instanceof EpisodePlayerActivity) || (getActivity() instanceof InteractPlayerActivity)) {
            this.g = true;
            LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY, Integer.TYPE).post(1);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.dialog_h5_popup_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int s() {
        return R.style.TransparentDialogTheme;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int t() {
        return -1;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void u() {
        final int i2 = 0;
        Runnable runnable = new Runnable(this) { // from class: md4
            public final /* synthetic */ H5PopupDialog b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                H5PopupDialog h5PopupDialog = this.b;
                switch (i3) {
                    case 0:
                        LinearLayout linearLayout = ((kk2) h5PopupDialog.o()).q;
                        linearLayout.getClass();
                        linearLayout.setVisibility(0);
                        break;
                    case 1:
                        View view = ((kk2) h5PopupDialog.o()).s;
                        view.getClass();
                        view.setVisibility(0);
                        TextView textView = ((kk2) h5PopupDialog.o()).r;
                        textView.getClass();
                        textView.setVisibility(0);
                        break;
                    default:
                        rv.C("H5PopupDialog", "stage=render_timeout");
                        h5PopupDialog.H();
                        break;
                }
            }
        };
        Handler handler = this.j;
        handler.postDelayed(runnable, 500L);
        final int i3 = 1;
        handler.postDelayed(new Runnable(this) { // from class: md4
            public final /* synthetic */ H5PopupDialog b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                H5PopupDialog h5PopupDialog = this.b;
                switch (i4) {
                    case 0:
                        LinearLayout linearLayout = ((kk2) h5PopupDialog.o()).q;
                        linearLayout.getClass();
                        linearLayout.setVisibility(0);
                        break;
                    case 1:
                        View view = ((kk2) h5PopupDialog.o()).s;
                        view.getClass();
                        view.setVisibility(0);
                        TextView textView = ((kk2) h5PopupDialog.o()).r;
                        textView.getClass();
                        textView.setVisibility(0);
                        break;
                    default:
                        rv.C("H5PopupDialog", "stage=render_timeout");
                        h5PopupDialog.H();
                        break;
                }
            }
        }, 3000L);
        final int i4 = 2;
        handler.postDelayed(new Runnable(this) { // from class: md4
            public final /* synthetic */ H5PopupDialog b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i4;
                H5PopupDialog h5PopupDialog = this.b;
                switch (i5) {
                    case 0:
                        LinearLayout linearLayout = ((kk2) h5PopupDialog.o()).q;
                        linearLayout.getClass();
                        linearLayout.setVisibility(0);
                        break;
                    case 1:
                        View view = ((kk2) h5PopupDialog.o()).s;
                        view.getClass();
                        view.setVisibility(0);
                        TextView textView = ((kk2) h5PopupDialog.o()).r;
                        textView.getClass();
                        textView.setVisibility(0);
                        break;
                    default:
                        rv.C("H5PopupDialog", "stage=render_timeout");
                        h5PopupDialog.H();
                        break;
                }
            }
        }, 10000L);
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        this.f1981i = ki1.C(androidx.lifecycle.b.a(viewLifecycleOwner), null, null, new H5PopupDialog$initData$4(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        Window window;
        Dialog dialog = getDialog();
        int i2 = 0;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.clearFlags(2);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        goa.n(new ld4(this, i2), ((kk2) o()).r);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final Class w() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final boolean x() {
        return false;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void C() {
    }
}
