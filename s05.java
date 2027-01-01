package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogDialog;
import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogFragment;
import com.newleaf.app.android.victor.player.bean.BookDetailRelatedBooks;
import com.newleaf.app.android.victor.player.dialog.CatalogRelatedBooksFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s05 extends q2b {
    public final ArrayList r;
    public final /* synthetic */ InteractCatalogDialog s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s05(InteractCatalogDialog interactCatalogDialog, InteractCatalogDialog interactCatalogDialog2, ArrayList arrayList) {
        super(interactCatalogDialog2);
        this.s = interactCatalogDialog;
        this.r = arrayList;
    }

    @Override // defpackage.q14
    public final Fragment c(int i2) {
        w05 w05Var = (w05) this.r.get(i2);
        boolean z = w05Var instanceof t05;
        InteractCatalogDialog interactCatalogDialog = this.s;
        if (z) {
            String str = interactCatalogDialog.f2079h;
            String str2 = interactCatalogDialog.f2080i;
            String str3 = interactCatalogDialog.j;
            String str4 = interactCatalogDialog.k;
            long j = interactCatalogDialog.l;
            String str5 = interactCatalogDialog.r;
            List list = interactCatalogDialog.s;
            do3.r(str, str2, str3, str4, str5);
            list.getClass();
            InteractCatalogFragment interactCatalogFragment = new InteractCatalogFragment();
            Bundle bundleC = yz0.c("t_book_id", str, "book_id", str2);
            bundleC.putString("book_name", str3);
            bundleC.putString("book_pic", str4);
            bundleC.putLong("read_count", j);
            bundleC.putString("chapter_id", str5);
            bundleC.putSerializable("catalogList", new ArrayList(list));
            interactCatalogFragment.setArguments(bundleC);
            interactCatalogFragment.f = interactCatalogDialog.v;
            interactCatalogFragment.g = new q05(interactCatalogDialog, 3);
            return interactCatalogFragment;
        }
        Object obj = null;
        if (w05Var instanceof v05) {
            String str6 = interactCatalogDialog.f2080i;
            String str7 = interactCatalogDialog.n;
            String str8 = interactCatalogDialog.r;
            for (Object obj2 : interactCatalogDialog.s) {
                if (Intrinsics.b(((InteractCatalogBean) obj2).getChapter_id(), interactCatalogDialog.r)) {
                    obj = obj2;
                    break;
                }
            }
            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) obj;
            return ck6.p("player", 0, 0, -1, null, str6, str7, 2, str8, interactCatalogBean != null ? interactCatalogBean.getSerial_number() : -1, 0, 3088);
        }
        if (!(w05Var instanceof u05)) {
            l2c.g();
            return null;
        }
        BookDetailRelatedBooks bookDetailRelatedBooks = ((u05) w05Var).b;
        String str9 = interactCatalogDialog.f2080i;
        String str10 = interactCatalogDialog.r;
        for (Object obj3 : interactCatalogDialog.s) {
            if (Intrinsics.b(((InteractCatalogBean) obj3).getChapter_id(), interactCatalogDialog.r)) {
                obj = obj3;
                break;
            }
        }
        InteractCatalogBean interactCatalogBean2 = (InteractCatalogBean) obj;
        int serial_number = interactCatalogBean2 != null ? interactCatalogBean2.getSerial_number() : -1;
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
