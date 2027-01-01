package defpackage;

import com.newleaf.app.android.victor.hall.LandingPageActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sn5 extends x3 {
    public final /* synthetic */ LandingPageActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn5(LandingPageActivity landingPageActivity) {
        super(5, false);
        this.c = landingPageActivity;
    }

    @Override // defpackage.x3
    public final int o(int i2) {
        LandingPageActivity landingPageActivity = this.c;
        if (landingPageActivity.G.get(i2) instanceof o57) {
            return landingPageActivity.H;
        }
        return z69.c ? 1 : 2;
    }
}
