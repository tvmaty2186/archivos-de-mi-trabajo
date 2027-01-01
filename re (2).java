package io.adjoe.core.net;

import android.util.Pair;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class re implements m6 {
    public final String a;
    public final String b;
    public final String c;
    public final ze d;

    public re(Throwable th) {
        Collection collectionL0;
        th.getClass();
        List<String> listSplit = new Regex("\\.").split(th.getClass().getName(), 0);
        if (listSplit.isEmpty()) {
            collectionL0 = EmptyList.INSTANCE;
            break;
        }
        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            } else {
                collectionL0 = EmptyList.INSTANCE;
                break;
            }
        }
        String[] strArr = (String[]) collectionL0.toArray(new String[0]);
        String str = strArr[strArr.length - 1];
        StringBuilder sb = new StringBuilder();
        int length = strArr.length - 1;
        for (int i2 = 0; i2 < length; i2++) {
            if (i2 > 0) {
                sb.append('.');
            }
            sb.append(strArr[i2]);
        }
        Pair pair = new Pair(sb.toString(), str);
        Object obj = pair.first;
        obj.getClass();
        this.c = (String) obj;
        Object obj2 = pair.second;
        obj2.getClass();
        this.a = (String) obj2;
        this.b = th.getMessage();
        this.d = new ze(th);
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("type", this.a).put("value", this.b).put("stacktrace", this.d.a());
        String str = this.c;
        if (str != null && str.length() != 0) {
            jSONObjectPut.put("module", this.c);
        }
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }
}
