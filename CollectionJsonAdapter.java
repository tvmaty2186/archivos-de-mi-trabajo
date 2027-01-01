package io.adjoe.joshi;

import com.google.android.gms.ads.RequestConfiguration;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b \u0018\u0000 \u0015*\u0010\b\u0000\u0010\u0001*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00030\u0002*\u0004\b\u0001\u0010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004:\u0001\u0015B\u0015\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\nJ\r\u0010\u000b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\fJ\u001f\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lio/adjoe/joshi/CollectionJsonAdapter;", "C", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/adjoe/joshi/JsonAdapter;", "elementAdapter", "(Lio/adjoe/joshi/JsonAdapter;)V", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "(Lio/adjoe/joshi/JsonReader;)Ljava/util/Collection;", "newCollection", "()Ljava/util/Collection;", "toJson", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "value", "(Lio/adjoe/joshi/JsonWriter;Ljava/util/Collection;)V", "toString", "", "Factory", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class CollectionJsonAdapter<C extends Collection<T>, T> extends JsonAdapter<C> {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private final JsonAdapter<T> elementAdapter;

    private CollectionJsonAdapter(JsonAdapter<T> jsonAdapter) {
        this.elementAdapter = jsonAdapter;
    }

    @Override // io.adjoe.joshi.JsonAdapter
    @NotNull
    public final C fromJson(@NotNull JsonReader reader) throws IOException {
        reader.getClass();
        C c = (C) newCollection();
        reader.beginArray();
        while (reader.hasNext()) {
            c.add(this.elementAdapter.fromJson(reader));
        }
        reader.endArray();
        return c;
    }

    @NotNull
    public abstract C newCollection();

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(@NotNull JsonWriter writer, @Nullable C value) throws IOException {
        writer.getClass();
        writer.beginArray();
        Iterator it = value.iterator();
        while (it.hasNext()) {
            this.elementAdapter.toJson(writer, (T) it.next());
        }
        writer.endArray();
    }

    @NotNull
    public final String toString() {
        return this.elementAdapter + ".collection()";
    }

    /* JADX INFO: renamed from: io.adjoe.joshi.CollectionJsonAdapter$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J,\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000b0\n0\u0004\"\u0004\b\u0002\u0010\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J,\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000b0\r0\u0004\"\u0004\b\u0002\u0010\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\u000e"}, d2 = {"Lio/adjoe/joshi/CollectionJsonAdapter$Factory;", "Lio/adjoe/joshi/JsonAdapter$Factory;", "()V", "create", "Lio/adjoe/joshi/JsonAdapter;", "type", "Ljava/lang/reflect/Type;", "joshi", "Lio/adjoe/joshi/Joshi;", "newArrayListAdapter", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "newLinkedHashSetAdapter", "", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements JsonAdapter.Factory {
        private Companion() {
        }

        private final <T> JsonAdapter<Collection<T>> newArrayListAdapter(Type type, Joshi joshi) {
            Type typeCollectionElementType = Types.collectionElementType(type, Collection.class);
            joshi.getClass();
            return new CollectionJsonAdapter$Factory$newArrayListAdapter$1(joshi.adapter(typeCollectionElementType, null), null);
        }

        private final <T> JsonAdapter<Set<T>> newLinkedHashSetAdapter(Type type, Joshi joshi) {
            Type typeCollectionElementType = Types.collectionElementType(type, Collection.class);
            joshi.getClass();
            return new CollectionJsonAdapter$Factory$newLinkedHashSetAdapter$1(joshi.adapter(typeCollectionElementType, null), null);
        }

        @Override // io.adjoe.joshi.JsonAdapter.Factory
        @Nullable
        public final JsonAdapter<?> create(@NotNull Type type, @NotNull Joshi joshi) {
            type.getClass();
            joshi.getClass();
            Class<?> rawType = _JoshiKotlinTypesExtensionsKt.getRawType(type);
            if (Intrinsics.b(rawType, List.class) ? true : Intrinsics.b(rawType, Collection.class)) {
                return newArrayListAdapter(type, joshi).nullSafe();
            }
            if (Intrinsics.b(rawType, Set.class)) {
                return newLinkedHashSetAdapter(type, joshi).nullSafe();
            }
            return null;
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ CollectionJsonAdapter(JsonAdapter jsonAdapter, DefaultConstructorMarker defaultConstructorMarker) {
        this(jsonAdapter);
    }
}
