package com.unity3d.ads.core.data.datasource;

import android.os.Bundle;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.core.data.model.AdRevenueData;
import com.unity3d.ads.core.data.model.AdRevenueOrigin;
import com.unity3d.ads.core.domain.events.HandleAdRevenueEvent;
import com.unity3d.ads.core.log.Logger;
import defpackage.by4;
import defpackage.do3;
import defpackage.ez9;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.r55;
import defpackage.ws1;
import gatewayprotocol.v1.ClientInfoOuterClass;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001e¨\u0006 "}, d2 = {"Lcom/unity3d/ads/core/data/datasource/MaxAdRevenueListener;", "", "Lcom/unity3d/ads/core/domain/events/HandleAdRevenueEvent;", "handleAdRevenueEvent", "Lws1;", Keys.WebAuth.QUERY_SCOPE, "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lcom/unity3d/ads/core/domain/events/HandleAdRevenueEvent;Lws1;Lcom/unity3d/ads/core/log/Logger;)V", "Landroid/os/Bundle;", TJAdUnitConstants.String.BUNDLE, "Lcom/unity3d/ads/core/data/model/AdRevenueData;", "parseRevenueBundle", "(Landroid/os/Bundle;)Lcom/unity3d/ads/core/data/model/AdRevenueData;", "", "bundleToTraceString", "(Landroid/os/Bundle;)Ljava/lang/String;", "validateString", "(Ljava/lang/String;)Ljava/lang/String;", "formatStr", "Lcom/unity3d/ads/core/data/model/AdRevenueAdFormat;", "parseMaxAdFormatString", "(Ljava/lang/String;)Lcom/unity3d/ads/core/data/model/AdRevenueAdFormat;", "messageData", "", "onMessageReceived", "(Landroid/os/Bundle;)V", "Lcom/unity3d/ads/core/domain/events/HandleAdRevenueEvent;", "Lws1;", "Lcom/unity3d/ads/core/log/Logger;", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MaxAdRevenueListener {

    @NotNull
    private static final String KEY_AD_FORMAT = "ad_format";

    @NotNull
    private static final String KEY_COUNTRY_CODE = "country_code";

    @NotNull
    private static final String KEY_MAX_AD_UNIT_ID = "max_ad_unit_id";

    @NotNull
    private static final String KEY_NETWORK_NAME = "network_name";

    @NotNull
    private static final String KEY_REVENUE = "revenue";

    @NotNull
    private static final String KEY_THIRD_PARTY_AD_PLACEMENT_ID = "third_party_ad_placement_id";
    private static final int MAX_STRING_LENGTH = 500;

    @NotNull
    private final HandleAdRevenueEvent handleAdRevenueEvent;

    @NotNull
    private final Logger logger;

    @NotNull
    private final ws1 scope;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.MaxAdRevenueListener$onMessageReceived$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.data.datasource.MaxAdRevenueListener$onMessageReceived$2", f = "MaxAdRevenueListener.kt", i = {0}, l = {45}, m = "invokeSuspend", n = {"adRevenueData"}, s = {"L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bundle $messageData;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Bundle bundle, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$messageData = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MaxAdRevenueListener.this.new AnonymousClass2(this.$messageData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AdRevenueData adRevenueData;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    b.b(obj);
                    AdRevenueData revenueBundle = MaxAdRevenueListener.this.parseRevenueBundle(this.$messageData);
                    MaxAdRevenueListener maxAdRevenueListener = MaxAdRevenueListener.this;
                    if (revenueBundle != null) {
                        HandleAdRevenueEvent handleAdRevenueEvent = maxAdRevenueListener.handleAdRevenueEvent;
                        ClientInfoOuterClass.MediationProvider mediationProvider = ClientInfoOuterClass.MediationProvider.MEDIATION_PROVIDER_MAX;
                        AdRevenueOrigin adRevenueOrigin = AdRevenueOrigin.AUTOMATIC_COLLECTION;
                        this.L$0 = revenueBundle;
                        this.label = 1;
                        if (handleAdRevenueEvent.invoke(revenueBundle, mediationProvider, adRevenueOrigin, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        adRevenueData = revenueBundle;
                    } else {
                        Logger.DefaultImpls.trace$default(maxAdRevenueListener.logger, "Failed to parse revenue event", null, 2, null);
                    }
                    return Unit.a;
                }
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                adRevenueData = (AdRevenueData) this.L$0;
                b.b(obj);
                Logger.DefaultImpls.trace$default(MaxAdRevenueListener.this.logger, "Ad revenue event sent: revenue=" + adRevenueData.getRevenue() + ", network=" + adRevenueData.getNetworkName(), null, 2, null);
            } catch (Exception e) {
                MaxAdRevenueListener.this.logger.trace("Failed to process ad revenue event", e);
            }
            return Unit.a;
        }
    }

    public MaxAdRevenueListener(@NotNull HandleAdRevenueEvent handleAdRevenueEvent, @NotNull ws1 ws1Var, @NotNull Logger logger) {
        handleAdRevenueEvent.getClass();
        ws1Var.getClass();
        logger.getClass();
        this.handleAdRevenueEvent = handleAdRevenueEvent;
        this.scope = ws1Var;
        this.logger = logger;
    }

    private final String bundleToTraceString(Bundle bundle) {
        try {
            if (bundle.isEmpty()) {
                return JsonUtils.EMPTY_JSON;
            }
            Set<String> setKeySet = bundle.keySet();
            setKeySet.getClass();
            return CollectionsKt.U(setKeySet, null, "{", "}", new by4(1, bundle), 25);
        } catch (Throwable unused) {
            return "<error serializing bundle>";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence bundleToTraceString$lambda$1(Bundle bundle, String str) {
        String string;
        StringBuilder sb;
        try {
            Object obj = bundle.get(str);
            if (obj == null) {
                string = "null";
            } else if (obj instanceof String) {
                if (((String) obj).length() <= 500) {
                    sb = new StringBuilder("\"");
                    sb.append((String) obj);
                    sb.append('\"');
                } else {
                    sb = new StringBuilder("\"");
                    sb.append(ez9.K(500, (String) obj));
                    sb.append("...\"");
                }
                string = sb.toString();
            } else {
                string = obj.toString();
            }
            return str + '=' + string;
        } catch (Throwable unused) {
            return do3.i(str, "=<error>");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMessageReceived$lambda$0(MaxAdRevenueListener maxAdRevenueListener, Bundle bundle) {
        return "Ad revenue subscribed event (raw): " + maxAdRevenueListener.bundleToTraceString(bundle);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r1.equals("REWARDED_INTERSTITIAL") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r1.equals("REWARDED_INTER") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        if (r1.equals("REWARDED") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        return com.unity3d.ads.core.data.model.AdRevenueAdFormat.REWARDED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        if (r1.equals("INTER") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0060, code lost:
    
        if (r1.equals("INTERSTITIAL") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0065, code lost:
    
        return com.unity3d.ads.core.data.model.AdRevenueAdFormat.INTERSTITIAL;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.unity3d.ads.core.data.model.AdRevenueAdFormat parseMaxAdFormatString(java.lang.String r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L78
            boolean r1 = kotlin.text.StringsKt.V(r2)
            if (r1 == 0) goto La
            goto L78
        La:
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r1 = r2.toUpperCase(r1)
            r1.getClass()
            int r0 = r1.hashCode()
            switch(r0) {
                case -1999289321: goto L66;
                case -1372958932: goto L5a;
                case 2374915: goto L4e;
                case 69823676: goto L45;
                case 543046670: goto L39;
                case 1654540619: goto L30;
                case 1854800829: goto L27;
                case 1951953708: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L6e
        L1b:
            java.lang.String r0 = "BANNER"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L24
            goto L6e
        L24:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r1 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.BANNER
            return r1
        L27:
            java.lang.String r0 = "REWARDED_INTERSTITIAL"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L42
            goto L6e
        L30:
            java.lang.String r0 = "REWARDED_INTER"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L42
            goto L6e
        L39:
            java.lang.String r0 = "REWARDED"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L42
            goto L6e
        L42:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r1 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.REWARDED
            return r1
        L45:
            java.lang.String r0 = "INTER"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L63
            goto L6e
        L4e:
            java.lang.String r0 = "MREC"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L57
            goto L6e
        L57:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r1 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.MREC
            return r1
        L5a:
            java.lang.String r0 = "INTERSTITIAL"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L63
            goto L6e
        L63:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r1 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.INTERSTITIAL
            return r1
        L66:
            java.lang.String r0 = "NATIVE"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L75
        L6e:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat$Companion r1 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.INSTANCE
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r1 = r1.fromString(r2)
            return r1
        L75:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r1 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.NATIVE
            return r1
        L78:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.datasource.MaxAdRevenueListener.parseMaxAdFormatString(java.lang.String):com.unity3d.ads.core.data.model.AdRevenueAdFormat");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:15:0x004b, B:17:0x0053, B:19:0x005a, B:21:0x0062, B:23:0x0069, B:25:0x0071, B:27:0x0078, B:29:0x0080, B:31:0x0087, B:9:0x001c, B:11:0x0026, B:13:0x0033, B:14:0x0039), top: B:35:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:15:0x004b, B:17:0x0053, B:19:0x005a, B:21:0x0062, B:23:0x0069, B:25:0x0071, B:27:0x0078, B:29:0x0080, B:31:0x0087, B:9:0x001c, B:11:0x0026, B:13:0x0033, B:14:0x0039), top: B:35:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:15:0x004b, B:17:0x0053, B:19:0x005a, B:21:0x0062, B:23:0x0069, B:25:0x0071, B:27:0x0078, B:29:0x0080, B:31:0x0087, B:9:0x001c, B:11:0x0026, B:13:0x0033, B:14:0x0039), top: B:35:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x0080 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:15:0x004b, B:17:0x0053, B:19:0x005a, B:21:0x0062, B:23:0x0069, B:25:0x0071, B:27:0x0078, B:29:0x0080, B:31:0x0087, B:9:0x001c, B:11:0x0026, B:13:0x0033, B:14:0x0039), top: B:35:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    public final AdRevenueData parseRevenueBundle(Bundle bundle) {
        Double dValueOf;
        String string;
        String strValidateString;
        String string2;
        String strValidateString2;
        String string3;
        String strValidateString3;
        String string4;
        String strValidateString4;
        try {
            if (bundle.containsKey(KEY_REVENUE)) {
                double d = bundle.getDouble(KEY_REVENUE);
                if (d < 0.0d || Math.abs(d) > Double.MAX_VALUE) {
                    Logger.DefaultImpls.trace$default(this.logger, "Invalid or missing revenue in revenue event: " + d, null, 2, null);
                } else {
                    dValueOf = Double.valueOf(d);
                }
                string = bundle.getString(KEY_COUNTRY_CODE);
                if (string != null) {
                    strValidateString = validateString(string);
                } else {
                    strValidateString = null;
                }
                string2 = bundle.getString(KEY_NETWORK_NAME);
                if (string2 != null) {
                    strValidateString2 = validateString(string2);
                } else {
                    strValidateString2 = null;
                }
                string3 = bundle.getString(KEY_MAX_AD_UNIT_ID);
                if (string3 != null) {
                    strValidateString3 = validateString(string3);
                } else {
                    strValidateString3 = null;
                }
                string4 = bundle.getString(KEY_THIRD_PARTY_AD_PLACEMENT_ID);
                if (string4 != null) {
                    strValidateString4 = validateString(string4);
                } else {
                    strValidateString4 = null;
                }
                return new AdRevenueData(null, dValueOf, strValidateString, strValidateString2, strValidateString3, strValidateString4, parseMaxAdFormatString(bundle.getString(KEY_AD_FORMAT)), 1, null);
            }
            Logger.DefaultImpls.trace$default(this.logger, "Missing revenue key in revenue event", null, 2, null);
            dValueOf = null;
            string = bundle.getString(KEY_COUNTRY_CODE);
            if (string != null) {
                strValidateString = validateString(string);
            } else {
                strValidateString = null;
            }
            string2 = bundle.getString(KEY_NETWORK_NAME);
            if (string2 != null) {
                strValidateString2 = validateString(string2);
            } else {
                strValidateString2 = null;
            }
            string3 = bundle.getString(KEY_MAX_AD_UNIT_ID);
            if (string3 != null) {
                strValidateString3 = validateString(string3);
            } else {
                strValidateString3 = null;
            }
            string4 = bundle.getString(KEY_THIRD_PARTY_AD_PLACEMENT_ID);
            if (string4 != null) {
                strValidateString4 = validateString(string4);
            } else {
                strValidateString4 = null;
            }
            return new AdRevenueData(null, dValueOf, strValidateString, strValidateString2, strValidateString3, strValidateString4, parseMaxAdFormatString(bundle.getString(KEY_AD_FORMAT)), 1, null);
        } catch (Exception e) {
            this.logger.trace("Failed to parse revenue Bundle", e);
            return null;
        }
    }

    private final String validateString(String str) {
        if (StringsKt.V(str) || str.length() > 500) {
            return null;
        }
        return str;
    }

    public final void onMessageReceived(@NotNull Bundle messageData) {
        messageData.getClass();
        this.logger.trace(new r55(15, this, messageData));
        ki1.C(this.scope, null, null, new AnonymousClass2(messageData, null), 3);
    }
}
