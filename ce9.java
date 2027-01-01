package defpackage;

import android.widget.ImageView;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment;
import com.newleaf.app.android.victor.hall.serieslist.b;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ce9 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ QuickMultiTypeViewHolder2.Holder e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ce9(QuickMultiTypeViewHolder2.Holder holder, StoreVipOption storeVipOption, String str, boolean z, Function1 function1, Function0 function0) {
        this.a = 2;
        this.e = holder;
        this.b = storeVipOption;
        this.c = str;
        this.d = z;
        this.f = function1;
        this.g = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        boolean z = this.d;
        String str = this.c;
        Object obj4 = this.b;
        QuickMultiTypeViewHolder2.Holder holder = this.e;
        switch (i2) {
            case 0:
                SeriesSecondaryListFragment seriesSecondaryListFragment = (SeriesSecondaryListFragment) obj4;
                de9 de9Var = (de9) obj3;
                ImageView imageView = ((ee5) obj2).r;
                if (((Boolean) obj).booleanValue()) {
                    Iterator it = ((b) seriesSecondaryListFragment.l()).k(str, z).iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        q adapter = ((n14) seriesSecondaryListFragment.k()).r.getAdapter();
                        if (adapter != null) {
                            adapter.notifyItemChanged(iIntValue);
                        }
                    }
                    if (z) {
                        rea.g(R.string.added_to_library);
                    }
                    HallBookBean hallBookBeanA = de9Var.a(holder);
                    if (Intrinsics.b(hallBookBeanA != null ? hallBookBeanA.getBook_id() : null, str)) {
                        if (z) {
                            imageView.getClass();
                            lb0.q(imageView, R.drawable.ic_series_secondary_collect_v2);
                            imageView.setContentDescription(seriesSecondaryListFragment.getString(R.string.description_un_collect));
                        } else {
                            imageView.getClass();
                            lb0.s(imageView, R.drawable.ic_series_secondary_collect_empty_v2);
                            imageView.setContentDescription(seriesSecondaryListFragment.getString(R.string.description_collect));
                        }
                    }
                } else {
                    rea.g(R.string.network_exception_des);
                }
                break;
            case 1:
                SeriesSecondaryListFragment seriesSecondaryListFragment2 = (SeriesSecondaryListFragment) obj4;
                fe9 fe9Var = (fe9) obj3;
                de5 de5Var = (de5) obj2;
                if (((Boolean) obj).booleanValue()) {
                    Iterator it2 = ((b) seriesSecondaryListFragment2.l()).k(str, z).iterator();
                    while (it2.hasNext()) {
                        int iIntValue2 = ((Number) it2.next()).intValue();
                        q adapter2 = ((n14) seriesSecondaryListFragment2.k()).r.getAdapter();
                        if (adapter2 != null) {
                            adapter2.notifyItemChanged(iIntValue2);
                        }
                    }
                    if (z) {
                        rea.g(R.string.added_to_library);
                    }
                    HallBookBean hallBookBeanA2 = fe9Var.a(holder);
                    if (Intrinsics.b(hallBookBeanA2 != null ? hallBookBeanA2.getBook_id() : null, str)) {
                        ImageView imageView2 = de5Var.r;
                        if (z) {
                            imageView2.getClass();
                            lb0.p(imageView2);
                        } else {
                            imageView2.getClass();
                            lb0.r(imageView2);
                        }
                    }
                } else {
                    rea.g(R.string.network_exception_des);
                }
                break;
            default:
                StoreVipOption storeVipOption = (StoreVipOption) obj4;
                Function1 function1 = (Function1) obj3;
                Function0 function0 = (Function0) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                ((pa5) holder.getDataBinding()).s.s(storeVipOption.getVipListByTitle(num));
                ((pa5) holder.getDataBinding()).t.j(storeVipOption.getVipListByType(num), str.equals("novel_reader") ? z : true, function1);
                if (str.equals("novel_reader") && !z) {
                    ((pa5) holder.getDataBinding()).t.post(new oc(29, function0));
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ce9(SeriesSecondaryListFragment seriesSecondaryListFragment, String str, boolean z, QuickMultiTypeViewHolder2 quickMultiTypeViewHolder2, QuickMultiTypeViewHolder2.Holder holder, w7b w7bVar, int i2) {
        this.a = i2;
        this.b = seriesSecondaryListFragment;
        this.c = str;
        this.d = z;
        this.f = quickMultiTypeViewHolder2;
        this.e = holder;
        this.g = w7bVar;
    }
}
