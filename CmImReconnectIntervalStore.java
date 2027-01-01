package com.crazymaple.im.token;

import android.content.Context;
import android.content.SharedPreferences;
import defpackage.jl5;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003B\u000f\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\tJ\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/crazymaple/im/token/CmImReconnectIntervalStore;", "", "context", "(Ljava/lang/Object;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "(Landroid/content/SharedPreferences;)V", "prefs", "load", "", "userKey", "", "(Ljava/lang/String;)Ljava/lang/Long;", "save", "", "intervalMillis", "storageKey", "Companion", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CmImReconnectIntervalStore {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final String PREFS = "cm_im_reconnect_config";

    @NotNull
    private static final String USER_KEY_PREFIX = "max_reconnect_interval_ms:";

    @NotNull
    private final SharedPreferences prefs;

    /* JADX WARN: Illegal instructions before constructor call */
    public CmImReconnectIntervalStore(@NotNull Object obj) {
        obj.getClass();
        Context context = obj instanceof Context ? (Context) obj : null;
        if (context == null) {
            zg0.p("context must be android.content.Context");
            throw null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        sharedPreferences.getClass();
        this(sharedPreferences);
    }

    private final String storageKey(String userKey) {
        return jl5.h(USER_KEY_PREFIX, userKey);
    }

    @Nullable
    public final Long load(@NotNull String userKey) {
        userKey.getClass();
        String strStorageKey = storageKey(userKey);
        if (this.prefs.contains(strStorageKey)) {
            return Long.valueOf(this.prefs.getLong(strStorageKey, 0L));
        }
        return null;
    }

    public final void save(@NotNull String userKey, long intervalMillis) {
        userKey.getClass();
        this.prefs.edit().putLong(storageKey(userKey), intervalMillis).apply();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/crazymaple/im/token/CmImReconnectIntervalStore$Companion;", "", "()V", "PREFS", "", "USER_KEY_PREFIX", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CmImReconnectIntervalStore(@NotNull SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.prefs = sharedPreferences;
    }
}
