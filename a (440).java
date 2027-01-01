package com.newleaf.app.android.victor.profile.wallet.bill.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.BillRecordInfo;
import defpackage.cd1;
import defpackage.lf0;
import defpackage.mq5;
import defpackage.mr6;
import defpackage.yz0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public final String g = "BillRecordViewModel";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f2310h = new ObservableArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f2311i = new ObservableArrayList();
    public final mr6 j = new mr6();
    public final mr6 k = new mr6();
    public final mr6 l = new mr6();
    public int m = 1;
    public final int n = 24;

    public final void j(boolean z, boolean z2) {
        if (z) {
            this.m = 1;
            this.j.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        h("api/comm/profile/coinsHistory", new lf0(this, z, 1), new BillRecordViewModel$getRecordList$2(this, z2, z, null));
    }

    public final LinkedHashMap l(List list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        BillRecordInfo billRecordInfo = (BillRecordInfo) it.next();
                        String strI0 = mq5.i0(billRecordInfo.getOptime() * 1000, "MMM yyyy");
                        strI0.getClass();
                        billRecordInfo.setFormatTime(strI0);
                        if (linkedHashMap.containsKey(strI0)) {
                            List list2 = (List) linkedHashMap.get(strI0);
                            if (list2 != null) {
                                list2.add(billRecordInfo);
                            }
                        } else {
                            linkedHashMap.put(strI0, cd1.e(billRecordInfo));
                        }
                    }
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    while (it2.hasNext()) {
                        List list3 = (List) ((Map.Entry) it2.next()).getValue();
                        if (list3.size() > 1) {
                            BillRecordInfo billRecordInfo2 = (BillRecordInfo) CollectionsKt.W(list3);
                            if (billRecordInfo2 != null) {
                                billRecordInfo2.setLastItem(true);
                            }
                        } else {
                            BillRecordInfo billRecordInfo3 = (BillRecordInfo) CollectionsKt.R(0, list3);
                            if (billRecordInfo3 != null) {
                                billRecordInfo3.setOnlyItem(true);
                            }
                        }
                    }
                    return linkedHashMap;
                }
            } catch (Exception e) {
                yz0.n(e, "recordGroup error=", this.g);
            }
        }
        return null;
    }
}
