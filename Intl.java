package com.facebook.hermes.intl;

import android.icu.lang.UCharacter;
import defpackage.iw6;
import defpackage.jx6;
import defpackage.ox2;
import defpackage.xx5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@ox2
public class Intl {
    @ox2
    public static List<String> getCanonicalLocales(List<String> list) throws JSRangeErrorException {
        if (list.size() == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str == null) {
                throw new JSRangeErrorException("Incorrect locale information provided");
            }
            if (str.isEmpty()) {
                throw new JSRangeErrorException("Incorrect locale information provided");
            }
            xx5 xx5VarL = jx6.l(str);
            xx5VarL.a();
            String languageTag = xx5VarL.a.toLanguageTag();
            if (!languageTag.isEmpty() && !arrayList.contains(languageTag)) {
                arrayList.add(languageTag);
            }
        }
        return arrayList;
    }

    @ox2
    public static String toLocaleLowerCase(List<String> list, String str) throws JSRangeErrorException {
        xx5 xx5Var = (xx5) iw6.j((String[]) list.toArray(new String[list.size()])).b;
        xx5Var.a();
        return UCharacter.toLowerCase(xx5Var.a, str);
    }

    @ox2
    public static String toLocaleUpperCase(List<String> list, String str) throws JSRangeErrorException {
        xx5 xx5Var = (xx5) iw6.j((String[]) list.toArray(new String[list.size()])).b;
        xx5Var.a();
        return UCharacter.toUpperCase(xx5Var.a, str);
    }
}
