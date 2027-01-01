package defpackage;

import android.os.Build;
import android.util.AtomicFile;
import com.crazymaple.apm.crash.a;
import com.crazymaple.apm.crash.internal.engine.NativeInterface;
import com.crazymaple.apm.crash.internal.engine.ndk.NativeBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xq implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ yq b;

    public /* synthetic */ xq(yq yqVar, int i2) {
        this.a = i2;
        this.b = yqVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit;
        int i2 = this.a;
        Unit unit2 = null;
        yq yqVar = this.b;
        switch (i2) {
            case 0:
                qh5 qh5Var = (qh5) obj;
                qh5Var.getClass();
                yqVar.o = qh5Var;
                return Unit.a;
            case 1:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                if (Build.VERSION.SDK_INT >= 30) {
                    a aVar = yqVar.r;
                    if (aVar == null) {
                        Intrinsics.h("candidates");
                        throw null;
                    }
                    synchronized (aVar) {
                        try {
                            String strD = a.d(jSONObject);
                            strD.getClass();
                            File fileC = aVar.c(strD);
                            String string = jSONObject.toString();
                            string.getClass();
                            Charset charset = Charsets.UTF_8;
                            byte[] bytes = string.getBytes(charset);
                            bytes.getClass();
                            if (bytes.length > 1048576) {
                                aVar.b.getClass();
                                String string2 = rt1.g(jSONObject).toString();
                                string2.getClass();
                                bytes = string2.getBytes(charset);
                                bytes.getClass();
                            }
                            AtomicFile atomicFile = new AtomicFile(fileC);
                            FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                            try {
                                fileOutputStreamStartWrite.write(bytes);
                                atomicFile.finishWrite(fileOutputStreamStartWrite);
                                jm jmVar = nw4.a;
                                fileC.setLastModified(nw4.b(jSONObject));
                                aVar.e();
                            } catch (Throwable th) {
                                atomicFile.failWrite(fileOutputStreamStartWrite);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return Unit.a;
            default:
                ms msVar = (ms) obj;
                msVar.getClass();
                if (!yqVar.l) {
                    String str = msVar.b;
                    if (str.length() == 0) {
                        str = msVar.a;
                    }
                    String strK = ez9.K(256, str);
                    NativeInterface.INSTANCE.setContext(strK);
                    try {
                        px8 px8Var = Result.Companion;
                        NativeBridge bridge = yqVar.f.getBridge();
                        if (bridge != null) {
                            bridge.updateContext(strK);
                            unit = Unit.a;
                        } else {
                            unit = null;
                        }
                        Result.m806constructorimpl(unit);
                    } catch (Throwable th3) {
                        px8 px8Var2 = Result.Companion;
                        js1.u(th3);
                    }
                    try {
                        NativeBridge bridge2 = yqVar.f.getBridge();
                        if (bridge2 != null) {
                            String string3 = new JSONObject().put("activity", msVar.a).put("fragment", msVar.b).toString();
                            string3.getClass();
                            bridge2.addMetadataOpaque("screen", "current", string3);
                            unit2 = Unit.a;
                        }
                        Result.m806constructorimpl(unit2);
                    } catch (Throwable th4) {
                        px8 px8Var3 = Result.Companion;
                        js1.u(th4);
                    }
                    break;
                }
                return Unit.a;
        }
    }
}
