package io.adjoe.core.net;

import defpackage.zg0;
import io.adjoe.sdk.PlaytimeExtensions;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.storage.Storage;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cf {
    public static final bf b = new bf();
    public static volatile cf c;
    public final Storage a;

    public cf(Storage storage) {
        this.a = storage;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object a(String str, Class cls, Object obj) {
        str.getClass();
        cls.getClass();
        try {
            if (Intrinsics.b(cls, String.class)) {
                Storage storage = this.a;
                return obj == null ? storage.get(str) : storage.get(str, (String) obj);
            }
            boolean zB = true;
            if (Intrinsics.b(cls, Integer.TYPE) ? true : Intrinsics.b(cls, Integer.class)) {
                Storage storage2 = this.a;
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                return Integer.valueOf(storage2.get(str, num != null ? num.intValue() : -1));
            }
            if (Intrinsics.b(cls, Boolean.TYPE) ? true : Intrinsics.b(cls, Boolean.class)) {
                Storage storage3 = this.a;
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                return Boolean.valueOf(storage3.get(str, bool != null ? bool.booleanValue() : false));
            }
            if (Intrinsics.b(cls, Float.TYPE) ? true : Intrinsics.b(cls, Float.class)) {
                Storage storage4 = this.a;
                Float f = obj instanceof Float ? (Float) obj : null;
                return Float.valueOf(storage4.get(str, f != null ? f.floatValue() : -1.0f));
            }
            if (Intrinsics.b(cls, Long.TYPE) ? true : Intrinsics.b(cls, Long.class)) {
                Storage storage5 = this.a;
                Long l = obj instanceof Long ? (Long) obj : null;
                return Long.valueOf(storage5.get(str, l != null ? l.longValue() : -1L));
            }
            if (!Intrinsics.b(cls, Set.class)) {
                zB = Intrinsics.b(cls, Set.class);
            }
            if (!zB) {
                throw new IllegalArgumentException("Unsupported type: ".concat(cls.getSimpleName()));
            }
            Storage storage6 = this.a;
            Set<String> set = obj instanceof Set ? (Set) obj : null;
            if (set == null) {
                set = EmptySet.INSTANCE;
            }
            Set<String> set2 = storage6.get(str, set);
            return !set2.isEmpty() ? new ConcurrentSkipListSet(set2) : obj;
        } catch (ClassCastException e) {
            e.printStackTrace();
            return obj;
        }
    }

    public final PlaytimeOptions b() {
        PlaytimeOptions playtimeOptions = new PlaytimeOptions();
        String str = (String) a("g", String.class, null);
        if (str != null) {
            playtimeOptions.setUserId(str);
        }
        PlaytimeExtensions playtimeExtensionsFromJson = PlaytimeExtensions.INSTANCE.fromJson((String) a("PlaytimeSubIds", String.class, null));
        if (playtimeExtensionsFromJson != null) {
            playtimeOptions.f = playtimeExtensionsFromJson;
        }
        String str2 = (String) a("h", String.class, null);
        if (str2 != null) {
            playtimeOptions.sdkHash = str2;
        }
        PlaytimeParams.Builder builder = new PlaytimeParams.Builder();
        builder.placement = (String) a("aop", String.class, null);
        builder.uaChannel = (String) a("ai", String.class, null);
        builder.uaNetwork = (String) a("ah", String.class, null);
        builder.uaSubPublisherEncrypted = (String) a("auspe", String.class, null);
        builder.uaSubPublisherCleartext = (String) a("auspc", String.class, null);
        playtimeOptions.e = new PlaytimeParams(builder);
        return playtimeOptions;
    }

    public final long a() {
        return this.a.get("bg", 0L);
    }

    public final void a(String str, Object obj) {
        str.getClass();
        if (obj != null) {
            if (obj instanceof String) {
                this.a.set(str, (String) obj);
                return;
            }
            if (obj instanceof Integer) {
                this.a.set(str, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Boolean) {
                this.a.set(str, ((Boolean) obj).booleanValue());
                return;
            }
            if (obj instanceof Float) {
                this.a.set(str, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Long) {
                this.a.set(str, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Set) {
                Iterable iterable = (Iterable) obj;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (!(it.next() instanceof String)) {
                            zg0.p("Set contains non-string elements");
                            return;
                        }
                    }
                }
                this.a.set(str, (Set<String>) obj);
                return;
            }
            zg0.p("Unsupported type: ".concat(obj.getClass().getSimpleName()));
        }
    }

    public final void a(String str) {
        str.getClass();
        a("h", str);
    }

    public final void a(PlaytimeExtensions playtimeExtensions) {
        a("PlaytimeSubIds", String.valueOf(playtimeExtensions != null ? playtimeExtensions.toJson() : null));
    }
}
