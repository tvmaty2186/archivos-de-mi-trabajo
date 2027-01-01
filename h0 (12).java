package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.ui.graphics.painter.a;
import defpackage.al1;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h0 implements Function2 {
    public final /* synthetic */ long a;
    public final /* synthetic */ a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;

    public h0(long j, a aVar, String str, long j2) {
        this.a = j;
        this.b = aVar;
        this.c = str;
        this.d = j2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        al1 al1Var = (al1) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
            if (dVar.x()) {
                dVar.J();
            } else {
                androidx.compose.material.f.b(this.b, this.c, androidx.compose.foundation.layout.m.d(zl6.a, this.a), this.d, al1Var, 0, 0);
            }
        } else {
            androidx.compose.material.f.b(this.b, this.c, androidx.compose.foundation.layout.m.d(zl6.a, this.a), this.d, al1Var, 0, 0);
        }
        return Unit.a;
    }
}
