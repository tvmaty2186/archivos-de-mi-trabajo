package com.alibaba.sdk.android.oss.network;

import android.support.v4.media.session.PlaybackStateCompat;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import defpackage.cg6;
import defpackage.kt0;
import defpackage.sa2;
import defpackage.tu8;
import defpackage.xz8;
import defpackage.z00;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ProgressTouchableRequestBody<T extends OSSRequest> extends tu8 {
    private static final int SEGMENT_SIZE = 2048;
    private OSSProgressCallback callback;
    private long contentLength;
    private String contentType;
    private InputStream inputStream;
    private T request;

    public ProgressTouchableRequestBody(InputStream inputStream, long j, String str, ExecutionContext executionContext) {
        this.inputStream = inputStream;
        this.contentType = str;
        this.contentLength = j;
        this.callback = executionContext.getProgressCallback();
        this.request = (T) executionContext.getRequest();
    }

    @Override // defpackage.tu8
    public long contentLength() throws IOException {
        return this.contentLength;
    }

    @Override // defpackage.tu8
    public cg6 contentType() {
        String str = this.contentType;
        Pattern pattern = cg6.e;
        return xz8.I(str);
    }

    @Override // defpackage.tu8
    public void writeTo(kt0 kt0Var) throws IOException {
        z00 z00VarT = sa2.T(this.inputStream);
        long j = 0;
        while (true) {
            long j2 = this.contentLength;
            if (j >= j2) {
                break;
            }
            long j3 = z00VarT.read(kt0Var.buffer(), Math.min(j2 - j, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH));
            if (j3 == -1) {
                break;
            }
            long j4 = j + j3;
            kt0Var.flush();
            OSSProgressCallback oSSProgressCallback = this.callback;
            if (oSSProgressCallback != null && j4 != 0) {
                oSSProgressCallback.onProgress(this.request, j4, this.contentLength);
            }
            j = j4;
        }
        z00VarT.close();
    }
}
