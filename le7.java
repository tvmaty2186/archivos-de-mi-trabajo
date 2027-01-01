package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class le7 extends wb3 {
    public static final n38 l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3560i;
    public int j;
    public int k;

    static {
        LegacyArchitectureLogLevel.WARNING.getClass();
        l = new n38(20);
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("x", jr0.S(this.f3559h));
        readableMapBuilder.put("y", jr0.S(this.f3560i));
        readableMapBuilder.put(TJAdUnitConstants.String.WIDTH, jr0.S(this.j));
        readableMapBuilder.put(TJAdUnitConstants.String.HEIGHT, jr0.S(this.k));
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap(TtmlNode.TAG_LAYOUT, writableMapCreateMap);
        writableMapCreateMap2.putInt("target", this.c);
        return writableMapCreateMap2;
    }

    @Override // defpackage.wb3
    public final String i() {
        return "topLayout";
    }

    @Override // defpackage.wb3
    public final void j() {
        l.d(this);
    }
}
