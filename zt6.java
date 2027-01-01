package defpackage;

import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zt6 implements Function0 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ LibraryBookBean b;
    public final /* synthetic */ lb5 c;
    public final /* synthetic */ au6 d;
    public final /* synthetic */ int e;

    public /* synthetic */ zt6(au6 au6Var, int i2, LibraryBookBean libraryBookBean, lb5 lb5Var) {
        this.d = au6Var;
        this.e = i2;
        this.b = libraryBookBean;
        this.c = lb5Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FragmentActivity activity;
        int i2 = this.a;
        au6 au6Var = this.d;
        lb5 lb5Var = this.c;
        LibraryBookBean libraryBookBean = this.b;
        switch (i2) {
            case 0:
                ImageView imageView = lb5Var.t;
                int i3 = au6Var.c;
                int i4 = this.e;
                String strJ = ji1.j(1, i3, i4);
                boolean z = libraryBookBean.is_collect() == 0;
                if (z) {
                    libraryBookBean.set_collect(1);
                    imageView.getClass();
                    lb0.q(imageView, R.drawable.icon_item_video_collect);
                } else {
                    libraryBookBean.set_collect(0);
                    imageView.getClass();
                    lb0.s(imageView, R.drawable.icon_item_video_collect_empty);
                }
                CollectBookEntity collectBookEntityK = au6Var.b.k(libraryBookBean);
                MyListFragment myListFragment = au6Var.a;
                StartPlay start_play = libraryBookBean.getStart_play();
                a.b(collectBookEntityK, z, "", i4, "main_scene", "library_main", myListFragment, 0, start_play != null ? start_play.getVideo_type() : 1, "mylist_rec_shelf", strJ, libraryBookBean.getReport(), 640);
                break;
            default:
                if (!ji1.t()) {
                    if (libraryBookBean.is_preview() == 1 && !libraryBookBean.getHave_trailer()) {
                        rea.j(lb5Var.d.getContext().getString(R.string.coming_soon));
                    } else {
                        String strJ2 = ji1.j(1, au6Var.c, this.e);
                        c cVar = lt8.a;
                        String book_id = libraryBookBean.getBook_id();
                        int i5 = au6Var.c;
                        String t_book_id = libraryBookBean.getT_book_id();
                        boolean z2 = libraryBookBean.getBook_type() == 2;
                        BookMarkInfo book_mark = libraryBookBean.getBook_mark();
                        c.j(cVar, "library_main", book_id, null, null, i5, 0, t_book_id, null, strJ2, z2, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, null, null, null, 0, 0, null, 129196);
                        MyListFragment myListFragment2 = au6Var.a;
                        MyListFragment myListFragment3 = myListFragment2 != null ? myListFragment2 : null;
                        if (myListFragment3 != null && (activity = myListFragment3.getActivity()) != null) {
                            com.newleaf.app.android.victor.common.a.f(activity, libraryBookBean.getBook_id(), libraryBookBean.getBook_type(), libraryBookBean.getRead_chapter_id(), null, "library_main", false, au6Var.c, strJ2, libraryBookBean.getStart_play(), null, null, libraryBookBean.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852824);
                        }
                    }
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ zt6(LibraryBookBean libraryBookBean, lb5 lb5Var, au6 au6Var, int i2) {
        this.b = libraryBookBean;
        this.c = lb5Var;
        this.d = au6Var;
        this.e = i2;
    }
}
