package defpackage;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.GridSeriesCombineCoverViewV2;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.view.BookCoverView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class jf4 {
    public static final int[] a = {Color.parseColor("#97CBFF"), Color.parseColor("#1A609E"), Color.parseColor("#05182B")};

    public static final void a(j95 j95Var, HallBookBean hallBookBean, boolean z) {
        String string;
        BookCoverView bookCoverView = j95Var.q;
        View view = j95Var.d;
        hallBookBean.getClass();
        int iC = hf4.c(hf4.e(), z69.a(8.0f), z69.a(4.0f));
        if (iC > 0 && view.getLayoutParams().width != iC) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = iC;
            view.setLayoutParams(layoutParams);
        }
        if (hallBookBean.getItem_type() != 5) {
            GridSeriesCombineCoverViewV2 gridSeriesCombineCoverViewV2 = (GridSeriesCombineCoverViewV2) view.findViewById(R.id.grid_series_cover_view_v2);
            if (gridSeriesCombineCoverViewV2 != null) {
                gridSeriesCombineCoverViewV2.g();
                gridSeriesCombineCoverViewV2.setVisibility(8);
            }
            bookCoverView.getClass();
            bookCoverView.setVisibility(0);
            bookCoverView.getClass();
            BookCoverView.u(bookCoverView, hallBookBean, z, false, 0, 12);
            if (z) {
                j95Var.q.w(hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
                return;
            }
            return;
        }
        bookCoverView.getClass();
        bookCoverView.setVisibility(8);
        HallBookSeries series = hallBookBean.getSeries();
        List<String> gradient_list = series != null ? series.getGradient_list() : null;
        if (gradient_list == null) {
            gradient_list = EmptyList.INSTANCE;
        }
        int[] iArr = a;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = b(iArr[i2], (String) CollectionsKt.R(i2, gradient_list));
        }
        GridSeriesCombineCoverViewV2 gridSeriesCombineCoverViewV3 = (GridSeriesCombineCoverViewV2) view.findViewById(R.id.grid_series_cover_view_v2);
        if (gridSeriesCombineCoverViewV3 == null) {
            ViewStub viewStub = (ViewStub) j95Var.r.a;
            if (viewStub != null) {
                viewStub.inflate();
            }
            gridSeriesCombineCoverViewV3 = (GridSeriesCombineCoverViewV2) view.findViewById(R.id.grid_series_cover_view_v2);
        }
        GridSeriesCombineCoverViewV2 gridSeriesCombineCoverViewV4 = gridSeriesCombineCoverViewV3;
        if (gridSeriesCombineCoverViewV4 != null) {
            gridSeriesCombineCoverViewV4.setVisibility(0);
            String strC = c(hallBookBean, 0);
            String strC2 = c(hallBookBean, 1);
            String strC3 = c(hallBookBean, 2);
            HallBookSeries series2 = hallBookBean.getSeries();
            String name = series2 != null ? series2.getName() : null;
            if (name == null) {
                name = "";
            }
            String str = name;
            List<TagBean> tag_list = hallBookBean.getTag_list();
            if (tag_list == null) {
                tag_list = EmptyList.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = tag_list.iterator();
            while (it.hasNext()) {
                String tagName = ((TagBean) it.next()).getTagName();
                if (tagName == null || (string = StringsKt.x0(tagName).toString()) == null || string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    arrayList.add(string);
                }
            }
            String strU = CollectionsKt.U(arrayList, " ", null, null, new b73(16), 30);
            HallBookSeries series3 = hallBookBean.getSeries();
            List<String> gradient_list2 = series3 != null ? series3.getGradient_list() : null;
            if (gradient_list2 == null) {
                gradient_list2 = EmptyList.INSTANCE;
            }
            gridSeriesCombineCoverViewV4.h(strC, strC2, strC3, str, strU, iArr2, b(oz.G(iArr), (String) CollectionsKt.W(gradient_list2)));
        }
    }

    public static final int b(int i2, String str) {
        String string;
        Object objH;
        if (str == null || (string = StringsKt.x0(str).toString()) == null) {
            return i2;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return i2;
        }
        if (!d.y(string, SubSlotAdStatusManager.SPLIT_S, false)) {
            string = SubSlotAdStatusManager.SPLIT_S.concat(string);
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Integer.valueOf(Color.parseColor(string)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (Result.m812isFailureimpl(objH)) {
            objH = numValueOf;
        }
        return ((Number) objH).intValue();
    }

    public static final String c(HallBookBean hallBookBean, int i2) {
        HallBookBean book_info;
        String book_pic;
        BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) CollectionsKt.R(i2, id9.e(hallBookBean));
        if (bookDetailSeriesItem == null || (book_info = bookDetailSeriesItem.getBook_info()) == null || (book_pic = book_info.getBook_pic()) == null || book_pic.length() <= 0) {
            return null;
        }
        return book_pic;
    }
}
