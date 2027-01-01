package defpackage;

import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class em0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ em0(List list, int i2) {
        this.a = 0;
        this.c = list;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.c;
        int i3 = this.b;
        switch (i2) {
            case 0:
                List list = (List) obj2;
                v23 v23Var = (v23) obj;
                v23Var.getClass();
                if (((CharSequence) list.get(0)).length() > 0) {
                    v23Var.a((String) list.get(0), null);
                }
                v23Var.a(String.valueOf(i3), new cb(28));
                if (((CharSequence) list.get(1)).length() > 0) {
                    v23Var.a((String) list.get(1), null);
                }
                break;
            case 1:
                BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) obj2;
                pd8 pd8Var = (pd8) obj;
                pd8Var.getClass();
                pd8Var.a = i3 >= 0 ? Integer.valueOf(i3 + 1) : -1;
                pd8Var.b = te6.B0(bookDetailSeriesItem);
                pd8Var.c = 0;
                pd8Var.d = 50015;
                pd8Var.e = -1;
                pd8Var.f = -1;
                pd8Var.k = -1;
                pd8Var.l = te6.C0(bookDetailSeriesItem);
                break;
            default:
                LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
                pd8 pd8Var2 = (pd8) obj;
                pd8Var2.a = js1.f(pd8Var2, i3, 1);
                pd8Var2.b = libraryBookBean.getBook_id();
                pd8Var2.d = Integer.valueOf(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE);
                BookMarkInfo book_mark = libraryBookBean.getBook_mark();
                pd8Var2.c = book_mark != null ? Integer.valueOf(book_mark.getType()) : 0;
                pd8Var2.l = libraryBookBean.getReport();
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ em0(int i2, BaseBean baseBean, int i3) {
        this.a = i3;
        this.b = i2;
        this.c = baseBean;
    }
}
