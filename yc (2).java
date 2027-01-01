package io.adjoe.core.net;

import android.app.Activity;
import io.adjoe.sdk.studio.PlaytimePermissions;
import io.adjoe.sdk.studio.PlaytimePermissionsListener;
import io.adjoe.sdk.studio.PlaytimePermissionsResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yc extends Lambda implements Function0 {
    public final /* synthetic */ PlaytimePermissionsListener a;
    public final /* synthetic */ Activity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(PlaytimePermissionsListener playtimePermissionsListener, io.adjoe.sdk.internal.j jVar, Activity activity) {
        super(0);
        this.a = playtimePermissionsListener;
        this.b = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PlaytimePermissionsListener playtimePermissionsListener = this.a;
        Activity activity = this.b;
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        playtimePermissionsListener.onReceived(new PlaytimePermissionsResponse(new PlaytimePermissions(cfVar.a.get("i", false), io.adjoe.sdk.internal.o.t(activity))));
        return Unit.a;
    }
}
