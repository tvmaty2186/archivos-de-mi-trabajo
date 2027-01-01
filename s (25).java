package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import defpackage.abc;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.uq1;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f a;
    public final uq1 b;

    public s(com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar) {
        fVar.getClass();
        this.a = fVar;
        this.b = abc.b(ow2.a);
    }

    public final void a(List list, x xVar, Integer num, String str) {
        list.getClass();
        EmptyList emptyList = EmptyList.INSTANCE;
        if (list.isEmpty()) {
            return;
        }
        ki1.C(this.b, null, null, new m.a(list, null, null, this, emptyList, xVar, num, str, null), 3);
    }
}
