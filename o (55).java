package com.vungle.ads.internal.task;

import android.content.Context;
import com.vungle.ads.internal.util.PathProvider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o implements d {
    public final Context a;
    public final PathProvider b;

    public o(Context context, PathProvider pathProvider) {
        context.getClass();
        pathProvider.getClass();
        this.a = context;
        this.b = pathProvider;
    }

    public final c a(String str) throws n {
        str.getClass();
        if (str.length() == 0) {
            throw new n("Job tag is null");
        }
        if (str.equals("CleanupJob")) {
            return new b(this.a, this.b);
        }
        if (str.equals("ResendTpatJob")) {
            return new l(this.a, this.b);
        }
        throw new n(com.iab.omid.library.vungle.d.a("Unknown Job Type ", str));
    }
}
