package kotlin.collections;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static ListBuilder a() {
        return new ListBuilder(0, 1, null);
    }

    public static List b(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    public static List c(ArrayList arrayList) {
        List listE = CollectionsKt___CollectionsKt.E(arrayList);
        Collections.shuffle(listE);
        return listE;
    }

    public static List d(ArrayList arrayList, SecureRandom secureRandom) {
        List listE = CollectionsKt___CollectionsKt.E(arrayList);
        Collections.shuffle(listE, secureRandom);
        return listE;
    }
}
