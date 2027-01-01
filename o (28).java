package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class o implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Ref$IntRef b;
    public final /* synthetic */ Ref$IntRef c;

    public /* synthetic */ o(Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2, int i2) {
        this.a = i2;
        this.b = ref$IntRef;
        this.c = ref$IntRef2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Ref$IntRef ref$IntRef = this.c;
        Ref$IntRef ref$IntRef2 = this.b;
        Pair pair = (Pair) obj;
        switch (i2) {
            case 0:
                pair.getClass();
                boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
                if (zBooleanValue) {
                    ref$IntRef2.element++;
                }
                if (zBooleanValue2) {
                    ref$IntRef.element++;
                }
                break;
            default:
                pair.getClass();
                boolean zBooleanValue3 = ((Boolean) pair.component1()).booleanValue();
                boolean zBooleanValue4 = ((Boolean) pair.component2()).booleanValue();
                if (zBooleanValue3) {
                    ref$IntRef2.element++;
                }
                if (zBooleanValue4) {
                    ref$IntRef.element++;
                }
                break;
        }
        return Unit.a;
    }
}
