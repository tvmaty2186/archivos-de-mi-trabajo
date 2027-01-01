package defpackage;

import com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment;
import com.newleaf.app.android.victor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hf1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ComicCatalogFragment b;

    public /* synthetic */ hf1(ComicCatalogFragment comicCatalogFragment, int i2) {
        this.a = i2;
        this.b = comicCatalogFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        ComicCatalogFragment comicCatalogFragment = this.b;
        switch (i2) {
            case 0:
                ((Throwable) obj).getClass();
                comicCatalogFragment.r = false;
                ((dz3) comicCatalogFragment.k()).r.s();
                ((dz3) comicCatalogFragment.k()).r.r(true);
                rea.j(ji1.o(R.string.network_exception_des));
                break;
            case 1:
                ((Throwable) obj).getClass();
                comicCatalogFragment.r = false;
                ((dz3) comicCatalogFragment.k()).q.j(true);
                break;
            default:
                ((v69) obj).getClass();
                comicCatalogFragment.v();
                break;
        }
        return Unit.a;
    }
}
