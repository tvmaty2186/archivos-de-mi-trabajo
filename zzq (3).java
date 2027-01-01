package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.zzoy;
import defpackage.cfa;
import defpackage.gec;
import defpackage.odc;
import defpackage.oec;
import defpackage.vbc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzq extends BroadcastReceiver {
    public final oec a;

    public zzq(oec oecVar) {
        this.a = oecVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        oec oecVar = this.a;
        if (intent == null) {
            odc odcVar = oecVar.f3800i;
            oec.e(odcVar);
            odcVar.j.a("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            odc odcVar2 = oecVar.f3800i;
            oec.e(odcVar2);
            odcVar2.j.a("App receiver called with null action");
            return;
        }
        if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            if (zzoy.zza() && oecVar.g.R(null, vbc.Q0)) {
                odc odcVar3 = oecVar.f3800i;
                oec.e(odcVar3);
                odcVar3.o.a("App receiver notified triggers are available");
                gec gecVar = oecVar.j;
                oec.e(gecVar);
                cfa cfaVar = new cfa(19);
                cfaVar.b = oecVar;
                gecVar.R(cfaVar);
                return;
            }
            return;
        }
        if (!action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
            odc odcVar4 = oecVar.f3800i;
            oec.e(odcVar4);
            odcVar4.j.a("App receiver called with unknown action");
        } else if (oecVar.g.R(null, vbc.L0)) {
            odc odcVar5 = oecVar.f3800i;
            oec.e(odcVar5);
            odcVar5.o.a("[sgtm] App Receiver notified batches are available");
            gec gecVar2 = oecVar.j;
            oec.e(gecVar2);
            cfa cfaVar2 = new cfa(20);
            cfaVar2.b = this;
            gecVar2.R(cfaVar2);
        }
    }
}
