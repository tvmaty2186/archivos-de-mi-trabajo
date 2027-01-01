package defpackage;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.record.RecordDetail;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p65 extends w7b {
    public final /* synthetic */ int q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public RecordDetail u;
    public long v;
    public final View w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p65(int i2, View view) {
        super(view, 0, null);
        this.q = i2;
        switch (i2) {
            case 1:
                Object[] objArrM = w7b.m(view, 5, null, null);
                TextView textView = (TextView) objArrM[2];
                TextView textView2 = (TextView) objArrM[3];
                TextView textView3 = (TextView) objArrM[4];
                super(view, 0, null);
                this.r = textView;
                this.s = textView2;
                this.t = textView3;
                this.v = -1L;
                ((ConstraintLayout) objArrM[0]).setTag(null);
                ImageView imageView = (ImageView) objArrM[1];
                this.w = imageView;
                imageView.setTag(null);
                textView.setTag(null);
                textView2.setTag(null);
                textView3.setTag(null);
                view.setTag(R.id.dataBinding, this);
                k();
                break;
            default:
                Object[] objArrM2 = w7b.m(view, 5, null, null);
                TextView textView4 = (TextView) objArrM2[2];
                TextView textView5 = (TextView) objArrM2[4];
                TextView textView6 = (TextView) objArrM2[3];
                TextView textView7 = (TextView) objArrM2[1];
                this.r = textView4;
                this.s = textView5;
                this.t = textView6;
                this.w = textView7;
                this.v = -1L;
                ((ConstraintLayout) objArrM2[0]).setTag(null);
                textView4.setTag(null);
                textView5.setTag(null);
                textView6.setTag(null);
                textView7.setTag(null);
                view.setTag(R.id.dataBinding, this);
                k();
                break;
        }
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        String str;
        String strF;
        int opt;
        int bonus_expire_time;
        String strF0;
        String strI;
        int optime;
        int num;
        long j2;
        String title;
        String remark;
        String icon;
        int opt2;
        int optime2;
        String strA = null;
        Unit unit = null;
        String remark2 = null;
        switch (this.q) {
            case 0:
                synchronized (this) {
                    j = this.v;
                    this.v = 0L;
                    break;
                }
                RecordDetail recordDetail = this.u;
                long j3 = 3 & j;
                if (j3 != 0) {
                    if (recordDetail != null) {
                        opt = recordDetail.getOpt();
                        remark2 = recordDetail.getRemark();
                        num = recordDetail.getNum();
                        bonus_expire_time = recordDetail.getBonus_expire_time();
                        optime = recordDetail.getOptime();
                    } else {
                        optime = 0;
                        opt = 0;
                        num = 0;
                        bonus_expire_time = 0;
                    }
                    strF = dv9.f(num, "");
                    String str2 = remark2;
                    strA = mq5.A(optime);
                    str = str2;
                } else {
                    str = null;
                    strF = null;
                    opt = 0;
                    bonus_expire_time = 0;
                }
                if (j3 != 0) {
                    sa2.O(this.r, strA);
                    TextView textView = this.s;
                    if (textView != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        long j4 = bonus_expire_time;
                        if (jCurrentTimeMillis > j4) {
                            strI = textView.getContext().getString(R.string.expired, new Object[0]);
                        } else {
                            String string = textView.getContext().getString(R.string.expires, new Object[0]);
                            if (AppConfig.INSTANCE.getApplication().getResources().getConfiguration().locale.getLanguage().contains("en")) {
                                strF0 = new SimpleDateFormat("MMM dd,yyyy", Locale.ENGLISH).format(new Date(j4 * 1000));
                            } else {
                                strF0 = mq5.f0(j4 * 1000);
                            }
                            strI = js1.i(string, " ", strF0);
                        }
                        textView.setText(strI);
                        textView.setTextColor(Color.parseColor(jCurrentTimeMillis > j4 ? "#80FFFFFF" : "#E83A57"));
                    }
                    yk7.d0(this.t, 2, strF, opt);
                    sa2.O((TextView) this.w, str);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j2 = this.v;
                    this.v = 0L;
                    break;
                }
                RecordDetail recordDetail2 = this.u;
                long j5 = 3 & j2;
                if (j5 == 0 || recordDetail2 == null) {
                    title = null;
                    remark = null;
                    icon = null;
                    opt2 = 0;
                    optime2 = 0;
                } else {
                    title = recordDetail2.getTitle();
                    opt2 = recordDetail2.getOpt();
                    remark = recordDetail2.getRemark();
                    optime2 = recordDetail2.getOptime();
                    icon = recordDetail2.getIcon();
                }
                if (j5 != 0) {
                    ImageView imageView = (ImageView) this.w;
                    Boolean bool = Boolean.FALSE;
                    Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
                    try {
                        px8 px8Var = Result.Companion;
                        if (imageView != null) {
                            if (icon != null && icon.length() != 0) {
                                imageView.setVisibility(0);
                                Set set = x94.a;
                                x94.g(icon, imageView, numValueOf, numValueOf, new wf4(imageView, 2), null, false, false, false, null, 8128);
                            } else if (bool.equals(Boolean.TRUE)) {
                                imageView.setVisibility(8);
                            }
                            unit = Unit.a;
                        }
                        Result.m806constructorimpl(unit);
                        break;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        js1.u(th);
                    }
                    sa2.O(this.r, title);
                    TextView textView2 = this.s;
                    if (textView2 != null) {
                        textView2.setText(mq5.i0(((long) optime2) * 1000, "yyyy.MM.dd"));
                    }
                    yk7.d0(this.t, 1, remark, opt2);
                    return;
                }
                return;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        switch (this.q) {
            case 0:
                synchronized (this) {
                    try {
                        return this.v != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.v != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        switch (this.q) {
            case 0:
                synchronized (this) {
                    this.v = 2L;
                    break;
                }
                q();
                return;
            default:
                synchronized (this) {
                    this.v = 2L;
                    break;
                }
                q();
                return;
        }
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        switch (this.q) {
        }
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        switch (this.q) {
            case 0:
                if (4 != i2) {
                    return false;
                }
                this.u = (RecordDetail) obj;
                synchronized (this) {
                    this.v |= 1;
                    break;
                }
                notifyPropertyChanged(4);
                q();
                return true;
            default:
                if (4 != i2) {
                    return false;
                }
                this.u = (RecordDetail) obj;
                synchronized (this) {
                    this.v |= 1;
                    break;
                }
                notifyPropertyChanged(4);
                q();
                return true;
        }
    }
}
