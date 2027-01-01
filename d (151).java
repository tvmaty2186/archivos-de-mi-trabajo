package com.newleaf.app.android.victor.library.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import defpackage.cd1;
import defpackage.e05;
import defpackage.hya;
import defpackage.ki1;
import defpackage.ks6;
import defpackage.mr6;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d extends com.newleaf.app.android.victor.base.mvvm.a {
    public boolean q;
    public boolean r;
    public boolean s;
    public int v;
    public final mr6 g = new mr6(UIStatus.STATE_HIDE_LOADING);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2122h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2123i = new mr6();
    public final mr6 j = new mr6(Boolean.FALSE);
    public final mr6 k = new mr6(Boolean.TRUE);
    public final mr6 l = new mr6();
    public final mr6 m = new mr6();
    public final ObservableArrayList n = new ObservableArrayList();
    public final ObservableArrayList o = new ObservableArrayList();
    public final ObservableArrayList p = new ObservableArrayList();
    public final int t = 24;
    public String u = "";
    public final HashSet w = new HashSet();
    public final mr6 x = new mr6();

    public static void m(d dVar, LibraryBookBean libraryBookBean) {
        dVar.getClass();
        libraryBookBean.getClass();
        String book_id = libraryBookBean.getBook_id();
        if (book_id.length() != 0 && libraryBookBean.getStartPlayPosition() == null) {
            String strValueOf = String.valueOf(System.identityHashCode(libraryBookBean));
            if (dVar.w.add(strValueOf)) {
                ki1.C(hya.L(dVar), null, null, new MyListViewModel$fillHistoryStartPlayPositionByItem$4(libraryBookBean, dVar, strValueOf, null, book_id, null), 3);
            }
        }
    }

    public static boolean o(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        Iterable iterableG = cd1.g(list);
        if ((iterableG instanceof Collection) && ((Collection) iterableG).isEmpty()) {
            return true;
        }
        e05 it = iterableG.iterator();
        while (it.c) {
            int iNextInt = it.nextInt();
            if (!Intrinsics.b(list.get(iNextInt), list2.get(iNextInt))) {
                return false;
            }
        }
        return true;
    }

    public final void j(String str) {
        if (str == null) {
            return;
        }
        h(null, null, new MyListViewModel$bookOfflineDeal$1(str, this, null));
    }

    public final CollectBookEntity k(LibraryBookBean libraryBookBean) {
        libraryBookBean.getClass();
        CollectBookEntity collectBookEntity = new CollectBookEntity();
        collectBookEntity.setKey(CollectRepository.INSTANCE.getInstance().getKey(libraryBookBean.getBook_id()));
        collectBookEntity.setBookId(libraryBookBean.getBook_id());
        collectBookEntity.setBookType(libraryBookBean.getBook_type());
        collectBookEntity.setTBookId(libraryBookBean.getT_book_id());
        collectBookEntity.setUserId(String.valueOf(xxa.a.z()));
        collectBookEntity.setBookTitle(libraryBookBean.getBook_title());
        collectBookEntity.setBookPic(libraryBookBean.getBook_pic());
        collectBookEntity.setReadProgress(libraryBookBean.getRead_progress());
        collectBookEntity.setLastRead(System.currentTimeMillis() / 1000);
        collectBookEntity.setIsSyncNetwork(false);
        collectBookEntity.setIsCollect(libraryBookBean.isCollect());
        return collectBookEntity;
    }

    public final void l() {
        this.f2123i.setValue(1);
        h("api/video/book/delBookCollect", new ks6(this, 3), new MyListViewModel$deleteItem$2(this, null));
    }

    public final void n(boolean z) {
        if (this.r) {
            return;
        }
        this.r = true;
        ki1.C(hya.L(this), null, null, new MyListViewModel$getNetData$1(this, z, xxa.a.A(), null), 3);
    }
}
