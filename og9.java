package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.alexvasilkov.gestures.Settings$Bounds;
import com.alexvasilkov.gestures.Settings$ExitType;
import com.alexvasilkov.gestures.Settings$Fit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class og9 {
    public long A;
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3808i;
    public float j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public int o;
    public Settings$Fit p;
    public Settings$Bounds q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public Settings$ExitType x;
    public int y;
    public int z;

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, je8.b);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, this.c);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, this.d);
        this.d = dimensionPixelSize;
        this.e = this.c > 0 && dimensionPixelSize > 0;
        this.f3807h = typedArrayObtainStyledAttributes.getFloat(12, this.f3807h);
        this.f3808i = typedArrayObtainStyledAttributes.getFloat(11, this.f3808i);
        this.j = typedArrayObtainStyledAttributes.getFloat(5, this.j);
        this.k = typedArrayObtainStyledAttributes.getFloat(17, this.k);
        this.l = typedArrayObtainStyledAttributes.getDimension(15, this.l);
        this.m = typedArrayObtainStyledAttributes.getDimension(16, this.m);
        this.n = typedArrayObtainStyledAttributes.getBoolean(7, this.n);
        this.o = typedArrayObtainStyledAttributes.getInt(10, this.o);
        this.p = Settings$Fit.values()[typedArrayObtainStyledAttributes.getInteger(8, this.p.ordinal())];
        this.q = Settings$Bounds.values()[typedArrayObtainStyledAttributes.getInteger(1, this.q.ordinal())];
        this.r = typedArrayObtainStyledAttributes.getBoolean(18, this.r);
        this.s = typedArrayObtainStyledAttributes.getBoolean(9, this.s);
        this.t = typedArrayObtainStyledAttributes.getBoolean(21, this.t);
        this.u = typedArrayObtainStyledAttributes.getBoolean(20, this.u);
        this.v = typedArrayObtainStyledAttributes.getBoolean(19, this.v);
        this.w = typedArrayObtainStyledAttributes.getBoolean(4, this.w);
        this.x = typedArrayObtainStyledAttributes.getBoolean(6, true) ? this.x : Settings$ExitType.NONE;
        this.A = typedArrayObtainStyledAttributes.getInt(0, (int) this.A);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            this.y++;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            this.z++;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean b() {
        if (c()) {
            return this.r || this.t || this.u || this.w;
        }
        return false;
    }

    public final boolean c() {
        return this.y <= 0;
    }

    public final boolean d() {
        return c() && this.r;
    }
}
