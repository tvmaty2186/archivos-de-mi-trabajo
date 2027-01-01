package com.moloco.sdk.internal.services.init;

import android.net.Uri;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.k5;
import com.moloco.sdk.l5;
import com.moloco.sdk.o5;
import com.moloco.sdk.p5;
import com.moloco.sdk.q5;
import com.moloco.sdk.r5;
import com.moloco.sdk.u5;
import com.moloco.sdk.v5;
import defpackage.l2c;
import io.ktor.http.ContentType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m implements k {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c a;

    public m(com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.a aVar) {
        aVar.getClass();
        this.a = aVar;
    }

    public static byte[] b(i iVar, long j) {
        MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes;
        u5 u5VarE = v5.e();
        k5 k5VarD = r5.d();
        if (iVar instanceof g) {
            l5 l5VarC = o5.c();
            switch (l.a[((g) iVar).a.ordinal()]) {
                case 1:
                    metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes = MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.UNKNOWN;
                    break;
                case 2:
                    metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes = MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.HTTP_REQUEST_TIMEOUT;
                    break;
                case 3:
                    metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes = MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.HTTP_UKNOWN_HOST;
                    break;
                case 4:
                    metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes = MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.HTTP_SOCKET;
                    break;
                case 5:
                    metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes = MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.HTTP_SSL_ERROR;
                    break;
                case 6:
                    metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes = MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.ANDROID_WORK_MANAGER_ISSUE;
                    break;
                default:
                    l2c.g();
                    return null;
            }
            l5VarC.a(metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes);
            k5VarD.a((o5) l5VarC.build());
        } else {
            if (!(iVar instanceof h)) {
                l2c.g();
                return null;
            }
            p5 p5VarC = q5.c();
            p5VarC.a(((h) iVar).a);
            k5VarD.b((q5) p5VarC.build());
        }
        u5VarE.a((r5) k5VarD.build());
        u5VarE.b(j);
        byte[] byteArray = ((v5) u5VarE.build()).toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    public final Unit a(i iVar, long j) {
        try {
            if (iVar instanceof g) {
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InitTrackingApi", "Reporting InitTracking client failure: " + ((g) iVar).a, false, 4, null);
            } else {
                if (!(iVar instanceof h)) {
                    throw new NoWhenBranchMatchedException();
                }
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InitTrackingApi", "Reporting InitTracking server failure: " + ((h) iVar).a, false, 4, null);
            }
            Uri uriBuild = Uri.parse(BuildConfig.MOLOCO_ENDPOINT_INIT_TRACKING).buildUpon().build();
            byte[] bArrB = b(iVar, j);
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c cVar = this.a;
            String string = uriBuild.toString();
            string.getClass();
            ContentType.Application.a.getClass();
            cVar.a(string, bArrB, ContentType.Application.d, null);
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitTrackingApi", "Failed to send notifyFailure post request", e, false, 8, null);
        }
        return Unit.a;
    }
}
