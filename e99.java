package defpackage;

import android.content.Intent;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.hall.seeall.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e99 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ SeeAllActivity b;

    public /* synthetic */ e99(SeeAllActivity seeAllActivity, int i2) {
        this.a = i2;
        this.b = seeAllActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        SeeAllActivity seeAllActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = SeeAllActivity.M;
                a aVar = (a) seeAllActivity.D();
                Intent intent = seeAllActivity.getIntent();
                aVar.p = intent != null ? intent.getStringExtra("showSessionId") : null;
                ((a) seeAllActivity.D()).j(true);
                break;
            default:
                int i4 = SeeAllActivity.M;
                ((ka) seeAllActivity.C()).s.r(true);
                break;
        }
    }
}
