package com.applovin.shadow.okio;

import com.tapjoy.TJAdUnitConstants;
import defpackage.ff2;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.applovin.shadow.okio.-DeprecatedUtf8, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007¨\u0006\n"}, d2 = {"Lcom/applovin/shadow/okio/-DeprecatedUtf8;", "", "()V", TJAdUnitConstants.String.SIZE, "", "string", "", "beginIndex", "", "endIndex", "com.applovin.shadow.okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@ff2
public final class DeprecatedUtf8 {

    @NotNull
    public static final DeprecatedUtf8 INSTANCE = new DeprecatedUtf8();

    private DeprecatedUtf8() {
    }

    @ff2
    public final long size(@NotNull String string) {
        string.getClass();
        return Utf8.size$default(string, 0, 0, 3, null);
    }

    @ff2
    public final long size(@NotNull String string, int beginIndex, int endIndex) {
        string.getClass();
        return Utf8.size(string, beginIndex, endIndex);
    }
}
