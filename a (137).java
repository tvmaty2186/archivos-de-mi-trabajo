package io.bidmachine.util.file;

import android.os.Environment;
import defpackage.abc;
import defpackage.c33;
import defpackage.d33;
import defpackage.fo4;
import defpackage.jg8;
import defpackage.ki1;
import defpackage.rv;
import defpackage.ws1;
import io.bidmachine.util.b;
import java.io.File;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function0;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public final long a;
    public final fo4 b;
    public final CopyOnWriteArraySet c;
    public final Lazy d;
    public final double e;

    public a() {
        final b bVar = b.g;
        c33 c33Var = d33.b;
        long jP0 = rv.p0(10, DurationUnit.SECONDS);
        File dataDirectory = Environment.getDataDirectory();
        dataDirectory.getClass();
        dataDirectory.getClass();
        fo4 fo4Var = new fo4();
        fo4Var.a = dataDirectory;
        this.a = jP0;
        this.b = fo4Var;
        this.c = new CopyOnWriteArraySet();
        this.d = kotlin.a.b(new Function0<ws1>() { // from class: io.bidmachine.util.file.StorageSpaceMonitor$scope$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ws1 invoke() {
                return abc.b(f.plus(rv.b(), bVar.a()));
            }
        });
        this.e = jg8.b(0.1d, 0.0d, 1.0d);
    }

    public final void a() {
        Lazy lazy = this.d;
        c.d(((ws1) lazy.getValue()).getE());
        ki1.C((ws1) lazy.getValue(), null, null, new StorageSpaceMonitor$start$1(this, null), 3);
    }
}
