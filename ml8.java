package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ml8 extends wb3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3649i;

    public ml8(int i2, int i3, int i4, int i5) {
        super(i2, i3);
        this.f3648h = i4;
        this.f3649i = i5;
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("start", this.f3648h);
        readableMapBuilder.put(TtmlNode.END, this.f3649i);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap("selection", writableMapCreateMap);
        return writableMapCreateMap2;
    }

    @Override // defpackage.wb3
    public final String i() {
        return "topSelectionChange";
    }
}
