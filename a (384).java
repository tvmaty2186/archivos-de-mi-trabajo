package com.newleaf.app.android.victor.library.viewmodel;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import defpackage.lf0;
import defpackage.mr6;
import defpackage.nd4;
import defpackage.xxa;
import defpackage.yt9;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public final ObservableArrayList g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2117i;
    public final mr6 j;
    public final mr6 k;
    public final mr6 l;
    public final mr6 m;
    public int n;
    public boolean o;
    public String p;
    public final int q;
    public yt9 r;
    public final int s;

    public a() {
        Boolean bool = Boolean.FALSE;
        this.f2116h = new mr6(bool);
        this.f2117i = new ArrayList();
        this.j = new mr6(Boolean.TRUE);
        this.k = new mr6(bool);
        this.l = new mr6(bool);
        this.m = new mr6();
        this.p = "";
        this.q = 24;
        this.s = 20002;
    }

    public static void m(a aVar, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        boolean z2 = (i2 & 2) == 0;
        if (z) {
            aVar.p = "";
            aVar.o = false;
        }
        yt9 yt9Var = aVar.r;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        aVar.r = aVar.h("api/video/book/myHistory", new lf0(z, aVar, 8), new HistoryNewViewModel$getData$2(aVar, z, z2, null));
    }

    public final void j(String str) {
        if (str == null) {
            return;
        }
        h(null, null, new HistoryNewViewModel$bookOfflineDeal$1(str, this, null));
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
        this.m.setValue(1);
        h("api/video/book/deleteHistory", new nd4(this, 2), new HistoryNewViewModel$deleteHistory$2(this, null));
    }

    public final void n(Function0 function0) {
        h(null, null, new HistoryNewViewModel$resetSelectDeleteItem$1(this, function0, null));
    }
}
