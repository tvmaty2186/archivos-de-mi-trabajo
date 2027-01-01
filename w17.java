package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleObserver;
import com.newleaf.app.android.victor.R;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class w17 extends td0 implements LifecycleObserver {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f4433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v17 f4434i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w17(Context context, Function1 function1) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.f4433h = a.b(new xr2(this, 18));
        v17 v17Var = new v17();
        v17Var.a = null;
        v17Var.b = null;
        v17Var.c = null;
        v17Var.d = null;
        v17Var.e = false;
        v17Var.f = null;
        v17Var.g = null;
        v17Var.f4335h = null;
        function1.invoke(v17Var);
        this.f4434i = v17Var;
        if (context instanceof ComponentActivity) {
            ((ComponentActivity) context).getLifecycle().a(this);
        }
    }

    @me7(Lifecycle$Event.ON_DESTROY)
    public final void destroyDialog() {
        super.dismiss();
    }

    @Override // defpackage.td0
    public final void h() {
        m(343, 360, p().t, p().s);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int color = pq1.getColor(getContext(), R.color.rs_mask_page);
        Window window = getWindow();
        final int i2 = 2;
        if (window != null) {
            window.addFlags(2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = Color.alpha(color) / 255.0f;
            window.setAttributes(attributes);
        }
        xh1 xh1VarP = p();
        final int i3 = 1;
        final int i4 = 0;
        v17 v17Var = this.f4434i;
        if (v17Var != null) {
            ImageView imageView = xh1VarP.u;
            imageView.getClass();
            imageView.setVisibility(8);
            TextView textView = xh1VarP.w;
            textView.getClass();
            textView.setVisibility(0);
            TextView textView2 = xh1VarP.x;
            textView2.getClass();
            textView2.setVisibility(0);
            Space space = xh1VarP.r;
            space.getClass();
            space.setVisibility(0);
            LinearLayout linearLayout = xh1VarP.q;
            linearLayout.getClass();
            linearLayout.setVisibility(0);
            if (v17Var.e) {
                ImageView imageView2 = xh1VarP.t;
                imageView2.getClass();
                imageView2.setVisibility(0);
            } else {
                ImageView imageView3 = xh1VarP.t;
                imageView3.getClass();
                imageView3.setVisibility(8);
            }
            String str = v17Var.a;
            boolean z = str != null && str.length() > 0;
            AppCompatTextView appCompatTextView = xh1VarP.v;
            AppCompatTextView appCompatTextView2 = xh1VarP.y;
            appCompatTextView.getClass();
            ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
            if (layoutParams == null) {
                j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.x = 0;
            appCompatTextView.setLayoutParams(layoutParams2);
            if (z) {
                appCompatTextView2.setText(v17Var.a);
                appCompatTextView2.setVisibility(0);
            } else {
                appCompatTextView2.getClass();
                appCompatTextView2.setVisibility(8);
            }
            appCompatTextView.setTextAppearance(R.style.rs_body_regular);
            appCompatTextView.setTextColor(pq1.getColor(getContext(), R.color.rs_texticon_default_secondary));
            String str2 = v17Var.d;
            if (str2 != null && str2.length() > 0) {
                p().x.setText(v17Var.d);
            }
            String str3 = v17Var.c;
            if (str3 != null && str3.length() > 0) {
                p().w.setText(v17Var.c);
            }
            String str4 = v17Var.b;
            if (str4 == null || str4.length() <= 0) {
                appCompatTextView.setVisibility(8);
            } else {
                p().v.setText(v17Var.b);
                appCompatTextView.setVisibility(0);
            }
        }
        xh1VarP.w.setOnClickListener(new View.OnClickListener(this) { // from class: u17
            public final /* synthetic */ w17 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0 function0;
                Function0 function1;
                int i5 = i4;
                w17 w17Var = this.b;
                switch (i5) {
                    case 0:
                        w17Var.dismiss();
                        v17 v17Var2 = w17Var.f4434i;
                        if (v17Var2 != null && (function0 = v17Var2.f) != null) {
                            function0.invoke();
                            break;
                        }
                        break;
                    case 1:
                        w17Var.dismiss();
                        v17 v17Var3 = w17Var.f4434i;
                        if (v17Var3 != null && (function1 = v17Var3.g) != null) {
                            function1.invoke();
                            break;
                        }
                        break;
                    default:
                        w17Var.dismiss();
                        break;
                }
            }
        });
        xh1VarP.x.setOnClickListener(new View.OnClickListener(this) { // from class: u17
            public final /* synthetic */ w17 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0 function0;
                Function0 function1;
                int i5 = i3;
                w17 w17Var = this.b;
                switch (i5) {
                    case 0:
                        w17Var.dismiss();
                        v17 v17Var2 = w17Var.f4434i;
                        if (v17Var2 != null && (function0 = v17Var2.f) != null) {
                            function0.invoke();
                            break;
                        }
                        break;
                    case 1:
                        w17Var.dismiss();
                        v17 v17Var3 = w17Var.f4434i;
                        if (v17Var3 != null && (function1 = v17Var3.g) != null) {
                            function1.invoke();
                            break;
                        }
                        break;
                    default:
                        w17Var.dismiss();
                        break;
                }
            }
        });
        xh1VarP.t.setOnClickListener(new View.OnClickListener(this) { // from class: u17
            public final /* synthetic */ w17 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0 function0;
                Function0 function1;
                int i5 = i2;
                w17 w17Var = this.b;
                switch (i5) {
                    case 0:
                        w17Var.dismiss();
                        v17 v17Var2 = w17Var.f4434i;
                        if (v17Var2 != null && (function0 = v17Var2.f) != null) {
                            function0.invoke();
                            break;
                        }
                        break;
                    case 1:
                        w17Var.dismiss();
                        v17 v17Var3 = w17Var.f4434i;
                        if (v17Var3 != null && (function1 = v17Var3.g) != null) {
                            function1.invoke();
                            break;
                        }
                        break;
                    default:
                        w17Var.dismiss();
                        break;
                }
            }
        });
        m(343, 360, p().t, p().s);
    }

    public final xh1 p() {
        return (xh1) this.f4433h.getValue();
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        ue9 ue9Var;
        super.show();
        v17 v17Var = this.f4434i;
        if (v17Var == null || (ue9Var = v17Var.f4335h) == null) {
            return;
        }
        ue9Var.invoke();
    }
}
