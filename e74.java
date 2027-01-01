package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class e74 {
    public static final b69 q = b69.x;
    public static final b69 r = b69.w;
    public final Resources a;
    public int b = 300;
    public float c = 0.0f;
    public Drawable d = null;
    public d69 e;
    public Drawable f;
    public d69 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f2663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d69 f2664i;
    public Drawable j;
    public d69 k;
    public d69 l;
    public Drawable m;
    public List n;
    public StateListDrawable o;
    public g19 p;

    public e74(Resources resources) {
        this.a = resources;
        b69 b69Var = q;
        this.e = b69Var;
        this.f = null;
        this.g = b69Var;
        this.f2663h = null;
        this.f2664i = b69Var;
        this.j = null;
        this.k = b69Var;
        this.l = r;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
    }

    public final d74 a() {
        List list = this.n;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Drawable) it.next()).getClass();
            }
        }
        return new d74(this);
    }
}
