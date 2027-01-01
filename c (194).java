package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.bf7;
import defpackage.cd1;
import defpackage.hya;
import defpackage.ki1;
import defpackage.pf0;
import defpackage.rf0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements bf7 {
    public final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bf7
    public final void a(int i2, int i3, String str) {
        str.getClass();
        d dVar = this.a;
        ObservableArrayList observableArrayList = dVar.k;
        int size = observableArrayList.size();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i6 < size) {
            T t = observableArrayList.get(i6);
            i6++;
            int i7 = i5 + 1;
            if (i5 < 0) {
                cd1.n();
                throw null;
            }
            rf0 rf0Var = (rf0) t;
            if (rf0Var instanceof pf0) {
                HallBookBean hallBookBean = ((pf0) rf0Var).a;
                if (Intrinsics.b(hallBookBean.getBook_id(), str)) {
                    hallBookBean.setSet_remind((1 == i2 || 2 == i2 || 3 == i2 || 4 == i2) ? 0 : 1);
                    if (i2 == 2) {
                        i4 = 1;
                    } else if (i2 == 3) {
                        i4 = 2;
                    } else if (i2 == 4) {
                        i4 = 3;
                    } else if (i2 == 6) {
                        i4 = 2;
                    } else if (i2 == 7) {
                        i4 = 3;
                    } else if (i2 == 8) {
                        i4 = 1;
                    }
                    hallBookBean.setGet_coupon_status(i4);
                    hallBookBean.setLeftDays(i3);
                    ki1.C(hya.L(dVar), null, null, new ForYouNewBookViewModel$remindStatusListener$1$onStatus$1$1$1(rf0Var, dVar, i5, null), 3);
                    return;
                }
            }
            i5 = i7;
        }
    }
}
