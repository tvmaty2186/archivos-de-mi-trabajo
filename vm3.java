package defpackage;

import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class vm3 extends um3 {
    public static boolean k(File file) {
        file.getClass();
        mm3 mm3Var = new mm3(um3.j(file, FileWalkDirection.BOTTOM_UP));
        while (true) {
            boolean z = true;
            while (mm3Var.hasNext()) {
                File file2 = (File) mm3Var.next();
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                    }
                }
                z = false;
            }
            return z;
        }
    }

    public static String l(File file) {
        file.getClass();
        String name = file.getName();
        name.getClass();
        return StringsKt.n0('.', name, "");
    }

    public static String m(File file) {
        file.getClass();
        String name = file.getName();
        name.getClass();
        return StringsKt.u0(name, ".");
    }

    public static final ArrayList n(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            String name = file.getName();
            if (Intrinsics.b(name, ".")) {
                Unit unit = Unit.a;
            } else if (!Intrinsics.b(name, "..")) {
                arrayList.add(file);
            } else if (arrayList.isEmpty() || Intrinsics.b(((File) CollectionsKt.V(arrayList)).getName(), "..")) {
                arrayList.add(file);
            }
        }
        return arrayList;
    }

    public static File o(File file, File file2) {
        String string;
        file.getClass();
        yl3 yl3VarC = sm3.c(file);
        yl3 yl3Var = new yl3(yl3VarC.a(), n(yl3VarC.b()));
        yl3 yl3VarC2 = sm3.c(file2);
        yl3 yl3Var2 = new yl3(yl3VarC2.a(), n(yl3VarC2.b()));
        if (Intrinsics.b(yl3Var.a(), yl3Var2.a())) {
            int iC = yl3Var2.c();
            int iC2 = yl3Var.c();
            int iMin = Math.min(iC2, iC);
            int i2 = 0;
            while (i2 < iMin && Intrinsics.b(yl3Var.b().get(i2), yl3Var2.b().get(i2))) {
                i2++;
            }
            StringBuilder sb = new StringBuilder();
            int i3 = iC - 1;
            if (i2 <= i3) {
                while (true) {
                    if (Intrinsics.b(((File) yl3Var2.b().get(i3)).getName(), "..")) {
                        string = null;
                    } else {
                        sb.append("..");
                        if (i3 != i2) {
                            sb.append(File.separatorChar);
                        }
                        if (i3 != i2) {
                            i3--;
                        }
                    }
                }
            }
            if (i2 < iC2) {
                if (i2 < iC) {
                    sb.append(File.separatorChar);
                }
                List listJ = CollectionsKt.J(yl3Var.b(), i2);
                String str = File.separator;
                str.getClass();
                CollectionsKt.T(listJ, sb, str, null, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
            }
            string = sb.toString();
        } else {
            string = null;
        }
        if (string != null) {
            return new File(string);
        }
        zg0.j(46, "this and base files have different roots: ", file, " and ", file2);
        return null;
    }

    public static File p(File file, String str) {
        file.getClass();
        File file2 = new File(str);
        if (sm3.b(file2)) {
            return file2;
        }
        String string = file.toString();
        string.getClass();
        if (string.length() != 0) {
            char c = File.separatorChar;
            if (!StringsKt.Q(string, c)) {
                return new File(string + c + file2);
            }
        }
        return new File(string + file2);
    }
}
