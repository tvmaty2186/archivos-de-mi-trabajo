package com.moloco.sdk.internal.services.bidtoken;

import android.hardware.SensorManager;
import android.os.Build;
import com.google.protobuf.GeneratedMessageLite;
import com.moloco.sdk.BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState;
import com.moloco.sdk.BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus;
import com.moloco.sdk.BidToken$ClientBidTokenComponents$Device$Orientation;
import com.moloco.sdk.BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType;
import com.moloco.sdk.a3;
import com.moloco.sdk.b2;
import com.moloco.sdk.b3;
import com.moloco.sdk.c2;
import com.moloco.sdk.c3;
import com.moloco.sdk.d2;
import com.moloco.sdk.e2;
import com.moloco.sdk.h2;
import com.moloco.sdk.i2;
import com.moloco.sdk.internal.services.H;
import com.moloco.sdk.internal.services.a0;
import com.moloco.sdk.internal.services.bidtoken.providers.s;
import com.moloco.sdk.internal.services.z;
import com.moloco.sdk.j2;
import com.moloco.sdk.k2;
import com.moloco.sdk.l2;
import com.moloco.sdk.m2;
import com.moloco.sdk.n2;
import com.moloco.sdk.o2;
import com.moloco.sdk.p2;
import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import com.moloco.sdk.q2;
import com.moloco.sdk.r1;
import com.moloco.sdk.r2;
import com.moloco.sdk.s1;
import com.moloco.sdk.s2;
import com.moloco.sdk.t1;
import com.moloco.sdk.u1;
import com.moloco.sdk.v1;
import com.moloco.sdk.v2;
import com.moloco.sdk.w2;
import com.moloco.sdk.x2;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import com.moloco.sdk.y1;
import com.moloco.sdk.y2;
import com.moloco.sdk.z2;
import defpackage.l2c;
import java.util.Date;
import java.util.TimeZone;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n {
    public final com.moloco.sdk.internal.services.q a;
    public final com.moloco.sdk.internal.services.f b;

    public n(com.moloco.sdk.internal.services.q qVar, com.moloco.sdk.internal.services.f fVar) {
        qVar.getClass();
        fVar.getClass();
        this.a = qVar;
        this.b = fVar;
    }

    public final c3 a(com.moloco.sdk.internal.services.bidtoken.providers.k kVar, e eVar) {
        Boolean boolValueOf;
        BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState bidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState;
        BidToken$ClientBidTokenComponents$Device$Orientation bidToken$ClientBidTokenComponents$Device$Orientation;
        BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus bidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus;
        BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType;
        eVar.getClass();
        com.moloco.sdk.internal.services.q qVar = this.a;
        a0 a0VarA = qVar.a();
        com.moloco.sdk.internal.services.e eVarA = this.b.a();
        d2 d2VarN = c3.n();
        y2 y2VarC = z2.c();
        boolean z = kVar.a;
        com.moloco.sdk.internal.services.bidtoken.providers.f fVar = kVar.f1692i;
        com.moloco.sdk.internal.services.bidtoken.providers.m mVar = kVar.f1691h;
        com.moloco.sdk.internal.services.bidtoken.providers.h hVar = kVar.f;
        com.moloco.sdk.internal.services.bidtoken.providers.a aVar = kVar.j;
        s sVar = kVar.e;
        MolocoPrivacy.PrivacySettings privacySettings = kVar.b;
        com.moloco.sdk.internal.services.bidtoken.providers.o oVar = kVar.k;
        y2VarC.a(z);
        d2VarN.h((z2) y2VarC.build());
        q2 q2VarE = r2.e();
        com.moloco.sdk.internal.services.bidtoken.providers.q qVar2 = kVar.c;
        Boolean bool = qVar2.a;
        if (bool != null) {
            q2VarE.a(bool.booleanValue());
        }
        Long l = qVar2.b;
        if (l != null) {
            q2VarE.b(l.longValue());
        }
        Long l2 = qVar2.c;
        if (l2 != null) {
            q2VarE.c(l2.longValue());
        }
        d2VarN.i((r2) q2VarE.build());
        i2 i2VarC = j2.c();
        Long l3 = kVar.d.a;
        if (l3 != null) {
            i2VarC.a(l3.longValue());
        }
        d2VarN.f((j2) i2VarC.build());
        s2 s2VarF = v2.f();
        Integer num = sVar.a;
        if (num != null) {
            s2VarF.a(num.intValue());
        }
        Integer num2 = sVar.b;
        if (num2 != null) {
            s2VarF.b(num2.intValue());
        }
        Boolean bool2 = sVar.c;
        if (bool2 != null) {
            s2VarF.c(bool2.booleanValue());
        }
        com.facebook.appevents.m mVar2 = sVar.d;
        if (mVar2 != null) {
            if (mVar2 instanceof com.moloco.sdk.internal.services.a) {
                bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType = BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType.CELLULAR;
            } else if (mVar2.equals(com.moloco.sdk.internal.services.b.c)) {
                bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType = BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType.NO_NETWORK;
            } else {
                if (!mVar2.equals(com.moloco.sdk.internal.services.b.d)) {
                    l2c.g();
                    return null;
                }
                bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType = BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType.WIFI;
            }
            s2VarF.d(bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType);
        }
        d2VarN.j((v2) s2VarF.build());
        b2 b2VarE = c2.e();
        Integer num3 = hVar.a;
        if (num3 != null) {
            b2VarE.c(num3.intValue());
        }
        Integer num4 = hVar.b;
        if (num4 != null) {
            int iIntValue = num4.intValue();
            if (iIntValue == 2) {
                bidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus = BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.CHARGING;
            } else if (iIntValue == 3) {
                bidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus = BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.DISCHARGING;
            } else if (iIntValue != 4) {
                bidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus = iIntValue != 5 ? BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.UNKNOWN : BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.FULL;
            } else {
                bidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus = BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.NOT_CHARGING;
            }
            b2VarE.a(bidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus);
        }
        Boolean bool3 = hVar.c;
        if (bool3 != null) {
            b2VarE.b(bool3.booleanValue());
        }
        d2VarN.d((c2) b2VarE.build());
        t1 t1VarD = u1.d();
        c0 c0Var = kVar.g;
        if (c0Var instanceof com.moloco.sdk.internal.services.l) {
            t1VarD.a(false);
            t1VarD.b(((com.moloco.sdk.internal.services.l) c0Var).a);
        } else {
            if (!c0Var.equals(com.moloco.sdk.internal.services.m.a)) {
                l2c.g();
                return null;
            }
            t1VarD.a(true);
        }
        d2VarN.b((u1) t1VarD.build());
        w2 w2VarG = x2.g();
        Boolean isAgeRestrictedUser = privacySettings.getIsAgeRestrictedUser();
        if (isAgeRestrictedUser != null) {
            w2VarG.b(isAgeRestrictedUser.booleanValue());
        }
        Boolean isUserConsent = privacySettings.getIsUserConsent();
        if (isUserConsent != null) {
            w2VarG.c(isUserConsent.booleanValue());
        }
        Boolean isDoNotSell = privacySettings.getIsDoNotSell();
        if (isDoNotSell != null) {
            w2VarG.a(isDoNotSell.booleanValue());
        }
        String tCFConsent = privacySettings.getTCFConsent();
        if (tCFConsent != null) {
            w2VarG.d(tCFConsent);
        }
        w2VarG.e(privacySettings.get_usPrivacy());
        d2VarN.k((x2) w2VarG.build());
        e2 e2VarY = h2.y();
        e2VarY.l(a0VarA.f);
        String str = Build.VERSION.RELEASE;
        e2VarY.r();
        e2VarY.n(a0VarA.a);
        e2VarY.o(a0VarA.b);
        e2VarY.i(a0VarA.c);
        e2VarY.b(a0VarA.g);
        e2VarY.d(a0VarA.d ? 5 : 1);
        e2VarY.j();
        k2 k2VarC = l2.c();
        k2VarC.a(TimeZone.getDefault().getOffset(new Date().getTime()) / 60000);
        e2VarY.e((l2) k2VarC.build());
        e2VarY.u(eVarA.a);
        e2VarY.f(eVarA.c);
        e2VarY.t(eVarA.e);
        e2VarY.s(eVarA.f);
        e2VarY.q();
        if (eVar.a) {
            e2VarY.c(a0VarA.f1686i * 1000000);
        }
        H h2 = mVar.a;
        if (h2 != null) {
            int i2 = m.a[h2.ordinal()];
            if (i2 == 1) {
                bidToken$ClientBidTokenComponents$Device$Orientation = BidToken$ClientBidTokenComponents$Device$Orientation.UNKNOWN;
            } else if (i2 == 2) {
                bidToken$ClientBidTokenComponents$Device$Orientation = BidToken$ClientBidTokenComponents$Device$Orientation.PORTRAIT;
            } else {
                if (i2 != 3) {
                    l2c.g();
                    return null;
                }
                bidToken$ClientBidTokenComponents$Device$Orientation = BidToken$ClientBidTokenComponents$Device$Orientation.LANDSCAPE;
            }
            e2VarY.p(bidToken$ClientBidTokenComponents$Device$Orientation);
        }
        try {
            Object systemService = qVar.a.getSystemService("sensor");
            systemService.getClass();
            boolValueOf = Boolean.valueOf(((SensorManager) systemService).getDefaultSensor(4) != null);
        } catch (Exception unused) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            e2VarY.h(boolValueOf.booleanValue());
        }
        String str2 = mVar.c;
        if (str2 != null) {
            e2VarY.k(str2);
        }
        String str3 = mVar.b;
        if (str3 != null) {
            e2VarY.m(str3);
        }
        e2VarY.v(eVarA.g);
        e2VarY.w(eVarA.f1697h);
        e2VarY.g(a0VarA.j);
        e2VarY.a(a0VarA.k);
        d2VarN.e((h2) e2VarY.build());
        v1 v1VarD = y1.d();
        z zVar = fVar.a;
        if (zVar != null) {
            int i3 = m.b[zVar.ordinal()];
            if (i3 == 1) {
                bidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState = BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState.SILENT;
            } else if (i3 == 2) {
                bidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState = BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState.VIBRATE;
            } else {
                if (i3 != 3) {
                    l2c.g();
                    return null;
                }
                bidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState = BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState.NORMAL;
            }
            v1VarD.a(bidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState);
        }
        Integer num5 = fVar.b;
        if (num5 != null) {
            v1VarD.b(num5.intValue());
        }
        d2VarN.c((y1) v1VarD.build());
        r1 r1VarF = s1.f();
        Float f = aVar.d;
        if (f != null) {
            r1VarF.c(f.floatValue());
        }
        Boolean bool4 = aVar.b;
        if (bool4 != null) {
            r1VarF.b(bool4.booleanValue());
        }
        Boolean bool5 = aVar.a;
        if (bool5 != null) {
            r1VarF.a(bool5.booleanValue());
        }
        Boolean bool6 = aVar.c;
        if (bool6 != null) {
            r1VarF.d(bool6.booleanValue());
        }
        d2VarN.a((s1) r1VarF.build());
        if (oVar.a.length() > 0) {
            m2 m2VarF = p2.f();
            m2VarF.c(oVar.a);
            m2VarF.b(oVar.c);
            m2VarF.d(oVar.b);
            n2 n2VarG = o2.g();
            n2VarG.a(oVar.d);
            n2VarG.c(oVar.e);
            n2VarG.d(oVar.f);
            n2VarG.b(oVar.g);
            n2VarG.e(oVar.f1693h);
            m2VarF.a((o2) n2VarG.build());
            d2VarN.g((p2) m2VarF.build());
        }
        String str4 = kVar.l.a;
        if (str4 != null && !StringsKt.V(str4)) {
            a3 a3VarC = b3.c();
            a3VarC.a(str4);
            d2VarN.l((b3) a3VarC.build());
        }
        GeneratedMessageLite generatedMessageLiteBuild = d2VarN.build();
        generatedMessageLiteBuild.getClass();
        return (c3) generatedMessageLiteBuild;
    }
}
