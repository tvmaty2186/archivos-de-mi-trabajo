package io.bidmachine.rendering.internal.meanbackground;

import defpackage.a0b;
import defpackage.byb;
import defpackage.i4c;
import defpackage.l0c;
import defpackage.p57;
import defpackage.ppb;
import defpackage.rv;
import defpackage.u1c;
import defpackage.uxb;
import defpackage.w4c;
import defpackage.y0c;
import kotlin.Lazy;
import kotlin.coroutines.CoroutineContext;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public final CoroutineContext a;
    public final i4c b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f3260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p57 f3261i;
    public final y0c j;
    public final uxb k;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum EnumC0476b {
        TopLeft,
        TopRight,
        BottomLeft,
        BottomRight
    }

    public b() {
        CoroutineContext coroutineContextPlus = kotlin.coroutines.f.plus(rv.b(), io.bidmachine.rendering.internal.d.f3246i.a());
        i4c i4cVar = new i4c();
        coroutineContextPlus.getClass();
        this.a = coroutineContextPlus;
        this.b = i4cVar;
        this.c = kotlin.a.b(new g.h(this));
        this.d = kotlin.a.b(g.c.a);
        this.e = kotlin.a.b(g.d.a);
        this.f = kotlin.a.b(new g.e(this));
        this.g = kotlin.a.b(g.f.a);
        this.f3260h = kotlin.a.b(new g.C0477g(this));
        this.f3261i = new p57(18);
        int i2 = i4cVar.a.b;
        this.j = new y0c(new l0c(i4cVar.b, i4cVar.c, new a0b(i2, 9)));
        this.k = new uxb(new a0b(i2, 9));
    }

    public final a a(Integer num) {
        i4c i4cVar = this.b;
        return new a(this.a, this.k, new ppb(new u1c(num, i4cVar.e, i4cVar.f, i4cVar.g)), this.f3261i);
    }

    public final byb b(Integer num) {
        int iIntValue = num.intValue();
        i4c i4cVar = this.b;
        int i2 = i4cVar.a.b;
        IntRange intRange = i4cVar.d;
        return new byb(new w4c(iIntValue, i2, intRange.a, intRange.b), this.f3261i);
    }
}
