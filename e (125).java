package com.newleaf.app.android.victor.library.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import defpackage.cd1;
import defpackage.e05;
import defpackage.ed9;
import defpackage.hya;
import defpackage.ki1;
import defpackage.mr6;
import defpackage.t37;
import defpackage.u37;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends com.newleaf.app.android.victor.base.mvvm.a {
    public boolean A;
    public boolean B;
    public long C;
    public long D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public final int I;
    public String J;
    public int K;
    public boolean L;
    public boolean M;
    public int N;
    public ed9 O;
    public int P;
    public final HashSet Q;
    public final mr6 R;
    public final mr6 g = new mr6(UIStatus.STATE_HIDE_LOADING);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2124h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2125i = new mr6();
    public final mr6 j;
    public final mr6 k;
    public final mr6 l;
    public final mr6 m;
    public final mr6 n;
    public final mr6 o;
    public final mr6 p;
    public final mr6 q;
    public final mr6 r;
    public final mr6 s;
    public final ObservableArrayList t;
    public final ObservableArrayList u;
    public final ObservableArrayList v;
    public final ObservableArrayList w;
    public int x;
    public int y;
    public boolean z;

    public e() {
        Boolean bool = Boolean.FALSE;
        this.j = new mr6(bool);
        this.k = new mr6(Boolean.TRUE);
        this.l = new mr6(bool);
        this.m = new mr6();
        this.n = new mr6(bool);
        this.o = new mr6(bool);
        this.p = new mr6();
        this.q = new mr6();
        this.r = new mr6();
        this.s = new mr6();
        this.t = new ObservableArrayList();
        this.u = new ObservableArrayList();
        this.v = new ObservableArrayList();
        this.w = new ObservableArrayList();
        this.I = 24;
        this.J = "";
        this.K = 1;
        this.Q = new HashSet();
        this.R = new mr6();
    }

    public static void m(e eVar, LibraryBookBean libraryBookBean) {
        eVar.getClass();
        libraryBookBean.getClass();
        if (libraryBookBean.getStartPlayPosition() != null) {
            return;
        }
        String book_id = libraryBookBean.getBook_id();
        if (book_id.length() == 0) {
            return;
        }
        String strValueOf = String.valueOf(System.identityHashCode(libraryBookBean));
        if (eVar.Q.add(strValueOf)) {
            ki1.C(hya.L(eVar), null, null, new NewMyListViewModel$fillHistoryStartPlayPositionByItem$4(libraryBookBean, eVar, strValueOf, null, book_id, null), 3);
        }
    }

    public static boolean r(List list, List list2) {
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

    public final CollectBookEntity j(LibraryBookBean libraryBookBean) {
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

    public final void k() {
        this.f2125i.setValue(1);
        h("api/video/book/delBookCollect", new u37(this, 1), new NewMyListViewModel$deleteItem$2(this, null));
    }

    public final void l(Set set) {
        set.getClass();
        if (set.isEmpty()) {
            return;
        }
        Set setT0 = CollectionsKt.t0(set);
        String strU = CollectionsKt.U(setT0, ",", null, null, null, 62);
        boolean z = this.A;
        this.f2125i.setValue(1);
        h("api/ms/playlist/uncollect", new u37(this, 0), new NewMyListViewModel$deleteWatchListItems$2(z, strU, this, setT0, null));
    }

    public final void n(boolean z) {
        boolean z2 = z || this.M || this.L;
        if (z2) {
            this.N++;
            this.K = 1;
            this.L = false;
            this.M = false;
            Boolean bool = Boolean.FALSE;
            this.l.setValue(bool);
            this.n.setValue(bool);
            this.o.setValue(bool);
            this.y = 0;
            this.A = false;
            this.w.clear();
        }
        p();
        o(true);
        if (z2) {
            q(true);
        }
    }

    public final void o(boolean z) {
        if (this.G) {
            return;
        }
        this.G = true;
        long j = this.C;
        ki1.C(hya.L(this), null, null, new NewMyListViewModel$getNetData$1(this, z, xxa.a.A(), j, null), 3);
    }

    public final void p() {
        h("api/ms/mylist/tabs", null, new NewMyListViewModel$getNewMyListTabs$1(this, null));
    }

    public final void q(boolean z) {
        if (this.L || !(z || Intrinsics.b(this.l.getValue(), Boolean.TRUE))) {
            this.m.setValue(Boolean.valueOf(z));
            return;
        }
        this.L = true;
        if (z) {
            this.o.setValue(Boolean.FALSE);
        }
        int i2 = z ? 1 : this.K;
        int i3 = this.N;
        h("api/ms/playlists", new t37(i3, this, z), new NewMyListViewModel$getWatchListData$2(i2, this, i3, z, null));
    }
}
