package com.crazymaple.apm.crash.internal.engine;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.qb3;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/crazymaple/apm/crash/internal/engine/ErrorType;", "", "", CampaignEx.JSON_KEY_DESC, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getDesc$observability_crash", "()Ljava/lang/String;", "Companion", "qb3", "UNKNOWN", "ANDROID", "REACTNATIVEJS", "C", "DART", "observability-crash"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ErrorType {
    UNKNOWN(""),
    ANDROID("android"),
    REACTNATIVEJS("reactnativejs"),
    C("c"),
    DART("dart");


    @NotNull
    private final String desc;
    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    @NotNull
    public static final qb3 Companion = new qb3();

    ErrorType(String str) {
        this.desc = str;
    }

    @Nullable
    public static final ErrorType fromDescriptor(@NotNull String str) {
        Object next;
        Companion.getClass();
        str.getClass();
        Iterator<E> it = getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.b(((ErrorType) next).getDesc(), str)) {
                return (ErrorType) next;
            }
        }
        next = null;
        return (ErrorType) next;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @NotNull
    /* JADX INFO: renamed from: getDesc$observability_crash, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }
}
