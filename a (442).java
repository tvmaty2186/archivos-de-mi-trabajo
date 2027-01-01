package com.newleaf.app.android.victor.profile.ugcPlayList;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import defpackage.cp3;
import defpackage.dd1;
import defpackage.mr6;
import defpackage.nqa;
import defpackage.s8a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public ArrayList A;
    public int g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2295i;
    public String j;
    public String r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2294h = "";
    public boolean k = true;
    public final ObservableArrayList l = new ObservableArrayList();
    public String m = "";
    public String n = "";
    public final mr6 o = new mr6(0);
    public final mr6 p = new mr6();
    public final cp3 q = new cp3(1);
    public String x = "";
    public String y = "";
    public List z = EmptyList.INSTANCE;

    public final void j() {
        if (this.v) {
            return;
        }
        h("api/ms/playlist/precheck", null, new UgcPlaylistPublishViewModel$fetchPrecheck$1(this, null));
    }

    public final void k(String str) {
        str.getClass();
        this.g = 1;
        this.f2294h = str;
        this.p.setValue(1);
        h("api/ms/playlist/detail", new nqa(this, 0), new UgcPlaylistPublishViewModel$initForEdit$2(str, this, null));
    }

    public final boolean l() {
        return (this.f2295i == 3 && Intrinsics.b(this.m, this.x) && Intrinsics.b(this.n, this.y)) ? false : true;
    }

    public final boolean m() {
        boolean z = false;
        if (!StringsKt.V(this.m) && !this.l.isEmpty() && !StringsKt.M(this.n, "\n\n\n", false)) {
            z = true;
            if (this.g == 1) {
                return l();
            }
        }
        return z;
    }

    public final void n() {
        mr6 mr6Var = this.o;
        Integer num = (Integer) mr6Var.getValue();
        mr6Var.setValue(Integer.valueOf((num != null ? num.intValue() : 0) + 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int o(String str) {
        str.getClass();
        ObservableArrayList observableArrayList = this.l;
        int size = observableArrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            T t = observableArrayList.get(i3);
            i3++;
            if (Intrinsics.b(((UgcDraftBook) t).getBookId(), str)) {
                return i2 + 1;
            }
            i2++;
        }
        i2 = -1;
        return i2 + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p() {
        if (this.s) {
            return;
        }
        this.s = true;
        boolean z = false;
        if (this.g == 1 && Intrinsics.b(this.m, this.x) && Intrinsics.b(this.n, this.y)) {
            ObservableArrayList observableArrayList = this.l;
            ArrayList arrayList = new ArrayList(dd1.o(observableArrayList, 10));
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                T t = observableArrayList.get(i2);
                i2++;
                arrayList.add(((UgcDraftBook) t).getBookId());
            }
            if (CollectionsKt.t0(arrayList).containsAll(this.z)) {
                z = true;
            }
        }
        this.t = z;
        h(this.g == 1 ? "api/ms/playlist/update" : "api/ms/playlist/create", new nqa(this, 1), new UgcPlaylistPublishViewModel$submit$3(this, CollectionsKt.U(this.l, ",", null, null, new s8a(22), 30), null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean q(UgcDraftBook ugcDraftBook) {
        ugcDraftBook.getClass();
        ObservableArrayList observableArrayList = this.l;
        int size = observableArrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = -1;
                break;
            }
            T t = observableArrayList.get(i3);
            i3++;
            if (Intrinsics.b(((UgcDraftBook) t).getBookId(), ugcDraftBook.getBookId())) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            observableArrayList.remove(i2);
            n();
            return true;
        }
        if (observableArrayList.size() >= 12) {
            return false;
        }
        observableArrayList.add(ugcDraftBook);
        n();
        return true;
    }
}
