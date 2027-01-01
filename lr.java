package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.os.Build;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.crazymaple.apm.runtime.recovery.ExitEvidenceDispatcher$Route;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.VictorApplication;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class lr {
    public final iq a;
    public final Function0 b;
    public List c;

    public lr(VictorApplication victorApplication, iq iqVar) {
        db dbVar = new db(victorApplication, 23);
        iqVar.getClass();
        this.a = iqVar;
        this.b = dbVar;
    }

    public static List a(VictorApplication victorApplication) {
        return ((ActivityManager) victorApplication.getSystemService(ActivityManager.class)).getHistoricalProcessExitReasons(victorApplication.getPackageName(), 0, 0);
    }

    public final JSONObject b(JSONObject jSONObject, long j) throws JSONException {
        List listQ0;
        Object objH;
        Object next;
        ExitEvidenceDispatcher$Route exitEvidenceDispatcher$Route;
        Object objM806constructorimpl;
        ExitEvidenceDispatcher$Route exitEvidenceDispatcher$Route2;
        int i2;
        jSONObject.getClass();
        JSONObject jSONObjectPut = new JSONObject().put("source", "session_ledger");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 30) {
            jSONObjectPut.getClass();
            return jSONObjectPut;
        }
        synchronized (this) {
            listQ0 = this.c;
            if (listQ0 == null) {
                if (i3 < 30) {
                    listQ0 = EmptyList.INSTANCE;
                } else {
                    try {
                        listQ0 = CollectionsKt.q0((List) this.b.invoke());
                        this.c = listQ0;
                    } catch (Exception e) {
                        throw new IOException("Exit history temporarily unavailable", e);
                    }
                }
            }
        }
        try {
            px8 px8Var = Result.Companion;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listQ0) {
                ApplicationExitInfo applicationExitInfoD = ho3.d(obj);
                if (applicationExitInfoD.getPid() == jSONObject.optInt("pid") && Intrinsics.b(applicationExitInfoD.getProcessName(), jSONObject.optString("process_name")) && applicationExitInfoD.getTimestamp() >= jSONObject.optLong("start_wall_ms") && applicationExitInfoD.getTimestamp() < j) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            JSONObject jSONObjectPut2 = null;
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long timestamp = ho3.d(next).getTimestamp();
                    do {
                        Object next2 = it.next();
                        long timestamp2 = ho3.d(next2).getTimestamp();
                        if (timestamp < timestamp2) {
                            next = next2;
                            timestamp = timestamp2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            ApplicationExitInfo applicationExitInfoD2 = ho3.d(next);
            if (applicationExitInfoD2 != null) {
                jSONObjectPut.put("source", "application_exit_info").put("reason", applicationExitInfoD2.getReason()).put(NotificationCompat.CATEGORY_STATUS, applicationExitInfoD2.getStatus()).put("timestamp_ms", applicationExitInfoD2.getTimestamp()).put("pss_kb", applicationExitInfoD2.getPss()).put("rss_kb", applicationExitInfoD2.getRss()).put("importance", applicationExitInfoD2.getImportance());
            }
            if (applicationExitInfoD2 != null) {
                int reason = applicationExitInfoD2.getReason();
                iq iqVar = this.a;
                iqVar.getClass();
                if (reason == 3) {
                    exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.LOW_MEMORY;
                } else if (reason == 4) {
                    exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.JAVA_CRASH;
                } else if (reason != 5) {
                    exitEvidenceDispatcher$Route = reason != 6 ? ExitEvidenceDispatcher$Route.OTHER : ExitEvidenceDispatcher$Route.ANR;
                } else {
                    exitEvidenceDispatcher$Route = ExitEvidenceDispatcher$Route.NATIVE_CRASH;
                }
                int i4 = se3.$EnumSwitchMapping$0[exitEvidenceDispatcher$Route.ordinal()];
                if (i4 != 2 ? i4 != 3 ? false : iqVar.c : iqVar.b) {
                    try {
                        px8 px8Var2 = Result.Companion;
                        InputStream traceInputStream = applicationExitInfoD2.getTraceInputStream();
                        if (traceInputStream != null) {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[8192];
                                while (byteArrayOutputStream.size() <= 1048576 && (i2 = traceInputStream.read(bArr, 0, Math.min(8192, 1048577 - byteArrayOutputStream.size()))) >= 0) {
                                    byteArrayOutputStream.write(bArr, 0, i2);
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                JSONObject jSONObjectPut3 = jSONObjectPut.put("trace_truncated", byteArray.length > 1048576).put("trace_base64", Base64.encodeToString(Arrays.copyOf(byteArray, Math.min(byteArray.length, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES)), 2));
                                int reason2 = applicationExitInfoD2.getReason();
                                if (reason2 == 3) {
                                    exitEvidenceDispatcher$Route2 = ExitEvidenceDispatcher$Route.LOW_MEMORY;
                                } else if (reason2 == 4) {
                                    exitEvidenceDispatcher$Route2 = ExitEvidenceDispatcher$Route.JAVA_CRASH;
                                } else if (reason2 != 5) {
                                    exitEvidenceDispatcher$Route2 = reason2 != 6 ? ExitEvidenceDispatcher$Route.OTHER : ExitEvidenceDispatcher$Route.ANR;
                                } else {
                                    exitEvidenceDispatcher$Route2 = ExitEvidenceDispatcher$Route.NATIVE_CRASH;
                                }
                                int i5 = se3.$EnumSwitchMapping$0[exitEvidenceDispatcher$Route2.ordinal()];
                                jSONObjectPut2 = jSONObjectPut3.put("trace_format", i5 != 2 ? i5 != 3 ? "unknown" : "anr_trace" : "native_tombstone");
                                traceInputStream.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    l8c.b(traceInputStream, th);
                                    throw th2;
                                }
                            }
                        }
                        objM806constructorimpl = Result.m806constructorimpl(jSONObjectPut2);
                    } catch (Throwable th3) {
                        px8 px8Var3 = Result.Companion;
                        objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th3));
                    }
                    Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl);
                    if (thM809exceptionOrNullimpl != null) {
                        jSONObjectPut.put("trace_read_error", thM809exceptionOrNullimpl.getClass().getSimpleName());
                    }
                }
            }
            objH = Result.m806constructorimpl(jSONObjectPut);
        } catch (Throwable th4) {
            px8 px8Var4 = Result.Companion;
            objH = y02.h(th4);
        }
        Object obj2 = jSONObjectPut;
        if (!Result.m812isFailureimpl(objH)) {
            obj2 = objH;
        }
        obj2.getClass();
        return (JSONObject) obj2;
    }
}
