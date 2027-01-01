package io.ktor.http.cio;

import defpackage.aj1;
import defpackage.gq9;
import defpackage.ki1;
import defpackage.nd4;
import io.ktor.utils.io.ByteChannel;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lio/ktor/http/cio/MultipartEvent;", "", "<init>", "()V", "Preamble", "MultipartPart", "Epilogue", "Lio/ktor/http/cio/MultipartEvent$Epilogue;", "Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "Lio/ktor/http/cio/MultipartEvent$Preamble;", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class MultipartEvent {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/MultipartEvent$Epilogue;", "Lio/ktor/http/cio/MultipartEvent;", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Epilogue extends MultipartEvent {
        public final gq9 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Epilogue(gq9 gq9Var) {
            super(0);
            gq9Var.getClass();
            this.a = gq9Var;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public final void a() throws Exception {
            this.a.close();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "Lio/ktor/http/cio/MultipartEvent;", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MultipartPart extends MultipartEvent {
        public final aj1 a;
        public final ByteChannel b;

        public MultipartPart(aj1 aj1Var, ByteChannel byteChannel) {
            super(0);
            this.a = aj1Var;
            this.b = byteChannel;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public final void a() throws Throwable {
            this.a.r(new nd4(this, 26));
            ByteChannel byteChannel = this.b;
            byteChannel.getClass();
            ki1.K(EmptyCoroutineContext.INSTANCE, new MultipartJvmAndPosixKt$discardBlocking$1(byteChannel, null));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/MultipartEvent$Preamble;", "Lio/ktor/http/cio/MultipartEvent;", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Preamble extends MultipartEvent {
        public final gq9 a;

        public Preamble(gq9 gq9Var) {
            super(0);
            this.a = gq9Var;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public final void a() throws Exception {
            this.a.close();
        }
    }

    public /* synthetic */ MultipartEvent(int i2) {
        this();
    }

    public abstract void a();

    private MultipartEvent() {
    }
}
