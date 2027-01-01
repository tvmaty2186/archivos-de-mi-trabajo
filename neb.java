package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class neb extends reb {
    public final /* synthetic */ int g;

    @Override // defpackage.reb
    public final boolean b(float f, long j, m94 m94Var, View view) {
        switch (this.g) {
            case 0:
                view.setAlpha(a(f, j, m94Var, view));
                break;
            case 1:
                view.setElevation(a(f, j, m94Var, view));
                break;
            case 2:
                view.setRotation(a(f, j, m94Var, view));
                break;
            case 3:
                view.setRotationX(a(f, j, m94Var, view));
                break;
            case 4:
                view.setRotationY(a(f, j, m94Var, view));
                break;
            case 5:
                view.setScaleX(a(f, j, m94Var, view));
                break;
            case 6:
                view.setScaleY(a(f, j, m94Var, view));
                break;
            case 7:
                view.setTranslationX(a(f, j, m94Var, view));
                break;
            case 8:
                view.setTranslationY(a(f, j, m94Var, view));
                break;
            default:
                view.setTranslationZ(a(f, j, m94Var, view));
                break;
        }
        return this.d;
    }
}
