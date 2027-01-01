package defpackage;

import android.util.Log;
import io.bidmachine.util.log.a;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class l92 implements a {
    public final String a;
    public boolean b = true;

    public l92(String str) {
        this.a = str;
    }

    public static void f(l92 l92Var, int i2, Object obj, Function0 function0, Throwable th, int i3) {
        if ((i3 & 4) != 0) {
            function0 = null;
        }
        if ((i3 & 8) != 0) {
            th = null;
        }
        if (l92Var.e(i2)) {
            StringBuilder sb = new StringBuilder();
            if (obj != null) {
                sb.append("[" + obj + "] ");
            }
            if (function0 != null) {
                sb.append((String) function0.invoke());
            }
            int i4 = 0;
            if (th != null) {
                if (!StringsKt.V(sb)) {
                    sb.append("\n");
                }
                StringWriter stringWriter = new StringWriter(256);
                PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
                th.printStackTrace(printWriter);
                printWriter.flush();
                String string = stringWriter.toString();
                string.getClass();
                sb.append(string);
            }
            String string2 = sb.toString();
            String str = l92Var.a;
            if (string2.length() <= 1000) {
                Log.println(i2, str, string2);
                return;
            }
            int length = (string2.length() + 999) / 1000;
            int i5 = 0;
            while (i4 < length) {
                int i6 = i5 + 1000;
                Log.println(i2, str, string2.substring(i5, Math.min(string2.length(), i6)));
                i4++;
                i5 = i6;
            }
        }
    }

    @Override // io.bidmachine.util.log.a
    public final void a(Object obj, Function0 function0) {
        function0.getClass();
        f(this, 3, obj, function0, null, 8);
    }

    @Override // io.bidmachine.util.log.a
    public final void b(Object obj, Function0 function0) {
        function0.getClass();
        f(this, 6, obj, function0, null, 8);
    }

    @Override // io.bidmachine.util.log.a
    public final void c(Object obj, Function0 function0) {
        function0.getClass();
        f(this, 5, obj, function0, null, 8);
    }

    public boolean e(int i2) {
        return this.b;
    }
}
