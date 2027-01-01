package defpackage;

import android.util.Base64OutputStream;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h82 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ i82 b;

    public /* synthetic */ h82(i82 i82Var, int i2) {
        this.a = i2;
        this.b = i82Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        switch (this.a) {
            case 0:
                i82 i82Var = this.b;
                synchronized (i82Var) {
                    try {
                        ii4 ii4Var = (ii4) i82Var.a.get();
                        ArrayList arrayListC = ii4Var.c();
                        ii4Var.b();
                        JSONArray jSONArray = new JSONArray();
                        for (int i2 = 0; i2 < arrayListC.size(); i2++) {
                            b90 b90Var = (b90) arrayListC.get(i2);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", b90Var.a);
                            jSONObject.put("dates", new JSONArray((Collection) b90Var.b));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", "2");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes(C.UTF8_NAME));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString(C.UTF8_NAME);
                            } catch (Throwable th) {
                                try {
                                    gZIPOutputStream.close();
                                    break;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                base64OutputStream.close();
                                break;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return string;
            default:
                i82 i82Var2 = this.b;
                synchronized (i82Var2) {
                    ((ii4) i82Var2.a.get()).h(System.currentTimeMillis(), ((gc2) i82Var2.c.get()).a());
                    break;
                }
                return null;
        }
    }
}
