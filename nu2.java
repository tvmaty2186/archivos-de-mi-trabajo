package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class nu2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LibraryBookBean b;

    public /* synthetic */ nu2(LibraryBookBean libraryBookBean, int i2) {
        this.a = i2;
        this.b = libraryBookBean;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        LibraryBookBean libraryBookBean = this.b;
        v23 v23Var = (v23) obj;
        v23Var.getClass();
        switch (i2) {
            case 0:
                String strP = ji1.p(R.string.ep_d, Integer.valueOf(libraryBookBean.getRead_episode()));
                strP.getClass();
                v23Var.a(strP, new ls1(15));
                v23Var.a(" / " + ji1.p(R.string.ep_d, Integer.valueOf(libraryBookBean.getChapter_count())), null);
                break;
            default:
                String strP2 = ji1.p(R.string.ep_d, Integer.valueOf(libraryBookBean.getRead_episode()));
                strP2.getClass();
                v23Var.a(strP2, new ls1(18));
                v23Var.a(" / " + ji1.p(R.string.ep_d, Integer.valueOf(libraryBookBean.getChapter_count())), null);
                break;
        }
        return Unit.a;
    }
}
