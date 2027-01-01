package com.crazymaple.eventtracking;

import defpackage.e54;
import defpackage.x44;
import java.util.List;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ApmUploadPerformer, e54 {
    public final /* synthetic */ ApmOkHttpEventUploader a;

    public a(ApmOkHttpEventUploader apmOkHttpEventUploader) {
        this.a = apmOkHttpEventUploader;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ApmUploadPerformer) && (obj instanceof e54)) {
            return getFunctionDelegate().equals(((e54) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.e54
    public final x44 getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, ApmOkHttpEventUploader.class, "uploadForResponse", "uploadForResponse$module_event_tracking_release(Ljava/util/List;)Lcom/crazymaple/eventtracking/ApmUploadResponse;", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.crazymaple.eventtracking.ApmUploadPerformer
    public final ApmUploadResponse upload(List list) {
        list.getClass();
        return this.a.uploadForResponse$module_event_tracking_release(list);
    }
}
