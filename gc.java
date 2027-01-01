package io.adjoe.core.net;

import android.app.Activity;
import io.adjoe.sdk.PlaytimeNotInitializedException;
import io.adjoe.sdk.studio.PlaytimePermissionsListener;
import io.adjoe.sdk.studio.PlaytimeStudio;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class gc extends Lambda implements Function0 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ PlaytimePermissionsListener b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc(Activity activity, PlaytimePermissionsListener playtimePermissionsListener) {
        super(0);
        this.a = activity;
        this.b = playtimePermissionsListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws PlaytimeNotInitializedException {
        io.adjoe.sdk.internal.j jVar = PlaytimeStudio.a;
        Activity activity = this.a;
        PlaytimePermissionsListener playtimePermissionsListener = this.b;
        jVar.getClass();
        activity.getClass();
        playtimePermissionsListener.getClass();
        jVar.a();
        jVar.a.a(activity, new yc(playtimePermissionsListener, jVar, activity), new zc(playtimePermissionsListener));
        return Unit.a;
    }
}
