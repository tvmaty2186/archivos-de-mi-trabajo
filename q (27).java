package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import defpackage.dd1;
import defpackage.v76;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q implements p {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar) {
        cVar.getClass();
        this.a.put(cVar.a, cVar);
    }

    public final ArrayList b() {
        List listS = v76.s(this.a);
        ArrayList arrayList = new ArrayList(dd1.o(listS, 10));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            arrayList.add((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) ((Pair) it.next()).getSecond());
        }
        return arrayList;
    }
}
