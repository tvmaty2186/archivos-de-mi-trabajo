package com.newleaf.app.android.victor.rewards;

import com.newleaf.app.android.victor.base.UIStatus;
import defpackage.b0;
import defpackage.mr6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public final mr6 g = new mr6(UIStatus.STATE_HIDE_LOADING);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2317h = new mr6();

    public final void j(String str) {
        str.getClass();
        this.g.setValue(UIStatus.STATE_SHOW_LOADING);
        h("api/video/earn-reward/daily-task/email_task/sendMail", new b0(this, 27), new BindEmailViewModel$bindEmail$2(str, this, null));
    }
}
