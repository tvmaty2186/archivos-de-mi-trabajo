package defpackage;

import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.a;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class r {
    public static final Lazy a = a.b(new q(0));
    public static final Lazy b = a.b(new q(1));

    public static String a(String str) {
        str.getClass();
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
            cipher.init(1, (SecretKeySpec) a.getValue(), (IvParameterSpec) b.getValue());
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            bytes.getClass();
            String strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes), 0);
            strEncodeToString.getClass();
            return strEncodeToString;
        } catch (Exception e) {
            zy5.a.e("AES", "encrypt exception-->" + e);
            return "";
        }
    }
}
