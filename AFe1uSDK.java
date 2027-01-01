package com.appsflyer.internal;

import android.annotation.SuppressLint;
import com.appsflyer.internal.AFe1lSDK.AnonymousClass5;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFe1uSDK {

    @NotNull
    public final AFc1iSDK AFAdRevenueData;

    @NotNull
    private final AFe1lSDK component1;

    @NotNull
    private final AFf1gSDK component3;

    @NotNull
    public final AFc1qSDK getCurrencyIso4217Code;

    @NotNull
    private final AFc1pSDK getMediationNetwork;

    @NotNull
    private final AFg1qSDK getMonetizationNetwork;

    @NotNull
    private final ExecutorService getRevenue;

    public AFe1uSDK(@NotNull AFc1qSDK aFc1qSDK, @NotNull AFc1iSDK aFc1iSDK, @NotNull AFc1pSDK aFc1pSDK, @NotNull ExecutorService executorService, @NotNull AFg1qSDK aFg1qSDK, @NotNull AFf1gSDK aFf1gSDK, @NotNull AFe1lSDK aFe1lSDK) {
        aFc1qSDK.getClass();
        aFc1iSDK.getClass();
        aFc1pSDK.getClass();
        executorService.getClass();
        aFg1qSDK.getClass();
        aFf1gSDK.getClass();
        aFe1lSDK.getClass();
        this.getCurrencyIso4217Code = aFc1qSDK;
        this.AFAdRevenueData = aFc1iSDK;
        this.getMediationNetwork = aFc1pSDK;
        this.getRevenue = executorService;
        this.getMonetizationNetwork = aFg1qSDK;
        this.component3 = aFf1gSDK;
        this.component1 = aFe1lSDK;
    }

    @SuppressLint({"NewApi"})
    public final void AFAdRevenueData() {
        if (this.getCurrencyIso4217Code.getMonetizationNetwork("didSendRevenueTriggerOnLastBackground", true) || !AFj1iSDK.getRevenue(this.AFAdRevenueData.getRevenue)) {
            return;
        }
        getMonetizationNetwork(AFe1tSDK.AFa1uSDK.INSTANCE, new Function1<AFe1rSDK, Unit>() { // from class: com.appsflyer.internal.AFe1uSDK.4
            {
                super(1);
            }

            public final void getMediationNetwork(@NotNull AFe1rSDK aFe1rSDK) {
                aFe1rSDK.getClass();
                if (aFe1rSDK == AFe1rSDK.SUCCESS) {
                    AFe1uSDK.this.getCurrencyIso4217Code.AFAdRevenueData("didSendRevenueTriggerOnLastBackground", true);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                getMediationNetwork((AFe1rSDK) obj);
                return Unit.a;
            }
        });
    }

    @SuppressLint({"NewApi"})
    public final void getMonetizationNetwork(@NotNull AFe1tSDK aFe1tSDK, @NotNull Function1<? super AFe1rSDK, Unit> function1) {
        aFe1tSDK.getClass();
        function1.getClass();
        AFf1zSDK aFf1zSDK = new AFf1zSDK(aFe1tSDK, this.getRevenue, this.getMediationNetwork, this.AFAdRevenueData, this.getMonetizationNetwork, this.component3, function1);
        AFe1lSDK aFe1lSDK = this.component1;
        aFe1lSDK.getRevenue.execute(aFe1lSDK.new AnonymousClass5(aFf1zSDK));
    }
}
