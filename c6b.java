package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.billingclient.api.ProductDetails;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class c6b {
    public static final void a(View view, Integer num, Integer num2) {
        if (num == null || num2 == null || num.intValue() == 0 || num2.intValue() == 0 || view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(num.intValue(), num2.intValue());
        } else {
            layoutParams.width = num.intValue();
            layoutParams.height = num2.intValue();
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0038 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    public static final void b(TextView textView, String str, String str2) {
        String strConcat;
        Object obj;
        if (textView != null) {
            ArrayList arrayList = na4.a.e;
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i2);
                    i2++;
                    ProductDetails productDetails = (ProductDetails) obj;
                    if (productDetails != null && TextUtils.equals(str, productDetails.getProductId())) {
                        break;
                    }
                }
                ProductDetails productDetails2 = (ProductDetails) obj;
                if (productDetails2 == null) {
                    if (str2 == null) {
                        str2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                    }
                    strConcat = "$".concat(str2);
                } else {
                    ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails2.getOneTimePurchaseOfferDetails();
                    strConcat = oneTimePurchaseOfferDetails != null ? oneTimePurchaseOfferDetails.getFormattedPrice() : null;
                    if (strConcat == null) {
                        if (str2 == null) {
                            str2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                        }
                        strConcat = "$".concat(str2);
                    }
                }
            } else {
                if (str2 == null) {
                    str2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                }
                strConcat = "$".concat(str2);
            }
            textView.setText(strConcat);
        }
    }

    public static final void c(SmartRefreshLayout smartRefreshLayout, UIStatus uIStatus) {
        if (smartRefreshLayout == null || uIStatus == null) {
            return;
        }
        switch (b6b.$EnumSwitchMapping$0[uIStatus.ordinal()]) {
            case 9:
                smartRefreshLayout.B = true;
                break;
            case 10:
                smartRefreshLayout.B = false;
                break;
            case 11:
                smartRefreshLayout.A(true);
                break;
            case 12:
                smartRefreshLayout.A(false);
                break;
            default:
                smartRefreshLayout.A(false);
                break;
        }
    }

    public static final void d(SmartRefreshLayout smartRefreshLayout, UIStatus uIStatus) {
        if (smartRefreshLayout == null || uIStatus == null) {
            return;
        }
        int i2 = b6b.$EnumSwitchMapping$0[uIStatus.ordinal()];
        if (i2 == 7) {
            smartRefreshLayout.s();
        } else if (i2 != 8) {
            smartRefreshLayout.s();
        } else {
            smartRefreshLayout.r(true);
        }
    }

    public static final void e(LoadFailView loadFailView, UIStatus uIStatus) {
        if (loadFailView == null || uIStatus == null) {
            return;
        }
        int i2 = b6b.$EnumSwitchMapping$0[uIStatus.ordinal()];
        if (i2 == 1) {
            loadFailView.k();
            return;
        }
        if (i2 == 2) {
            loadFailView.f();
            return;
        }
        if (i2 == 3) {
            loadFailView.h();
        } else if (i2 != 4) {
            loadFailView.i();
        } else {
            loadFailView.i();
        }
    }

    public static final void f(LoadFailView loadFailView, UIStatus uIStatus) {
        if (loadFailView == null || uIStatus == null) {
            return;
        }
        switch (b6b.$EnumSwitchMapping$0[uIStatus.ordinal()]) {
            case 1:
                loadFailView.e();
                break;
            case 2:
                loadFailView.f();
                break;
            case 3:
                loadFailView.h();
                break;
            case 4:
                loadFailView.i();
                break;
            case 5:
            case 6:
                break;
            default:
                loadFailView.i();
                break;
        }
    }

    public static final void g(TextView textView, String str) {
        if (str == null || str.length() == 0) {
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView != null) {
                textView.setText(str);
            }
        }
    }

    public static final void h(TextView textView, SkuDetail skuDetail) {
        if (textView != null) {
            String mark = skuDetail != null ? skuDetail.getMark() : null;
            if (mark == null || mark.length() == 0) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            skuDetail.getClass();
            textView.setText(skuDetail.getMark());
        }
    }
}
