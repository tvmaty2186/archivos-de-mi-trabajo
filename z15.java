package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.util.d;
import com.newleaf.app.android.victor.util.f;
import com.newleaf.app.android.victor.util.g;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class z15 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f4680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f4681i;
    public Function0 j;
    public final lw3 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z15(FragmentActivity fragmentActivity) {
        super(fragmentActivity, R.style.noStatusDialog);
        fragmentActivity.getClass();
        this.f4680h = a.b(new xr2(this, 10));
        this.f4681i = new Handler(Looper.getMainLooper());
        this.k = new lw3(this, 10);
    }

    @Override // defpackage.td0, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        Function0 function0 = this.j;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // defpackage.td0
    public final void h() {
        s();
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p();
        s();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4681i.removeCallbacks(this.k);
    }

    @Override // defpackage.pk1, android.app.Dialog
    public final void onStart() {
        super.onStart();
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.7f);
        }
        y15 y15Var = (y15) this.f4680h.getValue();
        if (y15Var != null) {
            goa.n(new jx1(this, 28), y15Var.q);
        }
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        g58Var.g("interact_play_guide", true);
        this.f4681i.postDelayed(this.k, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public final void p() {
        rv mtbVar;
        try {
            Window window = getWindow();
            if (window != null) {
                abc.H(window, false);
                window.addFlags(Integer.MIN_VALUE);
                window.clearFlags(134217728);
                window.setStatusBarColor(0);
                window.setNavigationBarColor(-16777216);
                if (Build.VERSION.SDK_INT >= 29) {
                    window.setNavigationBarContrastEnforced(false);
                }
                qp9 qp9Var = new qp9(window.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 30) {
                    mtbVar = new ntb(window, qp9Var);
                } else {
                    mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
                }
                mtbVar.k0(false);
                mtbVar.j0(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a A[PHI: r6
      0x005a: PHI (r6v9 int) = (r6v4 int), (r6v11 int) binds: [B:26:0x0068, B:18:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    public final int q() {
        int iB;
        float f;
        Context context = getContext();
        context.getClass();
        boolean zO = u8b.o(context);
        boolean z = d.a().a;
        boolean z2 = false;
        boolean z3 = z && d.a().c;
        if (z && !d.a().c) {
            z2 = true;
        }
        boolean zM = z69.m(os6.a.d());
        int i2 = z69.i();
        int iH = z69.h();
        int iMin = Math.min(i2, iH);
        int iMax = Math.max(i2, iH);
        if ((z3 && iMax / iMin < 1.5f) || zM) {
            iB = f.b();
            if (iB > 0) {
                f = iB;
            } else {
                f = iMin;
            }
        } else {
            if (!z2 || !zO) {
                return !zO ? z69.i() : iMin;
            }
            iB = f.b();
            if (iB > 0) {
                f = iB;
            } else {
                f = iMin;
            }
        }
        return (int) (f * 0.8f);
    }

    public final void r(Function0 function0) {
        this.j = function0;
    }

    public final void s() {
        Lazy lazy = this.f4680h;
        try {
            Window window = getWindow();
            if (window != null) {
                p();
                window.getDecorView().setPadding(0, 0, 0, 0);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.height = -1;
                attributes.gravity = 17;
                window.setAttributes(attributes);
            }
            ((y15) lazy.getValue()).r.setBackgroundColor(-16777216);
            TextView textView = ((y15) lazy.getValue()).s;
            textView.getClass();
            u8b.a(textView, Integer.valueOf(q()), -2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
