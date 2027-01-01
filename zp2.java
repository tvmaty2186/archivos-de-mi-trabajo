package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.category.CategoryFilterActivity;
import com.newleaf.app.android.victor.hall.discover.newhall.BaseDiscoverFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zp2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverFirstChannelFragment b;

    public /* synthetic */ zp2(DiscoverFirstChannelFragment discoverFirstChannelFragment, int i2) {
        this.a = i2;
        this.b = discoverFirstChannelFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        DiscoverFirstChannelFragment discoverFirstChannelFragment = this.b;
        switch (i2) {
            case 0:
                Fragment parentFragment = discoverFirstChannelFragment.getParentFragment();
                if (parentFragment != null) {
                    return (w46) e94.v(parentFragment, w46.class);
                }
                return null;
            case 1:
                discoverFirstChannelFragment.f2023i = true;
                if (SystemClock.elapsedRealtime() - discoverFirstChannelFragment.o >= 3000) {
                    discoverFirstChannelFragment.o = SystemClock.elapsedRealtime();
                    c.S(lt8.a, "main_scene", "home_rs_logo", null, null, null, 0, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                    try {
                        Fragment fragmentY = discoverFirstChannelFragment.y();
                        if (fragmentY instanceof DiscoverSecondChannelFragment) {
                            Fragment fragmentC = ((DiscoverSecondChannelFragment) fragmentY).C();
                            if (fragmentC instanceof BaseDiscoverFragment) {
                                BaseDiscoverFragment baseDiscoverFragment = (BaseDiscoverFragment) fragmentC;
                                if (baseDiscoverFragment.isAdded()) {
                                    baseDiscoverFragment.E();
                                }
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                }
                return Unit.a;
            case 2:
                int i3 = CategoryFilterActivity.J;
                FragmentActivity fragmentActivityRequireActivity = discoverFirstChannelFragment.requireActivity();
                fragmentActivityRequireActivity.getClass();
                Intent intent = new Intent(fragmentActivityRequireActivity, (Class<?>) CategoryFilterActivity.class);
                intent.putExtra("_pre_page_name", "discover");
                fragmentActivityRequireActivity.startActivity(intent);
                c.S(lt8.a, "main_scene", "home_category_icon", null, null, null, 0, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                return Unit.a;
            case 3:
                if (Build.VERSION.SDK_INT < 33) {
                    FragmentActivity activity = discoverFirstChannelFragment.getActivity();
                    if (activity != null) {
                        ji1.B(activity);
                    }
                } else {
                    discoverFirstChannelFragment.s.b("android.permission.POST_NOTIFICATIONS");
                }
                return Unit.a;
            case 4:
                discoverFirstChannelFragment.H(false);
                return Unit.a;
            default:
                ((e) discoverFirstChannelFragment.l()).o(RefreshScene.OTHER);
                return Unit.a;
        }
    }
}
