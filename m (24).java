package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m extends l0 {
    @Override // com.tapjoy.internal.l0
    public final TJPlacement a(Context context, k0 k0Var) {
        return TJPlacementManager.createPlacement(context, "InsufficientCurrency", true, k0Var);
    }

    @Override // com.tapjoy.internal.l0
    public final /* bridge */ /* synthetic */ String b() {
        return "InsufficientCurrency";
    }
}
