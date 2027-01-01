package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.w;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements Comparator {
    public final double a;
    public final Long b;
    public final Integer c;
    public final Integer d;

    public b(double d, Long l, Integer num, Integer num2) {
        this.a = d;
        this.b = l;
        this.c = num;
        this.d = num2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        w wVar = (w) obj;
        w wVar2 = (w) obj2;
        wVar.getClass();
        wVar2.getClass();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        o oVar = new o(ref$IntRef, ref$IntRef2, 0);
        Integer num = wVar.d;
        Integer num2 = wVar.e;
        Integer num3 = this.c;
        Integer num4 = this.d;
        Double d = p.d(num, num2, num3, num4);
        Integer num5 = wVar2.d;
        Integer num6 = wVar2.e;
        oVar.invoke(p.e(d, p.d(num5, num6, num3, num4)));
        oVar.invoke(p.e(p.j(num, num2, num3, num4), p.j(num5, num6, num3, num4)));
        double d2 = this.a;
        Long l = this.b;
        oVar.invoke(p.e(p.c(wVar, d2, l), p.c(wVar2, d2, l)));
        Pair pair = new Pair(Integer.valueOf(ref$IntRef.element), Integer.valueOf(ref$IntRef2.element));
        return Intrinsics.c(((Number) pair.component2()).intValue(), ((Number) pair.component1()).intValue());
    }
}
