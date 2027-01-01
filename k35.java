package defpackage;

import android.content.Context;
import android.widget.ImageView;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k35 implements Function0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ HallBookBean c;
    public final /* synthetic */ m35 d;
    public final /* synthetic */ t95 e;

    public /* synthetic */ k35(int i2, HallBookBean hallBookBean, m35 m35Var, t95 t95Var) {
        this.b = i2;
        this.c = hallBookBean;
        this.d = m35Var;
        this.e = t95Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        t95 t95Var = this.e;
        m35 m35Var = this.d;
        HallBookBean hallBookBean = this.c;
        switch (i2) {
            case 0:
                boolean zIsCollect = hallBookBean.isCollect();
                boolean z = !zIsCollect;
                hallBookBean.setCollect(z);
                ImageView imageView = t95Var.r;
                if (zIsCollect) {
                    imageView.getClass();
                    lb0.r(imageView);
                } else {
                    imageView.getClass();
                    lb0.p(imageView);
                }
                m35Var.b.getClass();
                CollectBookEntity collectBookEntity = new CollectBookEntity();
                collectBookEntity.setKey(CollectRepository.INSTANCE.getInstance().getKey(hallBookBean.getBook_id()));
                collectBookEntity.setBookId(hallBookBean.getBook_id());
                collectBookEntity.setBookType(hallBookBean.getBook_type());
                collectBookEntity.setTBookId(hallBookBean.getT_book_id());
                collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
                collectBookEntity.setBookTitle(hallBookBean.getBook_title());
                collectBookEntity.setBookPic(hallBookBean.getBook_pic());
                collectBookEntity.setReadProgress(hallBookBean.getRead_progress());
                collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
                collectBookEntity.setIsSyncNetwork(false);
                collectBookEntity.setIsCollect(hallBookBean.isCollect());
                a.b(collectBookEntity, z, "", this.b, "main_scene", "props_interactive_list", m35Var.a, 0, 0, "my_props_interactive_list", null, null, 7040);
                break;
            default:
                String strJ = ji1.j(1, 97004, this.b + 1);
                c cVar = lt8.a;
                String book_id = hallBookBean.getBook_id();
                String str = m35Var.c;
                String t_book_id = hallBookBean.getT_book_id();
                boolean z2 = hallBookBean.getBook_type() == 2;
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                c.j(cVar, "props_interactive_list", book_id, str, null, 97004, 0, t_book_id, null, strJ, z2, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, null, null, null, 0, 0, null, 129192);
                Context context = t95Var.d.getContext();
                if (context != null) {
                    com.newleaf.app.android.victor.common.a.f(context, hallBookBean.getBook_id(), hallBookBean.getBook_type(), null, null, "props_interactive_list", false, 97004, strJ, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536852828);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ k35(HallBookBean hallBookBean, t95 t95Var, m35 m35Var, int i2) {
        this.c = hallBookBean;
        this.e = t95Var;
        this.d = m35Var;
        this.b = i2;
    }
}
