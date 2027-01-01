package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import com.newleaf.app.android.victor.profile.ProfileFragment;
import com.newleaf.app.android.victor.profile.actor.MyFollowedActorActivity;
import com.newleaf.app.android.victor.profile.b;
import com.newleaf.app.android.victor.profile.message.MessageCenterActivity;
import com.newleaf.app.android.victor.profile.myprops.MyPropsManageActivity;
import com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeActivity;
import com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2;
import com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio.PlaylistCreatorStudioActivity;
import com.newleaf.app.android.victor.profile.wallet.WalletActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k88 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ProfileFragment b;

    public /* synthetic */ k88(ProfileFragment profileFragment, int i2) {
        this.a = i2;
        this.b = profileFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        ProfileFragment profileFragment = this.b;
        switch (i2) {
            case 0:
                return new b(profileFragment);
            case 1:
                ProfileFragment.w("my_props_click");
                int i3 = MyPropsManageActivity.E;
                FragmentActivity fragmentActivityRequireActivity = profileFragment.requireActivity();
                fragmentActivityRequireActivity.getClass();
                p57.l(fragmentActivityRequireActivity, "profile_main", "");
                return Unit.a;
            case 2:
                ProfileFragment.w("my_followed_click");
                int i4 = MyFollowedActorActivity.G;
                FragmentActivity fragmentActivityRequireActivity2 = profileFragment.requireActivity();
                fragmentActivityRequireActivity2.getClass();
                fragmentActivityRequireActivity2.startActivity(new Intent(fragmentActivityRequireActivity2, (Class<?>) MyFollowedActorActivity.class));
                return Unit.a;
            case 3:
                ProfileFragment.w("creator_studio_click");
                FragmentActivity activity = profileFragment.getActivity();
                if (activity != null) {
                    int i5 = PlaylistCreatorStudioActivity.G;
                    Intent intent = new Intent(activity, (Class<?>) PlaylistCreatorStudioActivity.class);
                    intent.putExtra("_pre_page_name", "profile_main");
                    activity.startActivity(intent);
                }
                return Unit.a;
            case 4:
                ProfileFragment.w("internal_message_click");
                int i6 = MessageCenterActivity.F;
                FragmentActivity fragmentActivityRequireActivity3 = profileFragment.requireActivity();
                fragmentActivityRequireActivity3.getClass();
                Integer num = (Integer) ((a98) profileFragment.l()).l.getValue();
                int iIntValue = num != null ? num.intValue() : 0;
                Intent intent2 = new Intent(fragmentActivityRequireActivity3, (Class<?>) MessageCenterActivity.class);
                intent2.putExtra("_pre_page_name", "profile_main");
                intent2.putExtra("system_msg_count", iIntValue);
                intent2.putExtra("switch_channel", "new_drama");
                fragmentActivityRequireActivity3.startActivity(intent2);
                return Unit.a;
            case 5:
                try {
                    ClipboardManager clipboardManager = profileFragment.g;
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("Copied Text", xxa.a.A()));
                    }
                    rea.g(R.string.v_copy);
                    break;
                } catch (Exception unused) {
                    rea.j(profileFragment.getString(R.string.no_clipboard_permission));
                }
                return Unit.a;
            case 6:
                ProfileFragment.w("redemption_code_click");
                int i7 = RedeemCodeActivity.H;
                Context contextRequireContext = profileFragment.requireContext();
                contextRequireContext.getClass();
                Intent intent3 = new Intent(contextRequireContext, (Class<?>) RedeemCodeActivity.class);
                intent3.putExtra("_pre_page_name", "profile_main");
                contextRequireContext.startActivity(intent3);
                return Unit.a;
            case 7:
                ProfileFragment.w("setting_click");
                int i8 = SettingActivityV2.J;
                Context contextRequireContext2 = profileFragment.requireContext();
                contextRequireContext2.getClass();
                contextRequireContext2.startActivity(new Intent(contextRequireContext2, (Class<?>) SettingActivityV2.class).putExtra("_pre_page_name", "profile_main"));
                return Unit.a;
            case 8:
                ProfileFragment.w("my_wallet_detail_click");
                FragmentActivity activity2 = profileFragment.getActivity();
                if (activity2 != null) {
                    int i9 = WalletActivity.F;
                    gf8.E(activity2, "profile_main");
                }
                return Unit.a;
            case 9:
                if (!xxa.a.Q()) {
                    ProfileFragment.w("signin_click");
                    int i10 = LoginNewActivity.L;
                    FragmentActivity fragmentActivityRequireActivity4 = profileFragment.requireActivity();
                    fragmentActivityRequireActivity4.getClass();
                    t57.e(fragmentActivityRequireActivity4, "profile_main", "profile_main", "main_scene", false);
                }
                return Unit.a;
            default:
                ProfileFragment.w("my_wallet_detail_click");
                FragmentActivity activity3 = profileFragment.getActivity();
                if (activity3 != null) {
                    int i11 = WalletActivity.F;
                    gf8.E(activity3, "profile_main");
                }
                return Unit.a;
        }
    }
}
