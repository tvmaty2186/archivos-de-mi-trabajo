package androidx.datastore.core;

import defpackage.kc9;
import defpackage.p05;
import java.io.File;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final LinkedHashSet d = new LinkedHashSet();
    public static final Object e = new Object();
    public final kc9 a;
    public final Function1 b;
    public final Function0 c;

    public h(kc9 kc9Var, Function0 function0) {
        FileStorage$1 fileStorage$1 = new Function1<File, p05>() { // from class: androidx.datastore.core.FileStorage$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final p05 invoke(@NotNull File file) {
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new m(absolutePath);
            }
        };
        kc9Var.getClass();
        fileStorage$1.getClass();
        this.a = kc9Var;
        this.b = fileStorage$1;
        this.c = function0;
    }
}
