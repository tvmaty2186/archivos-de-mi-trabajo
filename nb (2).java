package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.sdk.studio.PlaytimePermissions;
import io.adjoe.sdk.studio.PlaytimePermissionsListener;
import io.adjoe.sdk.studio.PlaytimePermissionsResponse;
import io.adjoe.sdk.studio.PlaytimeStudio;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class nb extends Lambda implements Function0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ PlaytimePermissionsListener b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb(Context context, PlaytimePermissionsListener playtimePermissionsListener) {
        super(0);
        this.a = context;
        this.b = playtimePermissionsListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        io.adjoe.sdk.internal.j jVar = PlaytimeStudio.a;
        Context context = this.a;
        PlaytimePermissionsListener playtimePermissionsListener = this.b;
        jVar.getClass();
        context.getClass();
        playtimePermissionsListener.getClass();
        jVar.a();
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        playtimePermissionsListener.onReceived(new PlaytimePermissionsResponse(new PlaytimePermissions(cfVar.a.get("i", false), io.adjoe.sdk.internal.o.t(context))));
        return Unit.a;
    }
}
