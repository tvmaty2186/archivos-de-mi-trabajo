package defpackage;

import android.content.Context;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jp6 {
    public final float a;
    public final Rect b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final Rect f;
    public final Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f3416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f3417i;

    public jp6(Context context) {
        context.getClass();
        float fH = ci2.h(context);
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        Rect rect5 = new Rect();
        Rect rect6 = new Rect();
        Rect rect7 = new Rect();
        Rect rect8 = new Rect();
        this.a = fH;
        this.b = rect;
        this.c = rect2;
        this.d = rect3;
        this.e = rect4;
        this.f = rect5;
        this.g = rect6;
        this.f3416h = rect7;
        this.f3417i = rect8;
    }

    public final boolean a(Rect rect, Rect rect2, int i2, int i3, int i4, int i5) {
        if (rect.left == i2 && rect.top == i3 && i2 + i4 == rect.right && i3 + i5 == rect.bottom) {
            return false;
        }
        rect.set(i2, i3, i4 + i2, i5 + i3);
        x20.O(rect2, rect, this.a);
        return true;
    }
}
