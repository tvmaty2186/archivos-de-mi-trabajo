package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xw3 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4594h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4595i;
    public final String j;
    public final int k;
    public final int l;
    public final Function0 m;
    public final Function0 n;
    public String o;
    public bk2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw3(Context context, String str, String str2, String str3, int i2, int i3, Function0 function0, Function0 function1) {
        super(context, R.style.noStatusDialog);
        context.getClass();
        str2.getClass();
        str3.getClass();
        this.f4594h = str;
        this.f4595i = str2;
        this.j = str3;
        this.k = i2;
        this.l = i3;
        this.m = function0;
        this.n = function1;
        this.o = "player";
    }

    @Override // defpackage.td0
    public final void h() {
        WindowManager.LayoutParams attributes;
        bk2 bk2Var = (bk2) z02.c(LayoutInflater.from(this.d), R.layout.dialog_forbidden_18_layout, null, false);
        View view = bk2Var.d;
        view.getClass();
        setContentView(view);
        this.p = bk2Var;
        q();
        p();
        Window window = getWindow();
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 17;
    }

    @Override // defpackage.td0
    public final void k() throws JSONException {
        r();
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p();
        Window window = getWindow();
        if (window != null) {
            window.getAttributes().width = -1;
            window.getAttributes().height = -1;
        }
        bk2 bk2Var = (bk2) z02.c(getLayoutInflater(), R.layout.dialog_forbidden_18_layout, null, false);
        View view = bk2Var.d;
        view.getClass();
        setContentView(view);
        this.p = bk2Var;
    }

    @Override // defpackage.pk1, android.app.Dialog
    public final void onStart() {
        WindowManager.LayoutParams attributes;
        super.onStart();
        Window window = getWindow();
        if (window != null) {
            window.setLayout(z69.i(), z69.h());
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setDimAmount(0.7f);
        }
        q();
        p();
        Window window3 = getWindow();
        if (window3 == null || (attributes = window3.getAttributes()) == null) {
            return;
        }
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 17;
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

    public final void q() {
        ConstraintLayout constraintLayout;
        bk2 bk2Var = this.p;
        if (bk2Var != null) {
            View view = bk2Var.u;
            Window window = getWindow();
            if (window != null) {
                window.setLayout(z69.i(), z69.h());
            }
            bk2 bk2Var2 = this.p;
            if (bk2Var2 != null && (constraintLayout = bk2Var2.t) != null) {
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = z69.i();
                    layoutParams.height = z69.h();
                } else {
                    layoutParams = null;
                }
                constraintLayout.setLayoutParams(layoutParams);
            }
            bk2 bk2Var3 = this.p;
            final int i2 = 0;
            if (bk2Var3 != null) {
                ImageView imageView = bk2Var3.s;
                if (z69.c || this.k == 0 || z69.g() >= 2.0d) {
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    layoutParams2.width = z69.i();
                    layoutParams2.height = z69.h();
                    imageView.setLayoutParams(layoutParams2);
                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                } else {
                    ImageView.ScaleType scaleType = imageView.getScaleType();
                    ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER_CROP;
                    if (scaleType != scaleType2) {
                        imageView.setScaleType(scaleType2);
                    }
                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                    layoutParams3.width = z69.i();
                    z69.p();
                    int iH = z69.h();
                    int iF = z69.f();
                    layoutParams3.height = (iF - (iF > iH ? z69.e() : 0)) - z69.a(58.0f);
                    imageView.setLayoutParams(layoutParams3);
                }
            }
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            layoutParams4.width = -1;
            layoutParams4.height = -1;
            view.setLayoutParams(layoutParams4);
            view.setBackgroundResource(R.color.color_black70);
            goa.n(new Function0(this) { // from class: ww3
                public final /* synthetic */ xw3 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws JSONException {
                    int i3 = i2;
                    xw3 xw3Var = this.b;
                    switch (i3) {
                        case 0:
                            xw3Var.r();
                            break;
                        default:
                            xw3Var.dismiss();
                            w34.t("confirm", xw3Var.d.getResources().getConfiguration().orientation, xw3Var.l, xw3Var.f4595i, xw3Var.j, xw3Var.o);
                            xw3Var.m.invoke();
                            break;
                    }
                    return Unit.a;
                }
            }, bk2Var.r);
            final int i3 = 1;
            goa.n(new Function0(this) { // from class: ww3
                public final /* synthetic */ xw3 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws JSONException {
                    int i4 = i3;
                    xw3 xw3Var = this.b;
                    switch (i4) {
                        case 0:
                            xw3Var.r();
                            break;
                        default:
                            xw3Var.dismiss();
                            w34.t("confirm", xw3Var.d.getResources().getConfiguration().orientation, xw3Var.l, xw3Var.f4595i, xw3Var.j, xw3Var.o);
                            xw3Var.m.invoke();
                            break;
                    }
                    return Unit.a;
                }
            }, bk2Var.q);
            bk2Var.w.setText(this.f4594h);
        }
    }

    public final void r() throws JSONException {
        dismiss();
        w34.t("close", this.d.getResources().getConfiguration().orientation, this.l, this.f4595i, this.j, this.o);
        this.n.invoke();
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        w34.t("show", this.d.getResources().getConfiguration().orientation, this.l, this.f4595i, this.j, this.o);
    }
}
