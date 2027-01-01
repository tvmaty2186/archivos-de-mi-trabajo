package com.newleaf.app.android.victor.player.ad;

import com.cms.ad.sdk.api.CmsAdSdk;
import com.crazymaple.reelshort.common.bean.DramaPackageIdsEntity;
import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.if8;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qp;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final b a = new b();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        DramaPackageRepository$requestAndCacheIfNeeded$1 dramaPackageRepository$requestAndCacheIfNeeded$1;
        DramaPackageIdsEntity dramaPackageIdsEntity;
        if (continuationImpl instanceof DramaPackageRepository$requestAndCacheIfNeeded$1) {
            dramaPackageRepository$requestAndCacheIfNeeded$1 = (DramaPackageRepository$requestAndCacheIfNeeded$1) continuationImpl;
            int i2 = dramaPackageRepository$requestAndCacheIfNeeded$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dramaPackageRepository$requestAndCacheIfNeeded$1.label = i2 - Integer.MIN_VALUE;
            } else {
                dramaPackageRepository$requestAndCacheIfNeeded$1 = new DramaPackageRepository$requestAndCacheIfNeeded$1(this, continuationImpl);
            }
        } else {
            dramaPackageRepository$requestAndCacheIfNeeded$1 = new DramaPackageRepository$requestAndCacheIfNeeded$1(this, continuationImpl);
        }
        Object objA = dramaPackageRepository$requestAndCacheIfNeeded$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = dramaPackageRepository$requestAndCacheIfNeeded$1.label;
        List<Long> package_ids = null;
        if (i3 == 0) {
            kotlin.b.b(objA);
            if (StringsKt.V(str)) {
                return Unit.a;
            }
            if (CmsAdSdk.INSTANCE.hasBookPackageInfo(str)) {
                return Unit.a;
            }
            if8 if8VarA = qp.a();
            dramaPackageRepository$requestAndCacheIfNeeded$1.L$0 = str;
            dramaPackageRepository$requestAndCacheIfNeeded$1.label = 1;
            objA = if8VarA.a(str, dramaPackageRepository$requestAndCacheIfNeeded$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) dramaPackageRepository$requestAndCacheIfNeeded$1.L$0;
            kotlin.b.b(objA);
        }
        BaseResp baseResp = (BaseResp) objA;
        if (baseResp != null && (dramaPackageIdsEntity = (DramaPackageIdsEntity) baseResp.data) != null) {
            package_ids = dramaPackageIdsEntity.getPackage_ids();
        }
        if (package_ids == null) {
            package_ids = EmptyList.INSTANCE;
        }
        if (baseResp != null && baseResp.isResponceOk() && !package_ids.isEmpty()) {
            CmsAdSdk.INSTANCE.updateBookPackageInfo(str, package_ids);
        }
        return Unit.a;
    }
}
