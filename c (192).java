package com.newleaf.app.android.victor.hall.series.second;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import defpackage.cd1;
import defpackage.hr7;
import defpackage.lf0;
import defpackage.mr6;
import defpackage.ql4;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.newleaf.app.android.victor.base.mvvm.a {
    public int j;
    public int k;
    public int l;
    public int n;
    public int r;
    public volatile boolean v;
    public final ObservableArrayList g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2072h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2073i = new mr6();
    public int m = -1;
    public boolean o = true;
    public String p = "";
    public String q = "";
    public String s = "";
    public final LinkedHashSet t = new LinkedHashSet();
    public int u = 1;

    public static void k(c cVar, int i2) {
        ObservableArrayList observableArrayList;
        int i3 = 0;
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & 2) != 0;
        if (cVar.v) {
            return;
        }
        cVar.v = true;
        if (z && z2) {
            cVar.f2072h.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        if (!z && ((observableArrayList = cVar.g) == null || !observableArrayList.isEmpty())) {
            int size = observableArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                T t = observableArrayList.get(i4);
                i4++;
                if ((t instanceof hr7) && (i3 = i3 + 1) < 0) {
                    cd1.m();
                    throw null;
                }
            }
        }
        cVar.h("api/ms/hall/bookShelfPageV4", new lf0(z, cVar, 23), new SeriesSecondViewModel$getSeriesData$2(cVar, z, i3, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean j(String str) {
        SeriesCombineInfo seriesCombineInfo;
        if (str == null) {
            str = "";
        }
        String string = StringsKt.x0(str).toString();
        if (string.length() == 0) {
            return false;
        }
        ObservableArrayList observableArrayList = this.g;
        if (observableArrayList != null && observableArrayList.isEmpty()) {
            return false;
        }
        int size = observableArrayList.size();
        int i2 = 0;
        while (i2 < size) {
            T t = observableArrayList.get(i2);
            i2++;
            String id = null;
            hr7 hr7Var = t instanceof hr7 ? (hr7) t : null;
            if (hr7Var != null && (seriesCombineInfo = hr7Var.f2952h) != null) {
                id = seriesCombineInfo.getId();
            }
            if (id == null) {
                id = "";
            }
            if (Intrinsics.b(StringsKt.x0(id).toString(), string)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    public final void l(String str, hr7 hr7Var) {
        int iIntValue;
        Integer intOrNull;
        hr7Var.getClass();
        SeriesCombineInfo seriesCombineInfo = hr7Var.f2952h;
        String id = seriesCombineInfo.getId();
        if (id == null) {
            id = "";
        }
        String string = StringsKt.x0(id).toString();
        if (string.length() == 0) {
            return;
        }
        if (!str.equals("show") || this.t.add(string)) {
            String str2 = hr7Var.a;
            Integer num = hr7Var.d;
            int iIntValue2 = num != null ? num.intValue() : this.j;
            String str3 = hr7Var.f;
            int iIntValue3 = (str3 == null || (intOrNull = StringsKt.toIntOrNull(str3)) == null) ? this.m : intOrNull.intValue();
            Integer num2 = hr7Var.e;
            if (num2 == null) {
                iIntValue = this.k;
            } else {
                if (num2.intValue() <= 0) {
                    num2 = null;
                }
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = this.k;
                }
            }
            ql4.K(str, 0, iIntValue2, iIntValue3, iIntValue, str2, string, seriesCombineInfo.getAuditStatus(), null, 528, null);
        }
    }
}
