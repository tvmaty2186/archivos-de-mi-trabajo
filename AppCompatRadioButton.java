package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.av;
import defpackage.bea;
import defpackage.iu;
import defpackage.jx6;
import defpackage.nt;
import defpackage.pba;
import defpackage.pt;
import defpackage.yda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AppCompatRadioButton extends RadioButton implements bea {
    public final pt a;
    public final nt b;
    public final av c;
    public iu d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatRadioButton(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        yda.a(context);
        pba.a(getContext(), this);
        pt ptVar = new pt(this, 1);
        this.a = ptVar;
        ptVar.g(attributeSet, i2);
        nt ntVar = new nt(this);
        this.b = ntVar;
        ntVar.d(attributeSet, i2);
        av avVar = new av(this);
        this.c = avVar;
        avVar.f(attributeSet, i2);
        getEmojiTextViewHelper().b(attributeSet, i2);
    }

    @NonNull
    private iu getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new iu(this);
        }
        return this.d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        nt ntVar = this.b;
        if (ntVar != null) {
            ntVar.a();
        }
        av avVar = this.c;
        if (avVar != null) {
            avVar.b();
        }
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        nt ntVar = this.b;
        if (ntVar != null) {
            return ntVar.b();
        }
        return null;
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        nt ntVar = this.b;
        if (ntVar != null) {
            return ntVar.c();
        }
        return null;
    }

    @Override // defpackage.bea
    @Nullable
    public ColorStateList getSupportButtonTintList() {
        pt ptVar = this.a;
        if (ptVar != null) {
            return (ColorStateList) ptVar.b;
        }
        return null;
    }

    @Nullable
    public PorterDuff.Mode getSupportButtonTintMode() {
        pt ptVar = this.a;
        if (ptVar != null) {
            return (PorterDuff.Mode) ptVar.c;
        }
        return null;
    }

    @Nullable
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    @Nullable
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        nt ntVar = this.b;
        if (ntVar != null) {
            ntVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        nt ntVar = this.b;
        if (ntVar != null) {
            ntVar.f(i2);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        pt ptVar = this.a;
        if (ptVar != null) {
            if (ptVar.f) {
                ptVar.f = false;
            } else {
                ptVar.f = true;
                ptVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        av avVar = this.c;
        if (avVar != null) {
            avVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        av avVar = this.c;
        if (avVar != null) {
            avVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        nt ntVar = this.b;
        if (ntVar != null) {
            ntVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        nt ntVar = this.b;
        if (ntVar != null) {
            ntVar.i(mode);
        }
    }

    @Override // defpackage.bea
    public void setSupportButtonTintList(@Nullable ColorStateList colorStateList) {
        pt ptVar = this.a;
        if (ptVar != null) {
            ptVar.b = colorStateList;
            ptVar.d = true;
            ptVar.a();
        }
    }

    @Override // defpackage.bea
    public void setSupportButtonTintMode(@Nullable PorterDuff.Mode mode) {
        pt ptVar = this.a;
        if (ptVar != null) {
            ptVar.c = mode;
            ptVar.e = true;
            ptVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        av avVar = this.c;
        avVar.k(colorStateList);
        avVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        av avVar = this.c;
        avVar.l(mode);
        avVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i2) {
        setButtonDrawable(jx6.p(getContext(), i2));
    }

    public AppCompatRadioButton(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.radioButtonStyle);
    }
}
