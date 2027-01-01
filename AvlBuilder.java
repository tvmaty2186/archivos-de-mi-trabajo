package io.adjoe.joshi;

import com.tapjoy.TJAdUnitConstants;
import defpackage.j2b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nJ\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006J\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lio/adjoe/joshi/AvlBuilder;", "K", "V", "", "()V", "leavesSkipped", "", "leavesToSkip", TJAdUnitConstants.String.SIZE, "stack", "Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "add", "", "node", "reset", "targetSize", "root", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AvlBuilder<K, V> {
    private int leavesSkipped;
    private int leavesToSkip;
    private int size;

    @Nullable
    private LinkedHashTreeMap.Node<K, V> stack;

    public final void add(@NotNull LinkedHashTreeMap.Node<K, V> node) {
        node.getClass();
        node.right = null;
        node.parent = null;
        node.left = null;
        node.height = 1;
        int i2 = this.leavesToSkip;
        if (i2 > 0) {
            int i3 = this.size;
            if ((i3 & 1) == 0) {
                this.size = i3 + 1;
                this.leavesToSkip = i2 - 1;
                this.leavesSkipped++;
            }
        }
        node.parent = this.stack;
        this.stack = node;
        int i4 = this.size;
        int i5 = i4 + 1;
        this.size = i5;
        int i6 = this.leavesToSkip;
        if (i6 > 0 && (i5 & 1) == 0) {
            this.size = i4 + 2;
            this.leavesToSkip = i6 - 1;
            this.leavesSkipped++;
        }
        int i7 = 4;
        while (true) {
            int i8 = i7 - 1;
            if ((this.size & i8) != i8) {
                return;
            }
            int i9 = this.leavesSkipped;
            if (i9 == 0) {
                LinkedHashTreeMap.Node<K, V> node2 = this.stack;
                node2.getClass();
                LinkedHashTreeMap.Node<K, V> node3 = node2.parent;
                node3.getClass();
                LinkedHashTreeMap.Node<K, V> node4 = node3.parent;
                node4.getClass();
                node3.parent = node4.parent;
                this.stack = node3;
                node3.left = node4;
                node3.right = node2;
                node3.height = node2.height + 1;
                node4.parent = node3;
                node2.parent = node3;
            } else if (i9 == 1) {
                LinkedHashTreeMap.Node<K, V> node5 = this.stack;
                node5.getClass();
                LinkedHashTreeMap.Node<K, V> node6 = node5.parent;
                node6.getClass();
                this.stack = node6;
                node6.right = node5;
                node6.height = node5.height + 1;
                node5.parent = node6;
                this.leavesSkipped = 0;
            } else if (i9 == 2) {
                this.leavesSkipped = 0;
            }
            i7 *= 2;
        }
    }

    public final void reset(int targetSize) {
        this.leavesToSkip = ((Integer.highestOneBit(targetSize) * 2) - 1) - targetSize;
        this.size = 0;
        this.leavesSkipped = 0;
        this.stack = null;
    }

    @NotNull
    public final LinkedHashTreeMap.Node<K, V> root() {
        LinkedHashTreeMap.Node<K, V> node = this.stack;
        node.getClass();
        if (node.parent == null) {
            return node;
        }
        j2b.h("Check failed.");
        return null;
    }
}
