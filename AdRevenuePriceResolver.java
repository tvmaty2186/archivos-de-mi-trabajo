package com.cms.ad.sdk.report;

import com.appsflyer.AppsFlyerProperties;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.cms.ad.sdk.util.NumberExtensionsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/cms/ad/sdk/report/AdRevenuePriceResolver;", "", "<init>", "()V", "GAM_CURRENCY_CODE", "", "MICROS_PER_DOLLAR", "", "resolveGamReportFields", "Lcom/cms/ad/sdk/report/GamReportFields;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "resolveGamReportFieldsForUnitConfig", "unitConfig", "Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "resolveBasePrice", "fallbackPrice", "resolveReportPrice", "resolveReportPriceForUnitConfig", "resolveCurrencyCode", AppsFlyerProperties.CURRENCY_CODE, "resolvePrecisionType", "precisionType", "resolveValueMicros", "valueMicros", "resolveCurrentUnitConfig", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdRevenuePriceResolver {

    @NotNull
    private static final String GAM_CURRENCY_CODE = "USD";

    @NotNull
    public static final AdRevenuePriceResolver INSTANCE = new AdRevenuePriceResolver();
    private static final double MICROS_PER_DOLLAR = 1000000.0d;

    private AdRevenuePriceResolver() {
    }

    private final UnitConfig resolveCurrentUnitConfig(AdUnitState adUnitState) {
        UnitConfig unitConfig;
        UnitConfig unitConfigResolveCurrentGamUnitConfig$cms_ad_sdk_release;
        if (adUnitState == null || (unitConfig = adUnitState.getUnitConfig()) == null) {
            return null;
        }
        AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
        return (adServiceConfig == null || (unitConfigResolveCurrentGamUnitConfig$cms_ad_sdk_release = adServiceConfig.resolveCurrentGamUnitConfig$cms_ad_sdk_release(adUnitState.getSubSlotState().getSubSlot().getSubSlotId(), unitConfig)) == null) ? unitConfig : unitConfigResolveCurrentGamUnitConfig$cms_ad_sdk_release;
    }

    public final double resolveBasePrice(double fallbackPrice, @Nullable AdUnitState adUnitState) {
        GamReportFields gamReportFieldsResolveGamReportFields = resolveGamReportFields(adUnitState);
        return gamReportFieldsResolveGamReportFields != null ? gamReportFieldsResolveGamReportFields.getAdValue() : fallbackPrice;
    }

    @NotNull
    public final String resolveCurrencyCode(@Nullable String currencyCode, @Nullable AdUnitState adUnitState) {
        String adValueCurrency;
        GamReportFields gamReportFieldsResolveGamReportFields = resolveGamReportFields(adUnitState);
        if (gamReportFieldsResolveGamReportFields == null || (adValueCurrency = gamReportFieldsResolveGamReportFields.getAdValueCurrency()) == null) {
            return currencyCode == null ? "" : currencyCode;
        }
        return adValueCurrency;
    }

    @Nullable
    public final GamReportFields resolveGamReportFields(@Nullable AdUnitState adUnitState) {
        return resolveGamReportFieldsForUnitConfig(resolveCurrentUnitConfig(adUnitState));
    }

    @Nullable
    public final GamReportFields resolveGamReportFieldsForUnitConfig(@Nullable UnitConfig unitConfig) {
        if (unitConfig == null || !unitConfig.isGamDirect()) {
            return null;
        }
        double runtimeDeliveryCpm = unitConfig.getRuntimeDeliveryCpm();
        return new GamReportFields((Math.abs(runtimeDeliveryCpm) > Double.MAX_VALUE || runtimeDeliveryCpm < 0.0d) ? 0.0d : runtimeDeliveryCpm, "USD", String.valueOf(AdValue.INSTANCE.getPRECISE()), Const.BiddingType.BIDING.getValue(), unitConfig.getAdUnitId(), Const.ADMOB_GAM, Const.ADMOB_GAM);
    }

    @NotNull
    public final String resolvePrecisionType(@NotNull String precisionType, @Nullable AdUnitState adUnitState) {
        String adValuePrecision;
        precisionType.getClass();
        GamReportFields gamReportFieldsResolveGamReportFields = resolveGamReportFields(adUnitState);
        return (gamReportFieldsResolveGamReportFields == null || (adValuePrecision = gamReportFieldsResolveGamReportFields.getAdValuePrecision()) == null) ? precisionType : adValuePrecision;
    }

    public final double resolveReportPrice(double fallbackPrice, @Nullable AdUnitState adUnitState) {
        GamReportFields gamReportFieldsResolveGamReportFields = resolveGamReportFields(adUnitState);
        return gamReportFieldsResolveGamReportFields != null ? gamReportFieldsResolveGamReportFields.getAdValue() : fallbackPrice;
    }

    public final double resolveReportPriceForUnitConfig(double fallbackPrice, @Nullable UnitConfig unitConfig) {
        GamReportFields gamReportFieldsResolveGamReportFieldsForUnitConfig = resolveGamReportFieldsForUnitConfig(unitConfig);
        return gamReportFieldsResolveGamReportFieldsForUnitConfig != null ? gamReportFieldsResolveGamReportFieldsForUnitConfig.getAdValue() : fallbackPrice;
    }

    @NotNull
    public final String resolveValueMicros(@NotNull String valueMicros, @Nullable AdUnitState adUnitState) {
        valueMicros.getClass();
        GamReportFields gamReportFieldsResolveGamReportFields = resolveGamReportFields(adUnitState);
        return gamReportFieldsResolveGamReportFields == null ? valueMicros : NumberExtensionsKt.toPlainString(gamReportFieldsResolveGamReportFields.getAdValue() * MICROS_PER_DOLLAR);
    }
}
