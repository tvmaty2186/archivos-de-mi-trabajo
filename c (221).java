package com.newleaf.app.android.victor.profile.preference;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.cp3;
import defpackage.i58;
import defpackage.mr6;
import defpackage.r58;
import defpackage.t58;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c extends com.newleaf.app.android.victor.base.mvvm.a {
    public final ObservableArrayList g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2278h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2279i = new mr6();
    public final mr6 j = new mr6();
    public final mr6 k = new mr6();
    public final cp3 l = new cp3(1);
    public boolean m;
    public boolean n;

    public static final ArrayList j(c cVar, PreferenceDetailInfo preferenceDetailInfo) {
        cVar.getClass();
        ArrayList arrayListG = a.g(preferenceDetailInfo.getTasteProfile(), true);
        if (arrayListG == null || !(!arrayListG.isEmpty())) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String title = preferenceDetailInfo.getTitle();
        if (title == null) {
            title = "";
        }
        String desc = preferenceDetailInfo.getDesc();
        arrayList.add(0, new i58(title, desc != null ? desc : ""));
        arrayList.addAll(arrayListG);
        return arrayList;
    }

    public final void k() {
        this.g.clear();
        this.f2278h.setValue(UIStatus.STATE_SHOW_LOADING);
        Boolean bool = Boolean.FALSE;
        this.j.setValue(bool);
        this.k.setValue(bool);
        h("/api/ms/contentPreference/card", new t58(this, 0), new PreferencesViewModel$getPreferenceData$2(this, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l() {
        boolean z = false;
        ObservableArrayList observableArrayList = this.g;
        if (observableArrayList == null || !observableArrayList.isEmpty()) {
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                T t = observableArrayList.get(i2);
                i2++;
                if ((t instanceof r58) && ((r58) t).c.isSelected()) {
                    z = true;
                    break;
                }
            }
        }
        this.k.setValue(Boolean.valueOf(z));
    }

    public final void m() {
        this.j.setValue(Boolean.valueOf(a.c(this.g)));
    }
}
