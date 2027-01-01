package defpackage;

import java.io.File;
import kotlin.io.AccessDeniedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class km3 extends hm3 {
    public boolean b;
    public File[] c;
    public int d;
    public final /* synthetic */ mm3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km3(mm3 mm3Var, File file) {
        super(file);
        file.getClass();
        this.e = mm3Var;
    }

    @Override // defpackage.nm3
    public final File a() {
        Function2 function2;
        om3 om3Var = this.e.d;
        boolean z = this.b;
        File file = this.a;
        if (z) {
            File[] fileArr = this.c;
            if (fileArr == null || this.d < fileArr.length) {
                if (fileArr == null) {
                    File[] fileArrListFiles = file.listFiles();
                    this.c = fileArrListFiles;
                    if (fileArrListFiles == null && (function2 = om3Var.e) != null) {
                        File file2 = this.a;
                        function2.invoke(file2, new AccessDeniedException(file2, null, "Cannot list files in a directory", 2, null));
                    }
                    File[] fileArr2 = this.c;
                    if (fileArr2 == null || fileArr2.length == 0) {
                        Function1 function1 = om3Var.d;
                        if (function1 != null) {
                            function1.invoke(file);
                        }
                    }
                }
                File[] fileArr3 = this.c;
                fileArr3.getClass();
                int i2 = this.d;
                this.d = i2 + 1;
                return fileArr3[i2];
            }
            Function1 function3 = om3Var.d;
            if (function3 != null) {
                function3.invoke(file);
                return null;
            }
        } else {
            Function1 function4 = om3Var.c;
            if (function4 == null || ((Boolean) function4.invoke(file)).booleanValue()) {
                this.b = true;
                return file;
            }
        }
        return null;
    }
}
