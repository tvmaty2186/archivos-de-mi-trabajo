package io.ktor.http.content;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/content/MultiPartData;", "", "Empty", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MultiPartData {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/content/MultiPartData$Empty;", "Lio/ktor/http/content/MultiPartData;", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Empty implements MultiPartData {
        static {
            new Empty();
        }

        private Empty() {
        }

        @Override // io.ktor.http.content.MultiPartData
        public final Object a(ContinuationImpl continuationImpl) {
            return null;
        }
    }

    Object a(ContinuationImpl continuationImpl);
}
