package com.newleaf.app.android.victor.performance;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class ReelShortImLogArchive$create$1$1$1 extends FunctionReferenceImpl implements Function1<File, Boolean> {
    public static final ReelShortImLogArchive$create$1$1$1 INSTANCE = new ReelShortImLogArchive$create$1$1$1();

    public ReelShortImLogArchive$create$1$1$1() {
        super(1, File.class, "isFile", "isFile()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(File file) {
        file.getClass();
        return Boolean.valueOf(file.isFile());
    }
}
