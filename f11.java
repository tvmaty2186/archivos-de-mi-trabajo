package defpackage;

import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.dialog.CatalogRelatedBooksFragment;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$Priority;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$RunMode;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$StartPolicy;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f11 implements Function0 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Serializable e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f2725h;

    public /* synthetic */ f11(x36 x36Var, String str, MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority, MainActivityStartupTaskOrchestrator$RunMode mainActivityStartupTaskOrchestrator$RunMode, MainActivityStartupTaskOrchestrator$StartPolicy mainActivityStartupTaskOrchestrator$StartPolicy, Function0 function0, Function0 function1) {
        this.c = x36Var;
        this.b = str;
        this.d = mainActivityStartupTaskOrchestrator$Priority;
        this.e = mainActivityStartupTaskOrchestrator$RunMode;
        this.f = mainActivityStartupTaskOrchestrator$StartPolicy;
        this.g = function0;
        this.f2725h = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.f2725h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Serializable serializable = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (i2) {
            case 0:
                BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) serializable;
                ImageView imageView = ((a75) obj3).s;
                CatalogRelatedBooksFragment catalogRelatedBooksFragment = (CatalogRelatedBooksFragment) obj2;
                HallBookBean hallBookBean = (HallBookBean) obj;
                String str = (String) obj5;
                String str2 = (String) obj4;
                String str3 = this.b;
                if (str3 != null && str3.length() != 0) {
                    ?? r9 = bookDetailSeriesItem.is_collect() != 1 ? 1 : 0;
                    imageView.setContentDescription(r9 != 0 ? ji1.o(R.string.description_un_collect) : ji1.o(R.string.description_collect));
                    bookDetailSeriesItem.set_collect(r9);
                    if (r9 != 0) {
                        imageView.getClass();
                        lb0.p(imageView);
                    } else {
                        imageView.getClass();
                        lb0.r(imageView);
                    }
                    String strB0 = te6.B0(bookDetailSeriesItem);
                    CollectBookEntity collectBookEntity = new CollectBookEntity();
                    CollectRepository companion = CollectRepository.INSTANCE.getInstance();
                    Lazy lazy = qy9.a;
                    collectBookEntity.setKey(companion.getKey(strB0 == null ? "" : strB0));
                    collectBookEntity.setBookId(strB0);
                    collectBookEntity.setBookType(te6.F0(bookDetailSeriesItem));
                    HallBookBean book_info = bookDetailSeriesItem.getBook_info();
                    collectBookEntity.setTBookId(book_info != null ? book_info.getT_book_id() : null);
                    collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
                    HallBookBean book_info2 = bookDetailSeriesItem.getBook_info();
                    String book_title = book_info2 != null ? book_info2.getBook_title() : null;
                    collectBookEntity.setBookTitle(book_title != null ? book_title : "");
                    HallBookBean book_info3 = bookDetailSeriesItem.getBook_info();
                    collectBookEntity.setBookPic(book_info3 != null ? book_info3.getBook_pic() : null);
                    collectBookEntity.setReadProgress(0);
                    collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
                    collectBookEntity.setIsSyncNetwork(false);
                    a.b(collectBookEntity, r9, catalogRelatedBooksFragment.f2178i, catalogRelatedBooksFragment.j, "chap_play_scene", "player", catalogRelatedBooksFragment.requireActivity(), 0, hallBookBean != null ? hallBookBean.getVideo_type() : 0, "related_story_list", str, str2, 640);
                }
                break;
            default:
                x36 x36Var = (x36) obj5;
                MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority = (MainActivityStartupTaskOrchestrator$Priority) obj4;
                MainActivityStartupTaskOrchestrator$RunMode mainActivityStartupTaskOrchestrator$RunMode = (MainActivityStartupTaskOrchestrator$RunMode) serializable;
                MainActivityStartupTaskOrchestrator$StartPolicy mainActivityStartupTaskOrchestrator$StartPolicy = (MainActivityStartupTaskOrchestrator$StartPolicy) obj3;
                Function0 function0 = (Function0) obj2;
                Function0 function1 = (Function0) obj;
                if (((Boolean) x36Var.a.invoke()).booleanValue()) {
                    int i3 = x36Var.e;
                    x36Var.e = i3 + 1;
                    x36Var.c.add(new w36(this.b, mainActivityStartupTaskOrchestrator$Priority, i3, mainActivityStartupTaskOrchestrator$RunMode, mainActivityStartupTaskOrchestrator$StartPolicy, function0, function1));
                    if (x36Var.c()) {
                        x36Var.e();
                    }
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ f11(String str, BookDetailSeriesItem bookDetailSeriesItem, a75 a75Var, CatalogRelatedBooksFragment catalogRelatedBooksFragment, HallBookBean hallBookBean, String str2, String str3) {
        this.b = str;
        this.e = bookDetailSeriesItem;
        this.f = a75Var;
        this.g = catalogRelatedBooksFragment;
        this.f2725h = hallBookBean;
        this.c = str2;
        this.d = str3;
    }
}
