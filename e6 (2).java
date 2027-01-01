package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.connect.bridge.ApplicationClickInfo;
import io.adjoe.utils.TimeKt;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e6 extends Lambda implements Function0 {
    public static final e6 a = new e6();

    public e6() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        jd jdVar = (jd) z3.E.getValue();
        Map map = jdVar.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (TimeKt.now().minus(((ApplicationClickInfo) entry.getValue()).a).compareTo(jd.d) <= 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.size() != map.size()) {
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Purged expired click(s)");
            logTrace.withTag(f7.f3049h);
            logTrace.withData(new Pair("kept", Integer.valueOf(linkedHashMap.size())), new Pair("removed", Integer.valueOf(map.size() - linkedHashMap.size())));
            logTrace.log();
            jdVar.a.setObjectMap("rcc", linkedHashMap, ApplicationClickInfo.class);
            jdVar.c = linkedHashMap;
        }
        LinkedHashSet linkedHashSet = v1.a;
        ((JoExecutorScope) g9.a.getValue()).cpu(new s1(new id(jdVar)));
        return Unit.a;
    }
}
