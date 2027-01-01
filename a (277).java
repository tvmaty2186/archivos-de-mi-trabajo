package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i0;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements Comparator {
    public final Integer a;
    public final Integer b;

    public a(Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object obj3;
        Object next;
        i0 i0Var;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.j jVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.j) obj;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.j jVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.j) obj2;
        jVar.getClass();
        jVar2.getClass();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        o oVar = new o(ref$IntRef, ref$IntRef2, 1);
        Integer num = jVar.a;
        Integer num2 = jVar.b;
        Integer num3 = this.a;
        Integer num4 = this.b;
        Double d = p.d(num, num2, num3, num4);
        Integer num5 = jVar2.a;
        Integer num6 = jVar2.b;
        oVar.invoke(p.e(d, p.d(num5, num6, num3, num4)));
        oVar.invoke(p.e(p.j(num, num2, num3, num4), p.j(num5, num6, num3, num4)));
        Iterator it = jVar.f.iterator();
        do {
            obj3 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            i0Var = (i0) next;
            i0Var.getClass();
        } while (!(i0Var instanceof h0));
        boolean z = next != null;
        for (Object obj4 : jVar2.f) {
            i0 i0Var2 = (i0) obj4;
            i0Var2.getClass();
            if (i0Var2 instanceof h0) {
                obj3 = obj4;
                break;
            }
        }
        oVar.invoke(new Pair(Boolean.valueOf(z), Boolean.valueOf(obj3 != null)));
        Pair pair = new Pair(Integer.valueOf(ref$IntRef.element), Integer.valueOf(ref$IntRef2.element));
        return Intrinsics.c(((Number) pair.component2()).intValue(), ((Number) pair.component1()).intValue());
    }
}
