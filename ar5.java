package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleObserver;
import com.newleaf.app.android.victor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ar5 extends td0 implements LifecycleObserver {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public zq5 f289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public iy4 f290i;
    public String j;
    public String k;
    public String l;
    public TextView m;
    public TextView n;
    public TextView o;
    public final boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar5(Context context) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.p = true;
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.libraryDeleteDialogAnim);
        }
        if (context instanceof ComponentActivity) {
            ((ComponentActivity) context).getLifecycle().a(this);
        }
    }

    @me7(Lifecycle$Event.ON_DESTROY)
    public final void destoryDialog() {
        dismiss();
    }

    @Override // defpackage.td0
    public final void h() {
        p();
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_library_delete_layout);
        this.m = (TextView) findViewById(R.id.tv_content);
        this.n = (TextView) findViewById(R.id.tv_left);
        this.o = (TextView) findViewById(R.id.tv_right);
        TextView textView = this.n;
        final int i2 = 0;
        if (this.p) {
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        goa.n(new Function0(this) { // from class: yq5
            public final /* synthetic */ ar5 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                ar5 ar5Var = this.b;
                switch (i3) {
                    case 0:
                        ar5Var.dismiss();
                        iy4 iy4Var = ar5Var.f290i;
                        if (iy4Var != null) {
                            ((ar5) iy4Var.a).dismiss();
                        }
                        break;
                    default:
                        ar5Var.dismiss();
                        zq5 zq5Var = ar5Var.f289h;
                        if (zq5Var != null) {
                            zq5Var.a();
                        }
                        break;
                }
                return Unit.a;
            }
        }, this.n);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: yq5
            public final /* synthetic */ ar5 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                ar5 ar5Var = this.b;
                switch (i4) {
                    case 0:
                        ar5Var.dismiss();
                        iy4 iy4Var = ar5Var.f290i;
                        if (iy4Var != null) {
                            ((ar5) iy4Var.a).dismiss();
                        }
                        break;
                    default:
                        ar5Var.dismiss();
                        zq5 zq5Var = ar5Var.f289h;
                        if (zq5Var != null) {
                            zq5Var.a();
                        }
                        break;
                }
                return Unit.a;
            }
        }, this.o);
        p();
    }

    public final void p() {
        WindowManager.LayoutParams attributes;
        Activity activityD;
        Context context = this.d;
        context.getClass();
        int iA = (z69.m((Activity) context) || ((activityD = goa.d(this)) != null && u8b.n(activityD))) ? z69.a(360.0f) : z69.i() - ((z69.i() * 107) / 375);
        Window window = getWindow();
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.width = iA;
        attributes.height = -2;
    }

    public final void q(ph6 ph6Var) {
        this.f289h = ph6Var;
    }

    public final void r(iy4 iy4Var) {
        this.f290i = iy4Var;
    }

    public final void s() {
        this.l = "Are you sure you want to remove this episode from My List?";
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        super.show();
        if (this.o != null && !TextUtils.isEmpty(this.j) && (textView3 = this.o) != null) {
            textView3.setText(this.j);
        }
        if (this.n != null && !TextUtils.isEmpty(this.k) && (textView2 = this.n) != null) {
            textView2.setText(this.k);
        }
        if (this.m == null || TextUtils.isEmpty(this.l) || (textView = this.m) == null) {
            return;
        }
        textView.setText(this.l);
    }

    public final void t() {
        this.k = "Cancel";
    }

    public final void u() {
        this.j = "Remove";
    }
}
