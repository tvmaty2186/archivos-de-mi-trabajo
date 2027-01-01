package razerdp.util.animation;

import android.R;
import android.content.res.Resources;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.ScaleAnimation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class a {
    public static final long j = Resources.getSystem().getInteger(R.integer.config_mediumAnimTime);
    public static final AccelerateDecelerateInterpolator k = new AccelerateDecelerateInterpolator();
    public final String a = getClass().getSimpleName();
    public AccelerateDecelerateInterpolator b = k;
    public long c = j;
    public float d;
    public float e;
    public float f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4033i;

    public a(boolean z, boolean z2) {
        this.f4032h = z;
        this.f4033i = z2;
    }

    public final ScaleAnimation a(boolean z) {
        if (razerdp.util.log.b.a.get()) {
            StringBuilder sb = new StringBuilder("BaseConfig{interpolator=");
            AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = this.b;
            sb.append(accelerateDecelerateInterpolator == null ? "null" : accelerateDecelerateInterpolator.getClass().getSimpleName());
            sb.append(", duration=");
            sb.append(this.c);
            sb.append(", pivotX=");
            sb.append(this.d);
            sb.append(", pivotY=");
            sb.append(this.e);
            sb.append(", fillBefore=false, fillAfter=true}");
            razerdp.util.log.b.e(this.a, sb.toString(), toString());
        }
        b bVar = (b) this;
        float[] fArr = {z ? bVar.n : bVar.l, z ? bVar.l : bVar.n, z ? bVar.o : bVar.m, z ? bVar.m : bVar.o, z ? bVar.f : bVar.d, z ? bVar.g : bVar.e};
        ScaleAnimation scaleAnimation = new ScaleAnimation(fArr[0], fArr[1], fArr[2], fArr[3], 1, fArr[4], 1, fArr[5]);
        scaleAnimation.setFillBefore(false);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setDuration(bVar.c);
        scaleAnimation.setInterpolator(bVar.b);
        if (this.f4032h) {
            this.c = j;
            this.b = k;
            this.g = 0.0f;
            this.e = 0.0f;
            this.d = 0.0f;
        }
        if (this.f4033i) {
            b();
        }
        return scaleAnimation;
    }

    public abstract void b();
}
