package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.hall.discover.GridSeriesCombineCoverView;
import com.newleaf.app.android.victor.hall.discover.GridSeriesCombineCoverViewV2;
import com.newleaf.app.android.victor.hall.discover.SeriesCombineCoverView;
import com.newleaf.app.android.victor.hall.discover.SeriesCombineCoverViewV2;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zb4 extends fz1 {
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ LinkedHashMap f;
    public final /* synthetic */ nd9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f4713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f4714i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zb4(int i2, FrameLayout frameLayout, LinkedHashMap linkedHashMap, nd9 nd9Var, List list, int i3) {
        super(0);
        this.d = i3;
        this.e = i2;
        this.f4714i = frameLayout;
        this.f = linkedHashMap;
        this.g = nd9Var;
        this.f4713h = list;
    }

    @Override // defpackage.q7a
    public final void b(Drawable drawable) {
        int i2 = this.d;
    }

    @Override // defpackage.q7a
    public final void e(Object obj) {
        int i2 = this.d;
        nd9 nd9Var = this.g;
        FrameLayout frameLayout = this.f4714i;
        int i3 = this.e;
        LinkedHashMap linkedHashMap = this.f;
        List list = this.f4713h;
        switch (i2) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                GridSeriesCombineCoverView gridSeriesCombineCoverView = (GridSeriesCombineCoverView) frameLayout;
                if (i3 == gridSeriesCombineCoverView.e) {
                    linkedHashMap.put(Integer.valueOf(nd9Var.a), bitmap);
                    if (linkedHashMap.size() == list.size()) {
                        gridSeriesCombineCoverView.f = false;
                        gridSeriesCombineCoverView.g = true;
                        GridSeriesCombineCoverView.a(gridSeriesCombineCoverView, list, linkedHashMap);
                    }
                    break;
                }
                break;
            case 1:
                Bitmap bitmap2 = (Bitmap) obj;
                GridSeriesCombineCoverViewV2 gridSeriesCombineCoverViewV2 = (GridSeriesCombineCoverViewV2) frameLayout;
                if (i3 == gridSeriesCombineCoverViewV2.e) {
                    linkedHashMap.put(Integer.valueOf(nd9Var.a), bitmap2);
                    if (linkedHashMap.size() == list.size()) {
                        gridSeriesCombineCoverViewV2.f = false;
                        gridSeriesCombineCoverViewV2.g = true;
                        gridSeriesCombineCoverViewV2.getMBinding().t.b(list, linkedHashMap);
                    }
                    break;
                }
                break;
            case 2:
                Bitmap bitmap3 = (Bitmap) obj;
                SeriesCombineCoverView seriesCombineCoverView = (SeriesCombineCoverView) frameLayout;
                if (i3 == seriesCombineCoverView.c) {
                    linkedHashMap.put(Integer.valueOf(nd9Var.a), bitmap3);
                    if (linkedHashMap.size() == list.size()) {
                        seriesCombineCoverView.f = false;
                        seriesCombineCoverView.g = true;
                        SeriesCombineCoverView.a(seriesCombineCoverView, list, linkedHashMap);
                    }
                    break;
                }
                break;
            default:
                Bitmap bitmap4 = (Bitmap) obj;
                SeriesCombineCoverViewV2 seriesCombineCoverViewV2 = (SeriesCombineCoverViewV2) frameLayout;
                if (i3 == seriesCombineCoverViewV2.c) {
                    linkedHashMap.put(Integer.valueOf(nd9Var.a), bitmap4);
                    if (linkedHashMap.size() == list.size()) {
                        seriesCombineCoverViewV2.f = false;
                        seriesCombineCoverViewV2.g = true;
                        SeriesCombineCoverViewV2.a(seriesCombineCoverViewV2, list, linkedHashMap);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.fz1, defpackage.q7a
    public final void i(Drawable drawable) {
        int i2 = this.d;
        FrameLayout frameLayout = this.f4714i;
        int i3 = this.e;
        switch (i2) {
            case 0:
                GridSeriesCombineCoverView gridSeriesCombineCoverView = (GridSeriesCombineCoverView) frameLayout;
                if (i3 == gridSeriesCombineCoverView.e) {
                    gridSeriesCombineCoverView.f = false;
                    gridSeriesCombineCoverView.g = false;
                    gridSeriesCombineCoverView.g();
                    break;
                }
                break;
            case 1:
                GridSeriesCombineCoverViewV2 gridSeriesCombineCoverViewV2 = (GridSeriesCombineCoverViewV2) frameLayout;
                if (i3 == gridSeriesCombineCoverViewV2.e) {
                    gridSeriesCombineCoverViewV2.f = false;
                    gridSeriesCombineCoverViewV2.g = false;
                    gridSeriesCombineCoverViewV2.i();
                    break;
                }
                break;
            case 2:
                SeriesCombineCoverView seriesCombineCoverView = (SeriesCombineCoverView) frameLayout;
                if (i3 == seriesCombineCoverView.c) {
                    seriesCombineCoverView.f = false;
                    seriesCombineCoverView.g = false;
                    seriesCombineCoverView.f();
                    break;
                }
                break;
            default:
                SeriesCombineCoverViewV2 seriesCombineCoverViewV2 = (SeriesCombineCoverViewV2) frameLayout;
                if (i3 == seriesCombineCoverViewV2.c) {
                    seriesCombineCoverViewV2.f = false;
                    seriesCombineCoverViewV2.g = false;
                    seriesCombineCoverViewV2.g();
                    break;
                }
                break;
        }
    }

    private final void c(Drawable drawable) {
    }

    private final void h(Drawable drawable) {
    }

    private final void j(Drawable drawable) {
    }

    private final void k(Drawable drawable) {
    }
}
