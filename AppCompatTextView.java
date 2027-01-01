package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.av;
import defpackage.bv;
import defpackage.cfb;
import defpackage.ci2;
import defpackage.cv;
import defpackage.dv;
import defpackage.eba;
import defpackage.h9c;
import defpackage.i48;
import defpackage.iba;
import defpackage.iu;
import defpackage.iv;
import defpackage.iw6;
import defpackage.j48;
import defpackage.jx6;
import defpackage.n53;
import defpackage.n60;
import defpackage.nt;
import defpackage.pba;
import defpackage.pz;
import defpackage.qhc;
import defpackage.r34;
import defpackage.uma;
import defpackage.uu;
import defpackage.yda;
import defpackage.zg0;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AppCompatTextView extends TextView implements n60 {
    public final nt a;
    public final av b;
    public final pz c;
    public iu d;
    public boolean e;
    public h9c f;
    public Future g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        yda.a(context);
        this.e = false;
        this.f = null;
        pba.a(getContext(), this);
        nt ntVar = new nt(this);
        this.a = ntVar;
        ntVar.d(attributeSet, i2);
        av avVar = new av(this);
        this.b = avVar;
        avVar.f(attributeSet, i2);
        avVar.b();
        pz pzVar = new pz();
        pzVar.a = this;
        this.c = pzVar;
        getEmojiTextViewHelper().b(attributeSet, i2);
    }

    @NonNull
    private iu getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new iu(this);
        }
        return this.d;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        nt ntVar = this.a;
        if (ntVar != null) {
            ntVar.a();
        }
        av avVar = this.b;
        if (avVar != null) {
            avVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (cfb.c) {
            return super.getAutoSizeMaxTextSize();
        }
        av avVar = this.b;
        if (avVar != null) {
            return Math.round(avVar.f300i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (cfb.c) {
            return super.getAutoSizeMinTextSize();
        }
        av avVar = this.b;
        if (avVar != null) {
            return Math.round(avVar.f300i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (cfb.c) {
            return super.getAutoSizeStepGranularity();
        }
        av avVar = this.b;
        if (avVar != null) {
            return Math.round(avVar.f300i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView, defpackage.n60
    public int[] getAutoSizeTextAvailableSizes() {
        if (cfb.c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        av avVar = this.b;
        return avVar != null ? avVar.f300i.f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (cfb.c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        av avVar = this.b;
        if (avVar != null) {
            return avVar.f300i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return r34.P(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public bv getSuperCaller() {
        if (this.f == null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34) {
                this.f = new dv(this);
            } else if (i2 >= 28) {
                this.f = new cv(this);
            } else if (i2 >= 26) {
                this.f = new h9c(this, 6);
            }
        }
        return this.f;
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        nt ntVar = this.a;
        if (ntVar != null) {
            return ntVar.b();
        }
        return null;
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        nt ntVar = this.a;
        if (ntVar != null) {
            return ntVar.c();
        }
        return null;
    }

    @Nullable
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    @Nullable
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.g;
        if (future != null) {
            try {
                this.g = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                r34.t(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    @NonNull
    public TextClassifier getTextClassifier() {
        pz pzVar;
        if (Build.VERSION.SDK_INT >= 28 || (pzVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) pzVar.b;
        return textClassifier == null ? uu.a((TextView) pzVar.a) : textClassifier;
    }

    @NonNull
    public i48 getTextMetricsParamsCompat() {
        return r34.t(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i2;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 30 && inputConnectionOnCreateInputConnection != null) {
            CharSequence text = getText();
            if (i3 >= 30) {
                ci2.j(editorInfo, text);
            } else {
                text.getClass();
                if (i3 >= 30) {
                    ci2.j(editorInfo, text);
                } else {
                    int i4 = editorInfo.initialSelStart;
                    int i5 = editorInfo.initialSelEnd;
                    int i6 = i4 > i5 ? i5 : i4;
                    if (i4 <= i5) {
                        i4 = i5;
                    }
                    int length = text.length();
                    if (i6 < 0 || i4 > length || (i2 = editorInfo.inputType & 4095) == 129 || i2 == 225 || i2 == 18) {
                        n53.c(editorInfo, null, 0, 0);
                    } else if (length <= 2048) {
                        n53.c(editorInfo, text, i6, i4);
                    } else {
                        int i7 = i4 - i6;
                        int i8 = i7 > 1024 ? 0 : i7;
                        int i9 = 2048 - i8;
                        int iMin = Math.min(text.length() - i4, i9 - Math.min(i6, (int) (((double) i9) * 0.8d)));
                        int iMin2 = Math.min(i6, i9 - iMin);
                        int i10 = i6 - iMin2;
                        if (Character.isLowSurrogate(text.charAt(i10))) {
                            i10++;
                            iMin2--;
                        }
                        if (Character.isHighSurrogate(text.charAt((i4 + iMin) - 1))) {
                            iMin--;
                        }
                        int i11 = iMin2 + i8;
                        n53.c(editorInfo, i8 != i7 ? TextUtils.concat(text.subSequence(i10, i10 + iMin2), text.subSequence(i4, iMin + i4)) : text.subSequence(i10, i11 + iMin + i10), iMin2, i11);
                    }
                }
            }
        }
        iw6.M(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30 || i2 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        av avVar = this.b;
        if (avVar == null || cfb.c) {
            return;
        }
        avVar.f300i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i2, int i3) {
        Future future = this.g;
        if (future != null) {
            try {
                this.g = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                r34.t(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i2, i3);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        av avVar = this.b;
        if (avVar != null) {
            iv ivVar = avVar.f300i;
            if (cfb.c || !ivVar.e()) {
                return;
            }
            ivVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView, defpackage.n60
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i2, int i3, int i4, int i5) {
        if (cfb.c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i2, i3, i4, i5);
            return;
        }
        av avVar = this.b;
        if (avVar != null) {
            avVar.h(i2, i3, i4, i5);
        }
    }

    @Override // android.widget.TextView, defpackage.n60
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i2) {
        if (cfb.c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i2);
            return;
        }
        av avVar = this.b;
        if (avVar != null) {
            avVar.i(iArr, i2);
        }
    }

    @Override // android.widget.TextView, defpackage.n60
    public void setAutoSizeTextTypeWithDefaults(int i2) {
        if (cfb.c) {
            super.setAutoSizeTextTypeWithDefaults(i2);
            return;
        }
        av avVar = this.b;
        if (avVar != null) {
            avVar.j(i2);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        nt ntVar = this.a;
        if (ntVar != null) {
            ntVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        nt ntVar = this.a;
        if (ntVar != null) {
            ntVar.f(i2);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        av avVar = this.b;
        if (avVar != null) {
            avVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        av avVar = this.b;
        if (avVar != null) {
            avVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i2 != 0 ? jx6.p(context, i2) : null, i3 != 0 ? jx6.p(context, i3) : null, i4 != 0 ? jx6.p(context, i4) : null, i5 != 0 ? jx6.p(context, i5) : null);
        av avVar = this.b;
        if (avVar != null) {
            avVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i2 != 0 ? jx6.p(context, i2) : null, i3 != 0 ? jx6.p(context, i3) : null, i4 != 0 ? jx6.p(context, i4) : null, i5 != 0 ? jx6.p(context, i5) : null);
        av avVar = this.b;
        if (avVar != null) {
            avVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(r34.S(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().j(i2);
        } else {
            r34.J(this, i2);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().m(i2);
        } else {
            r34.K(this, i2);
        }
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i2, float f) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            getSuperCaller().r(i2, f);
        } else if (i3 >= 34) {
            iba.a(this, i2, f);
        } else {
            r34.L(this, Math.round(TypedValue.applyDimension(i2, f, getResources().getDisplayMetrics())));
        }
    }

    public void setPrecomputedText(@NonNull j48 j48Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        r34.t(this);
        throw null;
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        nt ntVar = this.a;
        if (ntVar != null) {
            ntVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        nt ntVar = this.a;
        if (ntVar != null) {
            ntVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        av avVar = this.b;
        avVar.k(colorStateList);
        avVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        av avVar = this.b;
        avVar.l(mode);
        avVar.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        av avVar = this.b;
        if (avVar != null) {
            avVar.g(i2, context);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(@Nullable TextClassifier textClassifier) {
        pz pzVar;
        if (Build.VERSION.SDK_INT >= 28 || (pzVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            pzVar.b = textClassifier;
        }
    }

    public void setTextFuture(@Nullable Future<j48> future) {
        this.g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(@NonNull i48 i48Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = i48Var.b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i2 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i2 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i2 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i2 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i2 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i2 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i2 = 7;
            }
        }
        setTextDirection(i2);
        getPaint().set(i48Var.a);
        eba.e(this, i48Var.c);
        eba.h(this, i48Var.d);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i2, float f) {
        boolean z = cfb.c;
        if (z) {
            super.setTextSize(i2, f);
            return;
        }
        av avVar = this.b;
        if (avVar != null) {
            iv ivVar = avVar.f300i;
            if (z || ivVar.e()) {
                return;
            }
            ivVar.f(f, i2);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i2) {
        Typeface typefaceCreate;
        if (this.e) {
            return;
        }
        if (typeface == null || i2 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            qhc qhcVar = uma.a;
            if (context == null) {
                zg0.p("Context cannot be null");
                return;
            }
            typefaceCreate = Typeface.create(typeface, i2);
        }
        this.e = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i2);
        } finally {
            this.e = false;
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i2) {
        r34.L(this, i2);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        av avVar = this.b;
        if (avVar != null) {
            avVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        av avVar = this.b;
        if (avVar != null) {
            avVar.b();
        }
    }

    public AppCompatTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public AppCompatTextView(Context context) {
        this(context, null);
    }
}
