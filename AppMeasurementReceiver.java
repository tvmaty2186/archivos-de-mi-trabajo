package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.common.internal.Preconditions;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import defpackage.odc;
import defpackage.oec;
import defpackage.ppb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver {
    public ppb c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.c == null) {
            ppb ppbVar = new ppb();
            Preconditions.checkNotNull(this);
            ppbVar.a = this;
            this.c = ppbVar;
        }
        ppb ppbVar2 = this.c;
        ppbVar2.getClass();
        odc odcVar = oec.a(context, null, null).f3800i;
        oec.e(odcVar);
        if (intent == null) {
            odcVar.j.a("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        odcVar.o.b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                odcVar.j.a("Install Referrer Broadcasts are deprecated");
                return;
            }
            return;
        }
        Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
        className.setAction("com.google.android.gms.measurement.UPLOAD");
        odcVar.o.a("Starting wakeful intent.");
        ((AppMeasurementReceiver) ppbVar2.a).getClass();
        SparseArray sparseArray = WakefulBroadcastReceiver.a;
        synchronized (sparseArray) {
            try {
                int i2 = WakefulBroadcastReceiver.b;
                int i3 = i2 + 1;
                WakefulBroadcastReceiver.b = i3;
                if (i3 <= 0) {
                    WakefulBroadcastReceiver.b = 1;
                }
                className.putExtra("androidx.contentpager.content.wakelockid", i2);
                ComponentName componentNameStartService = context.startService(className);
                if (componentNameStartService == null) {
                    return;
                }
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + componentNameStartService.flattenToShortString());
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                sparseArray.put(i2, wakeLockNewWakeLock);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
