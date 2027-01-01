package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.internal.a1;
import com.tapjoy.internal.j1;
import defpackage.iw9;
import defpackage.u11;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class TJCurrency {
    public Boolean a;
    public TJEarnedCurrencyListener b;
    public final SharedPreferences c;
    public final ExecutorService d = Executors.newSingleThreadExecutor();

    public TJCurrency(Context context) {
        this.c = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
    }

    public final boolean a() {
        if (this.a == null) {
            if (!this.c.contains(TapjoyConstants.PREF_CURRENCY_SELF_MANAGED)) {
                return false;
            }
            this.a = Boolean.valueOf(this.c.getBoolean(TapjoyConstants.PREF_CURRENCY_SELF_MANAGED, false));
        }
        return this.a.booleanValue();
    }

    public void awardCurrency(int i2, TJAwardCurrencyListener tJAwardCurrencyListener) {
        if (i2 < 0) {
            TapjoyLog.e("Amount must be a positive number for the awardCurrency API");
            if (tJAwardCurrencyListener != null) {
                tJAwardCurrencyListener.onAwardCurrencyResponseFailure("Amount must be a positive number for the awardCurrency API");
                return;
            }
            return;
        }
        if (!a()) {
            this.d.submit(new u11(this, i2, tJAwardCurrencyListener, 21));
            return;
        }
        TapjoyLog.e("awardCurrency is not supported with self managed currency");
        if (tJAwardCurrencyListener != null) {
            tJAwardCurrencyListener.onAwardCurrencyResponseFailure("awardCurrency is not supported with self managed currency");
        }
    }

    public void getCurrencyBalance(TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener) {
        if (!a()) {
            this.d.submit(new iw9(4, this, tJGetCurrencyBalanceListener));
            return;
        }
        TapjoyLog.e("getCurrencyBalance is not supported with self managed currency");
        if (tJGetCurrencyBalanceListener != null) {
            tJGetCurrencyBalanceListener.onGetCurrencyBalanceResponseFailure("getCurrencyBalance is not supported with self managed currency");
        }
    }

    public void setEarnedCurrencyListener(TJEarnedCurrencyListener tJEarnedCurrencyListener) {
        this.b = tJEarnedCurrencyListener;
    }

    public void spendCurrency(int i2, TJSpendCurrencyListener tJSpendCurrencyListener) {
        if (i2 < 0) {
            TapjoyLog.e("Amount must be a positive number for the spendCurrency API");
            if (tJSpendCurrencyListener != null) {
                tJSpendCurrencyListener.onSpendCurrencyResponseFailure("Amount must be a positive number for the spendCurrency API");
                return;
            }
            return;
        }
        if (!a()) {
            this.d.submit(new u11(this, i2, tJSpendCurrencyListener, 20));
            return;
        }
        TapjoyLog.e("spendCurrency is not supported with self managed currency");
        if (tJSpendCurrencyListener != null) {
            tJSpendCurrencyListener.onSpendCurrencyResponseFailure("spendCurrency is not supported with self managed currency");
        }
    }

    public final /* synthetic */ void a(TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener) {
        new a1().a(tJGetCurrencyBalanceListener, this.b, this.c);
    }

    public final /* synthetic */ void a(int i2, TJSpendCurrencyListener tJSpendCurrencyListener) {
        new j1(Integer.valueOf(i2)).a(tJSpendCurrencyListener, this.c);
    }

    public final /* synthetic */ void a(int i2, TJAwardCurrencyListener tJAwardCurrencyListener) {
        new com.tapjoy.internal.s0(Integer.valueOf(i2)).a(tJAwardCurrencyListener, this.c, TJVerifier.INSTANCE.getTapjoyAwardCurrencyVerifierAndTimeStampParams(i2));
    }
}
