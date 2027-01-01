package com.vungle.ads.internal.network.converters;

import com.vungle.ads.internal.network.j;
import defpackage.l8c;
import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements a {
    @Override // com.vungle.ads.internal.network.converters.a
    public final Object a(j jVar) throws IOException {
        try {
            jVar.close();
            Unit unit = Unit.a;
            jVar.close();
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(jVar, th);
                throw th2;
            }
        }
    }
}
