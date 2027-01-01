package io.ktor.utils.io;

import defpackage.at0;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "", "Companion", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ByteReadChannel {
    public static final Companion a = Companion.a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel$Companion;", "", "<init>", "()V", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
        public static final ByteReadChannel$Companion$Empty$1 b = new ByteReadChannel() { // from class: io.ktor.utils.io.ByteReadChannel$Companion$Empty$1
            public final at0 b = new at0();

            @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
            public final Throwable b() {
                return null;
            }

            @Override // io.ktor.utils.io.ByteReadChannel
            /* JADX INFO: renamed from: g, reason: from getter */
            public final at0 getB() {
                return this.b;
            }

            @Override // io.ktor.utils.io.ByteReadChannel
            public final Object h(int i2, ContinuationImpl continuationImpl) {
                return Boxing.boxBoolean(false);
            }

            @Override // io.ktor.utils.io.ByteReadChannel
            public final boolean i() {
                return true;
            }

            @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
            public final void a(Throwable th) {
            }
        };

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void a(Throwable th);

    Throwable b();

    /* JADX INFO: renamed from: g */
    at0 getB();

    Object h(int i2, ContinuationImpl continuationImpl);

    boolean i();
}
