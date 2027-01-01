package com.moloco.sdk.internal.publisher.nativead.parser;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends Exception {
    public static final int c = 8;
    public final int a;

    @NotNull
    public final c b;

    public b(int i2, @NotNull c cVar) {
        cVar.getClass();
        this.a = i2;
        this.b = cVar;
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final c b() {
        return this.b;
    }
}
