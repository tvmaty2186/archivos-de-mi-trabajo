package com.aliyun.sls.android.ot.utils;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class IdGenerator {
    private static final long INVALID_ID = 0;
    private static final int SPAN_ID_BYTES_LENGTH = 8;
    public static final int SPAN_ID_HEX_LENGTH = 16;
    private static final int TRACE_ID_BYTES_LENGTH = 16;
    private static final int TRACE_ID_HEX_LENGTH = 32;
    private static final ThreadLocal<char[]> CHAR_ARRAY = new ThreadLocal<>();
    private static final Random random = new Random();

    public static String generateSpanId() {
        long jNextLong;
        do {
            jNextLong = random.nextLong();
        } while (jNextLong == 0);
        char[] cArrTemporaryBuffers = temporaryBuffers(16);
        OtelEncodingUtils.longToBase16String(jNextLong, cArrTemporaryBuffers, 0);
        return new String(cArrTemporaryBuffers, 0, 16);
    }

    public static String generateTraceId() {
        long jNextLong;
        long jNextLong2 = random.nextLong();
        do {
            jNextLong = random.nextLong();
        } while (0 == jNextLong);
        char[] cArrTemporaryBuffers = temporaryBuffers(32);
        OtelEncodingUtils.longToBase16String(jNextLong2, cArrTemporaryBuffers, 0);
        OtelEncodingUtils.longToBase16String(jNextLong, cArrTemporaryBuffers, 16);
        return new String(cArrTemporaryBuffers, 0, 32);
    }

    private static char[] temporaryBuffers(int i2) {
        ThreadLocal<char[]> threadLocal = CHAR_ARRAY;
        char[] cArr = threadLocal.get();
        if (cArr != null && cArr.length >= i2) {
            return cArr;
        }
        char[] cArr2 = new char[i2];
        threadLocal.set(cArr2);
        return cArr2;
    }
}
