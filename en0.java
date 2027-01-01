package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.bumptech.glide.request.a;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class en0 implements q7a {
    public final ImageView a;
    public final jeb b;
    public Animatable c;
    public final /* synthetic */ int d;

    public en0(ImageView imageView, int i2) {
        this.d = i2;
        in7.q(imageView, "Argument must not be null");
        this.a = imageView;
        this.b = new jeb(imageView);
    }

    @Override // defpackage.q7a
    public final void a(a aVar) {
        this.b.b.remove(aVar);
    }

    @Override // defpackage.q7a
    public final void b(Drawable drawable) {
        jeb jebVar = this.b;
        ViewTreeObserver viewTreeObserver = jebVar.a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(jebVar.c);
        }
        jebVar.c = null;
        jebVar.b.clear();
        Animatable animatable = this.c;
        if (animatable != null) {
            animatable.stop();
        }
        h(null);
        this.c = null;
        this.a.setImageDrawable(drawable);
    }

    public void c(Drawable drawable) {
        this.a.setImageDrawable(drawable);
    }

    @Override // defpackage.q7a
    public final void d(nu8 nu8Var) {
        this.a.setTag(R.id.glide_custom_view_target_tag, nu8Var);
    }

    @Override // defpackage.q7a
    public final void e(Object obj) {
        h(obj);
        if (!(obj instanceof Animatable)) {
            this.c = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.c = animatable;
        animatable.start();
    }

    @Override // defpackage.q7a
    public final void f(a aVar) throws Throwable {
        jeb jebVar = this.b;
        ArrayList arrayList = jebVar.b;
        View view = jebVar.a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iA = jebVar.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iA2 = jebVar.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            aVar.l(iA, iA2);
            return;
        }
        if (!arrayList.contains(aVar)) {
            arrayList.add(aVar);
        }
        if (jebVar.c == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            iz1 iz1Var = new iz1(jebVar);
            jebVar.c = iz1Var;
            viewTreeObserver.addOnPreDrawListener(iz1Var);
        }
    }

    @Override // defpackage.q7a
    public final void g(Drawable drawable) {
        h(null);
        this.c = null;
        this.a.setImageDrawable(drawable);
    }

    @Override // defpackage.q7a
    public final nu8 getRequest() {
        Object tag = this.a.getTag(R.id.glide_custom_view_target_tag);
        if (tag != null) {
            if (tag instanceof nu8) {
                return (nu8) tag;
            }
            zg0.p("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    public void h(Object obj) {
        switch (this.d) {
            case 0:
                this.a.setImageBitmap((Bitmap) obj);
                break;
            default:
                c((Drawable) obj);
                break;
        }
    }

    @Override // defpackage.q7a
    public void i(Drawable drawable) {
        h(null);
        this.c = null;
        this.a.setImageDrawable(drawable);
    }

    @Override // defpackage.yr5
    public final void onStart() {
        Animatable animatable = this.c;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // defpackage.yr5
    public final void onStop() {
        Animatable animatable = this.c;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public final String toString() {
        return "Target for: " + this.a;
    }

    @Override // defpackage.yr5
    public final void onDestroy() {
    }
}
