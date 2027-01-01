package io.adjoe.core.net;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import defpackage.pq1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w6 extends Lambda implements Function0 {
    public final /* synthetic */ df a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(df dfVar) {
        super(0);
        this.a = dfVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ConnectivityManager connectivityManager = (ConnectivityManager) pq1.getSystemService(z3.a(), ConnectivityManager.class);
        v6 v6Var = new v6(this.a, connectivityManager);
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).build();
        if (connectivityManager != null) {
            connectivityManager.registerNetworkCallback(networkRequestBuild, v6Var);
        }
        return Unit.a;
    }
}
