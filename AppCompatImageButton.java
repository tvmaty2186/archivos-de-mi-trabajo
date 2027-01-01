package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.ju;
import defpackage.nt;
import defpackage.pba;
import defpackage.yda;
import defpackage.zda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AppCompatImageButton extends ImageButton {
    public final nt a;
    public final ju b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        yda.a(context);
        this.c = false;
        pba.a(getContext(), this);
        nt ntVar = new nt(this);
        this.a = ntVar;
        ntVar.d(attributeSet, i2);
        ju juVar = new ju(this);
        this.b = juVar;
        juVar.b(attributeSet, i2);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        nt ntVar = this.a;
        if (ntVar != null) {
            ntVar.a();
        }
        ju juVar = this.b;
        if (juVar != null) {
            juVar.a();
        }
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
    public ColorStateList getSupportImageTintList() {
        zda zdaVar;
        ju juVar = this.b;
        if (juVar == null || (zdaVar = juVar.b) == null) {
            return null;
        }
        return (ColorStateList) zdaVar.c;
    }

    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        zda zdaVar;
        ju juVar = this.b;
        if (juVar == null || (zdaVar = juVar.b) == null) {
            return null;
        }
        return (PorterDuff.Mode) zdaVar.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(this.b.a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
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

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        ju juVar = this.b;
        if (juVar != null) {
            juVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        ju juVar = this.b;
        if (juVar != null && drawable != null && !this.c) {
            juVar.c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (juVar != null) {
            juVar.a();
            if (this.c) {
                return;
            }
            ImageView imageView = juVar.a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(juVar.c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i2) {
        super.setImageLevel(i2);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        this.b.c(i2);
    }

    @Override // android.widget.ImageView
    public void setImageURI(@Nullable Uri uri) {
        super.setImageURI(uri);
        ju juVar = this.b;
        if (juVar != null) {
            juVar.a();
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

    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        ju juVar = this.b;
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
        ju juVar = this.b;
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

    public AppCompatImageButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }
}
