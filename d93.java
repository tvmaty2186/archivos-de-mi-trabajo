package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.newleaf.app.android.victor.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class d93 extends LinearLayout {
    public final TextInputLayout a;
    public final FrameLayout b;
    public final CheckableImageButton c;
    public ColorStateList d;
    public PorterDuff.Mode e;
    public View.OnLongClickListener f;
    public final CheckableImageButton g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final yu0 f2601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2602i;
    public final LinkedHashSet j;
    public ColorStateList k;
    public PorterDuff.Mode l;
    public int m;
    public ImageView.ScaleType n;
    public View.OnLongClickListener o;
    public CharSequence p;
    public final AppCompatTextView q;
    public boolean r;
    public EditText s;
    public final AccessibilityManager t;
    public d4 u;
    public final b93 v;

    public d93(TextInputLayout textInputLayout, jw jwVar) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f2602i = 0;
        this.j = new LinkedHashSet();
        this.v = new b93(this);
        c93 c93Var = new c93(this);
        this.t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(R.layout.design_text_input_end_icon, (ViewGroup) this, false);
        checkableImageButton.setId(R.id.text_input_error_icon);
        if (jr0.C(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        this.c = checkableImageButton;
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) layoutInflaterFrom.inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout, false);
        checkableImageButton2.setId(R.id.text_input_end_icon);
        if (jr0.C(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams()).setMarginStart(0);
        }
        this.g = checkableImageButton2;
        yu0 yu0Var = new yu0();
        yu0Var.c = new SparseArray();
        yu0Var.d = this;
        TypedArray typedArray = (TypedArray) jwVar.b;
        yu0Var.a = typedArray.getResourceId(28, 0);
        yu0Var.b = typedArray.getResourceId(52, 0);
        this.f2601h = yu0Var;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.q = appCompatTextView;
        TypedArray typedArray2 = (TypedArray) jwVar.b;
        if (typedArray2.hasValue(38)) {
            this.d = jr0.m(getContext(), jwVar, 38);
        }
        if (typedArray2.hasValue(39)) {
            this.e = f94.D(typedArray2.getInt(39, -1), null);
        }
        if (typedArray2.hasValue(37)) {
            h(jwVar.h(37));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = d7b.a;
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        if (!typedArray2.hasValue(53)) {
            if (typedArray2.hasValue(32)) {
                this.k = jr0.m(getContext(), jwVar, 32);
            }
            if (typedArray2.hasValue(33)) {
                this.l = f94.D(typedArray2.getInt(33, -1), null);
            }
        }
        if (typedArray2.hasValue(30)) {
            f(typedArray2.getInt(30, 0));
            if (typedArray2.hasValue(27) && checkableImageButton2.getContentDescription() != (text = typedArray2.getText(27))) {
                checkableImageButton2.setContentDescription(text);
            }
            checkableImageButton2.setCheckable(typedArray2.getBoolean(26, true));
        } else if (typedArray2.hasValue(53)) {
            if (typedArray2.hasValue(54)) {
                this.k = jr0.m(getContext(), jwVar, 54);
            }
            if (typedArray2.hasValue(55)) {
                this.l = f94.D(typedArray2.getInt(55, -1), null);
            }
            f(typedArray2.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray2.getText(51);
            if (checkableImageButton2.getContentDescription() != text2) {
                checkableImageButton2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray2.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            zg0.p("endIconSize cannot be less than 0");
            throw null;
        }
        if (dimensionPixelSize != this.m) {
            this.m = dimensionPixelSize;
            checkableImageButton2.setMinimumWidth(dimensionPixelSize);
            checkableImageButton2.setMinimumHeight(dimensionPixelSize);
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray2.hasValue(31)) {
            ImageView.ScaleType scaleTypeM = bh7.m(typedArray2.getInt(31, -1));
            this.n = scaleTypeM;
            checkableImageButton2.setScaleType(scaleTypeM);
            checkableImageButton.setScaleType(scaleTypeM);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        appCompatTextView.setAccessibilityLiveRegion(1);
        appCompatTextView.setTextAppearance(typedArray2.getResourceId(72, 0));
        if (typedArray2.hasValue(73)) {
            appCompatTextView.setTextColor(jwVar.g(73));
        }
        CharSequence text3 = typedArray2.getText(71);
        this.p = TextUtils.isEmpty(text3) ? null : text3;
        appCompatTextView.setText(text3);
        m();
        frameLayout.addView(checkableImageButton2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButton);
        textInputLayout.e0.add(c93Var);
        if (textInputLayout.d != null) {
            c93Var.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new zk(this, 5));
    }

    public final e93 a() {
        e93 ay1Var;
        int i2 = this.f2602i;
        yu0 yu0Var = this.f2601h;
        SparseArray sparseArray = (SparseArray) yu0Var.c;
        e93 e93Var = (e93) sparseArray.get(i2);
        if (e93Var != null) {
            return e93Var;
        }
        d93 d93Var = (d93) yu0Var.d;
        if (i2 != -1) {
            int i3 = 1;
            if (i2 == 0) {
                ay1Var = new ay1(d93Var, i3);
            } else if (i2 == 1) {
                ay1Var = new tl7(d93Var, yu0Var.b);
            } else if (i2 == 2) {
                ay1Var = new w81(d93Var);
            } else {
                if (i2 != 3) {
                    zg0.p(dv9.h("Invalid end icon mode: ", i2));
                    return null;
                }
                ay1Var = new t23(d93Var);
            }
        } else {
            ay1Var = new ay1(d93Var, 0);
        }
        sparseArray.append(i2, ay1Var);
        return ay1Var;
    }

    public final int b() {
        int marginStart;
        if (c() || d()) {
            CheckableImageButton checkableImageButton = this.g;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap weakHashMap = d7b.a;
        return this.q.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean c() {
        return this.b.getVisibility() == 0 && this.g.getVisibility() == 0;
    }

    public final boolean d() {
        return this.c.getVisibility() == 0;
    }

    public final void e(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean z3;
        e93 e93VarA = a();
        boolean zJ = e93VarA.j();
        CheckableImageButton checkableImageButton = this.g;
        boolean z4 = true;
        if (!zJ || (z3 = checkableImageButton.d) == e93VarA.k()) {
            z2 = false;
        } else {
            checkableImageButton.setChecked(!z3);
            z2 = true;
        }
        if (!(e93VarA instanceof t23) || (zIsActivated = checkableImageButton.isActivated()) == ((t23) e93VarA).l) {
            z4 = z2;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z || z4) {
            bh7.H(this.a, checkableImageButton, this.k);
        }
    }

    public final void f(int i2) {
        if (this.f2602i == i2) {
            return;
        }
        e93 e93VarA = a();
        d4 d4Var = this.u;
        AccessibilityManager accessibilityManager = this.t;
        if (d4Var != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new e4(d4Var));
        }
        this.u = null;
        e93VarA.r();
        this.f2602i = i2;
        Iterator it = this.j.iterator();
        if (it.hasNext()) {
            throw dv9.e(it);
        }
        g(i2 != 0);
        e93 e93VarA2 = a();
        int iD = this.f2601h.a;
        if (iD == 0) {
            iD = e93VarA2.d();
        }
        Drawable drawableP = iD != 0 ? jx6.p(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.g;
        checkableImageButton.setImageDrawable(drawableP);
        TextInputLayout textInputLayout = this.a;
        if (drawableP != null) {
            bh7.e(textInputLayout, checkableImageButton, this.k, this.l);
            bh7.H(textInputLayout, checkableImageButton, this.k);
        }
        int iC = e93VarA2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(e93VarA2.j());
        if (!e93VarA2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i2);
        }
        e93VarA2.q();
        d4 d4VarH = e93VarA2.h();
        this.u = d4VarH;
        if (d4VarH != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = d7b.a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new e4(this.u));
            }
        }
        View.OnClickListener onClickListenerF = e93VarA2.f();
        View.OnLongClickListener onLongClickListener = this.o;
        checkableImageButton.setOnClickListener(onClickListenerF);
        bh7.M(checkableImageButton, onLongClickListener);
        EditText editText = this.s;
        if (editText != null) {
            e93VarA2.l(editText);
            i(e93VarA2);
        }
        bh7.e(textInputLayout, checkableImageButton, this.k, this.l);
        e(true);
    }

    public final void g(boolean z) {
        if (c() != z) {
            this.g.setVisibility(z ? 0 : 8);
            j();
            l();
            this.a.q();
        }
    }

    public final void h(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.c;
        checkableImageButton.setImageDrawable(drawable);
        k();
        bh7.e(this.a, checkableImageButton, this.d, this.e);
    }

    public final void i(e93 e93Var) {
        if (this.s == null) {
            return;
        }
        if (e93Var.e() != null) {
            this.s.setOnFocusChangeListener(e93Var.e());
        }
        if (e93Var.g() != null) {
            this.g.setOnFocusChangeListener(e93Var.g());
        }
    }

    public final void j() {
        this.b.setVisibility((this.g.getVisibility() != 0 || d()) ? 8 : 0);
        setVisibility((c() || d() || ((this.p == null || this.r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void k() {
        CheckableImageButton checkableImageButton = this.c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.j.q && textInputLayout.m()) ? 0 : 8);
        j();
        l();
        if (this.f2602i != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void l() {
        int paddingEnd;
        TextInputLayout textInputLayout = this.a;
        if (textInputLayout.d == null) {
            return;
        }
        if (c() || d()) {
            paddingEnd = 0;
        } else {
            EditText editText = textInputLayout.d;
            WeakHashMap weakHashMap = d7b.a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.d.getPaddingTop();
        int paddingBottom = textInputLayout.d.getPaddingBottom();
        WeakHashMap weakHashMap2 = d7b.a;
        this.q.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void m() {
        AppCompatTextView appCompatTextView = this.q;
        int visibility = appCompatTextView.getVisibility();
        int i2 = (this.p == null || this.r) ? 8 : 0;
        if (visibility != i2) {
            a().o(i2 == 0);
        }
        j();
        appCompatTextView.setVisibility(i2);
        this.a.q();
    }
}
