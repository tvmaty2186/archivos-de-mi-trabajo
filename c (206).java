package com.newleaf.app.android.victor.login.rstvauth;

import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public final RstvAuthViewModel.Phase a;
    public final Long b;
    public final boolean c;
    public final int d;
    public final RstvPanelProfile e;
    public final boolean f;
    public final boolean g;

    public c(RstvAuthViewModel.Phase phase, Long l, boolean z, RstvPanelProfile rstvPanelProfile, boolean z2, int i2) {
        l = (i2 & 2) != 0 ? null : l;
        z = (i2 & 4) != 0 ? false : z;
        int i3 = (i2 & 8) != 0 ? 0 : R.string.rstv_auth_network_error;
        rstvPanelProfile = (i2 & 16) != 0 ? null : rstvPanelProfile;
        if ((i2 & 32) != 0) {
            z2 = phase == RstvAuthViewModel.Phase.SENDING;
        }
        phase.getClass();
        this.a = phase;
        this.b = l;
        this.c = z;
        this.d = i3;
        this.e = rstvPanelProfile;
        this.f = z2;
        this.g = phase == RstvAuthViewModel.Phase.LOADING || phase == RstvAuthViewModel.Phase.SENDING || phase == RstvAuthViewModel.Phase.INVALID || phase == RstvAuthViewModel.Phase.FINISHED;
    }
}
