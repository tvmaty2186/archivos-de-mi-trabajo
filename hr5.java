package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.LibraryFragment;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.vungle.ads.internal.protos.Sdk;
import io.adjoe.core.net.ag;
import io.adjoe.core.net.bg;
import io.adjoe.core.net.z4;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class hr5 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ hr5(LibraryBookBean libraryBookBean, w7b w7bVar, BaseVMFragment baseVMFragment, QuickMultiTypeViewHolder quickMultiTypeViewHolder, QuickMultiTypeViewHolder.Holder holder, Context context, int i2) {
        this.a = i2;
        this.b = libraryBookBean;
        this.d = w7bVar;
        this.e = baseVMFragment;
        this.f = quickMultiTypeViewHolder;
        this.c = holder;
        this.g = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.g;
        Object obj2 = this.c;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        Object obj6 = this.d;
        switch (i2) {
            case 0:
                LibraryFragment libraryFragment = (LibraryFragment) obj6;
                LibraryBookBean libraryBookBean = (LibraryBookBean) obj5;
                ua5 ua5Var = (ua5) obj4;
                ir5 ir5Var = (ir5) obj3;
                QuickMultiTypeViewHolder.Holder holder = (QuickMultiTypeViewHolder.Holder) obj2;
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                Object value = ((b) libraryFragment.l()).g.getValue();
                value.getClass();
                if (((Boolean) value).booleanValue()) {
                    ImageView imageView = ua5Var.s;
                    imageView.getClass();
                    ImageView imageView2 = ua5Var.t;
                    imageView2.getClass();
                    libraryBookBean.setCheck(!libraryBookBean.isCheck());
                    if (libraryBookBean.isCheck()) {
                        ((b) libraryFragment.l()).f2119i.add(libraryBookBean);
                    } else {
                        ((b) libraryFragment.l()).f2119i.remove(libraryBookBean);
                    }
                    ((b) libraryFragment.l()).f2119i.size();
                    ((b) libraryFragment.l()).f2118h.size();
                    LibraryFragment.x(libraryBookBean, imageView, imageView2);
                } else {
                    if (ji1.t()) {
                        return Unit.a;
                    }
                    if (libraryBookBean.is_preview() == 1 && !libraryBookBean.getHave_trailer()) {
                        rea.j(libraryFragment.getString(R.string.coming_soon));
                        return Unit.a;
                    }
                    String strJ = ji1.j(1, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, ir5Var.getPosition(holder) + 1);
                    c cVar = lt8.a;
                    String book_id = libraryBookBean.getBook_id();
                    String t_book_id = libraryBookBean.getT_book_id();
                    boolean z = libraryBookBean.getBook_type() == 2;
                    BookMarkInfo book_mark = libraryBookBean.getBook_mark();
                    c.j(cVar, "library_main", book_id, null, null, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, 0, t_book_id, null, strJ, z, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, null, null, null, 0, 0, null, 129196);
                    a.f(fragmentActivity, libraryBookBean.getBook_id(), libraryBookBean.getBook_type(), libraryBookBean.getRead_chapter_id(), null, "library_main", false, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, strJ, libraryBookBean.getStart_play(), null, null, libraryBookBean.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852824);
                }
                return Unit.a;
            case 1:
                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                ib5 ib5Var = (ib5) obj6;
                MyListFragment myListFragment = (MyListFragment) obj4;
                st6 st6Var = (st6) obj3;
                QuickMultiTypeViewHolder.Holder holder2 = (QuickMultiTypeViewHolder.Holder) obj2;
                Context context = (Context) obj;
                if (ji1.t()) {
                    return Unit.a;
                }
                if (libraryBookBean2.is_preview() == 1 && !libraryBookBean2.getHave_trailer()) {
                    rea.j(ib5Var.d.getContext().getString(R.string.coming_soon));
                    return Unit.a;
                }
                String strJ2 = ji1.j(1, myListFragment.j, st6Var.getPosition(holder2) + 1);
                c cVar2 = lt8.a;
                String book_id2 = libraryBookBean2.getBook_id();
                int i3 = myListFragment.j;
                String t_book_id2 = libraryBookBean2.getT_book_id();
                boolean z2 = libraryBookBean2.getBook_type() == 2;
                BookMarkInfo book_mark2 = libraryBookBean2.getBook_mark();
                c.j(cVar2, "library_main", book_id2, null, null, i3, 0, t_book_id2, null, strJ2, z2, book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : null, null, null, null, 0, 0, null, 129196);
                a.f(context, libraryBookBean2.getBook_id(), libraryBookBean2.getBook_type(), libraryBookBean2.getRead_chapter_id(), libraryBookBean2.getStartPlayPosition(), "library_main", false, myListFragment.j, strJ2, libraryBookBean2.getStart_play(), null, null, libraryBookBean2.getReport(), false, 0, 0, null, null, null, null, null, libraryBookBean2.getStartPlayPosition() != null, false, 402635088);
                libraryBookBean2.setStartPlayPosition(null);
                return Unit.a;
            case 2:
                LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj5;
                mb5 mb5Var = (mb5) obj6;
                NewMyListFragment newMyListFragment = (NewMyListFragment) obj4;
                k37 k37Var = (k37) obj3;
                QuickMultiTypeViewHolder.Holder holder3 = (QuickMultiTypeViewHolder.Holder) obj2;
                Context context2 = (Context) obj;
                if (ji1.t()) {
                    return Unit.a;
                }
                if (libraryBookBean3.is_preview() == 1 && !libraryBookBean3.getHave_trailer()) {
                    rea.j(mb5Var.d.getContext().getString(R.string.coming_soon));
                    return Unit.a;
                }
                String strJ3 = ji1.j(1, newMyListFragment.o, k37Var.getPosition(holder3) + 1);
                c cVar3 = lt8.a;
                String book_id3 = libraryBookBean3.getBook_id();
                int i4 = newMyListFragment.o;
                String t_book_id3 = libraryBookBean3.getT_book_id();
                boolean z3 = libraryBookBean3.getBook_type() == 2;
                BookMarkInfo book_mark3 = libraryBookBean3.getBook_mark();
                c.j(cVar3, "library_main", book_id3, null, null, i4, 0, t_book_id3, null, strJ3, z3, book_mark3 != null ? Integer.valueOf(book_mark3.getType()) : null, null, null, null, 0, 0, null, 129196);
                a.f(context2, libraryBookBean3.getBook_id(), libraryBookBean3.getBook_type(), libraryBookBean3.getRead_chapter_id(), libraryBookBean3.getStartPlayPosition(), "library_main", false, newMyListFragment.o, strJ3, libraryBookBean3.getStart_play(), null, null, libraryBookBean3.getReport(), false, 0, 0, null, null, null, null, null, libraryBookBean3.getStartPlayPosition() != null, false, 402635088);
                libraryBookBean3.setStartPlayPosition(null);
                return Unit.a;
            default:
                ((ag) obj6).a((z4) obj5, (Context) obj4, (String) obj3, (bg) obj2, (AppOpsManager) obj);
                return null;
        }
    }

    public /* synthetic */ hr5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i2) {
        this.a = i2;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
        this.g = obj6;
    }
}
