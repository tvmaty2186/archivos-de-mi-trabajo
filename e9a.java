package defpackage;

import com.facebook.react.uimanager.ReactAccessibilityDelegate$AccessibilityRole;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$Role;
import com.facebook.react.views.text.TextTransform;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e9a {
    public float a;
    public boolean b;
    public boolean c;
    public float d;
    public boolean e;
    public float f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2669i;
    public float j;
    public TextTransform k;
    public boolean l;
    public boolean m;
    public ReactAccessibilityDelegate$AccessibilityRole n;
    public ReactAccessibilityDelegate$Role o;
    public int p;
    public int q;
    public String r;
    public String s;
    public Integer t;
    public Integer u;
    public float v;
    public float w;
    public float x;
    public int y;

    public final float a() {
        boolean z = this.c;
        float f = this.j;
        float fW = z ? jr0.W(f, Float.NaN) : jr0.U(f);
        int i2 = this.g;
        if (i2 > 0) {
            return fW / i2;
        }
        gha.i(dv9.h("FontSize should be a positive value. Current value: ", i2));
        return 0.0f;
    }

    public final void b(float f) {
        this.f2668h = f;
        if (f != -1.0f) {
            f = (float) (this.c ? Math.ceil(jr0.W(f, this.d)) : Math.ceil(jr0.U(f)));
        }
        this.g = (int) f;
    }

    public final void c(float f) {
        this.f2669i = f;
        float fW = Float.NaN;
        if (f != -1.0f) {
            fW = this.c ? jr0.W(f, Float.NaN) : jr0.U(f);
        }
        this.a = fW;
    }
}
