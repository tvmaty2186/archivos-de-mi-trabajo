package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.av;
import defpackage.cfb;
import defpackage.iu;
import defpackage.iv;
import defpackage.n60;
import defpackage.nt;
import defpackage.pba;
import defpackage.r34;
import defpackage.yda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AppCompatButton extends Button implements n60 {
    public final nt a;
    public final av b;
    public iu c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        yda.a(context);
        pba.a(getContext(), this);
        nt ntVar = new nt(this);
        this.a = ntVar;
        ntVar.d(attributeSet, i2);
        av avVar = new av(this);
        this.b = avVar;
        avVar.f(attributeSet, i2);
        avVar.b();
        getEmojiTextViewHelper().b(attributeSet, i2);
    }

    @NonNull
    private iu getEmojiTextViewHelper() {
        if (this.c == null) {
            this.c = new iu(this);
        }
        return this.c;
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

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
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

    public void setSupportAllCaps(boolean z) {
        av avVar = this.b;
        if (avVar != null) {
            avVar.a.setAllCaps(z);
        }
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
    public final void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        av avVar = this.b;
        if (avVar != null) {
            avVar.g(i2, context);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i2, float f) {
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

    public AppCompatButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    public AppCompatButton(Context context) {
        this(context, null);
    }
}
