package defpackage;

import com.tiktok.open.sdk.auth.constants.Keys;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rs {
    public static final Lazy a = a.b(new qr(3));
    public static final Regex b = new Regex("[0-9a-f]{16}");
    public static final Regex c = new Regex("[ \\t]+");
    public static final Set d;
    public static final LinkedHashSet e;

    static {
        Set setQ = oz.Q(new String[]{"content-type", "x-apm-app-id", "x-apm-nonce", "x-apm-timestamp"});
        d = setQ;
        e = dg9.e(setQ, oz.Q(new String[]{"channelid", "clientver", "sdkversion", "ostype", "deviceversion", "devid", Keys.WebAuth.QUERY_LANGUAGE, "clienttraceid", "x-apm-event-id", "x-apm-file-type"}));
    }

    public static String a(String str, LinkedHashMap linkedHashMap, String str2, byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        str2.getClass();
        if (bArr.length != 32) {
            zg0.p("Failed requirement.");
            return null;
        }
        if (!b.matches(str2)) {
            zg0.p("Failed requirement.");
            return null;
        }
        TreeMap treeMap = new TreeMap();
        b.n(treeMap, new Pair[0]);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            Locale locale = Locale.US;
            String strJ = yz0.j(locale, str3, locale);
            if (e.contains(strJ)) {
                for (int i2 = 0; i2 < str4.length(); i2++) {
                    char cCharAt = str4.charAt(i2);
                    if (Character.isISOControl(cCharAt) && cCharAt != '\t') {
                        zg0.p("Failed requirement.");
                        return null;
                    }
                }
                String strReplace = c.replace(StringsKt.y0(str4, ' ', '\t'), " ");
                if (treeMap.get(strJ) != null && !Intrinsics.b(treeMap.get(strJ), strReplace)) {
                    zg0.p("Conflicting duplicate APM signing header");
                    return null;
                }
                treeMap.put(strJ, strReplace);
            }
        }
        Set set = d;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                CharSequence charSequence = (CharSequence) treeMap.get((String) it.next());
                if (charSequence == null || StringsKt.V(charSequence)) {
                    zg0.p("Missing required APM signing header");
                    return null;
                }
            }
        }
        Set setKeySet = treeMap.keySet();
        setKeySet.getClass();
        String strU = CollectionsKt.U(setKeySet, ";", null, null, null, 62);
        Set setEntrySet = treeMap.entrySet();
        setEntrySet.getClass();
        String strU2 = CollectionsKt.U(cd1.i("POST", str, "", CollectionsKt.U(setEntrySet, "\n", null, null, new cb(19), 30), strU), "\n", null, null, null, 62);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charset = Charsets.UTF_8;
        byte[] bytes = strU2.getBytes(charset);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        String str5 = "APM-HMAC-SHA256\n" + ((String) s76.a("x-apm-timestamp", treeMap)) + '\n' + b(bArrDigest);
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
        StringBuilder sb = new StringBuilder("APM-HMAC-SHA256 Credential=");
        sb.append(str2);
        js1.s(sb, ",SignedHeaders=", strU, ",Signature=");
        byte[] bytes2 = str5.getBytes(charset);
        bytes2.getClass();
        byte[] bArrDoFinal = mac.doFinal(bytes2);
        bArrDoFinal.getClass();
        sb.append(b(bArrDoFinal));
        return sb.toString();
    }

    public static String b(byte[] bArr) {
        bArr.getClass();
        char[] cArr = new char[bArr.length * 2];
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            byte b2 = bArr[i2];
            int i4 = i3 + 1;
            int i5 = i3 * 2;
            cArr[i5] = "0123456789abcdef".charAt((b2 & 255) >>> 4);
            cArr[i5 + 1] = "0123456789abcdef".charAt(b2 & 15);
            i2++;
            i3 = i4;
        }
        return new String(cArr);
    }
}
