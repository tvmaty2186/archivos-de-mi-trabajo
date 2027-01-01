package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.connect.bridge.ApplicationClickInfo;
import io.adjoe.utils.TimeKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class id extends Lambda implements Function1 {
    public final /* synthetic */ jd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id(jd jdVar) {
        super(1);
        this.a = jdVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        r1 r1Var = (r1) obj;
        r1Var.getClass();
        Lazy lazy = e7.a;
        JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("New user click received");
        LogTag logTag = f7.f3049h;
        LogTag logTag2 = f7.f3050i;
        logDebug.withTag(logTag, logTag2);
        logDebug.withData(new Pair("PackageName", r1Var.a));
        logDebug.log();
        jd jdVar = this.a;
        if (jdVar.b.b) {
            LinkedHashMap linkedHashMapR = kotlin.collections.b.r(jdVar.c);
            linkedHashMapR.put(r1Var.a, new ApplicationClickInfo(TimeKt.now()));
            jd jdVar2 = this.a;
            Map mapP = kotlin.collections.b.p(linkedHashMapR);
            jdVar2.a.setObjectMap("rcc", mapP, ApplicationClickInfo.class);
            jdVar2.c = mapP;
            JoeLogger.Log logDebug2 = ((JoeLogger) lazy.getValue()).debug("User click registered");
            logDebug2.withTag(logTag, logTag2);
            logDebug2.withData(new Pair("PackageName", r1Var.a));
            logDebug2.log();
        } else {
            JoeLogger.Log logDebug3 = ((JoeLogger) lazy.getValue()).debug("User not authenticated, rejecting click registration");
            logDebug3.withTag(logTag, logTag2);
            logDebug3.withData(new Pair("PackageName", r1Var.a));
            logDebug3.log();
        }
        return Unit.a;
    }
}
