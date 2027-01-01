package com.crazymaple.im.model;

import com.crazymaple.im.internal.protocol.Protocol;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.lz;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007J)\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0006\"\u00020\nH\u0007¢\u0006\u0002\u0010\u0013J\"\u0010\u0014\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J%\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\n2\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006H\u0002¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007J\u0018\u0010\u001b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007J)\u0010\u001c\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0006\"\u00020\nH\u0007¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0007J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0007J!\u0010 \u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0007J-\u0010!\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0006H\u0002¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007¨\u0006$"}, d2 = {"Lcom/crazymaple/im/model/FilterNodeBuilder;", "", "()V", "and", "Lcom/crazymaple/im/model/FilterNode;", "nodes", "", "([Lcom/crazymaple/im/model/FilterNode;)Lcom/crazymaple/im/model/FilterNode;", "contains", TJKeyValueStorageKt.KEY, "", "value", "endsWith", "eq", "exists", "gt", "gte", "in", "values", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/crazymaple/im/model/FilterNode;", "leaf", "cmp", "logical", "op", "(Ljava/lang/String;[Lcom/crazymaple/im/model/FilterNode;)Lcom/crazymaple/im/model/FilterNode;", "lt", "lte", "neq", "nin", "not", "node", "notExists", "or", "set", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lcom/crazymaple/im/model/FilterNode;", "startsWith", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FilterNodeBuilder {

    @NotNull
    public static final FilterNodeBuilder INSTANCE = new FilterNodeBuilder();

    private FilterNodeBuilder() {
    }

    @NotNull
    public static final FilterNode and(@NotNull FilterNode... nodes) {
        nodes.getClass();
        return INSTANCE.logical("and", nodes);
    }

    @NotNull
    public static final FilterNode contains(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        return INSTANCE.leaf(key, "ct", value);
    }

    @NotNull
    public static final FilterNode endsWith(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        return INSTANCE.leaf(key, "ew", value);
    }

    @NotNull
    public static final FilterNode eq(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        return INSTANCE.leaf(key, "eq", value);
    }

    @NotNull
    public static final FilterNode exists(@NotNull String key) {
        key.getClass();
        return INSTANCE.leaf(key, "ex", null);
    }

    @NotNull
    public static final FilterNode gt(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        return INSTANCE.leaf(key, "gt", value);
    }

    @NotNull
    public static final FilterNode gte(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        return INSTANCE.leaf(key, "gte", value);
    }

    @NotNull
    public static final FilterNode in(@NotNull String key, @NotNull String... values) {
        key.getClass();
        values.getClass();
        return INSTANCE.set(key, "in", values);
    }

    private final FilterNode leaf(String key, String cmp, String value) {
        Protocol.FilterNode.Builder cmp2 = Protocol.FilterNode.newBuilder().setKey(key).setCmp(cmp);
        if (value != null) {
            cmp2.setVal(value);
        }
        Protocol.FilterNode filterNodeBuild = cmp2.build();
        filterNodeBuild.getClass();
        return new FilterNode(filterNodeBuild);
    }

    private final FilterNode logical(String op, FilterNode[] nodes) {
        Protocol.FilterNode.Builder op2 = Protocol.FilterNode.newBuilder().setOp(op);
        for (FilterNode filterNode : nodes) {
            op2.addNodes(filterNode.getNode());
        }
        Protocol.FilterNode filterNodeBuild = op2.build();
        filterNodeBuild.getClass();
        return new FilterNode(filterNodeBuild);
    }

    @NotNull
    public static final FilterNode lt(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        return INSTANCE.leaf(key, "lt", value);
    }

    @NotNull
    public static final FilterNode lte(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        return INSTANCE.leaf(key, "lte", value);
    }

    @NotNull
    public static final FilterNode neq(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        return INSTANCE.leaf(key, "neq", value);
    }

    @NotNull
    public static final FilterNode nin(@NotNull String key, @NotNull String... values) {
        key.getClass();
        values.getClass();
        return INSTANCE.set(key, "nin", values);
    }

    @NotNull
    public static final FilterNode not(@NotNull FilterNode node) {
        node.getClass();
        return INSTANCE.logical("not", new FilterNode[]{node});
    }

    @NotNull
    public static final FilterNode notExists(@NotNull String key) {
        key.getClass();
        return INSTANCE.leaf(key, "nex", null);
    }

    @NotNull
    public static final FilterNode or(@NotNull FilterNode... nodes) {
        nodes.getClass();
        return INSTANCE.logical("or", nodes);
    }

    private final FilterNode set(String key, String cmp, String[] values) {
        Protocol.FilterNode.Builder cmp2 = Protocol.FilterNode.newBuilder().setKey(key).setCmp(cmp);
        cmp2.addAllVals(lz.d(values));
        Protocol.FilterNode filterNodeBuild = cmp2.build();
        filterNodeBuild.getClass();
        return new FilterNode(filterNodeBuild);
    }

    @NotNull
    public static final FilterNode startsWith(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        return INSTANCE.leaf(key, "sw", value);
    }
}
