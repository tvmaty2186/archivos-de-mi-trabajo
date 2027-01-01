package defpackage;

import android.icu.util.ULocale;
import android.text.TextUtils;
import com.facebook.hermes.intl.JSRangeErrorException;
import com.facebook.hermes.intl.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xx5 {
    public ULocale a;
    public ULocale.Builder b = null;
    public boolean c = false;

    public xx5(ULocale uLocale) {
        this.a = uLocale;
    }

    public final void a() {
        if (this.c) {
            try {
                this.a = this.b.build();
                this.c = false;
            } catch (RuntimeException e) {
                throw new JSRangeErrorException(e.getMessage());
            }
        }
    }

    public final HashMap b() {
        a();
        HashMap map = new HashMap();
        Iterator<String> keywords = this.a.getKeywords();
        if (keywords != null) {
            while (keywords.hasNext()) {
                String next = keywords.next();
                HashMap map2 = a.b;
                map.put(map2.containsKey(next) ? (String) map2.get(next) : next, this.a.getKeywordValue(next));
            }
        }
        return map;
    }

    public final void c(String str, ArrayList arrayList) {
        a();
        if (this.b == null) {
            this.b = new ULocale.Builder().setLocale(this.a);
        }
        try {
            this.b.setUnicodeLocaleKeyword(str, TextUtils.join("-", arrayList));
            this.c = true;
        } catch (RuntimeException e) {
            throw new JSRangeErrorException(e.getMessage());
        }
    }
}
