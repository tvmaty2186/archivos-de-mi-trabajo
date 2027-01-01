package com.alibaba.sdk.android.oss.network;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import defpackage.bt0;
import defpackage.cg6;
import defpackage.fq9;
import defpackage.kx8;
import defpackage.lt0;
import defpackage.my3;
import defpackage.sa2;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ProgressTouchableResponseBody<T extends OSSRequest> extends kx8 {
    private lt0 mBufferedSource;
    private OSSProgressCallback mProgressListener;
    private final kx8 mResponseBody;
    private T request;

    public ProgressTouchableResponseBody(kx8 kx8Var, ExecutionContext executionContext) {
        this.mResponseBody = kx8Var;
        this.mProgressListener = executionContext.getProgressCallback();
        this.request = (T) executionContext.getRequest();
    }

    @Override // defpackage.kx8
    /* JADX INFO: renamed from: contentLength */
    public long getContentLength() {
        return this.mResponseBody.getContentLength();
    }

    @Override // defpackage.kx8
    public cg6 contentType() {
        return this.mResponseBody.contentType();
    }

    @Override // defpackage.kx8
    /* JADX INFO: renamed from: source */
    public lt0 getSource() {
        if (this.mBufferedSource == null) {
            this.mBufferedSource = sa2.d(source(this.mResponseBody.getSource()));
        }
        return this.mBufferedSource;
    }

    private fq9 source(fq9 fq9Var) {
        return new my3(fq9Var) { // from class: com.alibaba.sdk.android.oss.network.ProgressTouchableResponseBody.1
            private long totalBytesRead = 0;

            @Override // defpackage.my3, defpackage.fq9
            public long read(bt0 bt0Var, long j) throws IOException {
                long j2 = super.read(bt0Var, j);
                this.totalBytesRead += j2 != -1 ? j2 : 0L;
                if (ProgressTouchableResponseBody.this.mProgressListener != null && j2 != -1 && this.totalBytesRead != 0) {
                    ProgressTouchableResponseBody.this.mProgressListener.onProgress(ProgressTouchableResponseBody.this.request, this.totalBytesRead, ProgressTouchableResponseBody.this.mResponseBody.getContentLength());
                }
                return j2;
            }
        };
    }
}
