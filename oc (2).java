package io.adjoe.core.net;

import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class oc extends Lambda implements Function1 {
    public final /* synthetic */ io.adjoe.sdk.internal.j a;
    public final /* synthetic */ jc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc(io.adjoe.sdk.internal.j jVar, jc jcVar) {
        super(1);
        this.a = jVar;
        this.b = jcVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        String message = exc != null ? exc.getMessage() : null;
        this.a.a("An error occurred while fetching campaigns with token(1).");
        this.b.onCampaignsReceivedError(new PlaytimeCampaignResponseError(new cb(exc, message)));
        return Unit.a;
    }
}
