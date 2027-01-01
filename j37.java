package defpackage;

import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j37 implements Function1 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ NewMyListFragment b;
    public final /* synthetic */ int c;
    public final /* synthetic */ LibraryBookBean d;

    public /* synthetic */ j37(int i2, LibraryBookBean libraryBookBean, NewMyListFragment newMyListFragment) {
        this.c = i2;
        this.d = libraryBookBean;
        this.b = newMyListFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        LibraryBookBean libraryBookBean = this.d;
        int i3 = this.c;
        switch (i2) {
            case 0:
                pd8 pd8Var = (pd8) obj;
                pd8Var.a = js1.f(pd8Var, i3, 1);
                pd8Var.b = libraryBookBean.getBook_id();
                pd8Var.d = Integer.valueOf(this.b.o);
                BookMarkInfo book_mark = libraryBookBean.getBook_mark();
                pd8Var.c = book_mark != null ? Integer.valueOf(book_mark.getType()) : 0;
                pd8Var.l = libraryBookBean.getReport();
                break;
            default:
                ImageView imageView = (ImageView) obj;
                imageView.getClass();
                NewMyListFragment newMyListFragment = this.b;
                String strJ = ji1.j(1, newMyListFragment.o, i3 + 1);
                boolean z = libraryBookBean.is_collect() == 0;
                if (z) {
                    libraryBookBean.set_collect(1);
                    lb0.q(imageView, R.drawable.icon_collect_yellow_16);
                } else {
                    libraryBookBean.set_collect(0);
                    lb0.s(imageView, R.drawable.icon_collect_white_16);
                }
                CollectBookEntity collectBookEntityJ = ((e) newMyListFragment.l()).j(libraryBookBean);
                StartPlay start_play = libraryBookBean.getStart_play();
                a.b(collectBookEntityJ, z, "", -1, "main_scene", "library_main", newMyListFragment, 0, start_play != null ? start_play.getVideo_type() : 1, "mylist_history_shelf", strJ, libraryBookBean.getReport(), 640);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ j37(NewMyListFragment newMyListFragment, int i2, LibraryBookBean libraryBookBean) {
        this.b = newMyListFragment;
        this.c = i2;
        this.d = libraryBookBean;
    }
}
