package defpackage;

import androidx.fragment.app.w;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.crazymaple.reelshort.novel.bookdetails.NovelBookDetailFragment;
import com.crazymaple.reelshort.novel.bookdetails.viewmodel.a;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h97 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ k97 b;

    public /* synthetic */ h97(k97 k97Var, int i2) {
        this.a = i2;
        this.b = k97Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        k97 k97Var = this.b;
        switch (i2) {
            case 0:
                String str = k97Var.b.f808h;
                return str == null ? "" : str;
            default:
                NovelBookDetailFragment novelBookDetailFragment = (NovelBookDetailFragment) k97Var.c.a;
                ds5 viewLifecycleOwner = novelBookDetailFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                w childFragmentManager = novelBookDetailFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                String str2 = ((a) novelBookDetailFragment.l()).g;
                String str3 = ((a) novelBookDetailFragment.l()).f808h;
                qhc.V(viewLifecycleOwner, childFragmentManager, str2, str3 != null ? str3 : "", CatalogOpenType.DETAIL);
                c.J0(lt8.a, "main_scene", "story_detail", "list_click", ((a) novelBookDetailFragment.l()).g, "-1", -1, -1, ((a) novelBookDetailFragment.l()).F(), "novel_detail_chap_list", null, 0, null, 0, null, 0, 32256);
                return Unit.a;
        }
    }
}
