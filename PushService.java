package com.newleaf.app.android.victor.services;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.hd8;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/newleaf/app/android/victor/services/PushService;", "Landroid/app/Service;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PushService extends Service {
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return new hd8(this);
    }
}
