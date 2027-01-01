package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.customview.view.AbsSavedState;
import androidx.transition.Fade;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.g0;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.b;
import defpackage.a13;
import defpackage.bh7;
import defpackage.bh9;
import defpackage.c93;
import defpackage.ce1;
import defpackage.cr0;
import defpackage.d7b;
import defpackage.d93;
import defpackage.eaa;
import defpackage.eg0;
import defpackage.f94;
import defpackage.f96;
import defpackage.faa;
import defpackage.g96;
import defpackage.gaa;
import defpackage.gi5;
import defpackage.gu;
import defpackage.gx8;
import defpackage.h0;
import defpackage.hf2;
import defpackage.ho;
import defpackage.hs1;
import defpackage.jna;
import defpackage.jr0;
import defpackage.js1;
import defpackage.ju9;
import defpackage.jw;
import defpackage.jx6;
import defpackage.k53;
import defpackage.kx4;
import defpackage.lb0;
import defpackage.lu0;
import defpackage.lx4;
import defpackage.n03;
import defpackage.n9a;
import defpackage.nk0;
import defpackage.nz1;
import defpackage.oz1;
import defpackage.pe8;
import defpackage.pq1;
import defpackage.pz1;
import defpackage.rja;
import defpackage.rz9;
import defpackage.s60;
import defpackage.t23;
import defpackage.tv;
import defpackage.u6b;
import defpackage.x09;
import defpackage.yk7;
import defpackage.zg0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int[][] C0 = {new int[]{R.attr.state_pressed}, new int[0]};
    public ColorStateList A;
    public boolean A0;
    public ColorStateList B;
    public boolean B0;
    public boolean C;
    public CharSequence D;
    public boolean E;
    public g96 F;
    public g96 G;
    public StateListDrawable H;
    public boolean I;
    public g96 J;
    public g96 K;
    public bh9 L;
    public boolean M;
    public final int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Rect V;
    public final Rect W;
    public final FrameLayout a;
    public final RectF a0;
    public final ju9 b;
    public Typeface b0;
    public final d93 c;
    public ColorDrawable c0;
    public EditText d;
    public int d0;
    public CharSequence e;
    public final LinkedHashSet e0;
    public int f;
    public ColorDrawable f0;
    public int g;
    public int g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1073h;
    public Drawable h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1074i;
    public ColorStateList i0;
    public final lx4 j;
    public ColorStateList j0;
    public boolean k;
    public int k0;
    public int l;
    public int l0;
    public boolean m;
    public int m0;
    public gaa n;
    public ColorStateList n0;
    public AppCompatTextView o;
    public int o0;
    public int p;
    public int p0;
    public int q;
    public int q0;
    public CharSequence r;
    public int r0;
    public boolean s;
    public int s0;
    public AppCompatTextView t;
    public int t0;
    public ColorStateList u;
    public boolean u0;
    public int v;
    public final b v0;
    public Fade w;
    public boolean w0;
    public Fade x;
    public boolean x0;
    public ColorStateList y;
    public ValueAnimator y0;
    public ColorStateList z;
    public boolean z0;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public CharSequence a;
        public boolean b;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.b = parcel.readInt() == 1;
        }

        @NonNull
        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.a) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            TextUtils.writeToParcel(this.a, parcel, i2);
            parcel.writeInt(this.b ? 1 : 0);
        }
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_Design_TextInputLayout), attributeSet, i2);
        this.f = -1;
        this.g = -1;
        this.f1073h = -1;
        this.f1074i = -1;
        this.j = new lx4(this);
        this.n = new gx8(23);
        this.V = new Rect();
        this.W = new Rect();
        this.a0 = new RectF();
        this.e0 = new LinkedHashSet();
        b bVar = new b(this);
        this.v0 = bVar;
        this.B0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = ho.a;
        bVar.W = linearInterpolator;
        bVar.i(false);
        bVar.V = linearInterpolator;
        bVar.i(false);
        bVar.l(8388659);
        jw jwVarM = jna.M(context2, attributeSet, pe8.h0, i2, com.newleaf.app.android.victor.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        ju9 ju9Var = new ju9(this, jwVarM);
        this.b = ju9Var;
        TypedArray typedArray = (TypedArray) jwVarM.b;
        this.C = typedArray.getBoolean(48, true);
        setHint(typedArray.getText(4));
        this.x0 = typedArray.getBoolean(47, true);
        this.w0 = typedArray.getBoolean(42, true);
        if (typedArray.hasValue(6)) {
            setMinEms(typedArray.getInt(6, -1));
        } else if (typedArray.hasValue(3)) {
            setMinWidth(typedArray.getDimensionPixelSize(3, -1));
        }
        if (typedArray.hasValue(5)) {
            setMaxEms(typedArray.getInt(5, -1));
        } else if (typedArray.hasValue(2)) {
            setMaxWidth(typedArray.getDimensionPixelSize(2, -1));
        }
        this.L = bh9.d(context2, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_Design_TextInputLayout).b();
        this.N = context2.getResources().getDimensionPixelOffset(com.newleaf.app.android.victor.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.P = typedArray.getDimensionPixelOffset(9, 0);
        this.R = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.S = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.Q = this.R;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        s60 s60VarG = this.L.g();
        if (dimension >= 0.0f) {
            s60VarG.e = new h0(dimension);
        }
        if (dimension2 >= 0.0f) {
            s60VarG.f = new h0(dimension2);
        }
        if (dimension3 >= 0.0f) {
            s60VarG.g = new h0(dimension3);
        }
        if (dimension4 >= 0.0f) {
            s60VarG.f4094h = new h0(dimension4);
        }
        this.L = s60VarG.b();
        ColorStateList colorStateListM = jr0.m(context2, jwVarM, 7);
        if (colorStateListM != null) {
            int defaultColor = colorStateListM.getDefaultColor();
            this.o0 = defaultColor;
            this.U = defaultColor;
            if (colorStateListM.isStateful()) {
                this.p0 = colorStateListM.getColorForState(new int[]{-16842910}, -1);
                this.q0 = colorStateListM.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.r0 = colorStateListM.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.q0 = this.o0;
                ColorStateList colorStateList = pq1.getColorStateList(context2, com.newleaf.app.android.victor.R.color.mtrl_filled_background_color);
                this.p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
                this.r0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.U = 0;
            this.o0 = 0;
            this.p0 = 0;
            this.q0 = 0;
            this.r0 = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList colorStateListG = jwVarM.g(1);
            this.j0 = colorStateListG;
            this.i0 = colorStateListG;
        }
        ColorStateList colorStateListM2 = jr0.m(context2, jwVarM, 14);
        this.m0 = typedArray.getColor(14, 0);
        this.k0 = pq1.getColor(context2, com.newleaf.app.android.victor.R.color.mtrl_textinput_default_box_stroke_color);
        this.s0 = pq1.getColor(context2, com.newleaf.app.android.victor.R.color.mtrl_textinput_disabled_color);
        this.l0 = pq1.getColor(context2, com.newleaf.app.android.victor.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListM2 != null) {
            setBoxStrokeColorStateList(colorStateListM2);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(jr0.m(context2, jwVarM, 15));
        }
        if (typedArray.getResourceId(49, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(49, 0));
        }
        this.A = jwVarM.g(24);
        this.B = jwVarM.g(25);
        int resourceId = typedArray.getResourceId(40, 0);
        CharSequence text = typedArray.getText(35);
        int i3 = typedArray.getInt(34, 1);
        boolean z = typedArray.getBoolean(36, false);
        int resourceId2 = typedArray.getResourceId(45, 0);
        boolean z2 = typedArray.getBoolean(44, false);
        CharSequence text2 = typedArray.getText(43);
        int resourceId3 = typedArray.getResourceId(57, 0);
        CharSequence text3 = typedArray.getText(56);
        boolean z3 = typedArray.getBoolean(18, false);
        setCounterMaxLength(typedArray.getInt(19, -1));
        this.q = typedArray.getResourceId(22, 0);
        this.p = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i3);
        setCounterOverflowTextAppearance(this.p);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.q);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArray.hasValue(41)) {
            setErrorTextColor(jwVarM.g(41));
        }
        if (typedArray.hasValue(46)) {
            setHelperTextColor(jwVarM.g(46));
        }
        if (typedArray.hasValue(50)) {
            setHintTextColor(jwVarM.g(50));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(jwVarM.g(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(jwVarM.g(21));
        }
        if (typedArray.hasValue(58)) {
            setPlaceholderTextColor(jwVarM.g(58));
        }
        d93 d93Var = new d93(this, jwVarM);
        this.c = d93Var;
        boolean z4 = typedArray.getBoolean(0, true);
        jwVarM.r();
        WeakHashMap weakHashMap = d7b.a;
        setImportantForAccessibility(2);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26 && i4 >= 26) {
            u6b.m(this, 1);
        }
        frameLayout.addView(ju9Var);
        frameLayout.addView(d93Var);
        addView(frameLayout);
        setEnabled(z4);
        setHelperTextEnabled(z2);
        setErrorEnabled(z);
        setCounterEnabled(z3);
        setHelperText(text2);
    }

    @Nullable
    private Drawable getEditTextBoxBackground() {
        EditText editText = this.d;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.F;
        }
        int iY = lb0.y(com.newleaf.app.android.victor.R.attr.colorControlHighlight, this.d);
        int i2 = this.O;
        int[][] iArr = C0;
        if (i2 != 2) {
            if (i2 != 1) {
                return null;
            }
            g96 g96Var = this.F;
            int i3 = this.U;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{lb0.K(0.1f, iY, i3), i3}), g96Var, g96Var);
        }
        Context context = getContext();
        g96 g96Var2 = this.F;
        TypedValue typedValueC0 = tv.c0(context, com.newleaf.app.android.victor.R.attr.colorSurface, "TextInputLayout");
        int i4 = typedValueC0.resourceId;
        int color = i4 != 0 ? pq1.getColor(context, i4) : typedValueC0.data;
        g96 g96Var3 = new g96(g96Var2.a.a);
        int iK = lb0.K(0.1f, iY, color);
        g96Var3.n(new ColorStateList(iArr, new int[]{iK, 0}));
        g96Var3.setTint(color);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iK, color});
        g96 g96Var4 = new g96(g96Var2.a.a);
        g96Var4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, g96Var3, g96Var4), g96Var2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.H.addState(new int[0], f(false));
        }
        return this.H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.G == null) {
            this.G = f(true);
        }
        return this.G;
    }

    public static void k(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.d != null) {
            zg0.p("We already have an EditText, can only have one");
            return;
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.d = editText;
        int i2 = this.f;
        if (i2 != -1) {
            setMinEms(i2);
        } else {
            setMinWidth(this.f1073h);
        }
        int i3 = this.g;
        if (i3 != -1) {
            setMaxEms(i3);
        } else {
            setMaxWidth(this.f1074i);
        }
        this.I = false;
        i();
        setTextInputAccessibilityDelegate(new faa(this));
        Typeface typeface = this.d.getTypeface();
        b bVar = this.v0;
        boolean zM = bVar.m(typeface);
        boolean zO = bVar.o(typeface);
        if (zM || zO) {
            bVar.i(false);
        }
        float textSize = this.d.getTextSize();
        if (bVar.l != textSize) {
            bVar.l = textSize;
            bVar.i(false);
        }
        float letterSpacing = this.d.getLetterSpacing();
        if (bVar.g0 != letterSpacing) {
            bVar.g0 = letterSpacing;
            bVar.i(false);
        }
        int gravity = this.d.getGravity();
        bVar.l((gravity & (-113)) | 48);
        if (bVar.j != gravity) {
            bVar.j = gravity;
            bVar.i(false);
        }
        WeakHashMap weakHashMap = d7b.a;
        this.t0 = editText.getMinimumHeight();
        this.d.addTextChangedListener(new eaa(this, editText));
        if (this.i0 == null) {
            this.i0 = this.d.getHintTextColors();
        }
        if (this.C) {
            if (TextUtils.isEmpty(this.D)) {
                CharSequence hint = this.d.getHint();
                this.e = hint;
                setHint(hint);
                this.d.setHint((CharSequence) null);
            }
            this.E = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            p();
        }
        if (this.o != null) {
            n(this.d.getText());
        }
        r();
        this.j.b();
        this.b.bringToFront();
        d93 d93Var = this.c;
        d93Var.bringToFront();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((c93) it.next()).a(this);
        }
        d93Var.l();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.D)) {
            return;
        }
        this.D = charSequence;
        b bVar = this.v0;
        if (charSequence == null || !TextUtils.equals(bVar.G, charSequence)) {
            bVar.G = charSequence;
            bVar.H = null;
            Bitmap bitmap = bVar.K;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.K = null;
            }
            bVar.i(false);
        }
        if (this.u0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.s == z) {
            return;
        }
        AppCompatTextView appCompatTextView = this.t;
        if (!z) {
            if (appCompatTextView != null) {
                appCompatTextView.setVisibility(8);
            }
            this.t = null;
        } else if (appCompatTextView != null) {
            this.a.addView(appCompatTextView);
            this.t.setVisibility(0);
        }
        this.s = z;
    }

    public final void a(float f) {
        b bVar = this.v0;
        if (bVar.b == f) {
            return;
        }
        if (this.y0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.y0 = valueAnimator;
            valueAnimator.setInterpolator(lb0.U(getContext(), com.newleaf.app.android.victor.R.attr.motionEasingEmphasizedInterpolator, ho.b));
            this.y0.setDuration(lb0.T(getContext(), com.newleaf.app.android.victor.R.attr.motionDurationMedium4, 167));
            this.y0.addUpdateListener(new cr0(this, 9));
        }
        this.y0.setFloatValues(bVar.b, f);
        this.y0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i2, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i2;
        int i3;
        g96 g96Var = this.F;
        if (g96Var == null) {
            return;
        }
        bh9 bh9Var = g96Var.a.a;
        bh9 bh9Var2 = this.L;
        if (bh9Var != bh9Var2) {
            g96Var.setShapeAppearanceModel(bh9Var2);
        }
        if (this.O == 2 && (i2 = this.Q) > -1 && (i3 = this.T) != 0) {
            g96 g96Var2 = this.F;
            g96Var2.t(i2);
            g96Var2.s(ColorStateList.valueOf(i3));
        }
        int iC = this.U;
        if (this.O == 1) {
            iC = ce1.c(this.U, lb0.z(getContext(), com.newleaf.app.android.victor.R.attr.colorSurface, 0));
        }
        this.U = iC;
        this.F.n(ColorStateList.valueOf(iC));
        g96 g96Var3 = this.J;
        if (g96Var3 != null && this.K != null) {
            if (this.Q > -1 && this.T != 0) {
                g96Var3.n(this.d.isFocused() ? ColorStateList.valueOf(this.k0) : ColorStateList.valueOf(this.T));
                this.K.n(ColorStateList.valueOf(this.T));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float fE;
        if (!this.C) {
            return 0;
        }
        int i2 = this.O;
        b bVar = this.v0;
        if (i2 == 0) {
            fE = bVar.e();
        } else {
            if (i2 != 2) {
                return 0;
            }
            fE = bVar.e() / 2.0f;
        }
        return (int) fE;
    }

    public final Fade d() {
        Fade fade = new Fade();
        fade.c = lb0.T(getContext(), com.newleaf.app.android.victor.R.attr.motionDurationShort2, 87);
        fade.d = lb0.U(getContext(), com.newleaf.app.android.victor.R.attr.motionEasingLinearInterpolator, ho.a);
        return fade;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i2) {
        EditText editText = this.d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i2);
            return;
        }
        if (this.e != null) {
            boolean z = this.E;
            this.E = false;
            CharSequence hint = editText.getHint();
            this.d.setHint(this.e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i2);
                return;
            } finally {
                this.d.setHint(hint);
                this.E = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i2);
        onProvideAutofillVirtualStructure(viewStructure, i2);
        FrameLayout frameLayout = this.a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i3 = 0; i3 < frameLayout.getChildCount(); i3++) {
            View childAt = frameLayout.getChildAt(i3);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i3);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i2);
            if (childAt == this.d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.A0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.A0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        g96 g96Var;
        super.draw(canvas);
        boolean z = this.C;
        b bVar = this.v0;
        if (z) {
            bVar.d(canvas);
        }
        if (this.K == null || (g96Var = this.J) == null) {
            return;
        }
        g96Var.draw(canvas);
        if (this.d.isFocused()) {
            Rect bounds = this.K.getBounds();
            Rect bounds2 = this.J.getBounds();
            float f = bVar.b;
            int iCenterX = bounds2.centerX();
            bounds.left = ho.c(f, iCenterX, bounds2.left);
            bounds.right = ho.c(f, iCenterX, bounds2.right);
            this.K.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        if (this.z0) {
            return;
        }
        this.z0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        b bVar = this.v0;
        if (bVar != null) {
            bVar.R = drawableState;
            ColorStateList colorStateList2 = bVar.o;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = bVar.n) == null || !colorStateList.isStateful())) {
                z = false;
            } else {
                bVar.i(false);
                z = true;
            }
        } else {
            z = false;
        }
        if (this.d != null) {
            WeakHashMap weakHashMap = d7b.a;
            u(isLaidOut() && isEnabled(), false);
        }
        r();
        x();
        if (z) {
            invalidate();
        }
        this.z0 = false;
    }

    public final boolean e() {
        return this.C && !TextUtils.isEmpty(this.D) && (this.F instanceof pz1);
    }

    public final g96 f(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.newleaf.app.android.victor.R.dimen.mtrl_shape_corner_size_small_component);
        float f = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.d;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.newleaf.app.android.victor.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.newleaf.app.android.victor.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        x09 x09Var = new x09();
        x09 x09Var2 = new x09();
        x09 x09Var3 = new x09();
        x09 x09Var4 = new x09();
        int i2 = 0;
        k53 k53Var = new k53(i2);
        k53 k53Var2 = new k53(i2);
        k53 k53Var3 = new k53(i2);
        k53 k53Var4 = new k53(i2);
        h0 h0Var = new h0(f);
        h0 h0Var2 = new h0(f);
        h0 h0Var3 = new h0(dimensionPixelOffset);
        h0 h0Var4 = new h0(dimensionPixelOffset);
        bh9 bh9Var = new bh9();
        bh9Var.a = x09Var;
        bh9Var.b = x09Var2;
        bh9Var.c = x09Var3;
        bh9Var.d = x09Var4;
        bh9Var.e = h0Var;
        bh9Var.f = h0Var2;
        bh9Var.g = h0Var4;
        bh9Var.f353h = h0Var3;
        bh9Var.f354i = k53Var;
        bh9Var.j = k53Var2;
        bh9Var.k = k53Var3;
        bh9Var.l = k53Var4;
        EditText editText2 = this.d;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = g96.x;
            TypedValue typedValueC0 = tv.c0(context, com.newleaf.app.android.victor.R.attr.colorSurface, g96.class.getSimpleName());
            int i3 = typedValueC0.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i3 != 0 ? pq1.getColor(context, i3) : typedValueC0.data);
        }
        g96 g96Var = new g96();
        g96Var.k(context);
        g96Var.n(dropDownBackgroundTintList);
        g96Var.m(popupElevation);
        g96Var.setShapeAppearanceModel(bh9Var);
        f96 f96Var = g96Var.a;
        if (f96Var.g == null) {
            f96Var.g = new Rect();
        }
        g96Var.a.g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        g96Var.invalidateSelf();
        return g96Var;
    }

    public final int g(int i2, boolean z) {
        int compoundPaddingLeft;
        if (z || getPrefixText() == null) {
            compoundPaddingLeft = (!z || getSuffixText() == null) ? this.d.getCompoundPaddingLeft() : this.c.b();
        } else {
            compoundPaddingLeft = this.b.a();
        }
        return compoundPaddingLeft + i2;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    @NonNull
    public g96 getBoxBackground() {
        int i2 = this.O;
        if (i2 == 1 || i2 == 2) {
            return this.F;
        }
        g0.e();
        return null;
    }

    public int getBoxBackgroundColor() {
        return this.U;
    }

    public int getBoxBackgroundMode() {
        return this.O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zY = f94.y(this);
        bh9 bh9Var = this.L;
        RectF rectF = this.a0;
        return zY ? bh9Var.f353h.b(rectF) : bh9Var.g.b(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zY = f94.y(this);
        bh9 bh9Var = this.L;
        RectF rectF = this.a0;
        return zY ? bh9Var.g.b(rectF) : bh9Var.f353h.b(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zY = f94.y(this);
        bh9 bh9Var = this.L;
        RectF rectF = this.a0;
        return zY ? bh9Var.e.b(rectF) : bh9Var.f.b(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zY = f94.y(this);
        bh9 bh9Var = this.L;
        RectF rectF = this.a0;
        return zY ? bh9Var.f.b(rectF) : bh9Var.e.b(rectF);
    }

    public int getBoxStrokeColor() {
        return this.m0;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.n0;
    }

    public int getBoxStrokeWidth() {
        return this.R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.S;
    }

    public int getCounterMaxLength() {
        return this.l;
    }

    @Nullable
    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.k && this.m && (appCompatTextView = this.o) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.z;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.y;
    }

    @Nullable
    public ColorStateList getCursorColor() {
        return this.A;
    }

    @Nullable
    public ColorStateList getCursorErrorColor() {
        return this.B;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.i0;
    }

    @Nullable
    public EditText getEditText() {
        return this.d;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.c.g.getContentDescription();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.c.g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.c.m;
    }

    public int getEndIconMode() {
        return this.c.f2602i;
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.c.n;
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.c.g;
    }

    @Nullable
    public CharSequence getError() {
        lx4 lx4Var = this.j;
        if (lx4Var.q) {
            return lx4Var.p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.j.t;
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.j.s;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.j.r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.c.c.getDrawable();
    }

    @Nullable
    public CharSequence getHelperText() {
        lx4 lx4Var = this.j;
        if (lx4Var.x) {
            return lx4Var.w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.j.y;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    public CharSequence getHint() {
        if (this.C) {
            return this.D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.v0.e();
    }

    public final int getHintCurrentCollapsedTextColor() {
        b bVar = this.v0;
        return bVar.f(bVar.o);
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.j0;
    }

    @NonNull
    public gaa getLengthCounter() {
        return this.n;
    }

    public int getMaxEms() {
        return this.g;
    }

    public int getMaxWidth() {
        return this.f1074i;
    }

    public int getMinEms() {
        return this.f;
    }

    public int getMinWidth() {
        return this.f1073h;
    }

    @Nullable
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.c.g.getContentDescription();
    }

    @Nullable
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.c.g.getDrawable();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.s) {
            return this.r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.v;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.u;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.b.c;
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.b.b.getTextColors();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.b.b;
    }

    @NonNull
    public bh9 getShapeAppearanceModel() {
        return this.L;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.b.d.getContentDescription();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.b.d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.b.g;
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.b.f3432h;
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.c.p;
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.c.q.getTextColors();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.c.q;
    }

    @Nullable
    public Typeface getTypeface() {
        return this.b0;
    }

    public final int h(int i2, boolean z) {
        int compoundPaddingRight;
        if (z || getSuffixText() == null) {
            compoundPaddingRight = (!z || getPrefixText() == null) ? this.d.getCompoundPaddingRight() : this.b.a();
        } else {
            compoundPaddingRight = this.c.b();
        }
        return i2 - compoundPaddingRight;
    }

    public final void i() {
        int i2 = this.O;
        if (i2 == 0) {
            this.F = null;
            this.J = null;
            this.K = null;
        } else if (i2 == 1) {
            this.F = new g96(this.L);
            this.J = new g96();
            this.K = new g96();
        } else {
            if (i2 != 2) {
                zg0.p(js1.k(new StringBuilder(), " is illegal; only @BoxBackgroundMode constants are supported.", this.O));
                return;
            }
            if (!this.C || (this.F instanceof pz1)) {
                this.F = new g96(this.L);
            } else {
                bh9 bh9Var = this.L;
                int i3 = pz1.z;
                if (bh9Var == null) {
                    bh9Var = new bh9();
                }
                nz1 nz1Var = new nz1(bh9Var, new RectF());
                oz1 oz1Var = new oz1(nz1Var);
                oz1Var.y = nz1Var;
                this.F = oz1Var;
            }
            this.J = null;
            this.K = null;
        }
        s();
        x();
        if (this.O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.P = getResources().getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (jr0.C(getContext())) {
                this.P = getResources().getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.d != null && this.O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.d;
                WeakHashMap weakHashMap = d7b.a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.material_filled_edittext_font_2_0_padding_top), this.d.getPaddingEnd(), getResources().getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (jr0.C(getContext())) {
                EditText editText2 = this.d;
                WeakHashMap weakHashMap2 = d7b.a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.material_filled_edittext_font_1_3_padding_top), this.d.getPaddingEnd(), getResources().getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.O != 0) {
            t();
        }
        EditText editText3 = this.d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i4 = this.O;
                if (i4 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i4 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    public final void j() {
        float f;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        int i2;
        float f5;
        int i3;
        if (e()) {
            int width = this.d.getWidth();
            int gravity = this.d.getGravity();
            b bVar = this.v0;
            boolean zB = bVar.b(bVar.G);
            bVar.I = zB;
            Rect rect = bVar.f1038h;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zB) {
                        i3 = rect.left;
                        f3 = i3;
                    } else {
                        f = rect.right;
                        f2 = bVar.j0;
                    }
                } else if (zB) {
                    f = rect.right;
                    f2 = bVar.j0;
                } else {
                    i3 = rect.left;
                    f3 = i3;
                }
                float fMax = Math.max(f3, rect.left);
                rectF = this.a0;
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f4 = (width / 2.0f) + (bVar.j0 / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (bVar.I) {
                        f5 = bVar.j0;
                        f4 = f5 + fMax;
                    } else {
                        i2 = rect.right;
                        f4 = i2;
                    }
                } else if (bVar.I) {
                    i2 = rect.right;
                    f4 = i2;
                } else {
                    f5 = bVar.j0;
                    f4 = f5 + fMax;
                }
                rectF.right = Math.min(f4, rect.right);
                rectF.bottom = bVar.e() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f6 = rectF.left;
                float f7 = this.N;
                rectF.left = f6 - f7;
                rectF.right += f7;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.Q);
                pz1 pz1Var = (pz1) this.F;
                pz1Var.getClass();
                pz1Var.x(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f = width / 2.0f;
            f2 = bVar.j0 / 2.0f;
            f3 = f - f2;
            float fMax2 = Math.max(f3, rect.left);
            rectF = this.a0;
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f4 = (width / 2.0f) + (bVar.j0 / 2.0f);
            } else {
                f4 = (width / 2.0f) + (bVar.j0 / 2.0f);
            }
            rectF.right = Math.min(f4, rect.right);
            rectF.bottom = bVar.e() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    public final void l(AppCompatTextView appCompatTextView, int i2) {
        try {
            appCompatTextView.setTextAppearance(i2);
            if (appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        appCompatTextView.setTextAppearance(com.newleaf.app.android.victor.R.style.TextAppearance_AppCompat_Caption);
        appCompatTextView.setTextColor(pq1.getColor(getContext(), com.newleaf.app.android.victor.R.color.design_error));
    }

    public final boolean m() {
        lx4 lx4Var = this.j;
        return (lx4Var.o != 1 || lx4Var.r == null || TextUtils.isEmpty(lx4Var.p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((gx8) this.n).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.m;
        int i2 = this.l;
        if (i2 == -1) {
            this.o.setText(String.valueOf(length));
            this.o.setContentDescription(null);
            this.m = false;
        } else {
            this.m = length > i2;
            Context context = getContext();
            this.o.setContentDescription(context.getString(this.m ? com.newleaf.app.android.victor.R.string.character_counter_overflowed_content_description : com.newleaf.app.android.victor.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.l)));
            if (z != this.m) {
                o();
            }
            nk0 nk0VarC = nk0.c();
            AppCompatTextView appCompatTextView = this.o;
            String string = getContext().getString(com.newleaf.app.android.victor.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.l));
            nk0VarC.getClass();
            eg0 eg0Var = n9a.a;
            appCompatTextView.setText(string != null ? nk0VarC.d(string).toString() : null);
        }
        if (this.d == null || z == this.m) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.o;
        if (appCompatTextView != null) {
            l(appCompatTextView, this.m ? this.p : this.q);
            if (!this.m && (colorStateList2 = this.y) != null) {
                this.o.setTextColor(colorStateList2);
            }
            if (!this.m || (colorStateList = this.z) == null) {
                return;
            }
            this.o.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.v0.h(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        d93 d93Var = this.c;
        d93Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z = false;
        this.B0 = false;
        if (this.d != null && this.d.getMeasuredHeight() < (iMax = Math.max(d93Var.getMeasuredHeight(), this.b.getMeasuredHeight()))) {
            this.d.setMinimumHeight(iMax);
            z = true;
        }
        boolean zQ = q();
        if (z || zQ) {
            this.d.post(new rz9(this, 7));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        EditText editText = this.d;
        if (editText != null) {
            Rect rect = this.V;
            hf2.a(this, editText, rect);
            g96 g96Var = this.J;
            if (g96Var != null) {
                int i6 = rect.bottom;
                g96Var.setBounds(rect.left, i6 - this.R, rect.right, i6);
            }
            g96 g96Var2 = this.K;
            if (g96Var2 != null) {
                int i7 = rect.bottom;
                g96Var2.setBounds(rect.left, i7 - this.S, rect.right, i7);
            }
            if (this.C) {
                float textSize = this.d.getTextSize();
                b bVar = this.v0;
                if (bVar.l != textSize) {
                    bVar.l = textSize;
                    bVar.i(false);
                }
                int gravity = this.d.getGravity();
                bVar.l((gravity & (-113)) | 48);
                if (bVar.j != gravity) {
                    bVar.j = gravity;
                    bVar.i(false);
                }
                if (this.d == null) {
                    g0.e();
                    return;
                }
                boolean zY = f94.y(this);
                int i8 = rect.bottom;
                Rect rect2 = this.W;
                rect2.bottom = i8;
                int i9 = this.O;
                int i10 = rect.left;
                if (i9 == 1) {
                    rect2.left = g(i10, zY);
                    rect2.top = rect.top + this.P;
                    rect2.right = h(rect.right, zY);
                } else if (i9 != 2) {
                    rect2.left = g(i10, zY);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, zY);
                } else {
                    rect2.left = this.d.getPaddingLeft() + i10;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.d.getPaddingRight();
                }
                int i11 = rect2.left;
                int i12 = rect2.top;
                int i13 = rect2.right;
                int i14 = rect2.bottom;
                Rect rect3 = bVar.f1038h;
                if (rect3.left != i11 || rect3.top != i12 || rect3.right != i13 || rect3.bottom != i14) {
                    rect3.set(i11, i12, i13, i14);
                    bVar.S = true;
                }
                if (this.d == null) {
                    g0.e();
                    return;
                }
                TextPaint textPaint = bVar.U;
                textPaint.setTextSize(bVar.l);
                textPaint.setTypeface(bVar.z);
                textPaint.setLetterSpacing(bVar.g0);
                float f = -textPaint.ascent();
                rect2.left = this.d.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.O != 1 || this.d.getMinLines() > 1) ? rect.top + this.d.getCompoundPaddingTop() : (int) (rect.centerY() - (f / 2.0f));
                rect2.right = rect.right - this.d.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.O != 1 || this.d.getMinLines() > 1) ? rect.bottom - this.d.getCompoundPaddingBottom() : (int) (rect2.top + f);
                rect2.bottom = compoundPaddingBottom;
                int i15 = rect2.left;
                int i16 = rect2.top;
                int i17 = rect2.right;
                Rect rect4 = bVar.g;
                if (rect4.left != i15 || rect4.top != i16 || rect4.right != i17 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i15, i16, i17, compoundPaddingBottom);
                    bVar.S = true;
                }
                bVar.i(false);
                if (!e() || this.u0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        EditText editText;
        super.onMeasure(i2, i3);
        boolean z = this.B0;
        d93 d93Var = this.c;
        if (!z) {
            d93Var.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.B0 = true;
        }
        if (this.t != null && (editText = this.d) != null) {
            this.t.setGravity(editText.getGravity());
            this.t.setPadding(this.d.getCompoundPaddingLeft(), this.d.getCompoundPaddingTop(), this.d.getCompoundPaddingRight(), this.d.getCompoundPaddingBottom());
        }
        d93Var.l();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setError(savedState.a);
        if (savedState.b) {
            post(new gi5(this, 28));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        boolean z = i2 == 1;
        if (z != this.M) {
            hs1 hs1Var = this.L.e;
            RectF rectF = this.a0;
            float fB = hs1Var.b(rectF);
            float fB2 = this.L.f.b(rectF);
            float fB3 = this.L.f353h.b(rectF);
            float fB4 = this.L.g.b(rectF);
            bh9 bh9Var = this.L;
            f94 f94Var = bh9Var.a;
            f94 f94Var2 = bh9Var.b;
            f94 f94Var3 = bh9Var.d;
            f94 f94Var4 = bh9Var.c;
            k53 k53Var = new k53(0);
            k53 k53Var2 = new k53(0);
            k53 k53Var3 = new k53(0);
            k53 k53Var4 = new k53(0);
            h0 h0Var = new h0(fB2);
            h0 h0Var2 = new h0(fB);
            h0 h0Var3 = new h0(fB4);
            h0 h0Var4 = new h0(fB3);
            bh9 bh9Var2 = new bh9();
            bh9Var2.a = f94Var2;
            bh9Var2.b = f94Var;
            bh9Var2.c = f94Var3;
            bh9Var2.d = f94Var4;
            bh9Var2.e = h0Var;
            bh9Var2.f = h0Var2;
            bh9Var2.g = h0Var4;
            bh9Var2.f353h = h0Var3;
            bh9Var2.f354i = k53Var;
            bh9Var2.j = k53Var2;
            bh9Var2.k = k53Var3;
            bh9Var2.l = k53Var4;
            this.M = z;
            setShapeAppearanceModel(bh9Var2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (m()) {
            savedState.a = getError();
        }
        d93 d93Var = this.c;
        savedState.b = d93Var.f2602i != 0 && d93Var.g.d;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void p() {
        ColorStateList colorStateList;
        ColorStateList colorStateListValueOf = this.A;
        if (colorStateListValueOf == null) {
            Context context = getContext();
            TypedValue typedValueZ = tv.Z(com.newleaf.app.android.victor.R.attr.colorControlActivated, context);
            if (typedValueZ != null) {
                int i2 = typedValueZ.resourceId;
                if (i2 != 0) {
                    colorStateListValueOf = pq1.getColorStateList(context, i2);
                } else {
                    int i3 = typedValueZ.data;
                    if (i3 != 0) {
                        colorStateListValueOf = ColorStateList.valueOf(i3);
                    } else {
                        colorStateListValueOf = null;
                    }
                }
            } else {
                colorStateListValueOf = null;
            }
        }
        EditText editText = this.d;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = this.d.getTextCursorDrawable().mutate();
        if ((m() || (this.o != null && this.m)) && (colorStateList = this.B) != null) {
            colorStateListValueOf = colorStateList;
        }
        n03.h(drawableMutate, colorStateListValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean q() {
        boolean z;
        if (this.d == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z2 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            ju9 ju9Var = this.b;
            if (ju9Var.getMeasuredWidth() > 0) {
                int measuredWidth = ju9Var.getMeasuredWidth() - this.d.getPaddingLeft();
                if (this.c0 == null || this.d0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.c0 = colorDrawable;
                    this.d0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative = this.d.getCompoundDrawablesRelative();
                Drawable drawable = compoundDrawablesRelative[0];
                ColorDrawable colorDrawable2 = this.c0;
                if (drawable != colorDrawable2) {
                    this.d.setCompoundDrawablesRelative(colorDrawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                    z = true;
                } else {
                    z = false;
                }
            } else if (this.c0 != null) {
                Drawable[] compoundDrawablesRelative2 = this.d.getCompoundDrawablesRelative();
                this.d.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.c0 = null;
                z = true;
            } else {
                z = false;
            }
        } else if (this.c0 != null) {
            Drawable[] compoundDrawablesRelative3 = this.d.getCompoundDrawablesRelative();
            this.d.setCompoundDrawablesRelative(null, compoundDrawablesRelative3[1], compoundDrawablesRelative3[2], compoundDrawablesRelative3[3]);
            this.c0 = null;
            z = true;
        } else {
            z = false;
        }
        d93 d93Var = this.c;
        if ((d93Var.d() || ((d93Var.f2602i != 0 && d93Var.c()) || d93Var.p != null)) && d93Var.getMeasuredWidth() > 0) {
            int measuredWidth2 = d93Var.q.getMeasuredWidth() - this.d.getPaddingRight();
            if (d93Var.d()) {
                checkableImageButton = d93Var.c;
            } else if (d93Var.f2602i != 0 && d93Var.c()) {
                checkableImageButton = d93Var.g;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative4 = this.d.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable3 = this.f0;
            if (colorDrawable3 != null && this.g0 != measuredWidth2) {
                this.g0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                this.d.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f0, compoundDrawablesRelative4[3]);
                return true;
            }
            if (colorDrawable3 == null) {
                ColorDrawable colorDrawable4 = new ColorDrawable();
                this.f0 = colorDrawable4;
                this.g0 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable2 = compoundDrawablesRelative4[2];
            ColorDrawable colorDrawable5 = this.f0;
            if (drawable2 != colorDrawable5) {
                this.h0 = drawable2;
                this.d.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], colorDrawable5, compoundDrawablesRelative4[3]);
                return true;
            }
        } else if (this.f0 != null) {
            Drawable[] compoundDrawablesRelative5 = this.d.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative5[2] == this.f0) {
                this.d.setCompoundDrawablesRelative(compoundDrawablesRelative5[0], compoundDrawablesRelative5[1], this.h0, compoundDrawablesRelative5[3]);
            } else {
                z2 = z;
            }
            this.f0 = null;
            return z2;
        }
        return z;
    }

    public final void r() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.d;
        if (editText == null || this.O != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = a13.a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            drawableMutate.setColorFilter(gu.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.m && (appCompatTextView = this.o) != null) {
            drawableMutate.setColorFilter(gu.c(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.d.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.d;
        if (editText == null || this.F == null) {
            return;
        }
        if ((this.I || editText.getBackground() == null) && this.O != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.d;
            WeakHashMap weakHashMap = d7b.a;
            editText2.setBackground(editTextBoxBackground);
            this.I = true;
        }
    }

    public void setBoxBackgroundColor(int i2) {
        if (this.U != i2) {
            this.U = i2;
            this.o0 = i2;
            this.q0 = i2;
            this.r0 = i2;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i2) {
        setBoxBackgroundColor(pq1.getColor(getContext(), i2));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.o0 = defaultColor;
        this.U = defaultColor;
        this.p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.q0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.r0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i2) {
        if (i2 == this.O) {
            return;
        }
        this.O = i2;
        if (this.d != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i2) {
        this.P = i2;
    }

    public void setBoxCornerFamily(int i2) {
        s60 s60VarG = this.L.g();
        hs1 hs1Var = this.L.e;
        s60VarG.a = lu0.q(i2);
        s60VarG.e = hs1Var;
        hs1 hs1Var2 = this.L.f;
        s60VarG.b = lu0.q(i2);
        s60VarG.f = hs1Var2;
        hs1 hs1Var3 = this.L.f353h;
        s60VarG.d = lu0.q(i2);
        s60VarG.f4094h = hs1Var3;
        hs1 hs1Var4 = this.L.g;
        s60VarG.c = lu0.q(i2);
        s60VarG.g = hs1Var4;
        this.L = s60VarG.b();
        b();
    }

    public void setBoxStrokeColor(int i2) {
        if (this.m0 != i2) {
            this.m0 = i2;
            x();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.k0 = colorStateList.getDefaultColor();
            this.s0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.l0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.m0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.m0 != colorStateList.getDefaultColor()) {
            this.m0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.n0 != colorStateList) {
            this.n0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i2) {
        this.R = i2;
        x();
    }

    public void setBoxStrokeWidthFocused(int i2) {
        this.S = i2;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i2) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i2));
    }

    public void setBoxStrokeWidthResource(int i2) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i2));
    }

    public void setCounterEnabled(boolean z) {
        if (this.k != z) {
            lx4 lx4Var = this.j;
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.o = appCompatTextView;
                appCompatTextView.setId(com.newleaf.app.android.victor.R.id.textinput_counter);
                Typeface typeface = this.b0;
                if (typeface != null) {
                    this.o.setTypeface(typeface);
                }
                this.o.setMaxLines(1);
                lx4Var.a(this.o, 2);
                ((ViewGroup.MarginLayoutParams) this.o.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.newleaf.app.android.victor.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.o != null) {
                    EditText editText = this.d;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                lx4Var.g(this.o, 2);
                this.o = null;
            }
            this.k = z;
        }
    }

    public void setCounterMaxLength(int i2) {
        if (this.l != i2) {
            if (i2 > 0) {
                this.l = i2;
            } else {
                this.l = -1;
            }
            if (!this.k || this.o == null) {
                return;
            }
            EditText editText = this.d;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i2) {
        if (this.p != i2) {
            this.p = i2;
            o();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.z != colorStateList) {
            this.z = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i2) {
        if (this.q != i2) {
            this.q = i2;
            o();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.y != colorStateList) {
            this.y = colorStateList;
            o();
        }
    }

    public void setCursorColor(@Nullable ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            if (m() || (this.o != null && this.m)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.i0 = colorStateList;
        this.j0 = colorStateList;
        if (this.d != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        k(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.c.g.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.c.g.setCheckable(z);
    }

    public void setEndIconContentDescription(int i2) {
        d93 d93Var = this.c;
        CharSequence text = i2 != 0 ? d93Var.getResources().getText(i2) : null;
        CheckableImageButton checkableImageButton = d93Var.g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i2) {
        d93 d93Var = this.c;
        Drawable drawableP = i2 != 0 ? jx6.p(d93Var.getContext(), i2) : null;
        TextInputLayout textInputLayout = d93Var.a;
        CheckableImageButton checkableImageButton = d93Var.g;
        checkableImageButton.setImageDrawable(drawableP);
        if (drawableP != null) {
            bh7.e(textInputLayout, checkableImageButton, d93Var.k, d93Var.l);
            bh7.H(textInputLayout, checkableImageButton, d93Var.k);
        }
    }

    public void setEndIconMinSize(int i2) {
        d93 d93Var = this.c;
        if (i2 < 0) {
            d93Var.getClass();
            zg0.p("endIconSize cannot be less than 0");
        } else if (i2 != d93Var.m) {
            d93Var.m = i2;
            CheckableImageButton checkableImageButton = d93Var.g;
            checkableImageButton.setMinimumWidth(i2);
            checkableImageButton.setMinimumHeight(i2);
            CheckableImageButton checkableImageButton2 = d93Var.c;
            checkableImageButton2.setMinimumWidth(i2);
            checkableImageButton2.setMinimumHeight(i2);
        }
    }

    public void setEndIconMode(int i2) {
        this.c.f(i2);
    }

    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        d93 d93Var = this.c;
        CheckableImageButton checkableImageButton = d93Var.g;
        View.OnLongClickListener onLongClickListener = d93Var.o;
        checkableImageButton.setOnClickListener(onClickListener);
        bh7.M(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        d93 d93Var = this.c;
        d93Var.o = onLongClickListener;
        CheckableImageButton checkableImageButton = d93Var.g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        bh7.M(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        d93 d93Var = this.c;
        d93Var.n = scaleType;
        d93Var.g.setScaleType(scaleType);
        d93Var.c.setScaleType(scaleType);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        d93 d93Var = this.c;
        if (d93Var.k != colorStateList) {
            d93Var.k = colorStateList;
            bh7.e(d93Var.a, d93Var.g, colorStateList, d93Var.l);
        }
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        d93 d93Var = this.c;
        if (d93Var.l != mode) {
            d93Var.l = mode;
            bh7.e(d93Var.a, d93Var.g, d93Var.k, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.c.g(z);
    }

    public void setError(@Nullable CharSequence charSequence) {
        lx4 lx4Var = this.j;
        if (!lx4Var.q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            lx4Var.f();
            return;
        }
        lx4Var.c();
        lx4Var.p = charSequence;
        lx4Var.r.setText(charSequence);
        int i2 = lx4Var.n;
        if (i2 != 1) {
            lx4Var.o = 1;
        }
        lx4Var.i(i2, lx4Var.o, lx4Var.h(lx4Var.r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i2) {
        lx4 lx4Var = this.j;
        lx4Var.t = i2;
        AppCompatTextView appCompatTextView = lx4Var.r;
        if (appCompatTextView != null) {
            WeakHashMap weakHashMap = d7b.a;
            appCompatTextView.setAccessibilityLiveRegion(i2);
        }
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        lx4 lx4Var = this.j;
        lx4Var.s = charSequence;
        AppCompatTextView appCompatTextView = lx4Var.r;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        lx4 lx4Var = this.j;
        TextInputLayout textInputLayout = lx4Var.f3606h;
        if (lx4Var.q == z) {
            return;
        }
        lx4Var.c();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(lx4Var.g);
            lx4Var.r = appCompatTextView;
            appCompatTextView.setId(com.newleaf.app.android.victor.R.id.textinput_error);
            lx4Var.r.setTextAlignment(5);
            Typeface typeface = lx4Var.B;
            if (typeface != null) {
                lx4Var.r.setTypeface(typeface);
            }
            int i2 = lx4Var.u;
            lx4Var.u = i2;
            AppCompatTextView appCompatTextView2 = lx4Var.r;
            if (appCompatTextView2 != null) {
                lx4Var.f3606h.l(appCompatTextView2, i2);
            }
            ColorStateList colorStateList = lx4Var.v;
            lx4Var.v = colorStateList;
            AppCompatTextView appCompatTextView3 = lx4Var.r;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = lx4Var.s;
            lx4Var.s = charSequence;
            AppCompatTextView appCompatTextView4 = lx4Var.r;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            int i3 = lx4Var.t;
            lx4Var.t = i3;
            AppCompatTextView appCompatTextView5 = lx4Var.r;
            if (appCompatTextView5 != null) {
                WeakHashMap weakHashMap = d7b.a;
                appCompatTextView5.setAccessibilityLiveRegion(i3);
            }
            lx4Var.r.setVisibility(4);
            lx4Var.a(lx4Var.r, 0);
        } else {
            lx4Var.f();
            lx4Var.g(lx4Var.r, 0);
            lx4Var.r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        lx4Var.q = z;
    }

    public void setErrorIconDrawable(int i2) {
        d93 d93Var = this.c;
        d93Var.h(i2 != 0 ? jx6.p(d93Var.getContext(), i2) : null);
        bh7.H(d93Var.a, d93Var.c, d93Var.d);
    }

    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        d93 d93Var = this.c;
        CheckableImageButton checkableImageButton = d93Var.c;
        View.OnLongClickListener onLongClickListener = d93Var.f;
        checkableImageButton.setOnClickListener(onClickListener);
        bh7.M(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        d93 d93Var = this.c;
        d93Var.f = onLongClickListener;
        CheckableImageButton checkableImageButton = d93Var.c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        bh7.M(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        d93 d93Var = this.c;
        if (d93Var.d != colorStateList) {
            d93Var.d = colorStateList;
            bh7.e(d93Var.a, d93Var.c, colorStateList, d93Var.e);
        }
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        d93 d93Var = this.c;
        if (d93Var.e != mode) {
            d93Var.e = mode;
            bh7.e(d93Var.a, d93Var.c, d93Var.d, mode);
        }
    }

    public void setErrorTextAppearance(int i2) {
        lx4 lx4Var = this.j;
        lx4Var.u = i2;
        AppCompatTextView appCompatTextView = lx4Var.r;
        if (appCompatTextView != null) {
            lx4Var.f3606h.l(appCompatTextView, i2);
        }
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        lx4 lx4Var = this.j;
        lx4Var.v = colorStateList;
        AppCompatTextView appCompatTextView = lx4Var.r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.w0 != z) {
            this.w0 = z;
            u(false, false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        lx4 lx4Var = this.j;
        if (zIsEmpty) {
            if (lx4Var.x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!lx4Var.x) {
            setHelperTextEnabled(true);
        }
        lx4Var.c();
        lx4Var.w = charSequence;
        lx4Var.y.setText(charSequence);
        int i2 = lx4Var.n;
        if (i2 != 2) {
            lx4Var.o = 2;
        }
        lx4Var.i(i2, lx4Var.o, lx4Var.h(lx4Var.y, charSequence));
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        lx4 lx4Var = this.j;
        lx4Var.A = colorStateList;
        AppCompatTextView appCompatTextView = lx4Var.y;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        lx4 lx4Var = this.j;
        TextInputLayout textInputLayout = lx4Var.f3606h;
        if (lx4Var.x == z) {
            return;
        }
        lx4Var.c();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(lx4Var.g);
            lx4Var.y = appCompatTextView;
            appCompatTextView.setId(com.newleaf.app.android.victor.R.id.textinput_helper_text);
            lx4Var.y.setTextAlignment(5);
            Typeface typeface = lx4Var.B;
            if (typeface != null) {
                lx4Var.y.setTypeface(typeface);
            }
            lx4Var.y.setVisibility(4);
            AppCompatTextView appCompatTextView2 = lx4Var.y;
            WeakHashMap weakHashMap = d7b.a;
            appCompatTextView2.setAccessibilityLiveRegion(1);
            int i2 = lx4Var.z;
            lx4Var.z = i2;
            AppCompatTextView appCompatTextView3 = lx4Var.y;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextAppearance(i2);
            }
            ColorStateList colorStateList = lx4Var.A;
            lx4Var.A = colorStateList;
            AppCompatTextView appCompatTextView4 = lx4Var.y;
            if (appCompatTextView4 != null && colorStateList != null) {
                appCompatTextView4.setTextColor(colorStateList);
            }
            lx4Var.a(lx4Var.y, 1);
            lx4Var.y.setAccessibilityDelegate(new kx4(lx4Var));
        } else {
            lx4Var.c();
            int i3 = lx4Var.n;
            if (i3 == 2) {
                lx4Var.o = 0;
            }
            lx4Var.i(i3, lx4Var.o, lx4Var.h(lx4Var.y, ""));
            lx4Var.g(lx4Var.y, 1);
            lx4Var.y = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        lx4Var.x = z;
    }

    public void setHelperTextTextAppearance(int i2) {
        lx4 lx4Var = this.j;
        lx4Var.z = i2;
        AppCompatTextView appCompatTextView = lx4Var.y;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i2);
        }
    }

    public void setHint(int i2) {
        setHint(i2 != 0 ? getResources().getText(i2) : null);
    }

    public void setHintAnimationEnabled(boolean z) {
        this.x0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.C) {
            this.C = z;
            if (z) {
                CharSequence hint = this.d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.D)) {
                        setHint(hint);
                    }
                    this.d.setHint((CharSequence) null);
                }
                this.E = true;
            } else {
                this.E = false;
                if (!TextUtils.isEmpty(this.D) && TextUtils.isEmpty(this.d.getHint())) {
                    this.d.setHint(this.D);
                }
                setHintInternal(null);
            }
            if (this.d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i2) {
        b bVar = this.v0;
        bVar.k(i2);
        this.j0 = bVar.o;
        if (this.d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.j0 != colorStateList) {
            if (this.i0 == null) {
                b bVar = this.v0;
                if (bVar.o != colorStateList) {
                    bVar.o = colorStateList;
                    bVar.i(false);
                }
            }
            this.j0 = colorStateList;
            if (this.d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(@NonNull gaa gaaVar) {
        this.n = gaaVar;
    }

    public void setMaxEms(int i2) {
        this.g = i2;
        EditText editText = this.d;
        if (editText == null || i2 == -1) {
            return;
        }
        editText.setMaxEms(i2);
    }

    public void setMaxWidth(int i2) {
        this.f1074i = i2;
        EditText editText = this.d;
        if (editText == null || i2 == -1) {
            return;
        }
        editText.setMaxWidth(i2);
    }

    public void setMaxWidthResource(int i2) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i2));
    }

    public void setMinEms(int i2) {
        this.f = i2;
        EditText editText = this.d;
        if (editText == null || i2 == -1) {
            return;
        }
        editText.setMinEms(i2);
    }

    public void setMinWidth(int i2) {
        this.f1073h = i2;
        EditText editText = this.d;
        if (editText == null || i2 == -1) {
            return;
        }
        editText.setMinWidth(i2);
    }

    public void setMinWidthResource(int i2) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i2));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i2) {
        d93 d93Var = this.c;
        d93Var.g.setContentDescription(i2 != 0 ? d93Var.getResources().getText(i2) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i2) {
        d93 d93Var = this.c;
        d93Var.g.setImageDrawable(i2 != 0 ? jx6.p(d93Var.getContext(), i2) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        d93 d93Var = this.c;
        if (z && d93Var.f2602i != 1) {
            d93Var.f(1);
        } else if (z) {
            d93Var.getClass();
        } else {
            d93Var.f(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        d93 d93Var = this.c;
        d93Var.k = colorStateList;
        bh7.e(d93Var.a, d93Var.g, colorStateList, d93Var.l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        d93 d93Var = this.c;
        d93Var.l = mode;
        bh7.e(d93Var.a, d93Var.g, d93Var.k, mode);
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        if (this.t == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.t = appCompatTextView;
            appCompatTextView.setId(com.newleaf.app.android.victor.R.id.textinput_placeholder);
            AppCompatTextView appCompatTextView2 = this.t;
            WeakHashMap weakHashMap = d7b.a;
            appCompatTextView2.setImportantForAccessibility(2);
            Fade fadeD = d();
            this.w = fadeD;
            fadeD.b = 67L;
            this.x = d();
            setPlaceholderTextAppearance(this.v);
            setPlaceholderTextColor(this.u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.s) {
                setPlaceholderTextEnabled(true);
            }
            this.r = charSequence;
        }
        EditText editText = this.d;
        v(editText == null ? null : editText.getText());
    }

    public void setPlaceholderTextAppearance(int i2) {
        this.v = i2;
        AppCompatTextView appCompatTextView = this.t;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i2);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.u != colorStateList) {
            this.u = colorStateList;
            AppCompatTextView appCompatTextView = this.t;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        ju9 ju9Var = this.b;
        ju9Var.getClass();
        ju9Var.c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        ju9Var.b.setText(charSequence);
        ju9Var.e();
    }

    public void setPrefixTextAppearance(int i2) {
        this.b.b.setTextAppearance(i2);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.b.b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull bh9 bh9Var) {
        g96 g96Var = this.F;
        if (g96Var == null || g96Var.a.a == bh9Var) {
            return;
        }
        this.L = bh9Var;
        b();
    }

    public void setStartIconCheckable(boolean z) {
        this.b.d.setCheckable(z);
    }

    public void setStartIconContentDescription(int i2) {
        setStartIconContentDescription(i2 != 0 ? getResources().getText(i2) : null);
    }

    public void setStartIconDrawable(int i2) {
        setStartIconDrawable(i2 != 0 ? jx6.p(getContext(), i2) : null);
    }

    public void setStartIconMinSize(int i2) {
        ju9 ju9Var = this.b;
        if (i2 < 0) {
            ju9Var.getClass();
            zg0.p("startIconSize cannot be less than 0");
        } else if (i2 != ju9Var.g) {
            ju9Var.g = i2;
            CheckableImageButton checkableImageButton = ju9Var.d;
            checkableImageButton.setMinimumWidth(i2);
            checkableImageButton.setMinimumHeight(i2);
        }
    }

    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        ju9 ju9Var = this.b;
        CheckableImageButton checkableImageButton = ju9Var.d;
        View.OnLongClickListener onLongClickListener = ju9Var.f3433i;
        checkableImageButton.setOnClickListener(onClickListener);
        bh7.M(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        ju9 ju9Var = this.b;
        ju9Var.f3433i = onLongClickListener;
        CheckableImageButton checkableImageButton = ju9Var.d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        bh7.M(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        ju9 ju9Var = this.b;
        ju9Var.f3432h = scaleType;
        ju9Var.d.setScaleType(scaleType);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        ju9 ju9Var = this.b;
        if (ju9Var.e != colorStateList) {
            ju9Var.e = colorStateList;
            bh7.e(ju9Var.a, ju9Var.d, colorStateList, ju9Var.f);
        }
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        ju9 ju9Var = this.b;
        if (ju9Var.f != mode) {
            ju9Var.f = mode;
            bh7.e(ju9Var.a, ju9Var.d, ju9Var.e, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.b.c(z);
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        d93 d93Var = this.c;
        d93Var.getClass();
        d93Var.p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        d93Var.q.setText(charSequence);
        d93Var.m();
    }

    public void setSuffixTextAppearance(int i2) {
        this.c.q.setTextAppearance(i2);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.c.q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@Nullable faa faaVar) {
        EditText editText = this.d;
        if (editText != null) {
            d7b.o(editText, faaVar);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.b0) {
            this.b0 = typeface;
            b bVar = this.v0;
            boolean zM = bVar.m(typeface);
            boolean zO = bVar.o(typeface);
            if (zM || zO) {
                bVar.i(false);
            }
            lx4 lx4Var = this.j;
            if (typeface != lx4Var.B) {
                lx4Var.B = typeface;
                AppCompatTextView appCompatTextView = lx4Var.r;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = lx4Var.y;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.o;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.O != 1) {
            FrameLayout frameLayout = this.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z, boolean z2) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.d;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.d;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.i0;
        b bVar = this.v0;
        if (colorStateList2 != null) {
            bVar.j(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.i0;
            int colorForState = this.s0;
            if (colorStateList3 != null) {
                colorForState = colorStateList3.getColorForState(new int[]{-16842910}, colorForState);
            }
            bVar.j(ColorStateList.valueOf(colorForState));
        } else if (m()) {
            AppCompatTextView appCompatTextView2 = this.j.r;
            bVar.j(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.m && (appCompatTextView = this.o) != null) {
            bVar.j(appCompatTextView.getTextColors());
        } else if (z4 && (colorStateList = this.j0) != null && bVar.o != colorStateList) {
            bVar.o = colorStateList;
            bVar.i(false);
        }
        d93 d93Var = this.c;
        ju9 ju9Var = this.b;
        if (z3 || !this.w0 || (isEnabled() && z4)) {
            if (z2 || this.u0) {
                ValueAnimator valueAnimator = this.y0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.y0.cancel();
                }
                if (z && this.x0) {
                    a(1.0f);
                } else {
                    bVar.p(1.0f);
                }
                this.u0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.d;
                v(editText3 != null ? editText3.getText() : null);
                ju9Var.j = false;
                ju9Var.e();
                d93Var.r = false;
                d93Var.m();
                return;
            }
            return;
        }
        if (z2 || !this.u0) {
            ValueAnimator valueAnimator2 = this.y0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.y0.cancel();
            }
            if (z && this.x0) {
                a(0.0f);
            } else {
                bVar.p(0.0f);
            }
            if (e() && !((pz1) this.F).y.r.isEmpty() && e()) {
                ((pz1) this.F).x(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.u0 = true;
            AppCompatTextView appCompatTextView3 = this.t;
            if (appCompatTextView3 != null && this.s) {
                appCompatTextView3.setText((CharSequence) null);
                rja.a(this.a, this.x);
                this.t.setVisibility(4);
            }
            ju9Var.j = true;
            ju9Var.e();
            d93Var.r = true;
            d93Var.m();
        }
    }

    public final void v(Editable editable) {
        ((gx8) this.n).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.a;
        if (length != 0 || this.u0) {
            AppCompatTextView appCompatTextView = this.t;
            if (appCompatTextView == null || !this.s) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            rja.a(frameLayout, this.x);
            this.t.setVisibility(4);
            return;
        }
        if (this.t == null || !this.s || TextUtils.isEmpty(this.r)) {
            return;
        }
        this.t.setText(this.r);
        rja.a(frameLayout, this.w);
        this.t.setVisibility(0);
        this.t.bringToFront();
        announceForAccessibility(this.r);
    }

    public final void w(boolean z, boolean z2) {
        int defaultColor = this.n0.getDefaultColor();
        int colorForState = this.n0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.n0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.T = colorForState2;
        } else if (z2) {
            this.T = colorForState;
        } else {
            this.T = defaultColor;
        }
    }

    public final void x() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.F == null || this.O == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.d) != null && editText.isHovered())) {
            z = true;
        }
        if (!isEnabled()) {
            this.T = this.s0;
        } else if (m()) {
            if (this.n0 != null) {
                w(z2, z);
            } else {
                this.T = getErrorCurrentTextColors();
            }
        } else if (!this.m || (appCompatTextView = this.o) == null) {
            if (z2) {
                this.T = this.m0;
            } else if (z) {
                this.T = this.l0;
            } else {
                this.T = this.k0;
            }
        } else if (this.n0 != null) {
            w(z2, z);
        } else {
            this.T = appCompatTextView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            p();
        }
        d93 d93Var = this.c;
        TextInputLayout textInputLayout = d93Var.a;
        CheckableImageButton checkableImageButton = d93Var.g;
        TextInputLayout textInputLayout2 = d93Var.a;
        d93Var.k();
        bh7.H(textInputLayout2, d93Var.c, d93Var.d);
        bh7.H(textInputLayout2, checkableImageButton, d93Var.k);
        if (d93Var.a() instanceof t23) {
            if (!textInputLayout.m() || checkableImageButton.getDrawable() == null) {
                bh7.e(textInputLayout, checkableImageButton, d93Var.k, d93Var.l);
            } else {
                Drawable drawableMutate = checkableImageButton.getDrawable().mutate();
                n03.g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        ju9 ju9Var = this.b;
        bh7.H(ju9Var.a, ju9Var.d, ju9Var.e);
        if (this.O == 2) {
            int i2 = this.Q;
            if (z2 && isEnabled()) {
                this.Q = this.S;
            } else {
                this.Q = this.R;
            }
            if (this.Q != i2 && e() && !this.u0) {
                if (e()) {
                    ((pz1) this.F).x(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.O == 1) {
            if (!isEnabled()) {
                this.U = this.p0;
            } else if (z && !z2) {
                this.U = this.r0;
            } else if (z2) {
                this.U = this.q0;
            } else {
                this.U = this.o0;
            }
        }
        b();
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
        }
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.b.d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.b.b(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.c.g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.c.g.setImageDrawable(drawable);
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.c.g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.c.h(drawable);
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        d93 d93Var = this.c;
        TextInputLayout textInputLayout = d93Var.a;
        CheckableImageButton checkableImageButton = d93Var.g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            bh7.e(textInputLayout, checkableImageButton, d93Var.k, d93Var.l);
            bh7.H(textInputLayout, checkableImageButton, d93Var.k);
        }
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, com.newleaf.app.android.victor.R.attr.textInputStyle);
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }
}
