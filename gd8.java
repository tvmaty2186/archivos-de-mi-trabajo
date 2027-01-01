package defpackage;

import android.content.Context;
import android.util.AtomicFile;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class gd8 {
    public static final Lazy a = a.b(new vc8(3));
    public static volatile AtomicFile b;

    public static void a(n36 n36Var, Function0 function0) {
        try {
            ((ExecutorService) a.getValue()).execute(new fr7(12, function0, n36Var));
        } catch (Exception e) {
            yz0.n(e, "execute io error:", "PushProcessConfigStore");
            if (n36Var != null) {
                n36Var.invoke();
            }
        }
    }

    public static void b(Context context) {
        context.getClass();
        if (b != null) {
            return;
        }
        b = new AtomicFile(new File(context.getFilesDir(), "push_process_config"));
    }

    public static JSONObject c(AtomicFile atomicFile) {
        try {
            byte[] fully = atomicFile.readFully();
            fully.getClass();
            if (fully.length == 0) {
                return new JSONObject();
            }
            String strX = rv.x(fully);
            return strX.length() == 0 ? new JSONObject() : new JSONObject(strX);
        } catch (FileNotFoundException unused) {
            return new JSONObject();
        } catch (Exception e) {
            rv.C("PushProcessConfigStore", "read config error:" + e);
            return new JSONObject();
        }
    }

    public static void d(Function1 function1) {
        FileOutputStream fileOutputStreamStartWrite;
        AtomicFile atomicFile = b;
        if (atomicFile == null) {
            return;
        }
        JSONObject jSONObjectC = c(atomicFile);
        function1.invoke(jSONObjectC);
        try {
            fileOutputStreamStartWrite = atomicFile.startWrite();
            try {
                fileOutputStreamStartWrite.write(rv.q(jSONObjectC.toString()));
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception e) {
                e = e;
                if (fileOutputStreamStartWrite != null) {
                    atomicFile.failWrite(fileOutputStreamStartWrite);
                }
                yz0.n(e, "write config error:", "PushProcessConfigStore");
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStreamStartWrite = null;
        }
    }
}
