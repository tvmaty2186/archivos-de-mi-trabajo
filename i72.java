package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i72 extends Dialog {
    public final List a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public x72 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i72(FragmentActivity fragmentActivity, List list, String str, String str2, String str3) {
        super(fragmentActivity, R.style.PermissionXDefaultDialog);
        list.getClass();
        str.getClass();
        str2.getClass();
        this.a = list;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = -1;
        this.f = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) throws Throwable {
        String str;
        byte b;
        String str2;
        super.onCreate(bundle);
        Throwable th = null;
        View viewInflate = getLayoutInflater().inflate(R.layout.permissionx_default_dialog_layout, (ViewGroup) null, false);
        int i2 = R.id.messageText;
        TextView textView = (TextView) qhc.z(R.id.messageText, viewInflate);
        if (textView != null) {
            i2 = R.id.negativeBtn;
            Button button = (Button) qhc.z(R.id.negativeBtn, viewInflate);
            if (button != null) {
                i2 = R.id.negativeLayout;
                LinearLayout linearLayout = (LinearLayout) qhc.z(R.id.negativeLayout, viewInflate);
                if (linearLayout != null) {
                    i2 = R.id.permissionsLayout;
                    LinearLayout linearLayout2 = (LinearLayout) qhc.z(R.id.permissionsLayout, viewInflate);
                    if (linearLayout2 != null) {
                        i2 = R.id.positiveBtn;
                        Button button2 = (Button) qhc.z(R.id.positiveBtn, viewInflate);
                        if (button2 != null) {
                            i2 = R.id.positiveLayout;
                            if (((LinearLayout) qhc.z(R.id.positiveLayout, viewInflate)) != null) {
                                LinearLayout linearLayout3 = (LinearLayout) viewInflate;
                                this.g = new x72(linearLayout3, textView, button, linearLayout, linearLayout2, button2);
                                setContentView(linearLayout3);
                                x72 x72Var = this.g;
                                if (x72Var == null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                ((TextView) x72Var.b).setText(this.b);
                                x72 x72Var2 = this.g;
                                if (x72Var2 == null) {
                                    Intrinsics.h("binding");
                                    throw null;
                                }
                                ((Button) x72Var2.f).setText(this.c);
                                x72 x72Var3 = this.g;
                                String str3 = this.d;
                                if (str3 != null) {
                                    if (x72Var3 == null) {
                                        Intrinsics.h("binding");
                                        throw null;
                                    }
                                    ((LinearLayout) x72Var3.d).setVisibility(0);
                                    x72 x72Var4 = this.g;
                                    if (x72Var4 == null) {
                                        Intrinsics.h("binding");
                                        throw null;
                                    }
                                    ((Button) x72Var4.c).setText(str3);
                                } else {
                                    if (x72Var3 == null) {
                                        Intrinsics.h("binding");
                                        throw null;
                                    }
                                    ((LinearLayout) x72Var3.d).setVisibility(8);
                                }
                                int i3 = getContext().getResources().getConfiguration().uiMode & 48;
                                char c = ' ';
                                int i4 = this.f;
                                byte b2 = -1;
                                int i5 = this.e;
                                if (i3 == 32) {
                                    if (i4 != -1) {
                                        x72 x72Var5 = this.g;
                                        if (x72Var5 == null) {
                                            Intrinsics.h("binding");
                                            throw null;
                                        }
                                        ((Button) x72Var5.f).setTextColor(i4);
                                        x72 x72Var6 = this.g;
                                        if (x72Var6 == null) {
                                            Intrinsics.h("binding");
                                            throw null;
                                        }
                                        ((Button) x72Var6.c).setTextColor(i4);
                                    }
                                } else if (i5 != -1) {
                                    x72 x72Var7 = this.g;
                                    if (x72Var7 == null) {
                                        Intrinsics.h("binding");
                                        throw null;
                                    }
                                    ((Button) x72Var7.f).setTextColor(i5);
                                    x72 x72Var8 = this.g;
                                    if (x72Var8 == null) {
                                        Intrinsics.h("binding");
                                        throw null;
                                    }
                                    ((Button) x72Var8.c).setTextColor(i5);
                                }
                                HashSet hashSet = new HashSet();
                                int i6 = Build.VERSION.SDK_INT;
                                for (String str4 : this.a) {
                                    if (i6 < 29) {
                                        try {
                                            str = getContext().getPackageManager().getPermissionInfo(str4, 0).group;
                                        } catch (PackageManager.NameNotFoundException e) {
                                            e.printStackTrace();
                                            str = th;
                                        }
                                    } else if (i6 == 29) {
                                        str = (String) to7.b.get(str4);
                                    } else if (i6 == 30) {
                                        str = (String) to7.c.get(str4);
                                    } else if (i6 == 31) {
                                        str = (String) to7.d.get(str4);
                                    } else {
                                        str = i6 == 33 ? (String) to7.e.get(str4) : (String) to7.e.get(str4);
                                    }
                                    if ((to7.a.contains(str4) && !hashSet.contains(str4)) || (str != 0 && !hashSet.contains(str))) {
                                        LayoutInflater layoutInflater = getLayoutInflater();
                                        Throwable th2 = th;
                                        x72 x72Var9 = this.g;
                                        if (x72Var9 == null) {
                                            Intrinsics.h("binding");
                                            throw th2;
                                        }
                                        View viewInflate2 = layoutInflater.inflate(R.layout.permissionx_permission_item, (ViewGroup) x72Var9.e, false);
                                        int i7 = R.id.permissionIcon;
                                        ImageView imageView = (ImageView) qhc.z(R.id.permissionIcon, viewInflate2);
                                        if (imageView != null) {
                                            TextView textView2 = (TextView) qhc.z(R.id.permissionText, viewInflate2);
                                            if (textView2 != null) {
                                                LinearLayout linearLayout4 = (LinearLayout) viewInflate2;
                                                if (Intrinsics.b(str4, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                                                    textView2.setText(getContext().getString(R.string.permissionx_access_background_location));
                                                    PackageManager packageManager = getContext().getPackageManager();
                                                    str.getClass();
                                                    imageView.setImageResource(packageManager.getPermissionGroupInfo(str, 0).icon);
                                                } else if (Intrinsics.b(str4, "android.permission.SYSTEM_ALERT_WINDOW")) {
                                                    textView2.setText(getContext().getString(R.string.permissionx_system_alert_window));
                                                    imageView.setImageResource(R.drawable.permissionx_ic_alert);
                                                } else if (Intrinsics.b(str4, "android.permission.WRITE_SETTINGS")) {
                                                    textView2.setText(getContext().getString(R.string.permissionx_write_settings));
                                                    imageView.setImageResource(R.drawable.permissionx_ic_setting);
                                                } else if (Intrinsics.b(str4, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                                                    textView2.setText(getContext().getString(R.string.permissionx_manage_external_storage));
                                                    PackageManager packageManager2 = getContext().getPackageManager();
                                                    str.getClass();
                                                    imageView.setImageResource(packageManager2.getPermissionGroupInfo(str, 0).icon);
                                                } else if (Intrinsics.b(str4, "android.permission.REQUEST_INSTALL_PACKAGES")) {
                                                    textView2.setText(getContext().getString(R.string.permissionx_request_install_packages));
                                                    imageView.setImageResource(R.drawable.permissionx_ic_install);
                                                } else if (Intrinsics.b(str4, "android.permission.POST_NOTIFICATIONS") && Build.VERSION.SDK_INT < 33) {
                                                    textView2.setText(getContext().getString(R.string.permissionx_post_notification));
                                                    imageView.setImageResource(R.drawable.permissionx_ic_notification);
                                                } else if (Intrinsics.b(str4, "android.permission.BODY_SENSORS_BACKGROUND")) {
                                                    textView2.setText(getContext().getString(R.string.permissionx_body_sensor_background));
                                                    PackageManager packageManager3 = getContext().getPackageManager();
                                                    str.getClass();
                                                    imageView.setImageResource(packageManager3.getPermissionGroupInfo(str, 0).icon);
                                                } else {
                                                    Context context = getContext();
                                                    PackageManager packageManager4 = getContext().getPackageManager();
                                                    str.getClass();
                                                    textView2.setText(context.getString(packageManager4.getPermissionGroupInfo(str, 0).labelRes));
                                                    imageView.setImageResource(getContext().getPackageManager().getPermissionGroupInfo(str, 0).icon);
                                                }
                                                if ((getContext().getResources().getConfiguration().uiMode & 48) == 32) {
                                                    b = -1;
                                                    if (i4 != -1) {
                                                        imageView.setColorFilter(i4, PorterDuff.Mode.SRC_ATOP);
                                                    }
                                                } else {
                                                    b = -1;
                                                    if (i5 != -1) {
                                                        imageView.setColorFilter(i5, PorterDuff.Mode.SRC_ATOP);
                                                    }
                                                }
                                                x72 x72Var10 = this.g;
                                                if (x72Var10 == null) {
                                                    Intrinsics.h("binding");
                                                    throw th2;
                                                }
                                                ((LinearLayout) x72Var10.e).addView(linearLayout4);
                                                if (str != 0) {
                                                    str2 = str4;
                                                    str2 = str;
                                                }
                                                str2 = str4;
                                                hashSet.add(str2);
                                                b2 = b;
                                                c = ' ';
                                                th = th2;
                                            } else {
                                                i7 = R.id.permissionText;
                                            }
                                        }
                                        j2b.o("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i7)));
                                        return;
                                    }
                                    b2 = b2;
                                    c = c;
                                }
                                int i8 = getContext().getResources().getDisplayMetrics().widthPixels;
                                if (i8 < getContext().getResources().getDisplayMetrics().heightPixels) {
                                    Window window = getWindow();
                                    if (window != null) {
                                        WindowManager.LayoutParams attributes = window.getAttributes();
                                        window.setGravity(17);
                                        attributes.width = (int) (((double) i8) * 0.86d);
                                        window.setAttributes(attributes);
                                        return;
                                    }
                                    return;
                                }
                                Window window2 = getWindow();
                                if (window2 != null) {
                                    WindowManager.LayoutParams attributes2 = window2.getAttributes();
                                    window2.setGravity(17);
                                    attributes2.width = (int) (((double) i8) * 0.6d);
                                    window2.setAttributes(attributes2);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
        j2b.o("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
    }
}
