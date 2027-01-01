package com.aliyun.sls.android.ot;

import com.aliyun.sls.android.ot.utils.TimeUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class RecordableSpan extends Span {
    private final ISpanProcessor spanProcessor;

    public RecordableSpan(ISpanProcessor iSpanProcessor) {
        this.spanProcessor = iSpanProcessor;
    }

    @Override // com.aliyun.sls.android.ot.Span
    public boolean end() {
        synchronized (this.lock) {
            try {
                if (this.end == null) {
                    this.end = TimeUtils.instance.now();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!super.end()) {
            return false;
        }
        synchronized (this.lock) {
            try {
                this.start = Long.valueOf(this.start.longValue() / 1000);
                this.end = Long.valueOf(this.end.longValue() / 1000);
                ISpanProcessor iSpanProcessor = this.spanProcessor;
                if (iSpanProcessor == null) {
                    return false;
                }
                return iSpanProcessor.onEnd(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
