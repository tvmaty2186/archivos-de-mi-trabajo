package defpackage;

import android.util.LruCache;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailActivity;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ff1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ComicCatalogDialog b;

    public /* synthetic */ ff1(ComicCatalogDialog comicCatalogDialog, int i2) {
        this.a = i2;
        this.b = comicCatalogDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        ComicCatalogDialog comicCatalogDialog = this.b;
        switch (i2) {
            case 0:
                comicCatalogDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 1:
                FragmentActivity activity = comicCatalogDialog.getActivity();
                if (activity != null) {
                    int i3 = ComicBookDetailActivity.H;
                    String str = comicCatalogDialog.j;
                    dd0 dd0VarY = comicCatalogDialog.y();
                    Integer numValueOf = dd0VarY != null ? Integer.valueOf(dd0VarY.j) : null;
                    dd0 dd0VarY2 = comicCatalogDialog.y();
                    String str2 = dd0VarY2 != null ? dd0VarY2.l : null;
                    dd0 dd0VarY3 = comicCatalogDialog.y();
                    String str3 = dd0VarY3 != null ? dd0VarY3.k : null;
                    dd0 dd0VarY4 = comicCatalogDialog.y();
                    Integer numValueOf2 = dd0VarY4 != null ? Integer.valueOf(dd0VarY4.p) : null;
                    dd0 dd0VarY5 = comicCatalogDialog.y();
                    Integer numValueOf3 = dd0VarY5 != null ? Integer.valueOf(dd0VarY5.q) : null;
                    dd0 dd0VarY6 = comicCatalogDialog.y();
                    String str4 = dd0VarY6 != null ? dd0VarY6.r : null;
                    dd0 dd0VarY7 = comicCatalogDialog.y();
                    bxb.G(activity, "comic_reader", str, numValueOf, str2, str3, "chap_list", numValueOf2, numValueOf3, str4, dd0VarY7 != null ? Boolean.valueOf(dd0VarY7.n) : null);
                    comicCatalogDialog.dismissAllowingStateLoss();
                }
                return Unit.a;
            case 2:
                comicCatalogDialog.z();
                return Unit.a;
            case 3:
                Fragment fragmentRequireParentFragment = comicCatalogDialog.requireParentFragment();
                fragmentRequireParentFragment.getClass();
                return fragmentRequireParentFragment;
            default:
                LruCache lruCache = d11.a;
                return d11.d(comicCatalogDialog.j);
        }
    }
}
