package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ k b;

    public /* synthetic */ d0(k kVar, int i2) {
        this.a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        k kVar = this.b;
        switch (i2) {
            case 0:
                Function0<Unit> onDisplayed = kVar.getOnDisplayed();
                if (onDisplayed != null) {
                    onDisplayed.invoke();
                }
                break;
            default:
                Function0<Unit> onClick = kVar.getOnClick();
                if (onClick != null) {
                    onClick.invoke();
                }
                break;
        }
        return Unit.a;
    }
}
