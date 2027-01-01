package com.appsflyer.internal;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import com.appsflyer.AFLogger;
import com.cms.ad.sdk.api.Const;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.jl5;
import defpackage.my5;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u001c\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0019\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010%\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010,"}, d2 = {"Lcom/appsflyer/internal/AFf1zSDK;", "Lcom/appsflyer/internal/AFe1sSDK;", "", "Lcom/appsflyer/internal/AFe1tSDK;", "p0", "Ljava/util/concurrent/Executor;", "p1", "Lcom/appsflyer/internal/AFc1pSDK;", "p2", "Lcom/appsflyer/internal/AFc1iSDK;", "p3", "Lcom/appsflyer/internal/AFg1qSDK;", "p4", "Lcom/appsflyer/internal/AFf1gSDK;", "p5", "Lkotlin/Function1;", "Lcom/appsflyer/internal/AFe1rSDK;", "p6", "<init>", "(Lcom/appsflyer/internal/AFe1tSDK;Ljava/util/concurrent/Executor;Lcom/appsflyer/internal/AFc1pSDK;Lcom/appsflyer/internal/AFc1iSDK;Lcom/appsflyer/internal/AFg1qSDK;Lcom/appsflyer/internal/AFf1gSDK;Lkotlin/jvm/functions/Function1;)V", "", "getMonetizationNetwork", "()J", "getRevenue", "()Lcom/appsflyer/internal/AFe1rSDK;", "getMediationNetwork", "()V", "", "getCurrencyIso4217Code", "()Z", "component1", "Ljava/util/concurrent/Executor;", "areAllFieldsValid", "Lcom/appsflyer/internal/AFc1iSDK;", "AFAdRevenueData", "component3", "Lcom/appsflyer/internal/AFe1tSDK;", "component2", "Lcom/appsflyer/internal/AFg1qSDK;", "component4", "Lcom/appsflyer/internal/AFc1pSDK;", "toString", "Lkotlin/jvm/functions/Function1;", "hashCode", "Lcom/appsflyer/internal/AFf1gSDK;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AFf1zSDK extends AFe1sSDK<Unit> {

    /* JADX INFO: renamed from: areAllFieldsValid, reason: from kotlin metadata */
    @NotNull
    public AFc1iSDK AFAdRevenueData;

    /* JADX INFO: renamed from: component1, reason: from kotlin metadata */
    @NotNull
    public Executor getMonetizationNetwork;

    /* JADX INFO: renamed from: component2, reason: from kotlin metadata */
    @NotNull
    public AFg1qSDK getCurrencyIso4217Code;

    /* JADX INFO: renamed from: component3, reason: from kotlin metadata */
    @NotNull
    public AFe1tSDK getRevenue;

    /* JADX INFO: renamed from: component4, reason: from kotlin metadata */
    @NotNull
    public AFc1pSDK getMediationNetwork;

    /* JADX INFO: renamed from: hashCode, reason: from kotlin metadata */
    @NotNull
    public AFf1gSDK component2;

    /* JADX INFO: renamed from: toString, reason: from kotlin metadata */
    @NotNull
    public Function1<AFe1rSDK, Unit> component4;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class AFa1vSDK implements OutcomeReceiver {
        private /* synthetic */ AFf1zSDK getCurrencyIso4217Code;
        private /* synthetic */ CountDownLatch getMediationNetwork;
        private /* synthetic */ Ref$ObjectRef<AFe1rSDK> getMonetizationNetwork;

        public AFa1vSDK(Ref$ObjectRef<AFe1rSDK> ref$ObjectRef, CountDownLatch countDownLatch, AFf1zSDK aFf1zSDK) {
            this.getMonetizationNetwork = ref$ObjectRef;
            this.getMediationNetwork = countDownLatch;
            this.getCurrencyIso4217Code = aFf1zSDK;
        }

        public final /* synthetic */ void onError(Throwable th) {
            Exception exc = (Exception) th;
            exc.getClass();
            AFf1zSDK.AFAdRevenueData(exc);
            this.getMediationNetwork.countDown();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, com.appsflyer.internal.AFe1rSDK] */
        public final void onResult(@NotNull Object obj) {
            obj.getClass();
            this.getMonetizationNetwork.element = AFe1rSDK.SUCCESS;
            AFLogger.INSTANCE.d(AFg1cSDK.PRIVACY_SANDBOX, "Privacy Sandbox trigger has been registered successfully. ", true);
            this.getMediationNetwork.countDown();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AFf1zSDK(@NotNull AFe1tSDK aFe1tSDK, @NotNull Executor executor, @NotNull AFc1pSDK aFc1pSDK, @NotNull AFc1iSDK aFc1iSDK, @NotNull AFg1qSDK aFg1qSDK, @NotNull AFf1gSDK aFf1gSDK, @NotNull Function1<? super AFe1rSDK, Unit> function1) {
        super(AFe1mSDK.REGISTER_TRIGGER, new AFe1mSDK[]{AFe1mSDK.RC_CDN, AFe1mSDK.FETCH_ADVERTISING_ID}, null);
        aFe1tSDK.getClass();
        executor.getClass();
        aFc1pSDK.getClass();
        aFc1iSDK.getClass();
        aFg1qSDK.getClass();
        aFf1gSDK.getClass();
        function1.getClass();
        this.getRevenue = aFe1tSDK;
        this.getMonetizationNetwork = executor;
        this.getMediationNetwork = aFc1pSDK;
        this.AFAdRevenueData = aFc1iSDK;
        this.getCurrencyIso4217Code = aFg1qSDK;
        this.component2 = aFf1gSDK;
        this.component4 = function1;
        if (aFe1tSDK instanceof AFe1tSDK.AFa1tSDK) {
            this.getRevenue.add(AFe1mSDK.CONVERSION);
        }
        if (this.getRevenue instanceof AFe1tSDK.AFa1uSDK) {
            this.AFAdRevenueData.add(AFe1mSDK.CONVERSION);
        }
        if (this.getRevenue instanceof AFe1tSDK.AFa1vSDK) {
            this.AFAdRevenueData.add(AFe1mSDK.INAPP);
        }
    }

    public static final /* synthetic */ void AFAdRevenueData(Throwable th) {
        AFLogger.INSTANCE.e(AFg1cSDK.PRIVACY_SANDBOX, jl5.h("Error occurred: ", th.getMessage()), th, false, false, false, true);
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final boolean getCurrencyIso4217Code() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final void getMediationNetwork() {
        super.getMediationNetwork();
        AFe1rSDK aFe1rSDK = this.getMediationNetwork;
        if (aFe1rSDK != null) {
            this.component4.invoke(aFe1rSDK);
        }
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final long getMonetizationNetwork() {
        return Const.REPORT_TIME_INTERVAL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.appsflyer.internal.AFe1rSDK] */
    /* JADX WARN: Type inference failed for: r15v3, types: [T, com.appsflyer.internal.AFe1rSDK] */
    @Override // com.appsflyer.internal.AFe1sSDK
    @SuppressLint({"NewApi"})
    @NotNull
    public final AFe1rSDK getRevenue() {
        MeasurementManager measurementManagerE;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = AFe1rSDK.FAILURE;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            Context context = this.AFAdRevenueData.getRevenue;
            if (context != null && (measurementManagerE = my5.e(context.getSystemService(my5.g()))) != null) {
                new AFj1fSDK(this.getMediationNetwork, null, 2, null);
                Uri.Builder builderBuildUpon = Uri.parse(AFj1fSDK.getMediationNetwork()).buildUpon();
                String strComponent3 = this.getMediationNetwork.component3();
                if (strComponent3 == null) {
                    strComponent3 = "";
                }
                LinkedHashMap linkedHashMapI = kotlin.collections.b.i(new Pair("event_name", this.getRevenue.getCurrencyIso4217Code), new Pair(MBridgeConstans.APP_ID, this.getMediationNetwork.getRevenue.getRevenue.getPackageName()), new Pair("app_version", this.getMediationNetwork.n_().versionName), new Pair("sdk_version", AFc1pSDK.getCurrencyIso4217Code()), new Pair("api_version", AFc1pSDK.getMonetizationNetwork()), new Pair("timestamp", String.valueOf(this.getCurrencyIso4217Code.getRevenue())), new Pair("request_id", AFc1pSDK.getMediationNetwork()), new Pair("gaid", strComponent3));
                String mediationNetwork = AFb1iSDK.getMediationNetwork(this.getMediationNetwork.getMediationNetwork);
                if (mediationNetwork != null) {
                    linkedHashMapI.put("appsflyer_id", mediationNetwork);
                }
                Long lAFAdRevenueData = this.getCurrencyIso4217Code.AFAdRevenueData();
                if (lAFAdRevenueData != null) {
                    linkedHashMapI.put("install_time", String.valueOf(lAFAdRevenueData.longValue()));
                }
                AFe1tSDK aFe1tSDK = this.getRevenue;
                if (aFe1tSDK instanceof AFe1tSDK.AFa1vSDK) {
                    Float f = ((AFe1tSDK.AFa1vSDK) aFe1tSDK).getRevenue;
                    if (f != null) {
                        linkedHashMapI.put("event_revenue", String.valueOf(f.floatValue()));
                    }
                    Integer num = ((AFe1tSDK.AFa1vSDK) this.getRevenue).getMonetizationNetwork;
                    if (num != null) {
                        linkedHashMapI.put("event_count", String.valueOf(num.intValue()));
                    }
                }
                for (Map.Entry entry : linkedHashMapI.entrySet()) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                Uri uriBuild = builderBuildUpon.build();
                uriBuild.getClass();
                measurementManagerE.registerTrigger(uriBuild, this.getMonetizationNetwork, new AFa1vSDK(ref$ObjectRef, countDownLatch, this));
            }
            countDownLatch.await(4L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            ref$ObjectRef.element = AFe1rSDK.TIMEOUT;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.PRIVACY_SANDBOX, jl5.h("Error occurred: ", th.getMessage()), th, false, false, false, true);
        }
        return (AFe1rSDK) ref$ObjectRef.element;
    }
}
