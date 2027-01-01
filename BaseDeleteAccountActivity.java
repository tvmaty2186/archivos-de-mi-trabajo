package com.newleaf.app.android.victor.profile.setting.deleteaccount;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.BaseDeleteAccountActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.b;
import defpackage.fb;
import defpackage.w7b;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/BaseDeleteAccountActivity;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/b;", "VM", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseDeleteAccountActivity<B extends w7b, VM extends b> extends BaseVMActivity<B, VM> {
    public static final /* synthetic */ int G = 0;
    public final Lazy E;
    public final Lazy F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDeleteAccountActivity() {
        super(0);
        final int i2 = 0;
        this.E = kotlin.a.b(new Function0(this) { // from class: pd0
            public final /* synthetic */ BaseDeleteAccountActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                BaseDeleteAccountActivity baseDeleteAccountActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = BaseDeleteAccountActivity.G;
                        return new xw5(baseDeleteAccountActivity);
                    default:
                        int i5 = BaseDeleteAccountActivity.G;
                        String string = baseDeleteAccountActivity.getString(R.string.maximum_logout);
                        string.getClass();
                        return new yl9(baseDeleteAccountActivity, string);
                }
            }
        });
        final int i3 = 1;
        this.F = kotlin.a.b(new Function0(this) { // from class: pd0
            public final /* synthetic */ BaseDeleteAccountActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                BaseDeleteAccountActivity baseDeleteAccountActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = BaseDeleteAccountActivity.G;
                        return new xw5(baseDeleteAccountActivity);
                    default:
                        int i6 = BaseDeleteAccountActivity.G;
                        String string = baseDeleteAccountActivity.getString(R.string.maximum_logout);
                        string.getClass();
                        return new yl9(baseDeleteAccountActivity, string);
                }
            }
        });
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public void J() {
        final int i2 = 0;
        D().b.observe(this, new fb(3, new Function1(this) { // from class: od0
            public final /* synthetic */ BaseDeleteAccountActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                BaseDeleteAccountActivity baseDeleteAccountActivity = this.b;
                switch (i3) {
                    case 0:
                        Lazy lazy = baseDeleteAccountActivity.E;
                        Integer num = (Integer) obj;
                        int i4 = BaseDeleteAccountActivity.G;
                        if (num != null && num.intValue() == 1) {
                            ((xw5) lazy.getValue()).show();
                        } else if (num != null && num.intValue() == 0) {
                            ((xw5) lazy.getValue()).dismiss();
                        } else if (num != null && num.intValue() == 11) {
                            rea.g(R.string.network_exception_des);
                            ((xw5) lazy.getValue()).dismiss();
                        }
                        break;
                    default:
                        Integer num2 = (Integer) obj;
                        int i5 = BaseDeleteAccountActivity.G;
                        if (num2 != null && num2.intValue() == 1) {
                            baseDeleteAccountActivity.finish();
                        } else if (num2 != null && num2.intValue() == 2) {
                            rea.g(R.string.network_exception_des);
                        } else if (num2 != null && num2.intValue() == 3) {
                            ((yl9) baseDeleteAccountActivity.F.getValue()).show();
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        final int i3 = 1;
        ((b) D()).f2284h.observe(this, new fb(3, new Function1(this) { // from class: od0
            public final /* synthetic */ BaseDeleteAccountActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                BaseDeleteAccountActivity baseDeleteAccountActivity = this.b;
                switch (i4) {
                    case 0:
                        Lazy lazy = baseDeleteAccountActivity.E;
                        Integer num = (Integer) obj;
                        int i5 = BaseDeleteAccountActivity.G;
                        if (num != null && num.intValue() == 1) {
                            ((xw5) lazy.getValue()).show();
                        } else if (num != null && num.intValue() == 0) {
                            ((xw5) lazy.getValue()).dismiss();
                        } else if (num != null && num.intValue() == 11) {
                            rea.g(R.string.network_exception_des);
                            ((xw5) lazy.getValue()).dismiss();
                        }
                        break;
                    default:
                        Integer num2 = (Integer) obj;
                        int i6 = BaseDeleteAccountActivity.G;
                        if (num2 != null && num2.intValue() == 1) {
                            baseDeleteAccountActivity.finish();
                        } else if (num2 != null && num2.intValue() == 2) {
                            rea.g(R.string.network_exception_des);
                        } else if (num2 != null && num2.intValue() == 3) {
                            ((yl9) baseDeleteAccountActivity.F.getValue()).show();
                        }
                        break;
                }
                return Unit.a;
            }
        }));
    }
}
