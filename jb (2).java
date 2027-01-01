package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import io.adjoe.sdk.studio.PlaytimeStudio;
import io.adjoe.sdk.studio.PlaytimeStudioException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class jb extends Lambda implements Function0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ List b;
    public final /* synthetic */ PlaytimeOptions c;
    public final /* synthetic */ l9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb(Context context, List list, PlaytimeOptions playtimeOptions, l9 l9Var) {
        super(0);
        this.a = context;
        this.b = list;
        this.c = playtimeOptions;
        this.d = l9Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        io.adjoe.sdk.internal.j jVar = PlaytimeStudio.a;
        Context context = this.a;
        List list = this.b;
        PlaytimeOptions playtimeOptions = this.c;
        l9 l9Var = this.d;
        jVar.getClass();
        context.getClass();
        list.getClass();
        l9Var.getClass();
        jVar.a();
        jVar.a("Fetching campaigns with tokens and options: " + playtimeOptions);
        if ((playtimeOptions != null ? playtimeOptions.userId : null) == null) {
            jVar.a("User ID is required to fetch campaigns with token.");
            l9Var.a.onError(new PlaytimeResponseError(PlaytimeStudioException.Errors.MISSING_USER_UUID.m678getThrowable()));
            l9Var.b.finish(true);
        } else {
            jc jcVar = new jc(jVar, new tc(jVar), l9Var, new sc(jVar));
            io.adjoe.sdk.internal.j.a(context, playtimeOptions, jcVar, new pc(playtimeOptions, list, jcVar, jVar));
        }
        return Unit.a;
    }
}
