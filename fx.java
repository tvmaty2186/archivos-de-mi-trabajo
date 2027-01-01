package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.view.animation.AnimationSet;
import razerdp.basepopup.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class fx extends b {
    public final /* synthetic */ int l;
    public float m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fx(Activity activity, int i2) {
        super(activity);
        this.l = i2;
    }

    @Override // razerdp.basepopup.b
    public final AnimationSet e() {
        switch (this.l) {
            case 0:
                zn znVar = new zn();
                razerdp.util.animation.b bVar = new razerdp.util.animation.b();
                bVar.d = 0.5f;
                bVar.e = this.m;
                bVar.l = 1.0f;
                bVar.n = 0.0f;
                bVar.p = true;
                bVar.m = 1.0f;
                bVar.o = 0.0f;
                bVar.q = true;
                znVar.b(bVar);
                AnimationSet animationSetA = znVar.a();
                animationSetA.setDuration(200L);
                return animationSetA;
            default:
                zn znVar2 = new zn();
                razerdp.util.animation.b bVar2 = new razerdp.util.animation.b();
                bVar2.d = 0.5f;
                bVar2.e = this.m;
                bVar2.l = 1.0f;
                bVar2.n = 0.0f;
                bVar2.p = true;
                bVar2.m = 1.0f;
                bVar2.o = 0.0f;
                bVar2.q = true;
                znVar2.b(bVar2);
                AnimationSet animationSetA2 = znVar2.a();
                animationSetA2.setDuration(200L);
                return animationSetA2;
        }
    }

    @Override // razerdp.basepopup.b
    public final AnimationSet f() {
        switch (this.l) {
            case 0:
                zn znVar = new zn();
                razerdp.util.animation.b bVar = new razerdp.util.animation.b();
                bVar.d = 0.5f;
                bVar.e = this.m;
                bVar.l = 0.0f;
                bVar.n = 1.0f;
                bVar.p = true;
                bVar.m = 0.0f;
                bVar.o = 1.0f;
                bVar.q = true;
                znVar.b(bVar);
                AnimationSet animationSetA = znVar.a();
                animationSetA.setDuration(200L);
                return animationSetA;
            default:
                zn znVar2 = new zn();
                razerdp.util.animation.b bVar2 = new razerdp.util.animation.b();
                bVar2.d = 0.5f;
                bVar2.e = this.m;
                bVar2.l = 0.0f;
                bVar2.n = 1.0f;
                bVar2.p = true;
                bVar2.m = 0.0f;
                bVar2.o = 1.0f;
                bVar2.q = true;
                znVar2.b(bVar2);
                AnimationSet animationSetA2 = znVar2.a();
                animationSetA2.setDuration(200L);
                return animationSetA2;
        }
    }

    @Override // razerdp.basepopup.b
    public final void g(Rect rect, Rect rect2) {
        int i2 = this.l;
        rect.getClass();
        rect2.getClass();
        switch (i2) {
            case 0:
                this.m = z69.a(7.0f) / rect.height();
                break;
            default:
                this.m = z69.a(7.0f) / rect.height();
                break;
        }
    }
}
