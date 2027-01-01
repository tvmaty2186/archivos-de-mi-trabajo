package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.ax2;
import defpackage.xh5;
import defpackage.zr6;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f implements ax2 {
    public final /* synthetic */ List a;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k b;
    public final /* synthetic */ zr6 c;

    public f(List list, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k kVar, zr6 zr6Var) {
        this.a = list;
        this.b = kVar;
        this.c = zr6Var;
    }

    @Override // defpackage.ax2
    public final void dispose() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((xh5) it.next()).h(null);
        }
        this.b.destroy();
        ((Function1) this.c.getValue()).invoke(Boolean.FALSE);
    }
}
