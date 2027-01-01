package com.cms.ad.sdk.core;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/cms/ad/sdk/core/BookPackageContextManager;", "", "<init>", "()V", "MAX_CACHE_SIZE", "", "cacheLock", "contexts", "Ljava/util/LinkedHashMap;", "", "Lcom/cms/ad/sdk/core/BookPackageContext;", "Lkotlin/collections/LinkedHashMap;", "update", "", "tBookId", "bookPackageIds", "", "", "has", "", "get", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BookPackageContextManager {
    private static final int MAX_CACHE_SIZE = 3;

    @NotNull
    public static final BookPackageContextManager INSTANCE = new BookPackageContextManager();

    @NotNull
    private static final Object cacheLock = new Object();

    @NotNull
    private static final LinkedHashMap<String, BookPackageContext> contexts = new LinkedHashMap<>(4, 0.75f, true);

    private BookPackageContextManager() {
    }

    @NotNull
    public final BookPackageContext get(@NotNull String tBookId) {
        BookPackageContext bookPackageContext;
        tBookId.getClass();
        if (StringsKt.V(tBookId)) {
            return new BookPackageContext("", EmptySet.INSTANCE);
        }
        synchronized (cacheLock) {
            bookPackageContext = contexts.get(tBookId);
            if (bookPackageContext == null) {
                bookPackageContext = new BookPackageContext(tBookId, EmptySet.INSTANCE);
            }
        }
        return bookPackageContext;
    }

    public final boolean has(@NotNull String tBookId) {
        boolean z;
        tBookId.getClass();
        if (StringsKt.V(tBookId)) {
            return false;
        }
        synchronized (cacheLock) {
            z = contexts.get(tBookId) != null;
        }
        return z;
    }

    public final void update(@NotNull String tBookId, @NotNull List<Long> bookPackageIds) {
        tBookId.getClass();
        bookPackageIds.getClass();
        if (StringsKt.V(tBookId)) {
            return;
        }
        BookPackageContext bookPackageContext = new BookPackageContext(tBookId, CollectionsKt.o0(bookPackageIds));
        synchronized (cacheLock) {
            try {
                contexts.put(tBookId, bookPackageContext);
                while (true) {
                    LinkedHashMap<String, BookPackageContext> linkedHashMap = contexts;
                    if (linkedHashMap.size() > 3) {
                        String key = linkedHashMap.entrySet().iterator().next().getKey();
                        key.getClass();
                        linkedHashMap.remove(key);
                    } else {
                        Unit unit = Unit.a;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
