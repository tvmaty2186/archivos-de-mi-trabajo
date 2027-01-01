package com.appsflyer.internal;

import defpackage.js1;
import defpackage.nd3;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFd1qSDK {
    @NotNull
    private static String getMediationNetwork(@NotNull Throwable th) {
        th.getClass();
        StackTraceElement[] stackTrace = th.getStackTrace();
        stackTrace.getClass();
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            className.getClass();
            if (!kotlin.text.d.y(className, "com.appsflyer", false)) {
                stackTraceElement = null;
            }
            if (stackTraceElement != null) {
                arrayList.add(stackTraceElement);
            }
        }
        return AFd1rSDK.getRevenue(th + "\n" + CollectionsKt.U(arrayList, "\n", null, null, new Function1<StackTraceElement, CharSequence>() { // from class: com.appsflyer.internal.AFd1qSDK.5
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* JADX INFO: renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(@NotNull StackTraceElement stackTraceElement2) {
                stackTraceElement2.getClass();
                return "at " + stackTraceElement2;
            }
        }, 30), "SHA-256");
    }

    @NotNull
    public static final AFc1cSDK getRevenue(@NotNull Throwable th, @NotNull String str) {
        th.getClass();
        str.getClass();
        th.getClass();
        return new AFc1cSDK(js1.i(th.getClass().getName(), ": ", str), getMediationNetwork(th), nd3.b(th), 0, 8, null);
    }
}
