package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class or {
    public final Function0 a;
    public final Lazy b;
    public volatile Map c;

    public or(Function0 function0, Function0 function1) {
        function0.getClass();
        function1.getClass();
        this.a = function1;
        this.b = a.b(new nr(0, function0));
        this.c = b.d();
    }

    public final List a() {
        Object objH;
        Object objH2;
        try {
            px8 px8Var = Result.Companion;
            File file = (File) this.b.getValue();
            objH = Result.m806constructorimpl(file != null ? file.getCanonicalFile() : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        File file2 = (File) (Result.m812isFailureimpl(objH) ? null : objH);
        if (file2 == null) {
            return EmptyList.INSTANCE;
        }
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file3 : fileArrListFiles) {
            if (file3.isFile()) {
                try {
                    px8 px8Var3 = Result.Companion;
                    objH2 = Result.m806constructorimpl(Boolean.valueOf(Intrinsics.b(file3.getCanonicalFile().getParentFile(), file2)));
                } catch (Throwable th2) {
                    px8 px8Var4 = Result.Companion;
                    objH2 = y02.h(th2);
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m812isFailureimpl(objH2)) {
                    objH2 = bool;
                }
                if (((Boolean) objH2).booleanValue()) {
                    arrayList.add(file3);
                }
            }
        }
        return arrayList;
    }

    public final void b() {
        List<File> listA = a();
        int iB = t76.b(dd1.o(listA, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        for (File file : listA) {
            Pair pair = new Pair(file.getName(), Long.valueOf(file.length()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.c = linkedHashMap;
    }
}
