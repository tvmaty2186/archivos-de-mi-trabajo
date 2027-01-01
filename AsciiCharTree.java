package io.ktor.http.cio.internals;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.qh1;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/http/cio/internals/AsciiCharTree;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Node", "Companion", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AsciiCharTree<T> {
    public static final Companion b = new Companion(0);
    public final Node a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/cio/internals/AsciiCharTree$Node;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Node<T> {
        public final char a;
        public final List b;
        public final ArrayList c;
        public final Node[] d;

        /* JADX WARN: Multi-variable type inference failed */
        public Node(char c, List list, ArrayList arrayList) {
            list.getClass();
            this.a = c;
            this.b = list;
            this.c = arrayList;
            Node[] nodeArr = new Node[256];
            for (int i2 = 0; i2 < 256; i2++) {
                ArrayList arrayList2 = this.c;
                int size = arrayList2.size();
                Object obj = null;
                boolean z = false;
                int i3 = 0;
                Object obj2 = null;
                while (true) {
                    if (i3 >= size) {
                        if (!z) {
                            break;
                        }
                        obj = obj2;
                        break;
                    } else {
                        Object obj3 = arrayList2.get(i3);
                        i3++;
                        if (((Node) obj3).a == i2) {
                            if (z) {
                                break;
                            }
                            z = true;
                            obj2 = obj3;
                        }
                    }
                }
                nodeArr[i2] = obj;
            }
            this.d = nodeArr;
        }
    }

    public AsciiCharTree(Node node) {
        this.a = node;
    }

    public static List a(AsciiCharTree asciiCharTree, CharArrayBuilder charArrayBuilder, int i2, int i3, Function2 function2) {
        asciiCharTree.getClass();
        if (charArrayBuilder.g == 0) {
            zg0.p("Couldn't search in char tree for empty string");
            return null;
        }
        Node node = asciiCharTree.a;
        while (i2 < i3) {
            char cCharAt = charArrayBuilder.charAt(i2);
            if (((Boolean) function2.invoke(Character.valueOf(cCharAt), Integer.valueOf(cCharAt))).booleanValue()) {
                break;
            }
            node = node.d[cCharAt];
            if (node == null) {
                return EmptyList.INSTANCE;
            }
            i2++;
        }
        return node.b;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/cio/internals/AsciiCharTree$Companion;", "", "<init>", "()V", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static AsciiCharTree a(List list, Function1 function1, Function2 function2) {
            T next;
            list.getClass();
            List list2 = list;
            Iterator<T> it = list2.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Comparable comparable = (Comparable) function1.invoke(next);
                    do {
                        T next2 = it.next();
                        Comparable comparable2 = (Comparable) function1.invoke(next2);
                        if (comparable.compareTo(comparable2) < 0) {
                            next = next2;
                            comparable = comparable2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            if (next == null) {
                qh1.d("Unable to build char tree from an empty list");
                return null;
            }
            ((Number) function1.invoke(next)).intValue();
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (((Number) function1.invoke(it2.next())).intValue() == 0) {
                        zg0.p("There should be no empty entries");
                        return null;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            b(arrayList, list, 0, function1, function2);
            arrayList.trimToSize();
            return new AsciiCharTree(new Node((char) 0, EmptyList.INSTANCE, arrayList));
        }

        public static void b(ArrayList arrayList, List list, int i2, Function1 function1, Function2 function2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (T t : list) {
                Character ch = (Character) function2.invoke(t, Integer.valueOf(i2));
                ch.getClass();
                Object arrayList2 = linkedHashMap.get(ch);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(ch, arrayList2);
                }
                ((List) arrayList2).add(t);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                char cCharValue = ((Character) entry.getKey()).charValue();
                List list2 = (List) entry.getValue();
                int i3 = i2 + 1;
                ArrayList arrayList3 = new ArrayList();
                Companion companion = AsciiCharTree.b;
                List list3 = list2;
                ArrayList arrayList4 = new ArrayList();
                for (T t2 : list3) {
                    if (((Number) function1.invoke(t2)).intValue() > i3) {
                        arrayList4.add(t2);
                    }
                }
                companion.getClass();
                b(arrayList3, arrayList4, i3, function1, function2);
                arrayList3.trimToSize();
                ArrayList arrayList5 = new ArrayList();
                for (T t3 : list3) {
                    if (((Number) function1.invoke(t3)).intValue() == i3) {
                        arrayList5.add(t3);
                    }
                }
                arrayList.add(new Node(cCharValue, arrayList5, arrayList3));
            }
        }

        private Companion() {
        }
    }
}
