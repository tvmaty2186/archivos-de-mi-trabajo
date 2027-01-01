package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.ju;
import defpackage.nt;
import defpackage.pba;
import defpackage.yda;
import defpackage.zda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    private final nt mBackgroundTintHelper;
    private boolean mHasLevel;
    private final ju mImageHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        yda.a(context);
        this.mHasLevel = false;
        pba.a(getContext(), this);
        nt ntVar = new nt(this);
        this.mBackgroundTintHelper = ntVar;
        ntVar.d(attributeSet, i2);
        ju juVar = new ju(this);
        this.mImageHelper = juVar;
        juVar.b(attributeSet, i2);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        nt ntVar = this.mBackgroundTintHelper;
        if (ntVar != null) {
            ntVar.a();
        }
        ju juVar = this.mImageHelper;
        if (juVar != null) {
            juVar.a();
        }
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        nt ntVar = this.mBackgroundTintHelper;
        if (ntVar != null) {
            return ntVar.b();
        }
        return null;
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        nt ntVar = this.mBackgroundTintHelper;
        if (ntVar != null) {
            return ntVar.c();
        }
        return null;
    }

    @Nullable
    public ColorStateList getSupportImageTintList() {
        zda zdaVar;
        ju juVar = this.mImageHelper;
        if (juVar == null || (zdaVar = juVar.b) == null) {
            return null;
        }
        return (ColorStateList) zdaVar.c;
    }

    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        zda zdaVar;
        ju juVar = this.mImageHelper;
        if (juVar == null || (zdaVar = juVar.b) == null) {
            return null;
        }
        return (PorterDuff.Mode) zdaVar.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return !(this.mImageHelper.a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        nt ntVar = this.mBackgroundTintHelper;
        if (ntVar != null) {
            ntVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        nt ntVar = this.mBackgroundTintHelper;
        if (ntVar != null) {
            ntVar.f(i2);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        ju juVar = this.mImageHelper;
        if (juVar != null) {
            juVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        ju juVar = this.mImageHelper;
        if (juVar != null && drawable != null && !this.mHasLevel) {
            juVar.c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        ju juVar2 = this.mImageHelper;
        if (juVar2 != null) {
            juVar2.a();
            if (this.mHasLevel) {
                return;
            }
            ju juVar3 = this.mImageHelper;
            ImageView imageView = juVar3.a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(juVar3.c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i2) {
        super.setImageLevel(i2);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        ju juVar = this.mImageHelper;
        if (juVar != null) {
            juVar.c(i2);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(@Nullable Uri uri) {
        super.setImageURI(uri);
        ju juVar = this.mImageHelper;
        if (juVar != null) {
            juVar.a();
        }
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        nt ntVar = this.mBackgroundTintHelper;
        if (ntVar != null) {
            ntVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        nt ntVar = this.mBackgroundTintHelper;
        if (ntVar != null) {
            ntVar.i(mode);
        }
    }

    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        ju juVar = this.mImageHelper;
        if (juVar != null) {
            if (juVar.b == null) {
                juVar.b = new zda();
            }
            zda zdaVar = juVar.b;
            zdaVar.c = colorStateList;
            zdaVar.b = true;
            juVar.a();
        }
    }

    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        ju juVar = this.mImageHelper;
        if (juVar != null) {
            if (juVar.b == null) {
                juVar.b = new zda();
            }
            zda zdaVar = juVar.b;
            zdaVar.d = mode;
            zdaVar.a = true;
            juVar.a();
        }
    }

    public AppCompatImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(@NonNull Context context) {
        this(context, null);
    }
}
