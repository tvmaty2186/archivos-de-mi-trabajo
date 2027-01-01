package io.adjoe.foundation;

import defpackage.dd1;
import defpackage.oz;
import io.adjoe.joshi.Joshi;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogLevel;
import io.adjoe.logger.LogTag;
import io.adjoe.logging.dto.DiskStorageItem;
import io.adjoe.utils.Time;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3045t0 extends Lambda implements Function0 {
    public final /* synthetic */ C3047u0 a;
    public final /* synthetic */ JoeLogger.LogItem b;
    public final /* synthetic */ h1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3045t0(C3047u0 c3047u0, JoeLogger.LogItem logItem, h1 h1Var) {
        super(0);
        this.a = c3047u0;
        this.b = logItem;
        this.c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Throwable throwable;
        StackTraceElement[] stackTrace;
        List listK;
        this.a.b.getClass();
        String strA = A0.a();
        int stackTraceMaxDepth = this.a.e.getStackTraceMaxDepth();
        String strU = (stackTraceMaxDepth <= 0 || this.b.getLevel() != LogLevel.CRITICAL || (throwable = this.b.getThrowable()) == null || (stackTrace = throwable.getStackTrace()) == null || (listK = oz.K(stackTraceMaxDepth, stackTrace)) == null) ? null : CollectionsKt.U(listK, "\n", null, null, null, 62);
        Time timestamp = this.b.getTimestamp();
        int iOrdinal = this.b.getLevel().ordinal();
        String message = this.b.getMessage();
        Set<LogTag> tags = this.b.getTags();
        ArrayList arrayList = new ArrayList(dd1.o(tags, 10));
        Iterator<T> it = tags.iterator();
        while (it.hasNext()) {
            arrayList.add(((LogTag) it.next()).getFullLabel());
        }
        String string = this.b.getLogData().toString();
        Throwable throwable2 = this.b.getThrowable();
        DiskStorageItem diskStorageItem = new DiskStorageItem(timestamp, iOrdinal, message, arrayList, string, throwable2 != null ? throwable2.getMessage() : null, strU);
        Joshi joshi = this.a.a;
        joshi.getClass();
        try {
            String json = joshi.adapter(DiskStorageItem.class, null).toJson(diskStorageItem);
            C0 c0 = this.a.c;
            synchronized (c0) {
                try {
                    json.getClass();
                    C3051w0 c3051w0 = (C3051w0) c0.b.invoke();
                    if (c3051w0 != null) {
                        try {
                            String str = c3051w0.b(json) + '\n';
                            if (c0.f.get(strA) == null) {
                                c0.f.put(strA, "");
                            }
                            HashMap map = c0.f;
                            map.put(strA, ((String) map.get(strA)) + str);
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.c.invoke(diskStorageItem);
        } catch (Exception unused2) {
        }
        return Unit.a;
    }
}
