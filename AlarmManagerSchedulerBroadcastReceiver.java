package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.eka;
import defpackage.jw;
import defpackage.lwa;
import defpackage.mv;
import defpackage.s;
import defpackage.w68;
import defpackage.y90;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter(HandleInvocationsFromAdViewer.KEY_EXTRAS);
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY)).intValue();
        int i2 = intent.getExtras().getInt("attemptNumber");
        eka.b(context);
        jw jwVarA = y90.a();
        jwVarA.t(queryParameter);
        jwVarA.d = w68.b(iIntValue);
        if (queryParameter2 != null) {
            jwVarA.c = Base64.decode(queryParameter2, 0);
        }
        lwa lwaVar = eka.a().d;
        lwaVar.e.execute(new mv(lwaVar, jwVarA.c(), i2, new s(5), 6));
    }
}
