package com.newleaf.app.android.victor.upload;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.util.SBUtil;
import defpackage.fy8;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qc4;
import defpackage.xz8;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(ContinuationImpl continuationImpl) {
        UploadManager$Companion$requestLogStsInfo$1 uploadManager$Companion$requestLogStsInfo$1;
        if (continuationImpl instanceof UploadManager$Companion$requestLogStsInfo$1) {
            uploadManager$Companion$requestLogStsInfo$1 = (UploadManager$Companion$requestLogStsInfo$1) continuationImpl;
            int i2 = uploadManager$Companion$requestLogStsInfo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uploadManager$Companion$requestLogStsInfo$1.label = i2 - Integer.MIN_VALUE;
            } else {
                uploadManager$Companion$requestLogStsInfo$1 = new UploadManager$Companion$requestLogStsInfo$1(this, continuationImpl);
            }
        } else {
            uploadManager$Companion$requestLogStsInfo$1 = new UploadManager$Companion$requestLogStsInfo$1(this, continuationImpl);
        }
        Object objA1 = uploadManager$Companion$requestLogStsInfo$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = uploadManager$Companion$requestLogStsInfo$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(objA1);
                n3b n3bVar = (n3b) fy8.j.e().create(n3b.class);
                uploadManager$Companion$requestLogStsInfo$1.label = 1;
                objA1 = n3bVar.A1(uploadManager$Companion$requestLogStsInfo$1);
                if (objA1 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(objA1);
            }
            BaseResp baseResp = (BaseResp) objA1;
            if (baseResp.isResponceOk()) {
                String strZ = xz8.z(SBUtil.PRIVATE_KEY_VERSION, ((StsBean) baseResp.data).getSts());
                if (!StringsKt.V(strZ)) {
                    return (StsInfoBean) qc4.a.fromJson(strZ, StsInfoBean.class);
                }
            }
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            jl5.t("/api/video/ali/getUploadLogStsToken failed: ", e2.getMessage(), "UploadManager");
            return null;
        }
    }
}
