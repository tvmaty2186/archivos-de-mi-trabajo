package defpackage;

import android.util.LruCache;
import androidx.fragment.app.Fragment;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jf1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ComicCatalogFragment b;

    public /* synthetic */ jf1(ComicCatalogFragment comicCatalogFragment, int i2) {
        this.a = i2;
        this.b = comicCatalogFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        ComicCatalogFragment comicCatalogFragment = this.b;
        switch (i2) {
            case 0:
                Fragment fragmentRequireParentFragment = comicCatalogFragment.requireParentFragment().requireParentFragment();
                fragmentRequireParentFragment.getClass();
                return fragmentRequireParentFragment;
            case 1:
                LruCache lruCache = d11.a;
                return d11.d(comicCatalogFragment.k);
            default:
                comicCatalogFragment.y();
                return Unit.a;
        }
    }
}
