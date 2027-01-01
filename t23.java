package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import com.newleaf.app.android.victor.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class t23 extends e93 {
    public final int e;
    public final int f;
    public final TimeInterpolator g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AutoCompleteTextView f4164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kg f4165i;
    public final jm0 j;
    public final l52 k;
    public boolean l;
    public boolean m;
    public boolean n;
    public long o;
    public AccessibilityManager p;
    public ValueAnimator q;
    public ValueAnimator r;

    public t23(d93 d93Var) {
        super(d93Var);
        this.f4165i = new kg(this, 28);
        this.j = new jm0(this, 4);
        this.k = new l52(this, 11);
        this.o = Long.MAX_VALUE;
        this.f = lb0.T(d93Var.getContext(), R.attr.motionDurationShort3, 67);
        this.e = lb0.T(d93Var.getContext(), R.attr.motionDurationShort3, 50);
        this.g = lb0.U(d93Var.getContext(), R.attr.motionEasingLinearInterpolator, ho.a);
    }

    @Override // defpackage.e93
    public final void a() {
        if (this.p.isTouchExplorationEnabled() && this.f4164h.getInputType() != 0 && !this.d.hasFocus()) {
            this.f4164h.dismissDropDown();
        }
        this.f4164h.post(new qo2(this, 7));
    }

    @Override // defpackage.e93
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // defpackage.e93
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // defpackage.e93
    public final View.OnFocusChangeListener e() {
        return this.j;
    }

    @Override // defpackage.e93
    public final View.OnClickListener f() {
        return this.f4165i;
    }

    @Override // defpackage.e93
    public final d4 h() {
        return this.k;
    }

    @Override // defpackage.e93
    public final boolean i(int i2) {
        return i2 != 0;
    }

    @Override // defpackage.e93
    public final boolean k() {
        return this.n;
    }

    @Override // defpackage.e93
    public final void l(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            my5.h("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            return;
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f4164h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new tm(this, 2));
        this.f4164h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: s23
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                t23 t23Var = this.a;
                t23Var.m = true;
                t23Var.o = System.currentTimeMillis();
                t23Var.s(false);
            }
        });
        this.f4164h.setThreshold(0);
        TextInputLayout textInputLayout = this.a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = d7b.a;
            this.d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // defpackage.e93
    public final void m(l4 l4Var) {
        if (this.f4164h.getInputType() == 0) {
            l4Var.q(Spinner.class.getName());
        }
        if (l4Var.l()) {
            l4Var.w(null);
        }
    }

    @Override // defpackage.e93
    public final void n(AccessibilityEvent accessibilityEvent) {
        if (this.p.isEnabled() && this.f4164h.getInputType() == 0) {
            boolean z = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.n && !this.f4164h.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z) {
                t();
                this.m = true;
                this.o = System.currentTimeMillis();
            }
        }
    }

    @Override // defpackage.e93
    public final void q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f);
        int i2 = 8;
        valueAnimatorOfFloat.addUpdateListener(new lg(this, i2));
        this.r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.e);
        valueAnimatorOfFloat2.addUpdateListener(new lg(this, i2));
        this.q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new i5(this, 4));
        this.p = (AccessibilityManager) this.c.getSystemService("accessibility");
    }

    @Override // defpackage.e93
    public final void r() {
        AutoCompleteTextView autoCompleteTextView = this.f4164h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f4164h.setOnDismissListener(null);
        }
    }

    public final void s(boolean z) {
        if (this.n != z) {
            this.n = z;
            this.r.cancel();
            this.q.start();
        }
    }

    public final void t() {
        if (this.f4164h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.m = false;
        }
        if (this.m) {
            this.m = false;
            return;
        }
        s(!this.n);
        boolean z = this.n;
        AutoCompleteTextView autoCompleteTextView = this.f4164h;
        if (!z) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            this.f4164h.showDropDown();
        }
    }
}
