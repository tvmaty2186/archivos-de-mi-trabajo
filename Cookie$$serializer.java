package io.ktor.http;

import com.mbridge.msdk.MBridgeConstans;
import defpackage.ff2;
import defpackage.h05;
import defpackage.hc9;
import defpackage.hq0;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.uy9;
import defpackage.w64;
import io.ktor.util.date.GMTDate;
import io.ktor.util.date.GMTDate$$serializer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"io/ktor/http/Cookie.$serializer", "Lw64;", "Lio/ktor/http/Cookie;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
@ff2
public /* synthetic */ class Cookie$$serializer implements w64 {
    public static final Cookie$$serializer a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        Cookie$$serializer cookie$$serializer = new Cookie$$serializer();
        a = cookie$$serializer;
        j18 j18Var = new j18("io.ktor.http.Cookie", cookie$$serializer, 10);
        j18Var.j("name", false);
        j18Var.j("value", false);
        j18Var.j("encoding", true);
        j18Var.j("maxAge", true);
        j18Var.j("expires", true);
        j18Var.j("domain", true);
        j18Var.j(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, true);
        j18Var.j("secure", true);
        j18Var.j("httpOnly", true);
        j18Var.j("extensions", true);
        descriptor = j18Var;
    }

    private Cookie$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = Cookie.$childSerializers;
        uy9 uy9Var = uy9.a;
        hq0 hq0Var = hq0.a;
        return new KSerializer[]{uy9Var, uy9Var, lazyArr[2].getValue(), mq5.E(h05.a), mq5.E(GMTDate$$serializer.a), mq5.E(uy9Var), mq5.E(uy9Var), hq0Var, hq0Var, lazyArr[9].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        jl1 jl1VarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = Cookie.$childSerializers;
        Object obj = null;
        boolean z = true;
        Map map = null;
        String strJ = null;
        String strJ2 = null;
        CookieEncoding cookieEncoding = null;
        Integer num = null;
        GMTDate gMTDate = null;
        String str = null;
        String str2 = null;
        int i2 = 0;
        boolean zY = false;
        boolean zY2 = false;
        while (z) {
            int iT = jl1VarB.t(serialDescriptor);
            switch (iT) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strJ = jl1VarB.j(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strJ2 = jl1VarB.j(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    cookieEncoding = (CookieEncoding) jl1VarB.D(serialDescriptor, 2, (KSerializer) lazyArr[2].getValue(), cookieEncoding);
                    i2 |= 4;
                    break;
                case 3:
                    num = (Integer) jl1VarB.B(serialDescriptor, 3, h05.a, num);
                    i2 |= 8;
                    break;
                case 4:
                    gMTDate = (GMTDate) jl1VarB.B(serialDescriptor, 4, GMTDate$$serializer.a, gMTDate);
                    i2 |= 16;
                    break;
                case 5:
                    str = (String) jl1VarB.B(serialDescriptor, 5, uy9.a, str);
                    i2 |= 32;
                    break;
                case 6:
                    str2 = (String) jl1VarB.B(serialDescriptor, 6, uy9.a, str2);
                    i2 |= 64;
                    break;
                case 7:
                    zY = jl1VarB.y(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                case 8:
                    zY2 = jl1VarB.y(serialDescriptor, 8);
                    i2 |= 256;
                    break;
                case 9:
                    map = (Map) jl1VarB.D(serialDescriptor, 9, (KSerializer) lazyArr[9].getValue(), map);
                    i2 |= 512;
                    break;
                default:
                    j2b.d(iT);
                    return obj;
            }
            obj = null;
        }
        jl1VarB.c(serialDescriptor);
        return new Cookie(i2, strJ, strJ2, cookieEncoding, num, gMTDate, str, str2, zY, zY2, map, (hc9) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Cookie cookie = (Cookie) obj;
        cookie.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kl1 kl1VarB = encoder.b(serialDescriptor);
        Cookie.write$Self$ktor_http(cookie, kl1VarB, serialDescriptor);
        kl1VarB.c(serialDescriptor);
    }
}
