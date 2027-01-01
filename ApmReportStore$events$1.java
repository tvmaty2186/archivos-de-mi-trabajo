package com.crazymaple.apm.transport;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ApmReportStore$events$1 extends FunctionReferenceImpl implements Function0<Long> {
    public ApmReportStore$events$1(Object obj) {
        super(0, obj, c.class, "retentionNow", "retentionNow()J", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        c cVar = (c) this.receiver;
        Regex regex = c.n;
        return Long.valueOf((SystemClock.elapsedRealtime() + cVar.j) - cVar.k);
    }
}
