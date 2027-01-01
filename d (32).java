package io.bidmachine.ads.networks.gam;

import android.content.Context;
import defpackage.a64;
import defpackage.b7a;
import defpackage.eb0;
import defpackage.q54;
import defpackage.ve;
import defpackage.y1b;
import io.bidmachine.AdProcessCallback;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d {
    public final b7a a = new b7a("GAMNetwork");
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final y1b c;
    public final a64 d;
    public final boolean e;

    public d(Context context, y1b y1bVar, HashMap map, String str, long j, boolean z) {
        this.c = y1bVar;
        this.d = new a64(context, y1bVar, map, str, j);
        this.e = z;
    }

    public static void a(q54 q54Var, f fVar, eb0 eb0Var) {
        if (fVar != null) {
            try {
                InternalGAMAd$Status internalGAMAd$Status = fVar.f;
                fVar.a(internalGAMAd$Status != null && internalGAMAd$Status.ordinal() >= InternalGAMAd$Status.Shown.ordinal());
            } catch (Throwable unused) {
            }
        }
        ve veVar = (ve) q54Var.a;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).processLoadFail(eb0Var);
    }
}
