package defpackage;

import java.io.File;
import kotlin.io.AccessDeniedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class im3 extends hm3 {
    public boolean b;
    public File[] c;
    public int d;
    public boolean e;
    public final /* synthetic */ mm3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im3(mm3 mm3Var, File file) {
        super(file);
        file.getClass();
        this.f = mm3Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    @Override // defpackage.nm3
    public final File a() {
        File[] fileArr;
        Function1 function1;
        om3 om3Var = this.f.d;
        boolean z = this.e;
        File file = this.a;
        if (z || this.c != null) {
            fileArr = this.c;
            if (fileArr == null && this.d < fileArr.length) {
                fileArr.getClass();
                int i2 = this.d;
                this.d = i2 + 1;
                return fileArr[i2];
            }
            if (!this.b) {
                this.b = true;
                return file;
            }
            function1 = om3Var.d;
            if (function1 != null) {
                function1.invoke(file);
            }
        } else {
            Function1 function2 = om3Var.c;
            if (function2 == null || ((Boolean) function2.invoke(file)).booleanValue()) {
                File[] fileArrListFiles = file.listFiles();
                this.c = fileArrListFiles;
                if (fileArrListFiles == null) {
                    Function2 function3 = om3Var.e;
                    if (function3 != null) {
                        File file2 = this.a;
                        function3.invoke(file2, new AccessDeniedException(file2, null, "Cannot list files in a directory", 2, null));
                    }
                    this.e = true;
                }
                fileArr = this.c;
                if (fileArr == null) {
                }
                if (!this.b) {
                    this.b = true;
                    return file;
                }
                function1 = om3Var.d;
                if (function1 != null) {
                    function1.invoke(file);
                }
            }
        }
        return null;
    }
}
