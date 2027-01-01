package com.newleaf.app.android.victor.manager;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.PayPromotionInfo;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import defpackage.b46;
import defpackage.ex0;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qc4;
import defpackage.yg4;
import defpackage.yx9;
import kotlin.Lazy;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j {
    public StoreSkuInfo a;
    public boolean b;

    /* JADX WARN: Code duplicated, block: B:44:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(j jVar, int i2, ContinuationImpl continuationImpl) {
        StoreCacheDataManage$getNetData$1 storeCacheDataManage$getNetData$1;
        StoreSkuInfo storeSkuInfo;
        StoreSkuInfo storeSkuInfo2;
        jVar.getClass();
        if (continuationImpl instanceof StoreCacheDataManage$getNetData$1) {
            storeCacheDataManage$getNetData$1 = (StoreCacheDataManage$getNetData$1) continuationImpl;
            int i3 = storeCacheDataManage$getNetData$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                storeCacheDataManage$getNetData$1.label = i3 - Integer.MIN_VALUE;
            } else {
                storeCacheDataManage$getNetData$1 = new StoreCacheDataManage$getNetData$1(jVar, continuationImpl);
            }
        } else {
            storeCacheDataManage$getNetData$1 = new StoreCacheDataManage$getNetData$1(jVar, continuationImpl);
        }
        Object objF = storeCacheDataManage$getNetData$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = storeCacheDataManage$getNetData$1.label;
        try {
            if (i4 == 0) {
                kotlin.b.b(objF);
                gi1 gi1Var = (gi1) ji1.n(gi1.class);
                storeCacheDataManage$getNetData$1.I$0 = i2;
                storeCacheDataManage$getNetData$1.label = 1;
                objF = gi1Var.F(0, i2, storeCacheDataManage$getNetData$1);
                if (objF == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i4 == 1) {
                i2 = storeCacheDataManage$getNetData$1.I$0;
                kotlin.b.b(objF);
            } else {
                if (i4 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                storeSkuInfo = (StoreSkuInfo) storeCacheDataManage$getNetData$1.L$1;
                kotlin.b.b(objF);
            }
            if (storeSkuInfo != null) {
                return storeSkuInfo;
            }
            return null;
            BaseResp baseResp = (BaseResp) objF;
            if (baseResp != null) {
                if (baseResp.isResponceOk() && (storeSkuInfo2 = (StoreSkuInfo) baseResp.data) != null) {
                    if (!jVar.b) {
                        lt8.a.W0(storeSkuInfo2.getVip_shelf_id(), storeSkuInfo2.getIap_shelf_id());
                        jVar.b = true;
                    }
                    ex0.j(ex0.d, qc4.a.toJson(storeSkuInfo2));
                    k kVar = k.k;
                    PayPromotionInfo third_pay_promo = storeSkuInfo2.getThird_pay_promo();
                    UserSysConfigInfo userSysConfigInfoT = kVar.t();
                    if (userSysConfigInfoT != null) {
                        userSysConfigInfoT.setThird_pay_promo(third_pay_promo);
                    }
                    com.newleaf.app.android.victor.paylib.a.l.f2156i = storeSkuInfo2.is_third_pay_blocked();
                    pa2 pa2Var = ow2.a;
                    yg4 yg4Var = b46.a;
                    StoreCacheDataManage$getNetData$lambda$0$0$$inlined$runOnMain$1 storeCacheDataManage$getNetData$lambda$0$0$$inlined$runOnMain$1 = new StoreCacheDataManage$getNetData$lambda$0$0$$inlined$runOnMain$1(null, baseResp);
                    storeCacheDataManage$getNetData$1.L$0 = SpillingKt.nullOutSpilledVariable(baseResp);
                    storeCacheDataManage$getNetData$1.L$1 = storeSkuInfo2;
                    storeCacheDataManage$getNetData$1.L$2 = SpillingKt.nullOutSpilledVariable(storeSkuInfo2);
                    storeCacheDataManage$getNetData$1.L$3 = SpillingKt.nullOutSpilledVariable(storeCacheDataManage$getNetData$1);
                    storeCacheDataManage$getNetData$1.I$0 = i2;
                    storeCacheDataManage$getNetData$1.I$1 = 0;
                    storeCacheDataManage$getNetData$1.I$2 = 0;
                    storeCacheDataManage$getNetData$1.I$3 = 0;
                    storeCacheDataManage$getNetData$1.label = 2;
                    if (ki1.S(yg4Var, storeCacheDataManage$getNetData$lambda$0$0$$inlined$runOnMain$1, storeCacheDataManage$getNetData$1) != coroutine_suspended) {
                        storeSkuInfo = storeSkuInfo2;
                    }
                    return coroutine_suspended;
                }
                storeSkuInfo = null;
                if (storeSkuInfo != null) {
                    return storeSkuInfo;
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void b(int i2, yx9 yx9Var) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/store/getStoreListV4", new StoreCacheDataManage$getStoreSkuInfoDynamic$1(yx9Var, null), new StoreCacheDataManage$getStoreSkuInfoDynamic$2(this, i2, yx9Var, null));
    }

    public final void d() {
        this.b = false;
    }
}
