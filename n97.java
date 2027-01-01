package defpackage;

import android.util.LruCache;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.reelshort.novel.bookdetails.NovelBookDetailActivity;
import com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n97 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelCatalogDialog b;

    public /* synthetic */ n97(NovelCatalogDialog novelCatalogDialog, int i2) {
        this.a = i2;
        this.b = novelCatalogDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        int i2 = this.a;
        NovelCatalogDialog novelCatalogDialog = this.b;
        switch (i2) {
            case 0:
                return novelCatalogDialog.j;
            case 1:
                Fragment fragmentRequireParentFragment = novelCatalogDialog.requireParentFragment();
                fragmentRequireParentFragment.getClass();
                return fragmentRequireParentFragment;
            case 2:
                LruCache lruCache = d11.a;
                return d11.e(novelCatalogDialog.f817i);
            case 3:
                novelCatalogDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 4:
                FragmentActivity activity = novelCatalogDialog.getActivity();
                if (activity != null) {
                    int i3 = NovelBookDetailActivity.H;
                    String str = novelCatalogDialog.f817i;
                    sf0 sf0VarA = novelCatalogDialog.A();
                    Integer numValueOf = sf0VarA != null ? Integer.valueOf(sf0VarA.j) : null;
                    sf0 sf0VarA2 = novelCatalogDialog.A();
                    String str2 = sf0VarA2 != null ? sf0VarA2.l : null;
                    sf0 sf0VarA3 = novelCatalogDialog.A();
                    String str3 = sf0VarA3 != null ? sf0VarA3.k : null;
                    sf0 sf0VarA4 = novelCatalogDialog.A();
                    Integer numValueOf2 = sf0VarA4 != null ? Integer.valueOf(sf0VarA4.p) : null;
                    sf0 sf0VarA5 = novelCatalogDialog.A();
                    Integer numValueOf3 = sf0VarA5 != null ? Integer.valueOf(sf0VarA5.q) : null;
                    sf0 sf0VarA6 = novelCatalogDialog.A();
                    f6c.y(activity, "novel_reader", str, numValueOf, str2, str3, "chap_list", numValueOf2, numValueOf3, sf0VarA6 != null ? sf0VarA6.r : null, Boolean.FALSE);
                    novelCatalogDialog.dismissAllowingStateLoss();
                }
                return Unit.a;
            default:
                novelCatalogDialog.z();
                return Unit.a;
        }
    }
}
