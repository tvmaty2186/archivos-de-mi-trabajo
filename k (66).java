package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.BannerDetail;
import com.newleaf.app.android.victor.player.bean.BookDetailRelatedBooks;
import com.newleaf.app.android.victor.player.bean.BookDetailSeries;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import defpackage.cd1;
import defpackage.g08;
import defpackage.h08;
import defpackage.lf0;
import defpackage.mr6;
import defpackage.r97;
import defpackage.sp4;
import defpackage.x08;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k extends com.newleaf.app.android.victor.base.mvvm.a {
    public sp4 l;
    public boolean v;
    public boolean w;
    public String g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2036h = "story_detail";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2037i = "";
    public final mr6 j = new mr6(UIStatus.STATE_HIDE_LOADING);
    public final mr6 k = new mr6(Boolean.FALSE);
    public final ObservableArrayList m = new ObservableArrayList();
    public final Lazy n = kotlin.a.b(new r97(27));
    public final int o = 50004;
    public final int p = 1;
    public final int q = 3;
    public final int r = -1;
    public String s = "";
    public String t = "";
    public String u = "";

    public static final void j(k kVar, ArrayList arrayList, BookDetailSeries bookDetailSeries, List list) {
        String string;
        List<BookDetailSeriesItem> list2;
        BannerDetail activity;
        kVar.getClass();
        if (bookDetailSeries != null && (activity = bookDetailSeries.getActivity()) != null) {
            arrayList.add(activity);
        }
        if (bookDetailSeries != null && (list2 = bookDetailSeries.getList()) != null) {
            if (list2.isEmpty()) {
                list2 = null;
            }
            if (list2 != null) {
                ObservableArrayList observableArrayList = new ObservableArrayList();
                observableArrayList.addAll(list2);
                arrayList.add(new x08(observableArrayList, bookDetailSeries.getCount(), bookDetailSeries.getName()));
            }
        }
        if (list != null) {
            List list3 = list;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        list = null;
                        break;
                    }
                    List<BookDetailSeriesItem> list4 = ((BookDetailRelatedBooks) it.next()).getList();
                    if (list4 != null && !list4.isEmpty()) {
                        break;
                    }
                }
            } else {
                list = null;
                break;
            }
            if (list == null) {
                return;
            }
            int i2 = 0;
            for (BookDetailRelatedBooks bookDetailRelatedBooks : list) {
                List<BookDetailSeriesItem> list5 = bookDetailRelatedBooks.getList();
                if (list5 != null) {
                    if (list5.isEmpty()) {
                        list5 = null;
                    }
                    if (list5 != null) {
                        String name = bookDetailRelatedBooks.getName();
                        if (name != null && (string = StringsKt.x0(name).toString()) != null) {
                            if (string.length() <= 0) {
                                string = null;
                            }
                            if (string != null) {
                                arrayList.add(new h08(string));
                            }
                        }
                        int i3 = 0;
                        for (Object obj : list5) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                cd1.n();
                                throw null;
                            }
                            arrayList.add(new g08((BookDetailSeriesItem) obj, i2, i3 == 0 ? 16 : 8));
                            i2++;
                            i3 = i4;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    public final void k(boolean z) {
        if (z) {
            this.k.postValue(Boolean.FALSE);
            this.j.postValue(UIStatus.STATE_SHOW_LOADING);
        }
        if (this.v) {
            return;
        }
        this.v = true;
        h("api/video/book/getBookDetailV2", new lf0(z, this, 15), new PlayingDetailViewModel$getData$2(this, z, null));
    }

    public final String l() {
        String str = this.g;
        if (Intrinsics.b(str, "for_you")) {
            return "main_play_scene";
        }
        Intrinsics.b(str, "player");
        return "chap_play_scene";
    }
}
