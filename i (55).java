package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.y;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.z;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.t;
import defpackage.dd1;
import defpackage.gd1;
import defpackage.l2c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i a;
    public List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f1874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f1875i;
    public final p j;
    public final s k;
    public final ArrayList l;
    public int m;
    public final ArrayList n;
    public int o;

    public i(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, List list12, List list13, List list14, List list15) {
        q qVar = new q();
        s sVarA = t.a();
        iVar.getClass();
        sVarA.getClass();
        this.a = iVar;
        this.b = list;
        this.c = list8;
        this.d = list9;
        this.e = list10;
        this.f = list11;
        this.g = list12;
        this.f1874h = list13;
        this.f1875i = list14;
        this.j = qVar;
        this.k = sVarA;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList(dd1.o(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList3.add(new a((String) it.next(), 0L));
            }
            arrayList.addAll(arrayList3);
        }
        if (list3 != null) {
            ArrayList arrayList4 = new ArrayList(dd1.o(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(new a((String) it2.next(), 0L));
            }
            arrayList.addAll(arrayList4);
        }
        if (list4 != null) {
            ArrayList arrayList5 = new ArrayList(dd1.o(list4, 10));
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                arrayList5.add(new k((String) it3.next(), 25));
            }
            arrayList2.addAll(arrayList5);
        }
        if (list5 != null) {
            ArrayList arrayList6 = new ArrayList(dd1.o(list5, 10));
            Iterator it4 = list5.iterator();
            while (it4.hasNext()) {
                arrayList6.add(new k((String) it4.next(), 50));
            }
            arrayList2.addAll(arrayList6);
        }
        if (list6 != null) {
            ArrayList arrayList7 = new ArrayList(dd1.o(list6, 10));
            Iterator it5 = list6.iterator();
            while (it5.hasNext()) {
                arrayList7.add(new k((String) it5.next(), 75));
            }
            arrayList2.addAll(arrayList7);
        }
        if (list7 != null) {
            ArrayList arrayList8 = new ArrayList(dd1.o(list7, 10));
            Iterator it6 = list7.iterator();
            while (it6.hasNext()) {
                arrayList8.add(new k((String) it6.next(), 100));
            }
            arrayList2.addAll(arrayList8);
        }
        if (list15 != null) {
            Iterator it7 = list15.iterator();
            while (it7.hasNext()) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j jVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j) it7.next();
                a0 a0Var = jVar.b;
                String str = jVar.a;
                if (a0Var instanceof z) {
                    arrayList.add(new a(str, ((z) a0Var).a));
                } else {
                    if (!(a0Var instanceof y)) {
                        l2c.g();
                        throw null;
                    }
                    arrayList2.add(new k(str, ((y) a0Var).a));
                }
            }
        }
        if (arrayList.size() > 1) {
            gd1.r(arrayList, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.j(1));
        }
        this.l = arrayList;
        if (arrayList2.size() > 1) {
            gd1.r(arrayList2, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.j(2));
        }
        this.n = arrayList2;
    }
}
