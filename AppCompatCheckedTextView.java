package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.a13;
import defpackage.av;
import defpackage.d7b;
import defpackage.ef8;
import defpackage.iu;
import defpackage.iw6;
import defpackage.jw;
import defpackage.jx6;
import defpackage.nt;
import defpackage.pba;
import defpackage.pt;
import defpackage.r34;
import defpackage.yda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AppCompatCheckedTextView extends CheckedTextView {
    public final pt a;
    public final nt b;
    public final av c;
    public iu d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckedTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, i2);
        yda.a(context);
        pba.a(getContext(), this);
        av avVar = new av(this);
        this.c = avVar;
        avVar.f(attributeSet, i2);
        avVar.b();
        nt ntVar = new nt(this);
        this.b = ntVar;
        ntVar.d(attributeSet, i2);
        this.a = new pt(this, 0);
        Context context2 = getContext();
        int[] iArr = ef8.m;
        jw jwVarQ = jw.q(context2, attributeSet, iArr, i2);
        TypedArray typedArray = (TypedArray) jwVarQ.b;
        d7b.n(this, getContext(), iArr, attributeSet, (TypedArray) jwVarQ.b, i2, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(jx6.p(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(jx6.p(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(jx6.p(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(jwVarQ.g(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(a13.c(typedArray.getInt(3, -1), null));
            }
            jwVarQ.r();
            getEmojiTextViewHelper().b(attributeSet, i2);
        } catch (Throwable th) {
            jwVarQ.r();
            throw th;
        }
    }

    @NonNull
    private iu getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new iu(this);
        }
        return this.d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        av avVar = this.c;
        if (avVar != null) {
            avVar.b();
        }
        nt ntVar = this.b;
        if (ntVar != null) {
            ntVar.a();
        }
        pt ptVar = this.a;
        if (ptVar != null) {
            ptVar.b();
        }
    }

    @Override // android.widget.TextView
    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return r34.P(super.getCustomSelectionActionModeCallback());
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

    @Nullable
    public ColorStateList getSupportCheckMarkTintList() {
        pt ptVar = this.a;
        if (ptVar != null) {
            return (ColorStateList) ptVar.b;
        }
        return null;
    }

    @Nullable
    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        iw6.M(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(@Nullable Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        pt ptVar = this.a;
        if (ptVar != null) {
            if (ptVar.f) {
                ptVar.f = false;
            } else {
                ptVar.f = true;
                ptVar.b();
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(r34.S(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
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

    public void setSupportCheckMarkTintList(@Nullable ColorStateList colorStateList) {
        pt ptVar = this.a;
        if (ptVar != null) {
            ptVar.b = colorStateList;
            ptVar.d = true;
            ptVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(@Nullable PorterDuff.Mode mode) {
        pt ptVar = this.a;
        if (ptVar != null) {
            ptVar.c = mode;
            ptVar.e = true;
            ptVar.b();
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        av avVar = this.c;
        if (avVar != null) {
            avVar.g(i2, context);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i2) {
        setCheckMarkDrawable(jx6.p(getContext(), i2));
    }

    public AppCompatCheckedTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkedTextViewStyle);
    }
}
