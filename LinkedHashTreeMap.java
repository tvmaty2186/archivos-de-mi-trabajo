package io.adjoe.joshi;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.bl5;
import defpackage.c2;
import defpackage.cp;
import defpackage.d2;
import defpackage.el5;
import defpackage.gha;
import defpackage.j2b;
import defpackage.lz;
import defpackage.xla;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010&\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00020\u0004:\u0004YZ[\\B)\u0012 \b\u0002\u0010\b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J#\u0010\u0016\u001a\u00020\u00152\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ9\u0010\u001e\u001a\u00020\u000b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\"\u001a\u00020\u000b2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000f2\u0006\u0010!\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010%\u001a\u00020\u000b2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0002¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020\u000b2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010*\u001a\u00028\u0001H\u0016¢\u0006\u0004\b+\u0010,J\u001a\u0010-\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u0010\rJ\u0019\u00102\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b2\u0010.J+\u00104\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u00103\u001a\u00020\u0015¢\u0006\u0004\b4\u00105J+\u00108\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000f2\u000e\u00107\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u000306¢\u0006\u0004\b8\u00109J)\u0010;\u001a\u00020\u000b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f2\u0006\u0010:\u001a\u00020\u0015¢\u0006\u0004\b;\u0010#J%\u0010<\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b<\u0010\u0011R.\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u00078\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\b\u0010=\u0012\u0004\b>\u0010\rR*\u0010@\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000f0?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR \u0010B\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\"\u0010D\u001a\u00020\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010ER\u0016\u0010K\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010ER(\u0010M\u001a\u0014\u0018\u00010LR\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR(\u0010P\u001a\u0014\u0018\u00010OR\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR&\u0010X\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010V0R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010T¨\u0006]"}, d2 = {"Lio/adjoe/joshi/LinkedHashTreeMap;", "K", "V", "Lc2;", "Ljava/io/Serializable;", "Ljava/util/Comparator;", "", "Lkotlin/Comparator;", "comparator", "<init>", "(Ljava/util/Comparator;)V", "", "doubleCapacity", "()V", TJKeyValueStorageKt.KEY, "Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "findOrCreate", "(Ljava/lang/Object;)Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "findByObject", "a", "b", "", "equal", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "seed", "secondaryHash", "(I)I", "node", "replacement", "replaceInParent", "(Lio/adjoe/joshi/LinkedHashTreeMap$Node;Lio/adjoe/joshi/LinkedHashTreeMap$Node;)V", "unbalanced", "insert", "rebalance", "(Lio/adjoe/joshi/LinkedHashTreeMap$Node;Z)V", "root", "rotateLeft", "(Lio/adjoe/joshi/LinkedHashTreeMap$Node;)V", "rotateRight", "writeReplace", "()Ljava/lang/Object;", "value", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "containsKey", "(Ljava/lang/Object;)Z", "clear", "remove", "create", "find", "(Ljava/lang/Object;Z)Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "", "entry", "findByEntry", "(Ljava/util/Map$Entry;)Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "unlink", "removeInternal", "removeInternalByKey", "Ljava/util/Comparator;", "getComparator$annotations", "", "table", "[Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "header", "Lio/adjoe/joshi/LinkedHashTreeMap$Node;", TJAdUnitConstants.String.SIZE, "I", "getSize", "()I", "setSize", "(I)V", "modCount", "threshold", "Lio/adjoe/joshi/LinkedHashTreeMap$EntrySet;", "entrySet", "Lio/adjoe/joshi/LinkedHashTreeMap$EntrySet;", "Lio/adjoe/joshi/LinkedHashTreeMap$KeySet;", "keySet", "Lio/adjoe/joshi/LinkedHashTreeMap$KeySet;", "", "getKeys", "()Ljava/util/Set;", "keys", "", "getEntries", "entries", "EntrySet", "KeySet", "LinkedTreeMapIterator", "Node", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LinkedHashTreeMap<K, V> extends c2 implements Serializable {

    @NotNull
    private final Comparator<Object> comparator;

    @Nullable
    private LinkedHashTreeMap<K, V>.EntrySet entrySet;

    @NotNull
    private final Node<K, V> header;

    @Nullable
    private LinkedHashTreeMap<K, V>.KeySet keySet;
    private int modCount;
    private int size;

    @NotNull
    private Node<K, V>[] table;
    private int threshold;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\nR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lio/adjoe/joshi/LinkedHashTreeMap$KeySet;", "Ld2;", "<init>", "(Lio/adjoe/joshi/LinkedHashTreeMap;)V", "", "iterator", "()Ljava/util/Iterator;", "element", "", "contains", "(Ljava/lang/Object;)Z", "remove", "", "clear", "()V", "add", "", "getSize", "()I", TJAdUnitConstants.String.SIZE, "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class KeySet extends d2 {
        public KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(K element) {
            throw new NotImplementedError(null, 1, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object element) {
            return LinkedHashTreeMap.this.containsKey(element);
        }

        @Override // defpackage.d2
        public final int getSize() {
            return LinkedHashTreeMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @NotNull
        public final Iterator<K> iterator() {
            return new LinkedHashTreeMap$KeySet$iterator$1(LinkedHashTreeMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object element) {
            return LinkedHashTreeMap.this.removeInternalByKey(element) != null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b¦\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\t\u0010\r\u001a\u00020\u000eH\u0096\u0002J\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lio/adjoe/joshi/LinkedHashTreeMap$LinkedTreeMapIterator;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "(Lio/adjoe/joshi/LinkedHashTreeMap;)V", "expectedModCount", "", "lastReturned", "Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "next", "getNext", "()Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "setNext", "(Lio/adjoe/joshi/LinkedHashTreeMap$Node;)V", "hasNext", "", "nextNode", "remove", "", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public abstract class LinkedTreeMapIterator<T> implements Iterator<T>, bl5 {
        private int expectedModCount;

        @Nullable
        private Node<K, V> lastReturned;

        @Nullable
        private Node<K, V> next;

        public LinkedTreeMapIterator() {
            this.next = LinkedHashTreeMap.this.header.next;
            this.expectedModCount = LinkedHashTreeMap.this.modCount;
        }

        @Nullable
        public final Node<K, V> getNext() {
            return this.next;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.next != ((LinkedHashTreeMap) LinkedHashTreeMap.this).header;
        }

        @NotNull
        public final Node<K, V> nextNode() {
            Node<K, V> node = this.next;
            if (node == ((LinkedHashTreeMap) LinkedHashTreeMap.this).header) {
                gha.e();
                return null;
            }
            if (((LinkedHashTreeMap) LinkedHashTreeMap.this).modCount != this.expectedModCount) {
                cp.m();
                return null;
            }
            node.getClass();
            this.next = node.next;
            this.lastReturned = node;
            return node;
        }

        @Override // java.util.Iterator
        public final void remove() {
            LinkedHashTreeMap<K, V> linkedHashTreeMap = LinkedHashTreeMap.this;
            Node<K, V> node = this.lastReturned;
            if (node == null) {
                j2b.h("Required value was null.");
                return;
            }
            linkedHashTreeMap.removeInternal(node, true);
            this.lastReturned = null;
            this.expectedModCount = ((LinkedHashTreeMap) LinkedHashTreeMap.this).modCount;
        }

        public final void setNext(@Nullable Node<K, V> node) {
            this.next = node;
        }
    }

    public LinkedHashTreeMap(@Nullable Comparator<Object> comparator) {
        comparator = comparator == null ? LinkedHashTreeMapKt.NATURAL_ORDER : comparator;
        comparator.getClass();
        this.comparator = comparator;
        Node<K, V>[] nodeArr = new Node[16];
        this.table = nodeArr;
        this.header = new Node<>();
        this.threshold = (nodeArr.length / 4) + (nodeArr.length / 2);
    }

    private final void doubleCapacity() {
        Node<K, V>[] nodeArrDoubleCapacity = LinkedHashTreeMapKt.doubleCapacity(this.table);
        this.table = nodeArrDoubleCapacity;
        this.threshold = (nodeArrDoubleCapacity.length / 4) + (nodeArrDoubleCapacity.length / 2);
    }

    private final boolean equal(Object a, Object b) {
        if (a != b) {
            return a != null && a.equals(b);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Node<K, V> findByObject(Object key) {
        if (key != 0) {
            try {
                return find(key, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    private final Node<K, V> findOrCreate(K key) {
        return find(key, true);
    }

    private final void rebalance(Node<K, V> unbalanced, boolean insert) {
        while (unbalanced != null) {
            Node<K, V> node = unbalanced.left;
            Node<K, V> node2 = unbalanced.right;
            int i2 = node != null ? node.height : 0;
            int i3 = node2 != null ? node2.height : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                node2.getClass();
                Node<K, V> node3 = node2.left;
                Node<K, V> node4 = node2.right;
                int i5 = (node3 != null ? node3.height : 0) - (node4 != null ? node4.height : 0);
                if (i5 != -1 && (i5 != 0 || insert)) {
                    rotateRight(node2);
                }
                rotateLeft(unbalanced);
                if (insert) {
                    return;
                }
            } else if (i4 == 0) {
                unbalanced.height = i2 + 1;
                if (insert) {
                    return;
                }
            } else if (i4 != 2) {
                unbalanced.height = Math.max(i2, i3) + 1;
                if (!insert) {
                    return;
                }
            } else {
                node.getClass();
                Node<K, V> node5 = node.left;
                Node<K, V> node6 = node.right;
                int i6 = (node5 != null ? node5.height : 0) - (node6 != null ? node6.height : 0);
                if (i6 != 1 && (i6 != 0 || insert)) {
                    rotateLeft(node);
                }
                rotateRight(unbalanced);
                if (insert) {
                    return;
                }
            }
            unbalanced = unbalanced.parent;
        }
    }

    private final void replaceInParent(Node<K, V> node, Node<K, V> replacement) {
        Node<K, V> node2 = node.parent;
        node.parent = null;
        if (replacement != null) {
            replacement.parent = node2;
        }
        if (node2 == null) {
            int i2 = node.hash;
            Node<K, V>[] nodeArr = this.table;
            nodeArr[i2 & (nodeArr.length - 1)] = replacement;
        } else if (node2.left == node) {
            node2.left = replacement;
        } else {
            node2.right = replacement;
        }
    }

    private final void rotateLeft(Node<K, V> root) {
        Node<K, V> node = root.left;
        Node<K, V> node2 = root.right;
        node2.getClass();
        Node<K, V> node3 = node2.left;
        Node<K, V> node4 = node2.right;
        root.right = node3;
        if (node3 != null) {
            node3.parent = root;
        }
        replaceInParent(root, node2);
        node2.left = root;
        root.parent = node2;
        int iMax = Math.max(node != null ? node.height : 0, node3 != null ? node3.height : 0) + 1;
        root.height = iMax;
        node2.height = Math.max(iMax, node4 != null ? node4.height : 0) + 1;
    }

    private final void rotateRight(Node<K, V> root) {
        Node<K, V> node = root.left;
        Node<K, V> node2 = root.right;
        node.getClass();
        Node<K, V> node3 = node.left;
        Node<K, V> node4 = node.right;
        root.left = node4;
        if (node4 != null) {
            node4.parent = root;
        }
        replaceInParent(root, node);
        node.right = root;
        root.parent = node;
        int iMax = Math.max(node2 != null ? node2.height : 0, node4 != null ? node4.height : 0) + 1;
        root.height = iMax;
        node.height = Math.max(iMax, node3 != null ? node3.height : 0) + 1;
    }

    private final int secondaryHash(int seed) {
        int i2 = ((seed >>> 20) ^ (seed >>> 12)) ^ seed;
        return (i2 >>> 4) ^ ((i2 >>> 7) ^ i2);
    }

    private final Object writeReplace() {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Node<K, V>[] nodeArr = this.table;
        lz.m(0, nodeArr.length, null, nodeArr);
        setSize(0);
        this.modCount++;
        Node<K, V> node = this.header;
        Node<K, V> node2 = node.next;
        while (node2 != node) {
            node2.getClass();
            Node<K, V> node3 = node2.next;
            node2.prev = null;
            node2.next = null;
            node2 = node3;
        }
        node.prev = node;
        node.next = node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return findByObject(key) != null;
    }

    @Nullable
    public final Node<K, V> find(K key, boolean create) {
        Node<K, V> node;
        Comparable comparable;
        Comparator<Object> comparator = this.comparator;
        Node<K, V>[] nodeArr = this.table;
        int iCompareTo = 0;
        int iSecondaryHash = secondaryHash(key != null ? key.hashCode() : 0);
        int length = (nodeArr.length - 1) & iSecondaryHash;
        Node<K, V> node2 = nodeArr[length];
        if (node2 != null) {
            if (comparator == LinkedHashTreeMapKt.NATURAL_ORDER) {
                key.getClass();
                comparable = (Comparable) key;
            } else {
                comparable = null;
            }
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(node2.getKey()) : comparator.compare(key, node2.getKey());
                if (iCompareTo == 0) {
                    return node2;
                }
                Node<K, V> node3 = iCompareTo < 0 ? node2.left : node2.right;
                if (node3 == null) {
                    break;
                }
                node2 = node3;
            }
        }
        if (!create) {
            return null;
        }
        Node<K, V> node4 = this.header;
        if (node2 != null) {
            Node<K, V> node5 = node2;
            node = new Node<>(node5, key, iSecondaryHash, node4, node4.prev);
            if (iCompareTo < 0) {
                node5.left = node;
            } else {
                node5.right = node;
            }
            rebalance(node5, true);
        } else {
            if (comparator == LinkedHashTreeMapKt.NATURAL_ORDER && !(key instanceof Comparable)) {
                key.getClass();
                throw new ClassCastException(key.getClass().getName().concat(" is not Comparable"));
            }
            node = new Node<>(null, key, iSecondaryHash, node4, node4.prev);
            nodeArr[length] = node;
        }
        int size = size();
        setSize(size + 1);
        if (size > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return node;
    }

    @Nullable
    public final Node<K, V> findByEntry(@NotNull Map.Entry<?, ?> entry) {
        entry.getClass();
        Node<K, V> nodeFindByObject = findByObject(entry.getKey());
        if (nodeFindByObject == null || !equal(nodeFindByObject.mutableValue, entry.getValue())) {
            return null;
        }
        return nodeFindByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public V get(Object key) {
        Node<K, V> nodeFindByObject = findByObject(key);
        if (nodeFindByObject != null) {
            return nodeFindByObject.mutableValue;
        }
        return null;
    }

    @Override // defpackage.c2
    @NotNull
    public Set<Map.Entry<K, V>> getEntries() {
        LinkedHashTreeMap<K, V>.EntrySet entrySet = this.entrySet;
        if (entrySet != null) {
            return entrySet;
        }
        LinkedHashTreeMap<K, V>.EntrySet entrySet2 = new EntrySet();
        this.entrySet = entrySet2;
        return entrySet2;
    }

    @Override // defpackage.c2
    @NotNull
    public Set<K> getKeys() {
        LinkedHashTreeMap<K, V>.KeySet keySet = this.keySet;
        if (keySet != null) {
            return keySet;
        }
        LinkedHashTreeMap<K, V>.KeySet keySet2 = new KeySet();
        this.keySet = keySet2;
        return keySet2;
    }

    @Override // defpackage.c2
    public int getSize() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public V put(K key, V value) {
        Node<K, V> nodeFindOrCreate = findOrCreate(key);
        V v = nodeFindOrCreate.mutableValue;
        nodeFindOrCreate.mutableValue = value;
        return v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public V remove(Object key) {
        Node<K, V> nodeRemoveInternalByKey = removeInternalByKey(key);
        if (nodeRemoveInternalByKey != null) {
            return nodeRemoveInternalByKey.mutableValue;
        }
        return null;
    }

    public final void removeInternal(@NotNull Node<K, V> node, boolean unlink) {
        int i2;
        node.getClass();
        if (unlink) {
            Node<K, V> node2 = node.prev;
            node2.next = node.next;
            node.next.prev = node2;
            node.prev = null;
            node.next = null;
        }
        Node<K, V> node3 = node.left;
        Node<K, V> node4 = node.right;
        Node<K, V> node5 = node.parent;
        int i3 = 0;
        if (node3 == null || node4 == null) {
            if (node3 != null) {
                replaceInParent(node, node3);
                node.left = null;
            } else if (node4 != null) {
                replaceInParent(node, node4);
                node.right = null;
            } else {
                replaceInParent(node, null);
            }
            rebalance(node5, false);
            setSize(size() - 1);
            this.modCount++;
            return;
        }
        Node<K, V> nodeLast = node3.height > node4.height ? node3.last() : node4.first();
        removeInternal(nodeLast, false);
        Node<K, V> node6 = node.left;
        if (node6 != null) {
            i2 = node6.height;
            nodeLast.left = node6;
            node6.parent = nodeLast;
            node.left = null;
        } else {
            i2 = 0;
        }
        Node<K, V> node7 = node.right;
        if (node7 != null) {
            i3 = node7.height;
            nodeLast.right = node7;
            node7.parent = nodeLast;
            node.right = null;
        }
        nodeLast.height = Math.max(i2, i3) + 1;
        replaceInParent(node, nodeLast);
    }

    @Nullable
    public final Node<K, V> removeInternalByKey(@Nullable Object key) {
        Node<K, V> nodeFindByObject = findByObject(key);
        if (nodeFindByObject != null) {
            removeInternal(nodeFindByObject, true);
        }
        return nodeFindByObject;
    }

    public void setSize(int i2) {
        this.size = i2;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\n\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lio/adjoe/joshi/LinkedHashTreeMap$EntrySet;", "Ld2;", "", "<init>", "(Lio/adjoe/joshi/LinkedHashTreeMap;)V", "", "iterator", "()Ljava/util/Iterator;", "element", "", "contains", "(Ljava/util/Map$Entry;)Z", "remove", "", "clear", "()V", "add", "", "getSize", "()I", TJAdUnitConstants.String.SIZE, "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class EntrySet extends d2 {
        public EntrySet() {
        }

        public final boolean add(@NotNull Map.Entry<K, V> element) {
            element.getClass();
            throw new NotImplementedError(null, 1, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean contains(Object obj) {
            if (xla.i(obj)) {
                return contains((Map.Entry) obj);
            }
            return false;
        }

        @Override // defpackage.d2
        public final int getSize() {
            return LinkedHashTreeMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @NotNull
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new LinkedHashTreeMap$EntrySet$iterator$1(LinkedHashTreeMap.this);
        }

        public final boolean remove(@NotNull Map.Entry<K, V> element) {
            Node<K, V> nodeFindByEntry;
            element.getClass();
            if (!(element instanceof Node) || (nodeFindByEntry = LinkedHashTreeMap.this.findByEntry(element)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.removeInternal(nodeFindByEntry, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ /* synthetic */ boolean add(Object obj) {
            add((Map.Entry) obj);
            throw null;
        }

        public final boolean contains(@NotNull Map.Entry<K, V> element) {
            element.getClass();
            return LinkedHashTreeMap.this.findByEntry(element) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean remove(Object obj) {
            if (xla.i(obj)) {
                return remove((Map.Entry) obj);
            }
            return false;
        }
    }

    private static /* synthetic */ void getComparator$annotations() {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u0010\u0012\u0004\u0012\u0002H\u0001\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0003B\u0007\b\u0016¢\u0006\u0002\u0010\u0004BU\b\u0016\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0002\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0000\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0000¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0000J\b\u0010\u001b\u001a\u00020\bH\u0016J\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0000J\u0019\u0010\u001d\u001a\u0004\u0018\u00018\u00032\b\u0010\u001e\u001a\u0004\u0018\u00018\u0003H\u0016¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020!H\u0016R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00028\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\u0004\u0018\u00018\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0011R \u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R \u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00018\u0002X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R \u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\u0004\u0018\u00018\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000e¨\u0006\""}, d2 = {"Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "K", "V", "", "()V", "parent", TJKeyValueStorageKt.KEY, "hash", "", "next", "prev", "(Lio/adjoe/joshi/LinkedHashTreeMap$Node;Ljava/lang/Object;ILio/adjoe/joshi/LinkedHashTreeMap$Node;Lio/adjoe/joshi/LinkedHashTreeMap$Node;)V", TJAdUnitConstants.String.HEIGHT, "getKey", "()Ljava/lang/Object;", TtmlNode.LEFT, "mutableValue", "Ljava/lang/Object;", "realKey", TtmlNode.RIGHT, "value", "getValue", "equals", "", "other", "", "first", "hashCode", "last", "setValue", "newValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "toString", "", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Node<K, V> implements Map.Entry<K, V>, el5 {
        public final int hash;
        public int height;

        @Nullable
        public Node<K, V> left;

        @Nullable
        public V mutableValue;

        @Nullable
        public Node<K, V> next;

        @Nullable
        public Node<K, V> parent;

        @Nullable
        public Node<K, V> prev;

        @Nullable
        private K realKey;

        @Nullable
        public Node<K, V> right;

        public Node(@Nullable Node<K, V> node, K k, int i2, @NotNull Node<K, V> node2, @NotNull Node<K, V> node3) {
            node2.getClass();
            node3.getClass();
            this.parent = node;
            this.realKey = k;
            this.hash = i2;
            this.height = 1;
            this.next = node2;
            this.prev = node3;
            node3.next = this;
            node2.prev = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(@Nullable Object other) {
            boolean zB;
            boolean zB2;
            if (other instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) other;
                Object key = entry.getKey();
                Object value = entry.getValue();
                K k = this.realKey;
                if (k == null) {
                    zB = key == null;
                } else {
                    zB = Intrinsics.b(k, key);
                }
                if (zB) {
                    V v = this.mutableValue;
                    if (v == null) {
                        zB2 = value == null;
                    } else {
                        zB2 = Intrinsics.b(v, value);
                    }
                    if (zB2) {
                        return true;
                    }
                }
            }
            return false;
        }

        @NotNull
        public final Node<K, V> first() {
            Node<K, V> node = this.left;
            while (true) {
                Node<K, V> node2 = node;
                Node<K, V> node3 = this;
                this = node2;
                if (this == null) {
                    return node3;
                }
                node = this.left;
            }
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.realKey;
        }

        @Override // java.util.Map.Entry
        @Nullable
        public final V getValue() {
            return this.mutableValue;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k = this.realKey;
            int iHashCode = 0;
            int iHashCode2 = k != null ? k.hashCode() : 0;
            V v = this.mutableValue;
            if (v != null && v != null) {
                iHashCode = v.hashCode();
            }
            return iHashCode2 ^ iHashCode;
        }

        @NotNull
        public final Node<K, V> last() {
            Node<K, V> node = this.right;
            while (true) {
                Node<K, V> node2 = node;
                Node<K, V> node3 = this;
                this = node2;
                if (this == null) {
                    return node3;
                }
                node = this.right;
            }
        }

        @Override // java.util.Map.Entry
        @Nullable
        public final V setValue(@Nullable V newValue) {
            V v = this.mutableValue;
            this.mutableValue = newValue;
            return v;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.realKey);
            sb.append('=');
            sb.append(this.mutableValue);
            return sb.toString();
        }

        public Node() {
            this.realKey = null;
            this.hash = -1;
            this.prev = this;
            this.next = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LinkedHashTreeMap() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ LinkedHashTreeMap(Comparator comparator, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : comparator);
    }
}
