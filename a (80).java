package io.bidmachine.rendering.internal.state;

import defpackage.b1c;
import defpackage.f2c;
import io.bidmachine.rendering.internal.d;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a extends f2c {
    public final d r;
    public final Lazy s;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.state.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum EnumC0481a {
        LoadingStarted,
        Loaded,
        FailedToLoad,
        ShowInitiated,
        CommitVisible,
        ViewabilityShow,
        Shown,
        FailedToShow,
        Clicked,
        Appeared,
        Disappeared,
        Finished,
        Expired,
        Expanded,
        Collapsed,
        Destroyed
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, d dVar) {
        super(str);
        str.getClass();
        dVar.getClass();
        this.r = dVar;
        this.s = kotlin.a.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: io.bidmachine.rendering.internal.state.d$a
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b1c invoke() {
                a aVar = this.a;
                return new b1c(aVar, aVar.r);
            }
        });
    }

    public final b1c i() {
        return (b1c) this.s.getValue();
    }
}
