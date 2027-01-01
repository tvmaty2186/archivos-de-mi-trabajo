package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zz7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayingDetailFragment b;

    public /* synthetic */ zz7(PlayingDetailFragment playingDetailFragment, int i2) {
        this.a = i2;
        this.b = playingDetailFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        PlayingDetailFragment playingDetailFragment = this.b;
        switch (i2) {
            case 0:
                UIStatus uIStatus = (UIStatus) obj;
                int i3 = uIStatus == null ? -1 : b08.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i3 == 1 || i3 == 2) {
                    ((j14) playingDetailFragment.k()).z.s();
                } else {
                    Unit unit = Unit.a;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                ((j14) playingDetailFragment.k()).w.setVisibility(bool.booleanValue() ? 0 : 4);
                if (bool.booleanValue()) {
                    playingDetailFragment.w();
                }
                break;
            default:
                ((v69) obj).getClass();
                try {
                    z69.p();
                    FragmentActivity activity = playingDetailFragment.getActivity();
                    if (activity != null) {
                        z69.c = z69.m(activity);
                    }
                    ((j14) playingDetailFragment.k()).d.post(new yz7(playingDetailFragment, 0));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
        }
        return Unit.a;
    }
}
