package io.bidmachine.rendering.internal;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.ao;
import defpackage.go;
import defpackage.go5;
import defpackage.hu8;
import defpackage.ib0;
import defpackage.ki1;
import defpackage.od;
import defpackage.p53;
import defpackage.v0c;
import defpackage.wn;
import defpackage.xc4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public final Object a;
    public final od b;
    public final FrameLayout c;
    public final HashSet d;
    public final c e;
    public final a f;

    public b(Object obj, Context context, hu8 hu8Var, od odVar) {
        a aVar;
        obj.getClass();
        context.getClass();
        hu8Var.getClass();
        odVar.getClass();
        this.a = obj;
        this.b = odVar;
        this.c = new FrameLayout(context);
        this.d = new HashSet();
        this.e = new c();
        ib0 ib0Var = odVar.b;
        if (ib0Var != null) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            aVar = new a(applicationContext, hu8Var, ib0Var);
        } else {
            aVar = null;
        }
        this.f = aVar;
    }

    public final void a(v0c v0cVar, CopyOnWriteArrayList copyOnWriteArrayList, p53 p53Var, ao aoVar, Function0 function0, Function0 function1) {
        Object obj;
        io.bidmachine.rendering.internal.adform.a aVar = (io.bidmachine.rendering.internal.adform.a) v0cVar;
        View viewB = aVar.B();
        if (viewB == null) {
            function1.invoke();
            return;
        }
        if (p53Var == null) {
            p53Var = aVar.f.e;
        }
        if (Intrinsics.b(p53Var, aVar.w)) {
            function1.invoke();
            return;
        }
        c.C0469c c0469c = new c.C0469c(p53Var, aVar, copyOnWriteArrayList);
        c cVar = this.e;
        c.b bVar = new c.b(c0469c, viewB, function1, function0);
        cVar.getClass();
        cVar.a(viewB);
        if (aoVar == null) {
            bVar.invoke();
            return;
        }
        go goVar = aoVar.a;
        ArrayList arrayList = aoVar.b;
        int size = arrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i2);
                i2++;
            }
        } while (!(((wn) obj) instanceof go5));
        if (((wn) obj) == null) {
            bVar.invoke();
        } else {
            ki1.C(cVar.b, cVar.a, null, new e.b(viewB, cVar, goVar, arrayList, bVar, c0469c, null), 2);
        }
    }

    public final void b(io.bidmachine.rendering.internal.adform.a aVar) {
        a aVar2;
        aVar.getClass();
        HashSet hashSet = this.d;
        hashSet.remove(aVar);
        if (!hashSet.isEmpty() || (aVar2 = this.f) == null) {
            return;
        }
        a.g(aVar2, this.a, this.c, null, null, new xc4(), 12);
    }
}
