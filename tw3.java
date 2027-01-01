package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouPlaylistFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.e;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class tw3 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ForYouPlaylistFragment b;

    public /* synthetic */ tw3(ForYouPlaylistFragment forYouPlaylistFragment, int i2) {
        this.a = i2;
        this.b = forYouPlaylistFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        ForYouPlaylistFragment forYouPlaylistFragment = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                ((tz3) forYouPlaylistFragment.k()).s.b();
                SmartRefreshLayout smartRefreshLayout = ((tz3) forYouPlaylistFragment.k()).u;
                bool.getClass();
                smartRefreshLayout.r(bool.booleanValue());
                ((tz3) forYouPlaylistFragment.k()).u.B(!((e) forYouPlaylistFragment.l()).o);
                ((tz3) forYouPlaylistFragment.k()).u.A(((e) forYouPlaylistFragment.l()).o);
                if (!bool.booleanValue() && !((e) forYouPlaylistFragment.l()).g.isEmpty()) {
                    rea.g(R.string.network_exception_des);
                }
                forYouPlaylistFragment.x();
                forYouPlaylistFragment.v();
                break;
            case 1:
                ((hr7) obj).getClass();
                forYouPlaylistFragment.x();
                break;
            default:
                hr7 hr7Var = (hr7) obj;
                hr7Var.getClass();
                ((e) forYouPlaylistFragment.l()).m("click", hr7Var);
                break;
        }
        return Unit.a;
    }
}
