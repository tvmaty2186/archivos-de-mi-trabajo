package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kn extends Drawable.ConstantState {
    public final /* synthetic */ int a;
    public final Object b;

    public kn(nq0 nq0Var) {
        this.a = 1;
        this.b = nq0Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.a) {
            case 0:
                return ((Drawable.ConstantState) this.b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.a) {
            case 0:
                return ((Drawable.ConstantState) this.b).getChangingConfigurations();
            case 1:
                return 0;
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        switch (this.a) {
            case 0:
                ln lnVar = new ln(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.b).newDrawable(resources);
                lnVar.a = drawableNewDrawable;
                drawableNewDrawable.setCallback(lnVar.f);
                return lnVar;
            case 1:
            default:
                return super.newDrawable(resources);
            case 2:
                return new q84(this);
        }
    }

    public /* synthetic */ kn(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ln lnVar = new ln(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) obj).newDrawable();
                lnVar.a = drawableNewDrawable;
                drawableNewDrawable.setCallback(lnVar.f);
                return lnVar;
            case 1:
                return (nq0) obj;
            default:
                return new q84(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.a) {
            case 0:
                ln lnVar = new ln(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.b).newDrawable(resources, theme);
                lnVar.a = drawableNewDrawable;
                drawableNewDrawable.setCallback(lnVar.f);
                return lnVar;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
