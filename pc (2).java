package io.adjoe.core.net;

import io.adjoe.internal.InitType;
import io.adjoe.sdk.PlaytimeOptions;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pc extends Lambda implements Function0 {
    public final /* synthetic */ PlaytimeOptions a;
    public final /* synthetic */ List b;
    public final /* synthetic */ jc c;
    public final /* synthetic */ io.adjoe.sdk.internal.j d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc(PlaytimeOptions playtimeOptions, List list, jc jcVar, io.adjoe.sdk.internal.j jVar) {
        super(0);
        this.a = playtimeOptions;
        this.b = list;
        this.c = jcVar;
        this.d = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PlaytimeOptions playtimeOptions = this.a;
        k9.a(playtimeOptions, InitType.IMPLICIT, new nc(this.b, playtimeOptions, this.c), new oc(this.d, this.c));
        return Unit.a;
    }
}
