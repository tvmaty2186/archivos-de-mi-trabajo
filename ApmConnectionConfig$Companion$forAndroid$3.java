package com.crazymaple.apm.transport;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.core.app.NotificationCompat;
import defpackage.fr;
import defpackage.pr;
import defpackage.px8;
import defpackage.vp;
import defpackage.y02;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ApmConnectionConfig$Companion$forAndroid$3 extends FunctionReferenceImpl implements Function0<fr> {
    public ApmConnectionConfig$Companion$forAndroid$3(Object obj) {
        super(0, obj, vp.class, NotificationCompat.CATEGORY_EVENT, "event()Lcom/crazymaple/apm/transport/ApmEventMetadata;", 0);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    @Override // kotlin.jvm.functions.Function0
    public final fr invoke() {
        Object objH;
        int iIntValue;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        int iB;
        vp vpVar = (vp) this.receiver;
        pr prVar = (pr) vpVar.a.invoke();
        Integer num = prVar.f3904h;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            try {
                px8 px8Var = Result.Companion;
                Object systemService = vpVar.b.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                    iB = 0;
                } else {
                    iB = 1;
                    boolean zHasTransport = networkCapabilities.hasTransport(1);
                    boolean zHasTransport2 = networkCapabilities.hasTransport(0);
                    if (!zHasTransport || zHasTransport2) {
                        if (!zHasTransport2 || zHasTransport) {
                            iB = 0;
                        } else {
                            iB = vpVar.b(connectivityManager, activeNetwork);
                        }
                    }
                }
                objH = Result.m806constructorimpl(Integer.valueOf(iB));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            if (Result.m812isFailureimpl(objH)) {
                objH = 0;
            }
            iIntValue = ((Number) objH).intValue();
        }
        if (iIntValue >= 0 && iIntValue < 6) {
            return vpVar.c(prVar, iIntValue);
        }
        zg0.p("Unknown APM network type");
        return null;
    }
}
