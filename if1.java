package defpackage;

import androidx.fragment.app.Fragment;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment;
import com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.view.SmartRefreshLayoutV2;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class if1 implements u44 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Fragment d;

    public /* synthetic */ if1(Fragment fragment, boolean z, int i2, int i3) {
        this.a = i3;
        this.d = fragment;
        this.b = z;
        this.c = i2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:55:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x014b  */
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        bl2 bl2Var;
        SmartRefreshLayoutV2 smartRefreshLayoutV2;
        bl2 bl2Var2;
        SmartRefreshLayoutV2 smartRefreshLayoutV3;
        bl2 bl2Var3;
        SmartRefreshLayoutV2 smartRefreshLayoutV4;
        SmartRefreshLayoutV2 smartRefreshLayoutV5;
        SmartRefreshLayoutV2 smartRefreshLayoutV6;
        int i2 = this.a;
        int i3 = this.c;
        boolean z = this.b;
        Fragment fragment = this.d;
        switch (i2) {
            case 0:
                ComicCatalogFragment comicCatalogFragment = (ComicCatalogFragment) fragment;
                int iIntValue = ((Integer) obj).intValue();
                List list = (List) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                comicCatalogFragment.r = false;
                ((dz3) comicCatalogFragment.k()).r.s();
                ((dz3) comicCatalogFragment.k()).r.r(true);
                if (list != null) {
                    List list2 = list;
                    if (!list2.isEmpty()) {
                        ObservableArrayList observableArrayList = comicCatalogFragment.n;
                        if (z) {
                            observableArrayList.addAll(list2);
                            comicCatalogFragment.p = iIntValue;
                            if (zBooleanValue) {
                                ((dz3) comicCatalogFragment.k()).r.A(false);
                            }
                        } else {
                            observableArrayList.addAll(0, list2);
                            comicCatalogFragment.o = iIntValue;
                            if (iIntValue == 1) {
                                ((dz3) comicCatalogFragment.k()).r.B = false;
                            }
                        }
                        int i4 = comicCatalogFragment.o;
                        int i5 = comicCatalogFragment.p;
                        int size = list.size();
                        StringBuilder sb = new StringBuilder("loadMoreData   isNext=");
                        sb.append(z);
                        sb.append("   requestPage=");
                        sb.append(i3);
                        sb.append("   newPage=");
                        dv9.r(iIntValue, i4, "   previousPage=", "   nextPage=", sb);
                        sb.append(i5);
                        sb.append("   list.size=");
                        sb.append(size);
                        rv.S("ComicCatalogDialog", sb.toString());
                    } else if (z) {
                        ((dz3) comicCatalogFragment.k()).r.A(false);
                    }
                } else if (z) {
                    ((dz3) comicCatalogFragment.k()).r.A(false);
                }
                break;
            default:
                NovelCatalogDialog novelCatalogDialog = (NovelCatalogDialog) fragment;
                int iIntValue2 = ((Integer) obj).intValue();
                List list3 = (List) obj2;
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                novelCatalogDialog.p = false;
                bl2 bl2Var4 = (bl2) novelCatalogDialog.c;
                if (bl2Var4 != null && (smartRefreshLayoutV6 = bl2Var4.u) != null) {
                    smartRefreshLayoutV6.s();
                }
                bl2 bl2Var5 = (bl2) novelCatalogDialog.c;
                if (bl2Var5 != null && (smartRefreshLayoutV5 = bl2Var5.u) != null) {
                    smartRefreshLayoutV5.r(true);
                }
                if (list3 != null) {
                    List list4 = list3;
                    if (!list4.isEmpty()) {
                        ObservableArrayList observableArrayList2 = novelCatalogDialog.f816h;
                        if (z) {
                            observableArrayList2.addAll(list4);
                            novelCatalogDialog.n = iIntValue2;
                            if (zBooleanValue2 && (bl2Var3 = (bl2) novelCatalogDialog.c) != null && (smartRefreshLayoutV4 = bl2Var3.u) != null) {
                                smartRefreshLayoutV4.A(false);
                            }
                        } else {
                            observableArrayList2.addAll(0, list4);
                            novelCatalogDialog.m = iIntValue2;
                            if (iIntValue2 == 1 && (bl2Var2 = (bl2) novelCatalogDialog.c) != null && (smartRefreshLayoutV3 = bl2Var2.u) != null) {
                                smartRefreshLayoutV3.B = false;
                            }
                        }
                        int i6 = novelCatalogDialog.m;
                        int i7 = novelCatalogDialog.n;
                        int size2 = list3.size();
                        StringBuilder sb2 = new StringBuilder("loadMoreData   isNext=");
                        sb2.append(z);
                        sb2.append("   requestPage=");
                        sb2.append(i3);
                        sb2.append("   newPage=");
                        dv9.r(iIntValue2, i6, "   previousPage=", "   nextPage=", sb2);
                        sb2.append(i7);
                        sb2.append("   list.size=");
                        sb2.append(size2);
                        rv.S("NovelCatalogDialog", sb2.toString());
                    } else if (z && (bl2Var = (bl2) novelCatalogDialog.c) != null && (smartRefreshLayoutV2 = bl2Var.u) != null) {
                        smartRefreshLayoutV2.A(false);
                    }
                } else if (z) {
                    smartRefreshLayoutV2.A(false);
                }
                break;
        }
        return Unit.a;
    }
}
