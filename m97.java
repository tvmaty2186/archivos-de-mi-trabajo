package defpackage;

import com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.SmartRefreshLayoutV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m97 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelCatalogDialog b;

    public /* synthetic */ m97(NovelCatalogDialog novelCatalogDialog, int i2) {
        this.a = i2;
        this.b = novelCatalogDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SmartRefreshLayoutV2 smartRefreshLayoutV2;
        SmartRefreshLayoutV2 smartRefreshLayoutV3;
        LoadFailView loadFailView;
        int i2 = this.a;
        NovelCatalogDialog novelCatalogDialog = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                novelCatalogDialog.m(true);
                novelCatalogDialog.y();
                break;
            case 1:
                ((Throwable) obj).getClass();
                novelCatalogDialog.p = false;
                bl2 bl2Var = (bl2) novelCatalogDialog.c;
                if (bl2Var != null && (smartRefreshLayoutV3 = bl2Var.u) != null) {
                    smartRefreshLayoutV3.s();
                }
                bl2 bl2Var2 = (bl2) novelCatalogDialog.c;
                if (bl2Var2 != null && (smartRefreshLayoutV2 = bl2Var2.u) != null) {
                    smartRefreshLayoutV2.r(true);
                }
                rea.j(ji1.o(R.string.network_exception_des));
                break;
            default:
                ((Throwable) obj).getClass();
                bl2 bl2Var3 = (bl2) novelCatalogDialog.c;
                if (bl2Var3 != null && (loadFailView = bl2Var3.t) != null) {
                    loadFailView.j(true);
                }
                break;
        }
        return Unit.a;
    }
}
