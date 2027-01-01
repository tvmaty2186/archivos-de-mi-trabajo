package defpackage;

import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.NewMyListSavedFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class n37 implements Function1 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ o37 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ LibraryBookBean d;

    public /* synthetic */ n37(int i2, LibraryBookBean libraryBookBean, o37 o37Var) {
        this.c = i2;
        this.d = libraryBookBean;
        this.b = o37Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        LibraryBookBean libraryBookBean = this.d;
        o37 o37Var = this.b;
        switch (i2) {
            case 0:
                pd8 pd8Var = (pd8) obj;
                pd8Var.getClass();
                pd8Var.a = Integer.valueOf(this.c);
                pd8Var.b = libraryBookBean.getBook_id();
                pd8Var.d = Integer.valueOf(o37Var.c);
                BookMarkInfo book_mark = libraryBookBean.getBook_mark();
                pd8Var.c = book_mark != null ? Integer.valueOf(book_mark.getType()) : 0;
                pd8Var.l = libraryBookBean.getReport();
                pd8Var.m = xxa.a.m0() ? y02.i(libraryBookBean.getScore(), "1:") : y02.i(libraryBookBean.getRead_count(), "2:");
                break;
            default:
                ImageView imageView = (ImageView) obj;
                imageView.getClass();
                int i3 = o37Var.c;
                int i4 = this.c;
                String strJ = ji1.j(1, i3, i4);
                boolean z = libraryBookBean.is_collect() == 0;
                if (z) {
                    libraryBookBean.set_collect(1);
                    lb0.q(imageView, R.drawable.icon_item_video_collect);
                } else {
                    libraryBookBean.set_collect(0);
                    lb0.s(imageView, R.drawable.icon_item_video_collect_empty);
                }
                CollectBookEntity collectBookEntityJ = o37Var.b.j(libraryBookBean);
                NewMyListSavedFragment newMyListSavedFragment = o37Var.a;
                StartPlay start_play = libraryBookBean.getStart_play();
                a.b(collectBookEntityJ, z, "", i4, "main_scene", "library_main", newMyListSavedFragment, 0, start_play != null ? start_play.getVideo_type() : 1, "mylist_rec_shelf", strJ, libraryBookBean.getReport(), 640);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ n37(o37 o37Var, int i2, LibraryBookBean libraryBookBean) {
        this.b = o37Var;
        this.c = i2;
        this.d = libraryBookBean;
    }
}
