package io.adjoe.protection.core;

import com.applovin.shadow.okio.Utf8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w {
    private static final CountDownLatch a = new CountDownLatch(1);
    private static Pattern b = b();
    private static final Set<byte[]> c;
    private static final Set<byte[]> d;
    private static final Set<byte[]> e;
    public static final /* synthetic */ int f = 0;

    static {
        HashSet hashSet = new HashSet(Arrays.asList(new byte[]{-54, 94, -43, 82, 19, -31, -36, -69, -45, -74, 108, -118, 116, 18, 81, 61, 62, -62, -127, -39, -108, -3, 32, 103, 29, -90, -125, -44, 84, -124, -86, 45}, new byte[]{-40, -80, 46, 110, 48, -6, 52, 35, -100, 113, 108, 23, 6, 78, 96, 7, 21, 50, -105, -124, -8, -71, 44, 117, 52, -36, -4, -49, -17, 3, -123, 113}, new byte[]{-49, -17, -27, 57, 96, 77, -37, -41, -69, 78, 41, 104, 40, 36, -13, -92, 10, -50, -87, 49, -121, 103, 115, -36, -95, -23, -103, -5, -34, -34, 102, -108}, new byte[]{65, -72, -105, 4, 119, 75, -57, 60, 94, -107, 64, -20, 71, -38, 78, -70, -12, 58, 98, -57, 73, 53, -32, 78, -59, -20, -123, 87, -96, 41, -3, 1}, new byte[]{60, -85, -58, -33, 41, 99, 37, 119, -20, -99, -119, -88, 120, -109, -71, -90, -64, -4, 9, 53, -72, -12, 52, -114, 9, -1, -50, -34, 80, -41, -76, -38}, new byte[]{-108, -28, 5, 95, 111, 5, 54, 8, -108, -126, -72, 17, 49, 92, 38, 90, -24, -27, -117, -3, 121, -90, -8, -70, -120, 86, -21, -13, 10, 19, -55, 47}, new byte[]{99, 11, -119, 115, 41, 3, 109, 24, 79, 23, 36, 65, 5, -38, -96, 96, -15, -4, -30, 80, -90, -111, 105, 6, -116, 43, -13, -53, 28, 125, 47, 69}, new byte[]{120, -120, 85, 33, 33, 20, -128, -83, -47, -6, 116, -55, -7, 49, -43, -67, Utf8.REPLACEMENT_BYTE, -3, -44, 14, -1, 44, -38, -101, 82, 56, -17, 7, -67, -66, 119, 28}, new byte[]{-87, -66, 98, 26, 54, 112, -124, 73, 102, -29, 92, -73, 50, 110, -107, -9, -48, -62, 45, 62, 114, -58, -104, 31, -14, 4, -85, 117, -64, -101, -39, -11}, new byte[]{-116, 101, -11, 65, 61, 78, -103, -110, 107, 106, -93, -116, 37, -19, 13, -49, 112, -51, 124, 74, -83, 106, -64, -105, 46, -71, -87, -96, 24, -74, -105, 117}, new byte[]{-3, -57, 122, -128, 58, 10, 48, -16, -72, -10, -8, 12, -23, 7, -128, 113, 83, 61, -75, -30, 102, 20, -99, -15, -41, 17, -27, 15, 51, 60, -85, 117}, new byte[]{-126, 2, 61, 94, -30, -107, -55, 117, 39, -74, -112, -18, 122, 56, 106, 56, 47, 4, 106, 96, -66, -87, -16, -90, 105, 126, 15, -116, 48, -64, 5, -4}, new byte[]{115, 119, -40, 126, 71, 30, 108, -119, -23, 12, -105, 104, -22, 9, 107, 9, 39, 126, -69, 26, -3, -94, 59, -71, 61, 88, -94, -56, -65, -125, -101, -72}, new byte[]{81, 28, 31, -78, 6, -123, -47, 33, -107, -21, -1, -7, -86, 110, 56, -75, 36, 111, 2, -34, -41, 104, 76, -11, -37, 20, 74, -76, -13, -22, 92, 27}, new byte[]{99, -44, 40, 80, 78, 85, -18, -100, -18, -14, 61, -51, 76, 15, -15, 110, 104, 124, -13, 122, -53, -82, -8, -30, 118, -67, -100, -77, 21, -27, -28, -101}, new byte[]{-3, -90, -34, -75, 93, 9, -46, -24, 48, -43, 125, 25, -10, -59, 116, -1, 83, 43, 100, 121, -71, -43, -90, 121, 60, -107, 28, -41, -57, -98, 57, 98}, new byte[]{117, -94, Utf8.REPLACEMENT_BYTE, 92, 11, 102, -8, 41, 49, 19, 40, 75, -120, -70, 65, -87, 110, 38, -57, -43, 47, 47, 53, 3, 11, 108, -53, 12, -36, -16, 61, 44}, new byte[]{26, -121, -82, -110, 89, 61, 99, 110, 27, 70, 110, -107, 5, 69, -6, -5, 34, 116, -7, -82, 78, -122, 106, 30, 95, -107, 50, -44, 56, 70, -83, 122}, new byte[]{-10, 24, 31, 56, 97, 31, 19, 108, 20, -108, -33, 41, -102, -99, 124, -55, 77, -65, Utf8.REPLACEMENT_BYTE, -8, -59, -85, 4, -66, -120, 22, 19, -61, -53, -36, 25, 100}, new byte[]{121, -112, -29, -109, 22, 7, 95, -77, -49, -6, 94, -48, 119, -89, 0, 41, 104, 124, 27, -78, 111, -17, -115, 21, 79, 103, -111, 49, 27, 7, 71, -66}, new byte[]{18, 70, 20, 23, -30, 101, 66, -101, 127, -85, 71, -127, 125, -38, -71, 86, 56, 52, -41, -22, 12, -62, -72, 13, -113, 113, 111, -75, -36, -38, 122, -88}, new byte[]{107, -60, 29, 57, -23, -37, 125, 105, -54, 59, -14, 36, -116, 27, 62, -45, 23, -40, 14, -21, -42, 24, 89, 124, 124, 72, -105, 34, 39, 64, 34, 127}));
        c = hashSet;
        d = new HashSet(Arrays.asList(new byte[]{-31, 22, 70, 111, 79, -32, 2, -109, -123, 102, -9, -78, 82, -104, 93, -75, -66, 97, 67, -7, 36, 124, 113, 11, 127, -13, 105, -96, -62, -55, 5, 5}, new byte[]{-111, 87, 88, 79, 120, 2, 112, -52, -80, 83, -107, 8, 123, 7, 98, 120, 5, -128, -80, -2, 4, 16, -60, -123, -82, 93, -126, 77, -94, -117, -65, 34}, new byte[]{-18, -32, 96, -58, Utf8.REPLACEMENT_BYTE, 29, 100, -71, 61, 51, -72, -120, -74, -9, 86, Utf8.REPLACEMENT_BYTE, -1, 10, 79, 86, -46, 97, 40, -104, Utf8.REPLACEMENT_BYTE, 126, 41, -15, -54, 33, 83, -110}, new byte[]{-122, -100, 104, -97, -82, -55, 45, 116, 82, 77, 50, 48, 101, -111, 28, -40, 66, -68, 36, -115, 68, -79, -97, 71, 89, -125, 102, -4, -127, -62, -51, -67}, new byte[]{-125, -119, -99, -18, 60, -63, 107, -120, -66, 55, 109, -92, 93, -121, -124, -114, -25, -110, 108, 33, 40, -120, 20, 125, 92, -54, 51, 58, 100, -108, -83, 55}, new byte[]{22, -45, 59, -105, -89, -1, -110, -93, -103, 17, -28, -98, -19, 100, 65, 55, 18, 61, -65, 112, 116, -98, -113, 109, 122, 125, -96, 59, 26, -80, 114, -80}, new byte[]{127, 2, 16, 50, 83, -70, 57, 61, Utf8.REPLACEMENT_BYTE, 50, -83, 54, -71, -82, -104, 68, 17, -86, 104, 113, -26, 10, -101, -49, -99, 54, 35, -50, -54, -24, 17, 100}, new byte[]{-39, 77, -19, -9, 70, 37, -7, -74, -6, -109, 120, -124, 124, 47, -28, 106, -103, -102, -65, -46, 101, -122, 22, -126, 7, 52, -65, -25, -115, -61, 87, -37}, new byte[]{13, 31, -68, -114, -60, -100, 88, -43, -24, 88, -26, -127, -49, 34, 18, -122, -82, -19, -98, -77, 41, 71, 62, 111, 56, -101, 30, 118, -124, 106, -122, -21}, new byte[]{-24, -34, -21, -60, 84, -125, -73, -31, -75, -109, 75, -32, -49, 16, -13, -33, -106, 121, -27, 0, -52, -22, -84, 110, 111, 94, 121, 15, 106, -34, 52, 65}, new byte[]{-76, -124, 52, 28, -120, 74, -3, -96, 21, -126, -54, -51, 55, -2, 55, -19, 15, -34, 54, -89, 25, 23, -120, 1, -31, 36, 17, -87, -18, 22, -59, -68}, new byte[]{6, -54, -126, -86, 8, 81, -8, 109, 65, 40, 74, -11, -26, -77, -47, 0, -59, -5, -94, 84, -83, 93, -108, 61, -24, 87, 126, 94, 119, 56, -21, -96}, new byte[]{-116, -77, -56, 118, 26, -119, -48, 109, 44, 121, 105, -127, -55, -66, -4, 57, 46, 33, 76, 40, -111, -97, 30, -22, -15, -1, 38, -81, -22, 50, -119, -44}, new byte[]{25, -34, 51, 15, 84, 14, -18, 116, -75, 56, 102, 9, 116, 61, 124, -48, 110, 42, 55, -108, 45, -68, -26, 25, 117, 23, 113, -47, -53, -97, 43, 48}));
        e = Collections.synchronizedSet(new HashSet(hashSet));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashSet, java.util.Set<byte[]>] */
    public static boolean a(String str) {
        try {
            a.await();
        } catch (InterruptedException unused) {
            a.countDown();
        }
        String lowerCase = str.trim().toLowerCase();
        byte[] bArrA = p.a(lowerCase);
        if (d.contains(bArrA)) {
            return false;
        }
        Set<byte[]> set = e;
        if (set.contains(bArrA)) {
            return true;
        }
        if (!b.matcher(lowerCase).find()) {
            return false;
        }
        set.add(bArrA);
        return true;
    }

    private static Pattern b() {
        return Pattern.compile(p.a(new byte[]{-44, -22, 106, -28, -36, 77, 75, -118, -69, -37, -70, 25, -80, -70, 123, 103, 123, -127, 3, -52, 94, 76, 46, 18, 96, 40, 9, 47, -113, 24, 15, -22, 80, -90, -42, 33, -29, 84, 102}, new byte[]{10, 36, -58, 48, -123, 102, -38, 59, 99, 74, 125, -106, -99, -112, -77, -110, -118, -30, -47, 9, -66, -59, -72, 14, 65, 66, 36, -28, -47, -6, -48, -67, 56, -92, 124, -21, 102, 91, 1}));
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.HashSet, java.util.Set<byte[]>] */
    public static void b(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ENGLISH);
            if (p.a.matcher(lowerCase).matches()) {
                c.add(j.a(lowerCase));
            }
        }
        e.addAll(c);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.HashSet, java.util.Set<byte[]>] */
    public static void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ENGLISH);
            if (p.a.matcher(lowerCase).matches()) {
                d.add(j.a(lowerCase));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class a {
        public final void a(JSONObject jSONObject) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("allow_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i2);
                    if (strOptString != null && !strOptString.isEmpty()) {
                        arrayList.add(strOptString);
                    }
                }
                w.a(arrayList);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("deny_list");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                ArrayList arrayList2 = new ArrayList(jSONArrayOptJSONArray2.length());
                for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i3);
                    if (strOptString2 != null && !strOptString2.isEmpty()) {
                        arrayList2.add(strOptString2);
                    }
                }
                w.b(arrayList2);
            }
            try {
                String strOptString3 = jSONObject.optString("regex");
                if (!strOptString3.isEmpty()) {
                    String[] strArrSplit = strOptString3.split(":");
                    if (strArrSplit.length == 2) {
                        String str = strArrSplit[0];
                        Pattern unused = w.b = Pattern.compile(p.a(j.a(strArrSplit[1]), j.a(str)));
                    }
                }
            } catch (IllegalArgumentException e) {
                if (e instanceof PatternSyntaxException) {
                    int i4 = w.f;
                }
            }
            w.a.countDown();
        }

        public final void a(Exception exc) {
            int i2 = w.f;
            Objects.toString(exc);
            w.a.countDown();
        }
    }
}
