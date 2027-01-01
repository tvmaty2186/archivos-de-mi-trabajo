package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import io.adjoe.sdk.studio.PlaytimeStudio;
import io.adjoe.sdk.studio.PlaytimeStudioException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class lb extends Lambda implements Function0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ PlaytimeOptions b;
    public final /* synthetic */ l9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb(Context context, PlaytimeOptions playtimeOptions, l9 l9Var) {
        super(0);
        this.a = context;
        this.b = playtimeOptions;
        this.c = l9Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        io.adjoe.sdk.internal.j jVar = PlaytimeStudio.a;
        Context context = this.a;
        PlaytimeOptions playtimeOptions = this.b;
        r5 r5Var = PlaytimeStudio.b;
        l9 l9Var = this.c;
        jVar.getClass();
        context.getClass();
        l9Var.getClass();
        jVar.a();
        jVar.a("Fetching installed campaigns with options: " + playtimeOptions);
        if ((playtimeOptions != null ? playtimeOptions.userId : null) == null) {
            jVar.a("User ID is required to fetch installed campaigns.");
            l9Var.a.onError(new PlaytimeResponseError(PlaytimeStudioException.Errors.MISSING_USER_UUID.m678getThrowable()));
            l9Var.b.finish(true);
        } else {
            jc jcVar = new jc(jVar, new wc(jVar), l9Var, new vc(jVar));
            io.adjoe.sdk.internal.j.a(context, playtimeOptions, jcVar, new uc(jVar, context, playtimeOptions, jcVar, r5Var));
        }
        return Unit.a;
    }
}
