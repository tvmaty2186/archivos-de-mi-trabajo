package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import com.facebook.Profile;
import com.facebook.j0;
import com.facebook.login.widget.LoginButton;
import com.facebook.login.widget.ProfilePictureView;
import com.google.firebase.messaging.FirebaseMessaging;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.concurrent.Executor;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class au extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public Object b;

    public au(rp4 rp4Var) {
        this.a = 4;
        rp4Var.getClass();
        this.b = rp4Var;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0197  */
    /* JADX WARN: Code duplicated, block: B:87:0x019e  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b0  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        String str2;
        int i2 = 7;
        switch (this.a) {
            case 0:
                ((x3) this.b).t();
                break;
            case 1:
                if (!isInitialStickyBroadcast()) {
                    o20 o20Var = (o20) this.b;
                    o20Var.a(k20.c(context, intent, o20Var.f3775i, o20Var.f3774h));
                }
                break;
            case 2:
                ((Executor) ((a17) this.b).c).execute(new oi5(23, this, context));
                break;
            case 3:
                b17 b17Var = (b17) this.b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    i2 = 0;
                } else {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            i2 = 1;
                        } else {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i2 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        i2 = 4;
                                        break;
                                    case 13:
                                        i2 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i2 = 6;
                                        break;
                                    case 18:
                                        i2 = 2;
                                        break;
                                    case 20:
                                        if (iya.a >= 29) {
                                            i2 = 0;
                                        } else {
                                            i2 = 9;
                                        }
                                        break;
                                }
                            } else if (type == 1) {
                                i2 = 2;
                            } else if (type == 4 || type == 5) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i2 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        i2 = 4;
                                        break;
                                    case 13:
                                        i2 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i2 = 6;
                                        break;
                                    case 18:
                                        i2 = 2;
                                        break;
                                    case 20:
                                        if (iya.a >= 29) {
                                            i2 = 0;
                                        } else {
                                            i2 = 9;
                                        }
                                        break;
                                }
                            } else if (type == 6) {
                                i2 = 5;
                            } else if (type != 9) {
                                i2 = 8;
                            }
                        }
                    } catch (SecurityException unused) {
                    }
                }
                if (iya.a >= 31 && i2 == 5) {
                    tl.k(context, b17Var);
                } else {
                    b17.a(i2, b17Var);
                }
                break;
            case 4:
                rp4 rp4Var = (rp4) this.b;
                String action = intent != null ? intent.getAction() : null;
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode == -2128145023) {
                        if (action.equals("android.intent.action.SCREEN_OFF") && rp4Var.getViewModel().w1.f3832i) {
                            rp4Var.setUserPauseStatus(true);
                            rp4.a(rp4Var, "PipManager.screenOffInPip", 6);
                            break;
                        }
                    } else if (iHashCode == 166520606 && action.equals("com.newleaf.app.android.victor.pip_control_action")) {
                        Bundle extras = intent.getExtras();
                        int i3 = extras != null ? extras.getInt("control_type_key") : -1;
                        if (!ji1.t()) {
                            switch (i3) {
                                case 1001:
                                    ((PlayerContainerView2) rp4Var).O0();
                                    str = ToolBar.FORWARD;
                                    str2 = str;
                                    break;
                                case 1002:
                                    ((PlayerContainerView2) rp4Var).N0();
                                    str = ToolBar.BACKWARD;
                                    str2 = str;
                                    break;
                                case 1003:
                                    rp4.c(rp4Var, false, null, false, 7);
                                    str = "click_start";
                                    str2 = str;
                                    break;
                                case 1004:
                                    rp4Var.setUserPauseStatus(true);
                                    rp4.a(rp4Var, "PipManager.controlBroadcast.pause", 6);
                                    str = "click_pause";
                                    str2 = str;
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 != null) {
                                h viewModel = rp4Var.getViewModel();
                                c cVar = lt8.a;
                                EpisodeEntity episodeEntity = viewModel.F;
                                String book_id = episodeEntity != null ? episodeEntity.getBook_id() : null;
                                Lazy lazy = qy9.a;
                                if (book_id == null) {
                                    book_id = "";
                                }
                                String str3 = book_id;
                                EpisodeEntity episodeEntity2 = viewModel.F;
                                cVar.z0(episodeEntity2 != null ? episodeEntity2.getSerial_number() : 0, (int) (rp4Var.getPlayerPositionTime() / 1000.0f), str2, str3, String.valueOf(viewModel.u1));
                            }
                            break;
                        }
                    }
                }
                break;
            case 5:
                hy9 hy9Var = (hy9) this.b;
                hy9Var.b.post(new yz7(hy9Var, 28));
                break;
            case 6:
                y3a y3aVar = (y3a) this.b;
                if (y3aVar != null && y3aVar.a()) {
                    y3a y3aVar2 = (y3a) this.b;
                    y3aVar2.c.getClass();
                    FirebaseMessaging.b(y3aVar2, 0L);
                    ((y3a) this.b).c.b.unregisterReceiver(this);
                    this.b = null;
                }
                break;
            case 7:
                context.getClass();
                intent.getClass();
                if ("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED".equals(intent.getAction())) {
                    j0 j0Var = j0.a;
                    LoginButton loginButton = (LoginButton) ((h20) this.b).d;
                    loginButton.m();
                    loginButton.k();
                }
                break;
            default:
                context.getClass();
                intent.getClass();
                if ("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED".equals(intent.getAction())) {
                    Profile profile = (Profile) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_PROFILE");
                    ProfilePictureView profilePictureView = (ProfilePictureView) ((h20) this.b).d;
                    profilePictureView.setProfileId(profile != null ? profile.getId() : null);
                    profilePictureView.e(true);
                }
                break;
        }
    }

    public /* synthetic */ au(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public /* synthetic */ au() {
        this.a = 6;
    }
}
