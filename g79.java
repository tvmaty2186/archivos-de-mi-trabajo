package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.scroll.ScrollEventType;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g79 extends wb3 {
    public static final n38 r = new n38(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2837i;
    public float j;
    public float k;
    public int l;
    public int m;
    public int n;
    public int o;
    public ScrollEventType p;
    public long q;

    @Override // defpackage.wb3
    public final boolean a() {
        return this.p == ScrollEventType.SCROLL;
    }

    @Override // defpackage.wb3
    public final WritableMap h() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("top", 0.0d);
        readableMapBuilder.put("bottom", 0.0d);
        readableMapBuilder.put(TtmlNode.LEFT, 0.0d);
        readableMapBuilder.put(TtmlNode.RIGHT, 0.0d);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
        readableMapBuilder2.put("x", jr0.S(this.f2836h));
        readableMapBuilder2.put("y", jr0.S(this.f2837i));
        WritableMap writableMapCreateMap3 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder3 = new ReadableMapBuilder(writableMapCreateMap3);
        readableMapBuilder3.put(TJAdUnitConstants.String.WIDTH, jr0.S(this.l));
        readableMapBuilder3.put(TJAdUnitConstants.String.HEIGHT, jr0.S(this.m));
        WritableMap writableMapCreateMap4 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder4 = new ReadableMapBuilder(writableMapCreateMap4);
        readableMapBuilder4.put(TJAdUnitConstants.String.WIDTH, jr0.S(this.n));
        readableMapBuilder4.put(TJAdUnitConstants.String.HEIGHT, jr0.S(this.o));
        WritableMap writableMapCreateMap5 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder5 = new ReadableMapBuilder(writableMapCreateMap5);
        readableMapBuilder5.put("x", jr0.S(this.j));
        readableMapBuilder5.put("y", jr0.S(this.k));
        WritableMap writableMapCreateMap6 = Arguments.createMap();
        writableMapCreateMap6.putMap("contentInset", writableMapCreateMap);
        writableMapCreateMap6.putMap("contentOffset", writableMapCreateMap2);
        writableMapCreateMap6.putMap("contentSize", writableMapCreateMap3);
        writableMapCreateMap6.putMap("layoutMeasurement", writableMapCreateMap4);
        writableMapCreateMap6.putMap("velocity", writableMapCreateMap5);
        writableMapCreateMap6.putInt("target", this.c);
        writableMapCreateMap6.putDouble("timestamp", this.q);
        writableMapCreateMap6.putBoolean("responderIgnoreScroll", !d12.c.shouldTriggerResponderTransferOnScrollAndroid());
        return writableMapCreateMap6;
    }

    @Override // defpackage.wb3
    public final String i() {
        k79 k79Var = ScrollEventType.Companion;
        ScrollEventType scrollEventType = this.p;
        yzb.f(scrollEventType);
        k79Var.getClass();
        return k79.a(scrollEventType);
    }

    @Override // defpackage.wb3
    public final void j() {
        try {
            r.d(this);
        } catch (IllegalStateException e) {
            ReactSoftExceptionLogger.logSoftException("g79", e);
        }
    }
}
