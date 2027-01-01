package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import defpackage.as6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ as6 b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ d(as6 as6Var, Function0 function0, int i2) {
        this.a = i2;
        this.b = as6Var;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                if (((Boolean) ((f0) this.b).getValue()).booleanValue()) {
                    this.c.invoke();
                }
                break;
            case 1:
                if (((Boolean) ((f0) this.b).getValue()).booleanValue()) {
                    this.c.invoke();
                }
                break;
            case 2:
                if (((Boolean) ((f0) this.b).getValue()).booleanValue()) {
                    this.c.invoke();
                }
                break;
            default:
                if (((Boolean) ((f0) this.b).getValue()).booleanValue()) {
                    this.c.invoke();
                }
                break;
        }
        return Unit.a;
    }
}
