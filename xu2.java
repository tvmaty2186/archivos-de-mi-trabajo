package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.vote.PreviewBook;
import com.newleaf.app.android.victor.common.vote.v2.RemindStatusImageView;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;
import com.newleaf.app.android.victor.hall.series.c;
import com.newleaf.app.android.victor.view.bannertextview.TextBannerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xu2 implements bf7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xu2(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.bf7
    public final void a(int i2, int i3, String str) {
        int i4 = this.a;
        int i5 = 0;
        Object obj = this.b;
        switch (i4) {
            case 0:
                str.getClass();
                yu2 yu2Var = (yu2) obj;
                for (RecyclerView recyclerView : CollectionsKt.q0(yu2Var.j)) {
                    q adapter = recyclerView.getAdapter();
                    ho2 ho2Var = adapter instanceof ho2 ? (ho2) adapter : null;
                    if (ho2Var != null) {
                        Iterator<Object> it = ho2Var.getItems().iterator();
                        int i6 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i6 = -1;
                                break;
                            }
                            Object next = it.next();
                            if ((next instanceof HallBookBean) && Intrinsics.b(((HallBookBean) next).getBook_id(), str)) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                        if (i6 >= 0) {
                            yu2Var.g(recyclerView, i6, i2);
                        }
                    }
                }
                break;
            case 1:
                str.getClass();
                RemindStatusImageView remindStatusImageView = (RemindStatusImageView) obj;
                PreviewBook previewBook = remindStatusImageView.getPreviewBook();
                if (Intrinsics.b(previewBook != null ? previewBook.getBook_id() : null, str)) {
                    if (1 != i2 && 2 != i2 && 3 != i2 && 4 != i2) {
                        i5 = 1;
                    }
                    remindStatusImageView.setAlpha(i5 != 0 ? 0.3f : 1.0f);
                    PreviewBook previewBook2 = remindStatusImageView.getPreviewBook();
                    if (previewBook2 != null) {
                        previewBook2.setSet_remind(i5);
                    }
                }
                break;
            case 2:
                str.getClass();
                SeriesBookFragment seriesBookFragment = (SeriesBookFragment) obj;
                c cVar = (c) seriesBookFragment.l();
                ArrayList arrayList = new ArrayList();
                cVar.l((5 > i2 || i2 >= 9) ? 0 : 1, str, arrayList);
                int size = arrayList.size();
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    int iIntValue = ((Number) obj2).intValue();
                    q adapter2 = ((m14) seriesBookFragment.k()).r.getAdapter();
                    if (adapter2 != null) {
                        adapter2.notifyItemChanged(iIntValue);
                    }
                }
                break;
            default:
                TextBannerView textBannerView = (TextBannerView) obj;
                if (str.equals(textBannerView.t)) {
                    switch (i2) {
                        case 1:
                            ArrayList arrayList2 = new ArrayList(1);
                            arrayList2.add(textBannerView.getContext().getString(R.string.remind_me));
                            ArrayList arrayList3 = new ArrayList(1);
                            arrayList3.add(jx6.p(textBannerView.getContext(), R.drawable.icon_notification));
                            textBannerView.a(arrayList2, arrayList3);
                            break;
                        case 2:
                        case 3:
                        case 4:
                            ArrayList arrayList4 = new ArrayList(2);
                            arrayList4.add(textBannerView.getContext().getString(R.string.remind_me));
                            arrayList4.add(textBannerView.getContext().getString(R.string.subscribe_get_conpons));
                            ArrayList arrayList5 = new ArrayList(2);
                            arrayList5.add(jx6.p(textBannerView.getContext(), R.drawable.icon_notification));
                            arrayList5.add(jx6.p(textBannerView.getContext(), R.drawable.icon_tailer_subscribe_coupon));
                            textBannerView.a(arrayList4, arrayList5);
                            break;
                        case 5:
                            ArrayList arrayList6 = new ArrayList(1);
                            arrayList6.add(textBannerView.getContext().getString(R.string.notice_reserved));
                            ArrayList arrayList7 = new ArrayList(1);
                            arrayList7.add(jx6.p(textBannerView.getContext(), R.drawable.icon_already_reminder));
                            textBannerView.a(arrayList6, arrayList7);
                            break;
                        case 6:
                            ArrayList arrayList8 = new ArrayList(1);
                            arrayList8.add(textBannerView.getContext().getString(R.string.coupon_get_tomorrow));
                            ArrayList arrayList9 = new ArrayList(1);
                            arrayList9.add(jx6.p(textBannerView.getContext(), R.drawable.icon_tailer_subscribe_coupon));
                            textBannerView.a(arrayList8, arrayList9);
                            break;
                        case 7:
                            ArrayList arrayList10 = new ArrayList(1);
                            arrayList10.add(textBannerView.getContext().getString(R.string.done_text));
                            ArrayList arrayList11 = new ArrayList(1);
                            arrayList11.add(jx6.p(textBannerView.getContext(), R.drawable.icon_tailer_subscribe_coupon));
                            textBannerView.a(arrayList10, arrayList11);
                            break;
                        case 8:
                            ArrayList arrayList12 = new ArrayList(1);
                            arrayList12.add(textBannerView.getContext().getString(R.string.subscribe_get_conpons));
                            ArrayList arrayList13 = new ArrayList(1);
                            arrayList13.add(jx6.p(textBannerView.getContext(), R.drawable.icon_tailer_subscribe_coupon));
                            textBannerView.a(arrayList12, arrayList13);
                            break;
                    }
                }
                break;
        }
    }
}
