package defpackage;

import android.content.Context;
import android.view.View;
import com.newleaf.app.android.victor.base.mvvm.a;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xf4 extends a {
    public final HallBookShelf g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f4562i;
    public final String j;
    public final boolean k;

    public xf4(HallBookShelf hallBookShelf, int i2, Integer num, String str, boolean z) {
        hallBookShelf.getClass();
        this.g = hallBookShelf;
        this.f4561h = i2;
        this.f4562i = num;
        this.j = str;
        this.k = z;
    }

    public final void j(View view) {
        view.getClass();
        int i2 = SeeAllActivity.M;
        Context context = view.getContext();
        context.getClass();
        HallBookShelf hallBookShelf = this.g;
        int bs_id = hallBookShelf.getBs_id();
        String bookshelf_name = hallBookShelf.getBookshelf_name();
        Lazy lazy = qy9.a;
        if (bookshelf_name == null) {
            bookshelf_name = "";
        }
        ArrayList<HallBookBean> books = hallBookShelf.getBooks();
        String strU = books != null ? CollectionsKt.U(books, ",", null, null, new b73(18), 30) : "";
        Integer num = this.f4562i;
        h36.o(context, bs_id, bookshelf_name, this.f4561h, 2, strU, num != null ? num.intValue() : -1, this.j, hallBookShelf.getBatchId(), this.k, 2);
        c.S(lt8.a, "main_scene", "check_more_click", null, null, null, hallBookShelf.getBs_id(), 92);
    }
}
