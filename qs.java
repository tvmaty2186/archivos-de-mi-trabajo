package defpackage;

import com.crazymaple.eventtracking.ApmBatchReportData;
import com.crazymaple.eventtracking.ApmSingleReportData;
import com.crazymaple.eventtracking.ApmUploadResponse;
import com.crazymaple.eventtracking.apm.EventResult;
import com.crazymaple.eventtracking.apm.IngestStatus;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class qs {
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cb  */
    public static List a(ApmUploadResponse apmUploadResponse) {
        boolean z;
        List<ApmSingleReportData> listJ;
        IngestStatus ingestStatusForNumber;
        Object objH;
        Integer code;
        int i2 = 0;
        if (apmUploadResponse.isSuccessful()) {
            Integer httpCode = apmUploadResponse.getHttpCode();
            int iIntValue = httpCode != null ? httpCode.intValue() : 0;
            if (200 > iIntValue || iIntValue >= 300 || (code = apmUploadResponse.getCode()) == null || code.intValue() != 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        Integer httpCode2 = apmUploadResponse.getHttpCode();
        boolean z2 = httpCode2 != null && httpCode2.intValue() == 400 && apmUploadResponse.getCause() == null;
        if (!z && !z2) {
            return EmptyList.INSTANCE;
        }
        int i3 = ps.$EnumSwitchMapping$0[apmUploadResponse.getType().ordinal()];
        if (i3 == 1) {
            listJ = cd1.j(apmUploadResponse.getSingleData());
        } else {
            if (i3 != 2) {
                l2c.g();
                return null;
            }
            ApmBatchReportData batchData = apmUploadResponse.getBatchData();
            listJ = batchData != null ? batchData.getResults() : null;
            if (listJ == null) {
                listJ = EmptyList.INSTANCE;
            }
        }
        List<ApmSingleReportData> list = listJ;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        for (ApmSingleReportData apmSingleReportData : list) {
            String status = apmSingleReportData.getStatus();
            if (status == null) {
                ingestStatusForNumber = IngestStatus.INGEST_STATUS_UNSPECIFIED;
            } else {
                Integer intOrNull = StringsKt.toIntOrNull(status);
                if (intOrNull == null || (ingestStatusForNumber = IngestStatus.forNumber(intOrNull.intValue())) == null) {
                    try {
                        px8 px8Var = Result.Companion;
                        objH = Result.m806constructorimpl(IngestStatus.valueOf(status));
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        objH = y02.h(th);
                    }
                    if (Result.m812isFailureimpl(objH)) {
                        objH = null;
                    }
                    ingestStatusForNumber = (IngestStatus) objH;
                }
                if (ingestStatusForNumber == null) {
                    ingestStatusForNumber = IngestStatus.INGEST_STATUS_UNSPECIFIED;
                }
            }
            EventResult.Builder builderNewBuilder = EventResult.newBuilder();
            String eventId = apmSingleReportData.getEventId();
            String str = "";
            if (eventId == null) {
                eventId = "";
            }
            EventResult.Builder accepted = builderNewBuilder.setEventId(eventId).setStatusValue(ingestStatusForNumber == IngestStatus.UNRECOGNIZED ? 0 : ingestStatusForNumber.getNumber()).setAccepted(Intrinsics.b(apmSingleReportData.getAccepted(), Boolean.TRUE));
            String errorCode = apmSingleReportData.getErrorCode();
            if (errorCode == null) {
                errorCode = "";
            }
            EventResult.Builder errorCode2 = accepted.setErrorCode(errorCode);
            String errorMessage = apmSingleReportData.getErrorMessage();
            if (errorMessage != null) {
                str = errorMessage;
            }
            arrayList.add(errorCode2.setErrorMessage(str).build());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            EventResult eventResult = (EventResult) obj;
            if (z || eventResult.getStatus() == IngestStatus.INGEST_STATUS_REJECTED) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
