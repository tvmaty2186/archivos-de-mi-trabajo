package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.view.View;
import defpackage.ir3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l0 implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ q b;

    public /* synthetic */ l0(q qVar, int i2) {
        this.a = i2;
        this.b = qVar;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        int i2 = this.a;
        q qVar = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                qVar.f1847h = zBooleanValue;
                long j = qVar.g;
                View view = qVar.e;
                View view2 = qVar.f;
                View view3 = zBooleanValue ? view2 : view;
                if (!zBooleanValue) {
                    view = view2;
                }
                view3.bringToFront();
                view3.animate().alpha(1.0f).setDuration(j).start();
                view.animate().alpha(0.0f).setDuration(j).start();
                break;
            default:
                qVar.f1848i = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) obj;
                break;
        }
        return Unit.a;
    }
}
