package com.moloco.sdk.internal;

import com.moloco.sdk.publisher.MolocoAdError;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class f0 {
    public static final e0 b(String str, MolocoAdError.ErrorType errorType, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar, Map map) {
        str.getClass();
        errorType.getClass();
        cVar.getClass();
        map.getClass();
        return new e0(new MolocoAdError("Moloco", str, errorType, null, 8, null), cVar, map);
    }
}
