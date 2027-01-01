package io.bidmachine.rendering;

import defpackage.abc;
import defpackage.ds8;
import defpackage.g5c;
import defpackage.rv;
import io.bidmachine.rendering.internal.d;
import io.bidmachine.rendering.internal.repository.b;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class a {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static g5c b;
    public static ds8 c;
    public static volatile Function0 d;

    public static b a(final io.bidmachine.util.cache.a aVar) {
        return new b(new Function0() { // from class: io.bidmachine.rendering.Rendering$a
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final io.bidmachine.util.cache.a invoke() {
                return aVar;
            }
        }, abc.b(f.plus(rv.b(), io.bidmachine.util.b.g.b())), d.f3246i);
    }
}
