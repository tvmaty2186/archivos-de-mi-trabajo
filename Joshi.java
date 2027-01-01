package io.adjoe.joshi;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.ho3;
import defpackage.iy;
import defpackage.j2b;
import defpackage.kd4;
import defpackage.qh1;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.internal.Util;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0004\u001b\u001c\u001d\u001eB\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0007\"\u0004\b\u0000\u0010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0014J\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0007\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u00020\u0015J$\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0007\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u0018\u001a\u00020\u0003J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0007\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0015R:\u0010\u0005\u001a.\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u0006j\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000e\u001a\f\u0012\b\u0012\u00060\u0010R\u00020\u00000\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lio/adjoe/joshi/Joshi;", "", "builder", "Lio/adjoe/joshi/Joshi$Builder;", "(Lio/adjoe/joshi/Joshi$Builder;)V", "adapterCache", "Ljava/util/LinkedHashMap;", "Lio/adjoe/joshi/JsonAdapter;", "Lkotlin/collections/LinkedHashMap;", "factories", "", "Lio/adjoe/joshi/JsonAdapter$Factory;", "lastOffset", "", "lookupChainThreadLocal", "Ljava/lang/ThreadLocal;", "Lio/adjoe/joshi/Joshi$LookupChain;", "adapter", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "type", "Ljava/lang/Class;", "Ljava/lang/reflect/Type;", "fieldName", "", "newBuilder", "nextAdapter", "skipPast", "Builder", "Companion", "Lookup", "LookupChain", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Joshi {

    @NotNull
    public static final List<JsonAdapter.Factory> BUILT_IN_FACTORIES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private final LinkedHashMap<Object, JsonAdapter<?>> adapterCache;

    @NotNull
    private final List<JsonAdapter.Factory> factories;
    private final int lastOffset;

    @NotNull
    private final ThreadLocal<LookupChain> lookupChainThreadLocal;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ0\u0010\u000e\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u000b2\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00010\fH\u0082\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010#R*\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lio/adjoe/joshi/Joshi$Lookup;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/adjoe/joshi/JsonAdapter;", "Ljava/lang/reflect/Type;", "type", "", "fieldName", "", "cacheKey", "<init>", "(Ljava/lang/reflect/Type;Ljava/lang/String;Ljava/lang/Object;)V", "R", "Lkotlin/Function1;", TtmlNode.TAG_BODY, "withAdapter", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lio/adjoe/joshi/JsonReader;", "reader", "fromJson", "(Lio/adjoe/joshi/JsonReader;)Ljava/lang/Object;", "Lio/adjoe/joshi/JsonWriter;", "writer", "value", "", "toJson", "(Lio/adjoe/joshi/JsonWriter;Ljava/lang/Object;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/reflect/Type;", "getType", "()Ljava/lang/reflect/Type;", "Ljava/lang/String;", "getFieldName", "Ljava/lang/Object;", "getCacheKey", "()Ljava/lang/Object;", "adapter", "Lio/adjoe/joshi/JsonAdapter;", "getAdapter", "()Lio/adjoe/joshi/JsonAdapter;", "setAdapter", "(Lio/adjoe/joshi/JsonAdapter;)V", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Lookup<T> extends JsonAdapter<T> {

        @Nullable
        private JsonAdapter<T> adapter;

        @NotNull
        private final Object cacheKey;

        @Nullable
        private final String fieldName;

        @NotNull
        private final Type type;

        public Lookup(@NotNull Type type, @Nullable String str, @NotNull Object obj) {
            type.getClass();
            obj.getClass();
            this.type = type;
            this.fieldName = str;
            this.cacheKey = obj;
        }

        private final <R> R withAdapter(Function1<? super JsonAdapter<T>, ? extends R> body) {
            JsonAdapter<T> jsonAdapter = this.adapter;
            if (jsonAdapter != null) {
                return (R) body.invoke(jsonAdapter);
            }
            j2b.h("JsonAdapter isn't ready");
            return null;
        }

        @Override // io.adjoe.joshi.JsonAdapter
        @Nullable
        public final T fromJson(@NotNull JsonReader reader) {
            reader.getClass();
            JsonAdapter<T> jsonAdapter = this.adapter;
            if (jsonAdapter != null) {
                return jsonAdapter.fromJson(reader);
            }
            j2b.h("JsonAdapter isn't ready");
            return null;
        }

        @Nullable
        public final JsonAdapter<T> getAdapter() {
            return this.adapter;
        }

        @NotNull
        public final Object getCacheKey() {
            return this.cacheKey;
        }

        @Nullable
        public final String getFieldName() {
            return this.fieldName;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        public final void setAdapter(@Nullable JsonAdapter<T> jsonAdapter) {
            this.adapter = jsonAdapter;
        }

        @Override // io.adjoe.joshi.JsonAdapter
        public final void toJson(@NotNull JsonWriter writer, @Nullable T value) throws IOException {
            writer.getClass();
            JsonAdapter<T> jsonAdapter = this.adapter;
            if (jsonAdapter != null) {
                jsonAdapter.toJson(writer, value);
            } else {
                j2b.h("JsonAdapter isn't ready");
            }
        }

        @NotNull
        public final String toString() {
            String string;
            JsonAdapter<T> jsonAdapter = this.adapter;
            return (jsonAdapter == null || (string = jsonAdapter.toString()) == null) ? super.toString() : string;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00060\u0015j\u0002`\u00162\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lio/adjoe/joshi/Joshi$LookupChain;", "", "<init>", "(Lio/adjoe/joshi/Joshi;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/reflect/Type;", "type", "", "fieldName", "cacheKey", "Lio/adjoe/joshi/JsonAdapter;", "push", "(Ljava/lang/reflect/Type;Ljava/lang/String;Ljava/lang/Object;)Lio/adjoe/joshi/JsonAdapter;", "result", "", "adapterFound", "(Lio/adjoe/joshi/JsonAdapter;)V", "", "success", "pop", "(Z)V", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "e", "exceptionWithLookupStack", "(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;", "", "Lio/adjoe/joshi/Joshi$Lookup;", "callLookups", "Ljava/util/List;", "Liy;", "stack", "Liy;", "exceptionAnnotated", "Z", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class LookupChain {
        private boolean exceptionAnnotated;

        @NotNull
        private final List<Lookup<?>> callLookups = new ArrayList();

        @NotNull
        private final iy stack = new iy();

        public LookupChain() {
        }

        public final <T> void adapterFound(@NotNull JsonAdapter<T> result) {
            result.getClass();
            iy iyVar = this.stack;
            if (iyVar.isEmpty()) {
                qh1.d("ArrayDeque is empty.");
                return;
            }
            Object obj = iyVar.b[iyVar.j((iyVar.size() - 1) + iyVar.a)];
            obj.getClass();
            ((Lookup) obj).setAdapter(result);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
        
            if (((io.adjoe.joshi.Joshi.Lookup) r0.b[r0.a]).getFieldName() == null) goto L11;
         */
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.IllegalArgumentException exceptionWithLookupStack(@org.jetbrains.annotations.NotNull java.lang.IllegalArgumentException r4) {
            /*
                r3 = this;
                r4.getClass()
                boolean r0 = r3.exceptionAnnotated
                if (r0 == 0) goto L8
                goto L29
            L8:
                r0 = 1
                r3.exceptionAnnotated = r0
                iy r1 = r3.stack
                int r1 = r1.size()
                if (r1 != r0) goto L31
                iy r0 = r3.stack
                boolean r1 = r0.isEmpty()
                if (r1 != 0) goto L2a
                java.lang.Object[] r1 = r0.b
                int r0 = r0.a
                r0 = r1[r0]
                io.adjoe.joshi.Joshi$Lookup r0 = (io.adjoe.joshi.Joshi.Lookup) r0
                java.lang.String r0 = r0.getFieldName()
                if (r0 != 0) goto L31
            L29:
                return r4
            L2a:
                java.lang.String r3 = "ArrayDeque is empty."
                defpackage.qh1.d(r3)
                r3 = 0
                return r3
            L31:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r4.getMessage()
                r0.append(r1)
                iy r3 = r3.stack
                r3.getClass()
                ly8 r1 = new ly8
                r1.<init>(r3)
                java.util.Iterator r3 = r1.iterator()
            L4b:
                r1 = r3
                ky8 r1 = (defpackage.ky8) r1
                java.lang.Object r1 = r1.b
                java.util.ListIterator r1 = (java.util.ListIterator) r1
                boolean r2 = r1.hasPrevious()
                if (r2 == 0) goto L7d
                java.lang.Object r1 = r1.previous()
                io.adjoe.joshi.Joshi$Lookup r1 = (io.adjoe.joshi.Joshi.Lookup) r1
                java.lang.String r2 = "\nfor "
                r0.append(r2)
                java.lang.reflect.Type r2 = r1.getType()
                r0.append(r2)
                java.lang.String r2 = r1.getFieldName()
                if (r2 == 0) goto L4b
                r2 = 32
                r0.append(r2)
                java.lang.String r1 = r1.getFieldName()
                r0.append(r1)
                goto L4b
            L7d:
                java.lang.String r3 = r0.toString()
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>(r3, r4)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.adjoe.joshi.Joshi.LookupChain.exceptionWithLookupStack(java.lang.IllegalArgumentException):java.lang.IllegalArgumentException");
        }

        public final void pop(boolean success) {
            this.stack.removeLast();
            if (this.stack.isEmpty()) {
                Joshi.this.lookupChainThreadLocal.remove();
                if (success) {
                    LinkedHashMap linkedHashMap = Joshi.this.adapterCache;
                    Joshi joshi = Joshi.this;
                    synchronized (linkedHashMap) {
                        try {
                            int size = this.callLookups.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                Lookup<?> lookup = this.callLookups.get(i2);
                                JsonAdapter<?> jsonAdapter = (JsonAdapter) joshi.adapterCache.put(lookup.getCacheKey(), lookup.getAdapter());
                                if (jsonAdapter != null) {
                                    lookup.setAdapter(jsonAdapter);
                                    joshi.adapterCache.put(lookup.getCacheKey(), jsonAdapter);
                                }
                            }
                            Unit unit = Unit.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }

        @Nullable
        public final <T> JsonAdapter<T> push(@NotNull Type type, @Nullable String fieldName, @NotNull Object cacheKey) {
            type.getClass();
            cacheKey.getClass();
            int size = this.callLookups.size();
            for (int i2 = 0; i2 < size; i2++) {
                Lookup<?> lookup = this.callLookups.get(i2);
                if (Intrinsics.b(lookup.getCacheKey(), cacheKey)) {
                    this.stack.add(lookup);
                    return lookup.getAdapter() != null ? (JsonAdapter<T>) lookup.getAdapter() : lookup;
                }
            }
            Lookup<?> lookup2 = new Lookup<>(type, fieldName, cacheKey);
            this.callLookups.add(lookup2);
            this.stack.add(lookup2);
            return null;
        }
    }

    static {
        ListBuilder listBuilder = new ListBuilder(6);
        listBuilder.add(StandardJsonAdapters.INSTANCE);
        listBuilder.add(CollectionJsonAdapter.INSTANCE);
        listBuilder.add(MapJsonAdapter.INSTANCE);
        listBuilder.add(ArrayJsonAdapter.INSTANCE);
        listBuilder.add(ClassJsonAdapter.INSTANCE);
        BUILT_IN_FACTORIES = listBuilder.build();
    }

    public Joshi(@NotNull Builder builder) {
        builder.getClass();
        ListBuilder listBuilderA = a.a();
        listBuilderA.addAll(builder.getFactories$core());
        listBuilderA.addAll(BUILT_IN_FACTORIES);
        this.factories = listBuilderA.build();
        this.lastOffset = builder.getLastOffset();
        this.lookupChainThreadLocal = new ThreadLocal<>();
        this.adapterCache = new LinkedHashMap<>(16, 0.75f, true);
    }

    @NotNull
    public final <T> JsonAdapter<T> adapter(@NotNull Type type, @Nullable String fieldName) {
        type.getClass();
        Type typeRemoveSubtypeWildcard = Util.removeSubtypeWildcard(Util.canonicalize(type));
        synchronized (this.adapterCache) {
            JsonAdapter<T> jsonAdapter = (JsonAdapter) this.adapterCache.get(typeRemoveSubtypeWildcard);
            if (jsonAdapter != null) {
                return jsonAdapter;
            }
            Unit unit = Unit.a;
            LookupChain lookupChain = this.lookupChainThreadLocal.get();
            if (lookupChain == null) {
                lookupChain = new LookupChain();
                this.lookupChainThreadLocal.set(lookupChain);
            }
            JsonAdapter<T> jsonAdapterPush = lookupChain.push(typeRemoveSubtypeWildcard, fieldName, typeRemoveSubtypeWildcard);
            try {
                if (jsonAdapterPush != null) {
                    lookupChain.pop(false);
                    return jsonAdapterPush;
                }
                try {
                    int size = this.factories.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            throw new IllegalArgumentException("No JsonAdapter for " + typeRemoveSubtypeWildcard);
                        }
                        JsonAdapter<T> jsonAdapter2 = (JsonAdapter<T>) this.factories.get(i2).create(typeRemoveSubtypeWildcard, this);
                        if (jsonAdapter2 != null) {
                            lookupChain.adapterFound(jsonAdapter2);
                            lookupChain.pop(true);
                            return jsonAdapter2;
                        }
                        i2++;
                    }
                } catch (IllegalArgumentException e) {
                    throw lookupChain.exceptionWithLookupStack(e);
                }
            } catch (Throwable th) {
                lookupChain.pop(false);
                throw th;
            }
        }
    }

    @NotNull
    public final Builder newBuilder() {
        List<JsonAdapter.Factory> list;
        Builder builder = new Builder();
        int i2 = this.lastOffset;
        int i3 = 0;
        while (true) {
            list = this.factories;
            if (i3 >= i2) {
                break;
            }
            builder.add(list.get(i3));
            i3++;
        }
        int size = list.size() - BUILT_IN_FACTORIES.size();
        for (int i4 = this.lastOffset; i4 < size; i4++) {
            builder.addLast(this.factories.get(i4));
        }
        return builder;
    }

    @NotNull
    public final <T> JsonAdapter<T> nextAdapter(@NotNull JsonAdapter.Factory skipPast, @NotNull Type type) {
        skipPast.getClass();
        type.getClass();
        Type typeRemoveSubtypeWildcard = Util.removeSubtypeWildcard(Util.canonicalize(type));
        int iIndexOf = this.factories.indexOf(skipPast);
        if (iIndexOf == -1) {
            kd4.g(skipPast, "Unable to skip past unknown factory ");
            return null;
        }
        int size = this.factories.size();
        for (int i2 = iIndexOf + 1; i2 < size; i2++) {
            JsonAdapter<T> jsonAdapter = (JsonAdapter<T>) this.factories.get(i2).create(typeRemoveSubtypeWildcard, this);
            if (jsonAdapter != null) {
                return jsonAdapter;
            }
        }
        ho3.g(typeRemoveSubtypeWildcard, "No next JsonAdapter for ");
        return null;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00070\u000bR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lio/adjoe/joshi/Joshi$Companion;", "", "()V", "BUILT_IN_FACTORIES", "", "Lio/adjoe/joshi/JsonAdapter$Factory;", "newAdapterFactory", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "type", "Ljava/lang/reflect/Type;", "jsonAdapter", "Lio/adjoe/joshi/JsonAdapter;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final JsonAdapter newAdapterFactory$lambda$0(Type type, JsonAdapter jsonAdapter, Type type2, Joshi joshi) {
            type.getClass();
            jsonAdapter.getClass();
            type2.getClass();
            joshi.getClass();
            if (Util.typesMatch(type, type2)) {
                return jsonAdapter;
            }
            return null;
        }

        @NotNull
        public final <T> JsonAdapter.Factory newAdapterFactory(@NotNull final Type type, @NotNull final JsonAdapter<T> jsonAdapter) {
            type.getClass();
            jsonAdapter.getClass();
            return new JsonAdapter.Factory() { // from class: ti5
                @Override // io.adjoe.joshi.JsonAdapter.Factory
                public final JsonAdapter create(Type type2, Joshi joshi) {
                    return Joshi.Companion.newAdapterFactory$lambda$0(type, jsonAdapter, type2, joshi);
                }
            };
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0005J\"\u0010\u000e\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0014J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0001J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0005J\"\u0010\u0016\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0014J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0001J\u0006\u0010\u0017\u001a\u00020\u0018R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lio/adjoe/joshi/Joshi$Builder;", "", "()V", "factories", "", "Lio/adjoe/joshi/JsonAdapter$Factory;", "getFactories$core", "()Ljava/util/List;", "lastOffset", "", "getLastOffset$core", "()I", "setLastOffset$core", "(I)V", "add", "factory", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "type", "Ljava/lang/reflect/Type;", "jsonAdapter", "Lio/adjoe/joshi/JsonAdapter;", "adapter", "addLast", "build", "Lio/adjoe/joshi/Joshi;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {

        @NotNull
        private final List<JsonAdapter.Factory> factories = new ArrayList();
        private int lastOffset;

        @NotNull
        public final <T> Builder add(@NotNull Type type, @NotNull JsonAdapter<T> jsonAdapter) {
            type.getClass();
            jsonAdapter.getClass();
            add(Joshi.INSTANCE.newAdapterFactory(type, jsonAdapter));
            return this;
        }

        @NotNull
        public final <T> Builder addLast(@NotNull Type type, @NotNull JsonAdapter<T> jsonAdapter) {
            type.getClass();
            jsonAdapter.getClass();
            this.factories.add(Joshi.INSTANCE.newAdapterFactory(type, jsonAdapter));
            return this;
        }

        @NotNull
        public final Joshi build() {
            return new Joshi(this);
        }

        @NotNull
        public final List<JsonAdapter.Factory> getFactories$core() {
            return this.factories;
        }

        /* JADX INFO: renamed from: getLastOffset$core, reason: from getter */
        public final int getLastOffset() {
            return this.lastOffset;
        }

        public final void setLastOffset$core(int i2) {
            this.lastOffset = i2;
        }

        @NotNull
        public final Builder add(@NotNull JsonAdapter.Factory factory) {
            factory.getClass();
            List<JsonAdapter.Factory> list = this.factories;
            int i2 = this.lastOffset;
            this.lastOffset = i2 + 1;
            list.add(i2, factory);
            return this;
        }

        @NotNull
        public final Builder add(@NotNull Object adapter) {
            adapter.getClass();
            add((JsonAdapter.Factory) AdapterMethodsFactory.INSTANCE.invoke(adapter));
            return this;
        }

        @NotNull
        public final Builder addLast(@NotNull JsonAdapter.Factory factory) {
            factory.getClass();
            this.factories.add(factory);
            return this;
        }

        @NotNull
        public final Builder addLast(@NotNull Object adapter) {
            adapter.getClass();
            this.factories.add(AdapterMethodsFactory.INSTANCE.invoke(adapter));
            return this;
        }
    }

    @NotNull
    public final <T> JsonAdapter<T> adapter(@NotNull Class<T> type) {
        type.getClass();
        return adapter(type, null);
    }

    @NotNull
    public final <T> JsonAdapter<T> adapter(@NotNull Type type) {
        type.getClass();
        return adapter(type, null);
    }
}
