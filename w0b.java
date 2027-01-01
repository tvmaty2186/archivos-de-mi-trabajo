package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class w0b extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public w0b(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        x0b x0bVar = new x0b();
        x0bVar.a = (VectorDrawable) this.a.newDrawable();
        return x0bVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        x0b x0bVar = new x0b();
        x0bVar.a = (VectorDrawable) this.a.newDrawable(resources);
        return x0bVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        x0b x0bVar = new x0b();
        x0bVar.a = (VectorDrawable) this.a.newDrawable(resources, theme);
        return x0bVar;
    }
}
