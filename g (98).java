package com.newleaf.app.android.victor.hall.discover.viewmodel;

import android.graphics.Color;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import defpackage.cg4;
import defpackage.ds5;
import defpackage.fg4;
import defpackage.id9;
import defpackage.oz;
import defpackage.px8;
import defpackage.y02;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g extends cg4 {
    public static final int[] o = {Color.rgb(151, 203, 255), Color.rgb(26, 96, 158), Color.rgb(5, 24, 43)};
    public static final int p = Color.rgb(26, 96, 158);

    public static String a(int i2, List list) {
        HallBookBean book_info;
        String book_pic;
        BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) CollectionsKt.R(i2, list);
        if (bookDetailSeriesItem == null || (book_info = bookDetailSeriesItem.getBook_info()) == null || (book_pic = book_info.getBook_pic()) == null || book_pic.length() <= 0) {
            return null;
        }
        return book_pic;
    }

    public static int d(int i2, String str) {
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
        if (!kotlin.text.d.y(string, SubSlotAdStatusManager.SPLIT_S, false)) {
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

    public final int[] b() {
        HallBookSeries series = this.b.getSeries();
        List<String> gradient_list = series != null ? series.getGradient_list() : null;
        if (gradient_list == null) {
            gradient_list = EmptyList.INSTANCE;
        }
        int[] iArr = o;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = d(iArr[i2], (String) CollectionsKt.R(i2, gradient_list));
        }
        return iArr2;
    }

    public final int c() {
        HallBookSeries series = this.b.getSeries();
        List<String> gradient_list = series != null ? series.getGradient_list() : null;
        if (gradient_list == null) {
            gradient_list = EmptyList.INSTANCE;
        }
        return d(oz.G(o), (String) CollectionsKt.W(gradient_list));
    }

    public final void e(int i2, String str, ds5 ds5Var) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new HallStaggeredGridSeriesCombineViewModel$postPv$1(this, i2, str, ds5Var, null));
    }

    public final fg4 f() {
        List listE = id9.e(this.b);
        return new fg4(a(0, listE), a(1, listE), a(2, listE));
    }

    public final String g() {
        String id;
        HallBookBean hallBookBean = this.b;
        HallBookSeries series = hallBookBean.getSeries();
        if (series != null && (id = series.getId()) != null) {
            if (id.length() <= 0) {
                id = null;
            }
            if (id != null) {
                return id;
            }
        }
        String seriesId = hallBookBean.getSeriesId();
        return seriesId == null ? "" : seriesId;
    }

    public final int h(int[] iArr) {
        HallBookSeries series = this.b.getSeries();
        String bk_color = series != null ? series.getBk_color() : null;
        Integer numA = oz.A(1, iArr);
        return d(numA != null ? numA.intValue() : p, bk_color);
    }
}
