package com.newleaf.app.android.victor.player.statistics;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class PlayStatisticsPlayerBinding$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public PlayStatisticsPlayerBinding$2(Object obj) {
        super(0, obj, c.class, "refreshScene", "refreshScene()V", 0);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m489invoke() {
        ((c) this.receiver).d();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m489invoke();
        return Unit.a;
    }
}
