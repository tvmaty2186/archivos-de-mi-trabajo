package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xw5 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f4596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f4597i;
    public final int j;
    public final tc2 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw5(Context context) {
        super(context, R.style.loading_dialog);
        context.getClass();
        this.f4596h = a.b(new xe(this, 1));
        this.j = 101;
        Looper mainLooper = Looper.getMainLooper();
        mainLooper.getClass();
        this.k = new tc2(mainLooper, 101, new xe(this, 2));
    }

    @Override // defpackage.td0, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        LottieAnimationView lottieAnimationView;
        this.k.removeMessages(this.j);
        super.dismiss();
        oj2 oj2VarP = p();
        if (oj2VarP == null || (lottieAnimationView = oj2VarP.r) == null) {
            return;
        }
        lottieAnimationView.h();
        lottieAnimationView.d();
    }

    @Override // defpackage.td0
    public final void k() {
        super.k();
        Function0 function0 = this.f4597i;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        View view = p().d;
        view.getClass();
        setContentView(view);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.width = z69.a(104.0f);
        attributes.height = z69.a(104.0f);
    }

    public final oj2 p() {
        return (oj2) this.f4596h.getValue();
    }

    public final void q() {
        oj2 oj2VarP = p();
        if (oj2VarP != null) {
            LottieAnimationView lottieAnimationView = oj2VarP.r;
            oj2VarP.q.setBackground(null);
            lottieAnimationView.setVisibility(8);
            lottieAnimationView.d();
        }
        super.show();
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        FrameLayout frameLayout;
        super.show();
        oj2 oj2VarP = p();
        if (oj2VarP != null && (frameLayout = oj2VarP.q) != null) {
            frameLayout.setVisibility(8);
        }
        this.k.sendEmptyMessageDelayed(this.j, 200L);
    }
}
