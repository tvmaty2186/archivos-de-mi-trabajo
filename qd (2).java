package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogLevel;
import io.adjoe.logger.LogTag;
import io.adjoe.logging.SDKLogging;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qd extends Lambda implements Function1 {
    public final /* synthetic */ rd a;
    public final /* synthetic */ SDKLogging b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd(rd rdVar, SDKLogging sDKLogging) {
        super(1);
        this.a = rdVar;
        this.b = sDKLogging;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        n6 n6Var;
        JoeLogger.LogItem logItem = (JoeLogger.LogItem) obj;
        logItem.getClass();
        if (this.a.f.getEnableSoftwareLogging()) {
            SDKLogging sDKLogging = this.b;
            sDKLogging.getClass();
            sDKLogging.a.recordLog(logItem);
        }
        ue ueVar = this.a.f3064i;
        ueVar.getClass();
        if (logItem.getLevel().compareTo(LogLevel.ERROR) >= 0 && (n6Var = (n6) ueVar.a.a.get()) != null) {
            n6Var.a(!logItem.getTags().isEmpty() ? ((LogTag) CollectionsKt.O(logItem.getTags())).toString() : "Unknown", logItem.getMessage());
        }
        return Unit.a;
    }
}
