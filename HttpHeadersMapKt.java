package io.ktor.http.cio;

import io.ktor.utils.io.pool.DefaultPool;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http-cio"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpHeadersMapKt {
    public static final HttpHeadersMapKt$IntArrayPool$1 a = new DefaultPool<int[]>() { // from class: io.ktor.http.cio.HttpHeadersMapKt$IntArrayPool$1
        @Override // io.ktor.utils.io.pool.DefaultPool
        public final Object a(Object obj) {
            int[] iArr = (int[]) obj;
            Arrays.fill(iArr, 0, iArr.length, -1);
            return iArr;
        }

        @Override // io.ktor.utils.io.pool.DefaultPool
        public final Object d() {
            int[] iArr = new int[768];
            for (int i2 = 0; i2 < 768; i2++) {
                iArr[i2] = -1;
            }
            return iArr;
        }
    };
    public static final HttpHeadersMapKt$HeadersDataPool$1 b = new DefaultPool<HeadersData>() { // from class: io.ktor.http.cio.HttpHeadersMapKt$HeadersDataPool$1
        @Override // io.ktor.utils.io.pool.DefaultPool
        public final Object a(Object obj) {
            HeadersData headersData = (HeadersData) obj;
            ArrayList arrayList = headersData.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                HttpHeadersMapKt.a.L((int[]) obj2);
            }
            arrayList.clear();
            return headersData;
        }

        @Override // io.ktor.utils.io.pool.DefaultPool
        public final Object d() {
            return new HeadersData();
        }
    };
}
