package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class fu extends pk1 implements ot {
    public du d;
    public final eu e;

    /* JADX WARN: Type inference failed for: r2v2, types: [eu] */
    public fu(Context context, int i2) {
        int i3;
        if (i2 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i3 = typedValue.resourceId;
        } else {
            i3 = i2;
        }
        super(context, i3);
        this.e = new sl5() { // from class: eu
            @Override // defpackage.sl5
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.a.h(keyEvent);
            }
        };
        st stVarF = f();
        if (i2 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i2 = typedValue2.resourceId;
        }
        ((du) stVarF).T = i2;
        stVarF.d();
    }

    @Override // defpackage.pk1, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        du duVar = (du) f();
        duVar.y();
        ((ViewGroup) duVar.A.findViewById(android.R.id.content)).addView(view, layoutParams);
        duVar.m.a(duVar.l.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        f().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return yzb.m(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    public final st f() {
        if (this.d == null) {
            zb9 zb9Var = st.a;
            this.d = new du(getContext(), getWindow(), this, this);
        }
        return this.d;
    }

    @Override // android.app.Dialog
    public final View findViewById(int i2) {
        du duVar = (du) f();
        duVar.y();
        return duVar.l.findViewById(i2);
    }

    public final void g() {
        xz8.M(getWindow().getDecorView(), this);
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    public final boolean h(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        f().b();
    }

    @Override // defpackage.pk1, android.app.Dialog
    public void onCreate(Bundle bundle) {
        f().a();
        super.onCreate(bundle);
        f().d();
    }

    @Override // defpackage.pk1, android.app.Dialog
    public final void onStop() {
        super.onStop();
        du duVar = (du) f();
        duVar.B();
        f5 f5Var = duVar.o;
        if (f5Var != null) {
            f5Var.m(false);
        }
    }

    @Override // defpackage.ot
    public final x5 onWindowStartingSupportActionMode(w5 w5Var) {
        return null;
    }

    @Override // defpackage.pk1, android.app.Dialog
    public void setContentView(int i2) {
        g();
        f().h(i2);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i2) {
        super.setTitle(i2);
        f().l(getContext().getString(i2));
    }

    @Override // defpackage.pk1, android.app.Dialog
    public void setContentView(View view) {
        g();
        f().i(view);
    }

    @Override // defpackage.pk1, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g();
        f().j(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        f().l(charSequence);
    }

    @Override // defpackage.ot
    public final void onSupportActionModeFinished(x5 x5Var) {
    }

    @Override // defpackage.ot
    public final void onSupportActionModeStarted(x5 x5Var) {
    }
}
