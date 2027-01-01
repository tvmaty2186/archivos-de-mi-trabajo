package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelResp;
import com.newleaf.app.android.victor.manager.i;
import defpackage.hya;
import defpackage.ki1;
import defpackage.mr6;
import defpackage.yt9;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public final mr6 g = new mr6(UIStatus.STATE_HIDE_LOADING);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2048i;
    public final mr6 j;
    public yt9 k;
    public boolean l;
    public long m;

    public a() {
        mr6 mr6Var = new mr6();
        this.f2047h = mr6Var;
        this.f2048i = mr6Var;
        this.j = new mr6();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        if (defpackage.mq5.i(r4, java.lang.System.currentTimeMillis()) > r14.getFilteDay()) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(com.newleaf.app.android.victor.hall.bean.ContinueWatchCardInfo r14) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.foryou.viewmodel.a.j(com.newleaf.app.android.victor.hall.bean.ContinueWatchCardInfo):void");
    }

    public final void k(boolean z) {
        List<ForYouChannelInfo> list;
        long j = this.m + 1;
        this.m = j;
        yt9 yt9Var = this.k;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        if (z) {
            this.l = true;
            i.e.b();
        }
        ForYouChannelResp forYouChannelResp = this.l ? null : i.e.b;
        if (forYouChannelResp == null || (list = forYouChannelResp.getList()) == null || list.isEmpty()) {
            this.k = ki1.C(hya.L(this), null, null, new ForYouChannelViewModel$getData$1(j, this, null), 3);
        } else {
            this.f2047h.setValue(forYouChannelResp);
        }
    }
}
