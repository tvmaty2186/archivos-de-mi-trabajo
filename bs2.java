package defpackage;

import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.dialog.e;
import com.newleaf.app.android.victor.hall.bean.BookSortInfo;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bs2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverSecondChannelFragment b;
    public final /* synthetic */ f8b c;

    public /* synthetic */ bs2(DiscoverSecondChannelFragment discoverSecondChannelFragment, f8b f8bVar, int i2) {
        this.a = i2;
        this.b = discoverSecondChannelFragment;
        this.c = f8bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        int i2 = this.a;
        int i3 = 0;
        int i4 = 1;
        f8b f8bVar = this.c;
        DiscoverSecondChannelFragment discoverSecondChannelFragment = this.b;
        switch (i2) {
            case 0:
                discoverSecondChannelFragment.w(f8bVar.s, f8bVar.q, (8 & 4) != 0, (8 & 8) == 0);
                break;
            case 1:
                discoverSecondChannelFragment.w(f8bVar.s, f8bVar.q, (8 & 4) != 0, (8 & 8) == 0);
                break;
            case 2:
                View view = f8bVar.u;
                view.getClass();
                DiscoverSecondChannelFragment.J(discoverSecondChannelFragment, view, new bs2(discoverSecondChannelFragment, f8bVar, i3), new bs2(discoverSecondChannelFragment, f8bVar, i4));
                break;
            case 3:
                discoverSecondChannelFragment.w(f8bVar.t, f8bVar.r, (8 & 4) != 0, (8 & 8) == 0);
                final bs2 bs2Var = new bs2(discoverSecondChannelFragment, f8bVar, 4);
                FragmentActivity activity = discoverSecondChannelFragment.getActivity();
                if (activity != null) {
                    int iD = discoverSecondChannelFragment.D();
                    e eVar = new e(activity, ((f) discoverSecondChannelFragment.l()).n());
                    eVar.d = new zr2(discoverSecondChannelFragment, i4);
                    eVar.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: cs2
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            this.a.invoke();
                        }
                    });
                    eVar.e = new ds2(discoverSecondChannelFragment, 0);
                    eVar.f = new ds2(discoverSecondChannelFragment, 1);
                    discoverSecondChannelFragment.m = eVar;
                    f8b f8bVar2 = discoverSecondChannelFragment.k;
                    if (f8bVar2 != null) {
                        View view2 = f8bVar2.v;
                        view2.getClass();
                        eVar.c(iD, view2);
                    }
                    ArrayList arrayListN = ((f) discoverSecondChannelFragment.l()).n();
                    int size = arrayListN.size();
                    int i5 = 0;
                    do {
                        if (i5 >= size) {
                            obj = null;
                            break;
                        }
                        obj = arrayListN.get(i5);
                        i5++;
                    } while (!((BookSortInfo) obj).isSelect());
                    BookSortInfo bookSortInfo = (BookSortInfo) obj;
                    ((f) discoverSecondChannelFragment.l()).r(bookSortInfo != null ? bookSortInfo.getType() : 0, "show");
                }
                break;
            default:
                discoverSecondChannelFragment.w(f8bVar.t, f8bVar.r, false, true);
                break;
        }
        return Unit.a;
    }
}
