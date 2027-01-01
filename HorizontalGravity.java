package io.bidmachine.rendering.model;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.rk4;
import defpackage.ul5;
import defpackage.x20;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lio/bidmachine/rendering/model/HorizontalGravity;", "", "Lul5;", "", TJKeyValueStorageKt.KEY, "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getKey", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "I", "getValue", "()I", "Companion", "rk4", "Left", "Center", "Right", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum HorizontalGravity implements ul5 {
    Left(TtmlNode.LEFT, 3),
    Center(TtmlNode.CENTER, 1),
    Right(TtmlNode.RIGHT, 5);


    @NotNull
    public static final rk4 Companion = new rk4();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int value;

    HorizontalGravity(String str, int i2) {
        this.key = str;
        this.value = i2;
    }

    @Nullable
    public static final HorizontalGravity get(@Nullable String str) {
        Companion.getClass();
        return (HorizontalGravity) x20.l(values(), str);
    }

    @Override // defpackage.ul5
    @NotNull
    /* JADX INFO: renamed from: getKey, reason: from getter */
    public String getCom.tapjoy.TJKeyValueStorageKt.KEY java.lang.String() {
        return this.key;
    }

    public final int getValue() {
        return this.value;
    }
}
