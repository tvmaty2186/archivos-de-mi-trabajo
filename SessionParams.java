package io.bidmachine;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.text.TextUtils;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.BoolValue;
import com.explorestack.protobuf.Message;
import defpackage.gf8;
import defpackage.jna;
import defpackage.rya;
import io.bidmachine.analytics.BidMachineAnalytics;
import io.bidmachine.protobuf.RequestTokenPayload;
import io.bidmachine.protobuf.sdk.ContextualData;
import io.bidmachine.protobuf.sdk.Session;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ0\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0013H\u0002J\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0013H\u0002J$\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002¨\u0006\u001a"}, d2 = {"Lio/bidmachine/SessionParams;", "", "()V", "build", "", "context", "Landroid/content/Context;", "userContextBuilder", "Lcom/explorestack/protobuf/adcom/Context$User$Builder;", "sessionId", "", "adsType", "Lio/bidmachine/AdsType;", "requestTokenPayloadBuilder", "Lio/bidmachine/protobuf/RequestTokenPayload$Builder;", "createContextualDataBuilder", "Lio/bidmachine/protobuf/sdk/ContextualData$Builder;", "name", "impData", "", "createImpressionDataBuilder", "Lio/bidmachine/protobuf/sdk/ContextualData$ImpressionData$Builder;", "createSessionBuilder", "Lio/bidmachine/protobuf/sdk/Session$Builder;", "createSessionContextBuilder", "Lio/bidmachine/protobuf/sdk/Session$Context$Builder;", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SessionParams {
    private final ContextualData.Builder createContextualDataBuilder(AdsType adsType, String name, Map<String, ? extends Object> impData) {
        try {
            ContextualData.Builder mediatorName = ContextualData.newBuilder().setMediatorName(name);
            mediatorName.getClass();
            if (adsType != null) {
                mediatorName.setPlacement(adsType.getName());
            }
            ContextualData.ImpressionData.Builder builderCreateImpressionDataBuilder = createImpressionDataBuilder(impData);
            if (builderCreateImpressionDataBuilder != null) {
                mediatorName.setData(builderCreateImpressionDataBuilder);
            }
            return mediatorName;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:5:0x0012  */
    private final ContextualData.ImpressionData.Builder createImpressionDataBuilder(Map<String, ? extends Object> impData) {
        Integer numValueOf;
        Integer numValueOf2;
        try {
            ContextualData.ImpressionData.Builder builderNewBuilder = ContextualData.ImpressionData.newBuilder();
            builderNewBuilder.getClass();
            Object obj = impData.get("imimd");
            Handler handler = rya.a;
            if (obj == null) {
                numValueOf = null;
            } else if (obj instanceof Number) {
                numValueOf = Integer.valueOf(((Number) obj).intValue());
            } else {
                String string = obj.toString();
                if (TextUtils.isEmpty(string)) {
                    numValueOf = null;
                } else {
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt(string));
                    } catch (Throwable unused) {
                        numValueOf = null;
                    }
                }
            }
            if (numValueOf != null) {
                builderNewBuilder.setImimd(numValueOf.intValue());
            }
            Object obj2 = impData.get("imd");
            if (obj2 == null) {
                numValueOf2 = null;
            } else if (obj2 instanceof Number) {
                numValueOf2 = Integer.valueOf(((Number) obj2).intValue());
            } else {
                String string2 = obj2.toString();
                if (TextUtils.isEmpty(string2)) {
                    numValueOf2 = null;
                } else {
                    try {
                        numValueOf2 = Integer.valueOf(Integer.parseInt(string2));
                    } catch (Throwable unused2) {
                        numValueOf2 = null;
                    }
                }
            }
            if (numValueOf2 != null) {
                builderNewBuilder.setImd(numValueOf2.intValue());
            }
            Float fB = rya.b(impData.get("imwp"));
            if (fB != null) {
                builderNewBuilder.setImwp(fB.floatValue());
            }
            Float fB2 = rya.b(impData.get("wp"));
            if (fB2 != null) {
                builderNewBuilder.setWp(fB2.floatValue());
            }
            Object obj3 = impData.get("imagency");
            if (obj3 != null) {
                builderNewBuilder.setImagency(obj3.toString());
            }
            Object obj4 = impData.get("agency");
            if (obj4 != null) {
                builderNewBuilder.setAgency(obj4.toString());
            }
            Object obj5 = impData.get("imcurl");
            if (obj5 != null) {
                builderNewBuilder.setImcurl(obj5.toString());
            }
            Object obj6 = impData.get("clcurl");
            if (obj6 != null) {
                builderNewBuilder.setClcurl(obj6.toString());
            }
            return builderNewBuilder;
        } catch (Throwable unused3) {
            return null;
        }
    }

    private final Session.Builder createSessionBuilder(Context context, String sessionId, AdsType adsType) {
        try {
            Session.Builder sessionId2 = Session.newBuilder().setSessionId(sessionId);
            sessionId2.getClass();
            Session.Context.Builder builderCreateSessionContextBuilder = createSessionContextBuilder(context, adsType);
            if (builderCreateSessionContextBuilder != null) {
                sessionId2.setContext(builderCreateSessionContextBuilder);
            }
            return sessionId2;
        } catch (Throwable unused) {
            return null;
        }
    }

    private final Session.Context.Builder createSessionContextBuilder(Context context, AdsType adsType) {
        ContextualData.Builder builderCreateContextualDataBuilder;
        try {
            SharedPreferences sharedPreferencesA = gf8.a(context);
            long jG = gf8.G(sharedPreferencesA, "first_app_launch_ms", 0L);
            if (jG == 0) {
                jG = System.currentTimeMillis();
                gf8.K(sharedPreferencesA, "first_app_launch_ms", Long.valueOf(jG));
            }
            Date date = new Date(jG);
            SessionManager sessionManager = SessionManager.get();
            sessionManager.getClass();
            Session.Context.Builder retention = Session.Context.newBuilder().setSessionduration(sessionManager.getSessionDurationSec()).setLastSessionDuration(sessionManager.getLastSessionDurationSec()).setSc(sessionManager.getSessionCount()).setRetention((int) (Math.abs(jna.w(new Date(System.currentTimeMillis())) - jna.w(date)) / 86400000));
            retention.getClass();
            for (Map.Entry<String, Map<String, Object>> entry : (adsType != null ? BidMachineAnalytics.INSTANCE.getImpData(SessionParamsKt.getAdsTypeId(adsType)) : kotlin.collections.b.d()).entrySet()) {
                Map<String, ? extends Object> map = (Map) entry.getValue();
                if (!map.isEmpty() && (builderCreateContextualDataBuilder = createContextualDataBuilder(adsType, entry.getKey(), map)) != null) {
                    retention.addData(builderCreateContextualDataBuilder);
                }
            }
            BidMachineAnalytics bidMachineAnalytics = BidMachineAnalytics.INSTANCE;
            Object property = bidMachineAnalytics.getProperty("iap");
            if (property != null && (property instanceof Boolean)) {
                retention.setIap(BoolValue.of(((Boolean) property).booleanValue()));
            }
            Object property2 = bidMachineAnalytics.getProperty("iaa");
            if (property2 != null && (property2 instanceof Boolean)) {
                retention.setIaa(BoolValue.of(((Boolean) property2).booleanValue()));
            }
            return retention;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void build(@NotNull Context context, @NotNull com.explorestack.protobuf.adcom.Context.User.Builder userContextBuilder, @NotNull String sessionId, @Nullable AdsType adsType) {
        context.getClass();
        userContextBuilder.getClass();
        sessionId.getClass();
        Session.Builder builderCreateSessionBuilder = createSessionBuilder(context, sessionId, adsType);
        if (builderCreateSessionBuilder != null) {
            Message messageBuild = builderCreateSessionBuilder.build();
            messageBuild.getClass();
            Any anyPack = Any.pack(messageBuild);
            anyPack.getClass();
            userContextBuilder.addExtProto(anyPack);
        }
    }

    public final void build(@NotNull Context context, @NotNull RequestTokenPayload.Builder requestTokenPayloadBuilder, @NotNull String sessionId, @Nullable AdsType adsType) {
        context.getClass();
        requestTokenPayloadBuilder.getClass();
        sessionId.getClass();
        Session.Builder builderCreateSessionBuilder = createSessionBuilder(context, sessionId, adsType);
        if (builderCreateSessionBuilder != null) {
            requestTokenPayloadBuilder.setSession(builderCreateSessionBuilder);
        }
    }
}
