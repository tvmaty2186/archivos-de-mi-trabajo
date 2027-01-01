package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.player.bean.BookDetailRelatedBooks;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.EarlyAccessDescBean;
import com.newleaf.app.android.victor.player.dialog.CatalogDialog2;
import com.newleaf.app.android.victor.player.dialog.CatalogRelatedBooksFragment;
import com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y01 extends q2b {
    public final ArrayList r;
    public final /* synthetic */ CatalogDialog2 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y01(CatalogDialog2 catalogDialog2, CatalogDialog2 catalogDialog3, ArrayList arrayList) {
        super(catalogDialog3);
        this.s = catalogDialog2;
        this.r = arrayList;
    }

    @Override // defpackage.q14
    public final Fragment c(int i2) {
        c11 c11Var = (c11) this.r.get(i2);
        boolean z = c11Var instanceof z01;
        CatalogDialog2 catalogDialog2 = this.s;
        if (z) {
            String str = catalogDialog2.f2175h;
            String str2 = catalogDialog2.f2176i;
            String str3 = catalogDialog2.j;
            String str4 = catalogDialog2.k;
            long j = catalogDialog2.l;
            String str5 = catalogDialog2.r;
            List list = catalogDialog2.s;
            EarlyAccessDescBean earlyAccessDescBean = catalogDialog2.t;
            do3.r(str, str2, str3, str4, str5);
            list.getClass();
            EpisodeCatalogFragment episodeCatalogFragment = new EpisodeCatalogFragment();
            Bundle bundleC = yz0.c("t_book_id", str, "book_id", str2);
            bundleC.putString("book_name", str3);
            bundleC.putString("book_pic", str4);
            bundleC.putLong("read_count", j);
            bundleC.putString("chapter_id", str5);
            bundleC.putSerializable("catalogList", new ArrayList(list));
            bundleC.putSerializable("early_access_description", earlyAccessDescBean);
            episodeCatalogFragment.setArguments(bundleC);
            List list2 = catalogDialog2.x;
            list2.getClass();
            episodeCatalogFragment.f2182i = list2;
            episodeCatalogFragment.j = catalogDialog2.w;
            episodeCatalogFragment.k = new w01(catalogDialog2, 4);
            return episodeCatalogFragment;
        }
        Object obj = null;
        if (c11Var instanceof b11) {
            String str6 = catalogDialog2.f2176i;
            String str7 = catalogDialog2.n;
            String str8 = catalogDialog2.r;
            for (Object obj2 : catalogDialog2.s) {
                if (Intrinsics.b(((CatalogBean) obj2).getChapter_id(), catalogDialog2.r)) {
                    obj = obj2;
                    break;
                }
            }
            CatalogBean catalogBean = (CatalogBean) obj;
            return ck6.p("player", 50007, 0, -1, null, str6, str7, 2, str8, catalogBean != null ? catalogBean.getSerial_number() : -1, 0, 3088);
        }
        if (!(c11Var instanceof a11)) {
            l2c.g();
            return null;
        }
        BookDetailRelatedBooks bookDetailRelatedBooks = ((a11) c11Var).b;
        String str9 = catalogDialog2.f2176i;
        String str10 = catalogDialog2.r;
        for (Object obj3 : catalogDialog2.s) {
            if (Intrinsics.b(((CatalogBean) obj3).getChapter_id(), catalogDialog2.r)) {
                obj = obj3;
                break;
            }
        }
        CatalogBean catalogBean2 = (CatalogBean) obj;
        int serial_number = catalogBean2 != null ? catalogBean2.getSerial_number() : -1;
        str9.getClass();
        str10.getClass();
        CatalogRelatedBooksFragment catalogRelatedBooksFragment = new CatalogRelatedBooksFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("related_books", bookDetailRelatedBooks);
        bundle.putString("book_id", str9);
        bundle.putString("current_chapter_id", str10);
        bundle.putInt("current_chapter_order_id", serial_number);
        catalogRelatedBooksFragment.setArguments(bundle);
        return catalogRelatedBooksFragment;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.r.size();
    }
}
