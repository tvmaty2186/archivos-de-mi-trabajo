package defpackage;

import android.content.res.AssetManager;
import android.os.Handler;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class i7c {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static m7c a(AssetManager assetManager, String str) {
        m7c m7cVar = null;
        try {
            if (!TextUtils.isEmpty(str)) {
                String strB = b(assetManager, str);
                if (!TextUtils.isEmpty(strB)) {
                    JSONObject jSONObject = new JSONObject(strB);
                    String strOptString = jSONObject.optString("name");
                    String strOptString2 = jSONObject.optString("version");
                    String strOptString3 = jSONObject.optString("classpath");
                    String strOptString4 = jSONObject.optString("sdk_version");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4)) {
                        m7cVar = new m7c(strOptString, strOptString2, strOptString3, strOptString4);
                    }
                }
            }
        } catch (Exception unused) {
        }
        if (m7cVar != null) {
            a.put(m7cVar.a, m7cVar);
        }
        return m7cVar;
    }

    public static String b(AssetManager assetManager, String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            InputStream inputStreamOpen = assetManager.open("bm_networks/" + str);
            Handler handler = rya.a;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = inputStreamOpen.read(bArr);
                        if (i2 == -1) {
                            String string = byteArrayOutputStream.toString(C.UTF8_NAME);
                            rya.d(byteArrayOutputStream);
                            rya.a(byteArrayOutputStream);
                            rya.a(inputStreamOpen);
                            return string;
                        }
                        byteArrayOutputStream.write(bArr, 0, i2);
                    }
                } catch (Throwable unused) {
                    rya.d(byteArrayOutputStream);
                    rya.a(byteArrayOutputStream);
                    rya.a(inputStreamOpen);
                    return null;
                }
            } catch (Throwable unused2) {
                byteArrayOutputStream = null;
            }
        } catch (Throwable th) {
            az5.i(th);
            return null;
        }
    }
}
