package defpackage;

import android.os.Bundle;
import com.facebook.internal.g1;
import com.tapjoy.TJKeyValueStorageKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class nw9 {
    public static boolean b;
    public static final nw9 a = new nw9();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();

    public static final void d(Bundle bundle) {
        int i2;
        nw9 nw9Var = a;
        HashMap map = d;
        if (st1.a.contains(nw9.class)) {
            return;
        }
        try {
            if (b && bundle != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    i2 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    String next = it.next();
                    String strValueOf = String.valueOf(bundle.get(next));
                    HashMap map2 = c;
                    boolean z = map2.get(next) != null;
                    boolean z2 = map.get(next) != null;
                    if (z || z2) {
                        Set set = (Set) map2.get(next);
                        if (!st1.a.contains(nw9Var) && set != null) {
                            try {
                                Set set2 = set;
                                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                    Iterator it2 = set2.iterator();
                                    while (it2.hasNext()) {
                                        if (new Regex((String) it2.next()).matches(strValueOf)) {
                                            i2 = 1;
                                            break;
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                st1.a(nw9Var, th);
                            }
                        }
                        boolean zB = nw9Var.b(strValueOf, (Set) map.get(next));
                        if (i2 == 0 && !zB) {
                            next.getClass();
                            arrayList.add(next);
                        }
                    }
                    st1.a(nw9.class, th);
                }
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    bundle.remove((String) obj);
                }
            }
        } catch (Throwable th2) {
            st1.a(nw9.class, th2);
        }
    }

    public final void a(JSONArray jSONArray) {
        HashMap map = c;
        HashMap map2 = d;
        if (st1.a.contains(this) || jSONArray == null) {
            return;
        }
        try {
            if (b) {
                return;
            }
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                String string = jSONObject.getString(TJKeyValueStorageKt.KEY);
                if (string != null && string.length() != 0) {
                    try {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                        int length2 = jSONArray2.length();
                        for (int i3 = 0; i3 < length2; i3++) {
                            boolean z = jSONArray2.getJSONObject(i3).getBoolean("require_exact_match");
                            HashSet hashSetC = c(jSONArray2.getJSONObject(i3).getJSONArray("potential_matches"));
                            if (z) {
                                HashSet hashSet = (HashSet) map2.get(string);
                                if (hashSet != null) {
                                    hashSet.addAll(hashSetC);
                                    hashSetC = hashSet;
                                }
                                map2.put(string, hashSetC);
                            } else {
                                HashSet hashSet2 = (HashSet) map.get(string);
                                if (hashSet2 != null) {
                                    hashSet2.addAll(hashSetC);
                                    hashSetC = hashSet2;
                                }
                                map.put(string, hashSetC);
                            }
                        }
                    } catch (Exception unused) {
                        map2.remove(string);
                        map.remove(string);
                    }
                }
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final boolean b(String str, Set set) {
        if (!st1.a.contains(this) && set != null) {
            try {
                Set<String> set2 = set;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    for (String str2 : set2) {
                        Locale locale = Locale.ROOT;
                        String lowerCase = str2.toLowerCase(locale);
                        lowerCase.getClass();
                        String lowerCase2 = str.toLowerCase(locale);
                        lowerCase2.getClass();
                        if (lowerCase.equals(lowerCase2)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                st1.a(this, th);
            }
        }
        return false;
    }

    public final HashSet c(JSONArray jSONArray) {
        try {
            if (st1.a.contains(this)) {
                return null;
            }
            try {
                HashSet hashSetF = g1.f(jSONArray);
                return hashSetF == null ? new HashSet() : hashSetF;
            } catch (Exception unused) {
                return new HashSet();
            }
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }
}
