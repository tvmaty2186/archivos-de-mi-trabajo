package com.newleaf.app.android.victor.cmsrn.bundle;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class BundleStorage$cleanExpiredTmp$1 extends FunctionReferenceImpl implements Function1<File, Long> {
    public BundleStorage$cleanExpiredTmp$1(Object obj) {
        super(1, obj, f.class, "latestModified", "latestModified(Ljava/io/File;)Ljava/lang/Long;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Long invoke(File file) {
        file.getClass();
        ((f) this.receiver).getClass();
        return f.e(file);
    }
}
