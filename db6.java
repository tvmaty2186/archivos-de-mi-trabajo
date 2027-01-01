package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.service.media.MediaBrowserService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class db6 extends cb6 {
    public final /* synthetic */ eb6 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db6(eb6 eb6Var, Context context) {
        super(eb6Var, context);
        this.b = eb6Var;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result, Bundle bundle) {
        te6.f0(bundle);
        this.b.f2672h.b();
    }
}
