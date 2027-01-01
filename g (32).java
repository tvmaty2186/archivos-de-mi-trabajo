package io.bidmachine.internal;

import android.content.Context;
import defpackage.wya;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class g {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static final Lazy b = kotlin.a.b(b.a);
    public static final Object c = new Object();
    public static volatile io.bidmachine.util.cache.a d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class b extends Lambda implements Function0 {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.util.file.a invoke() {
            return new io.bidmachine.util.file.a();
        }
    }

    public static final io.bidmachine.util.cache.a a(Context context) {
        context.getClass();
        io.bidmachine.util.cache.a aVar = d;
        if (aVar != null) {
            return aVar;
        }
        synchronized (c) {
            io.bidmachine.util.cache.a aVar2 = d;
            if (aVar2 != null) {
                return aVar2;
            }
            File file = new File(context.getNoBackupFilesDir(), "bm/renderer/cache");
            File file2 = new File(context.getCacheDir(), "bm/renderer/temp");
            wya wyaVar = new wya();
            io.bidmachine.util.b bVar = io.bidmachine.util.b.g;
            io.bidmachine.util.cache.a aVar3 = new io.bidmachine.util.cache.a(file, new io.bidmachine.util.download.b(context, file2, bVar, wyaVar), (io.bidmachine.util.file.a) b.getValue(), bVar, wyaVar);
            d = aVar3;
            return aVar3;
        }
    }
}
