package defpackage;

import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class u94 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ImageView a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Integer c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ iv8 f;
    public final /* synthetic */ Pair g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f4269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f4270i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ via m;
    public final /* synthetic */ ImageProcessOptions n;

    public u94(iv8 iv8Var, via viaVar, ImageView imageView, ImageProcessOptions imageProcessOptions, Integer num, Integer num2, Integer num3, String str, Pair pair, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = imageView;
        this.b = str;
        this.c = num;
        this.d = num2;
        this.e = num3;
        this.f = iv8Var;
        this.g = pair;
        this.f4269h = z;
        this.f4270i = z2;
        this.j = z3;
        this.k = z4;
        this.l = z5;
        this.m = viaVar;
        this.n = imageProcessOptions;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ImageView imageView = this.a;
        if (!imageView.isAttachedToWindow()) {
            if (imageView.getViewTreeObserver().isAlive()) {
                imageView.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            return true;
        }
        if (imageView.getViewTreeObserver().isAlive()) {
            imageView.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        Set set = x94.a;
        x94.o(this.f, this.m, this.a, this.n, this.c, this.d, this.e, this.b, this.g, this.f4269h, this.f4270i, this.j, this.k, this.l);
        return true;
    }
}
