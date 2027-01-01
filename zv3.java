package defpackage;

import androidx.activity.result.ActivityResult;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zv3 implements y9, ne7 {
    public final /* synthetic */ ForYouNewBookFragment a;

    public /* synthetic */ zv3(ForYouNewBookFragment forYouNewBookFragment) {
        this.a = forYouNewBookFragment;
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        ForYouNewBookFragment forYouNewBookFragment = this.a;
        if (((d) forYouNewBookFragment.l()).l) {
            ((sz3) forYouNewBookFragment.k()).v.r(true);
            return;
        }
        if (!forYouNewBookFragment.f2043i) {
            ((sz3) forYouNewBookFragment.k()).v.r(true);
            ((sz3) forYouNewBookFragment.k()).v.A(false);
        } else {
            ForYouChannelInfo forYouChannelInfo = ((d) forYouNewBookFragment.l()).f2050i;
            if (forYouChannelInfo != null) {
                ((d) forYouNewBookFragment.l()).k(forYouChannelInfo, false);
            }
        }
    }

    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        ActivityResult activityResult = (ActivityResult) obj;
        activityResult.getClass();
        if (activityResult.getResultCode() == 65541) {
            ForYouNewBookFragment forYouNewBookFragment = this.a;
            ForYouChannelInfo forYouChannelInfo = ((d) forYouNewBookFragment.l()).f2050i;
            if (forYouChannelInfo != null) {
                ((d) forYouNewBookFragment.l()).k(forYouChannelInfo, true);
            }
        }
    }
}
