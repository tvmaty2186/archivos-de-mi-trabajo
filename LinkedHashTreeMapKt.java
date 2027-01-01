package io.adjoe.joshi;

import defpackage.v54;
import java.util.Comparator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aI\u0010\u0005\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t\u0018\u00010\u00070\u0006\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\t2\u001a\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t\u0018\u00010\u00070\u0006H\u0000¢\u0006\u0002\u0010\u000b\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0003\u0010\u0004¨\u0006\f"}, d2 = {"NATURAL_ORDER", "Ljava/util/Comparator;", "", "getNATURAL_ORDER$annotations", "()V", "doubleCapacity", "", "Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "K", "V", "oldTable", "([Lio/adjoe/joshi/LinkedHashTreeMap$Node;)[Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "core"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class LinkedHashTreeMapKt {

    @NotNull
    private static final Comparator<Object> NATURAL_ORDER = new v54(4);

    /* JADX INFO: Access modifiers changed from: private */
    public static final int NATURAL_ORDER$lambda$0(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return ((Comparable) obj).compareTo(obj2);
    }

    @NotNull
    public static final <K, V> LinkedHashTreeMap.Node<K, V>[] doubleCapacity(@NotNull LinkedHashTreeMap.Node<K, V>[] nodeArr) {
        nodeArr.getClass();
        int length = nodeArr.length;
        LinkedHashTreeMap.Node<K, V>[] nodeArr2 = new LinkedHashTreeMap.Node[length * 2];
        AvlIterator avlIterator = new AvlIterator();
        AvlBuilder avlBuilder = new AvlBuilder();
        AvlBuilder avlBuilder2 = new AvlBuilder();
        for (int i2 = 0; i2 < length; i2++) {
            LinkedHashTreeMap.Node<K, V> node = nodeArr[i2];
            if (node != null) {
                avlIterator.reset(node);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    LinkedHashTreeMap.Node<K, V> next = avlIterator.next();
                    if (next == null) {
                        break;
                    }
                    if ((next.hash & length) == 0) {
                        i3++;
                    } else {
                        i4++;
                    }
                }
                avlBuilder.reset(i3);
                avlBuilder2.reset(i4);
                avlIterator.reset(node);
                while (true) {
                    LinkedHashTreeMap.Node<K, V> next2 = avlIterator.next();
                    if (next2 == null) {
                        break;
                    }
                    if ((next2.hash & length) == 0) {
                        avlBuilder.add(next2);
                    } else {
                        avlBuilder2.add(next2);
                    }
                }
                nodeArr2[i2] = i3 > 0 ? avlBuilder.root() : null;
                nodeArr2[i2 + length] = i4 > 0 ? avlBuilder2.root() : null;
            }
        }
        return nodeArr2;
    }

    private static /* synthetic */ void getNATURAL_ORDER$annotations() {
    }
}
