package defpackage;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.library.bean.LibraryVipSubBean;
import com.newleaf.app.android.victor.library.bean.VipSubCfg;
import com.newleaf.app.android.victor.library.fragment.LibraryFragment;
import com.newleaf.app.android.victor.library.viewmodel.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class dr5 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LibraryFragment b;

    public /* synthetic */ dr5(LibraryFragment libraryFragment, int i2) {
        this.a = i2;
        this.b = libraryFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = null;
        LibraryFragment libraryFragment = this.b;
        switch (i2) {
            case 0:
                return new jr5(libraryFragment);
            case 1:
                return new kr5(libraryFragment);
            case 2:
                ((b) libraryFragment.l()).k(true);
                return Unit.a;
            case 3:
                q adapter = ((h04) libraryFragment.k()).r.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemRangeChanged(0, ((b) libraryFragment.l()).f2118h.size());
                }
                b bVar = (b) libraryFragment.l();
                ObservableArrayList observableArrayList = bVar.f2118h;
                if (bVar.p != null) {
                    int size = observableArrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = observableArrayList.get(i3);
                        i3++;
                        if (obj2 instanceof LibraryVipSubBean) {
                            obj = obj2;
                            break;
                        }
                    }
                    if (obj == null) {
                        VipSubCfg vipSubCfg = bVar.p;
                        vipSubCfg.getClass();
                        observableArrayList.add(0, new LibraryVipSubBean(vipSubCfg));
                        if (observableArrayList.size() == 1 && (CollectionsKt.R(0, observableArrayList) instanceof LibraryVipSubBean)) {
                            bVar.b.setValue(4);
                        }
                    }
                }
                return Unit.a;
            default:
                c cVar = lt8.a;
                c.m0(28, cVar, null, "vip_entry_click", "library_main", null, null);
                FragmentActivity activity = libraryFragment.getActivity();
                if (activity != null) {
                    ql4.E(activity, "library_main", null, null, null, null, 112, null, null, 0, null, 4028);
                }
                cVar.j1("appEntry_click", "library_main", null);
                return Unit.a;
        }
    }
}
