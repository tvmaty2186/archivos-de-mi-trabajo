package com.bytedance.sdk.openadsdk.xkz.ycx;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.bytedance.R;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.core.lt.dj;
import com.bytedance.sdk.openadsdk.core.lt.fby;
import com.bytedance.sdk.openadsdk.core.lt.lud;
import com.bytedance.sdk.openadsdk.utils.dc;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends q {
    private InterfaceC0150zb lud;
    private Context ycx;
    private List<Object> zb = new ArrayList();
    private List<com.bytedance.sdk.openadsdk.xkz.ycx.ycx> sya = new ArrayList();
    private List<com.bytedance.sdk.openadsdk.xkz.ycx.ycx> dj = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class sya extends c0 {
        fby ycx;

        public sya(View view) {
            super(view);
            this.ycx = (fby) view;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class ycx extends c0 {
        fby dj;
        fby sya;
        dj ycx;
        fby zb;

        public ycx(View view) {
            super(view);
            View[] viewArr = (View[]) view.getTag();
            this.ycx = (dj) viewArr[0];
            this.zb = (fby) viewArr[1];
            this.sya = (fby) viewArr[2];
            this.dj = (fby) viewArr[3];
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.xkz.ycx.zb.ycx.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    int adapterPosition = ycx.this.getAdapterPosition();
                    if (adapterPosition != -1) {
                        Object obj = zb.this.zb.get(adapterPosition);
                        if (obj instanceof com.bytedance.sdk.openadsdk.xkz.ycx.ycx) {
                            zb.this.ycx((com.bytedance.sdk.openadsdk.xkz.ycx.ycx) obj);
                        }
                    }
                }
            });
        }

        public void ycx(com.bytedance.sdk.openadsdk.xkz.ycx.ycx ycxVar) {
            try {
                String strLud = ycxVar.lud();
                this.zb.setText(ycxVar.dj());
                this.sya.setText(strLud);
                this.dj.setText(new SimpleDateFormat("MMM dd · HH:mm", Locale.US).format(new Date(Long.parseLong(ycxVar.lt()))));
                this.ycx.setImageResource(R.drawable.tt_history_placeholder);
                if (TextUtils.isEmpty(strLud)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.jc.dj.ycx(com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().ycx(strLud)).sya(1).ycx(this.ycx);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7k=", "cs8PvQqvfciSU+RYjwWpJ1XPKZQTqGzVxGLeTpgesjFy+iiYNbVs0KhF21mJAw==", "WecjkQ==", 359);
                htf.ycx("IABHSecAdapter", "bind error: ", e);
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.xkz.ycx.zb$zb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0150zb {
        void ycx(com.bytedance.sdk.openadsdk.xkz.ycx.ycx ycxVar);
    }

    public zb(Context context) {
        this.ycx = context.getApplicationContext();
    }

    private lud zb() {
        lud ludVar = new lud(this.ycx);
        ludVar.setOrientation(0);
        ludVar.setLayoutParams(new RecyclerView.LayoutParams(-1, ycx(84.0f)));
        ludVar.setPadding(ycx(16.0f), ycx(10.0f), ycx(16.0f), ycx(10.0f));
        lud ludVar2 = new lud(this.ycx);
        ludVar2.setOrientation(1);
        dj djVar = new dj(this.ycx);
        djVar.setId(View.generateViewId());
        djVar.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        djVar.setAdjustViewBounds(true);
        djVar.setLayoutParams(new LinearLayout.LayoutParams(ycx(64.0f), ycx(64.0f)));
        ludVar2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ludVar2.setPadding(ycx(8.0f), ycx(0.0f), ycx(0.0f), ycx(0.0f));
        fby fbyVar = new fby(this.ycx);
        fbyVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        fbyVar.setTextAppearance(android.R.style.TextAppearance.Material.Medium);
        int i2 = Build.VERSION.SDK_INT;
        Typeface typefaceCreate = i2 >= 28 ? Typeface.create(fbyVar.getTypeface(), 500, false) : null;
        if (typefaceCreate != null) {
            fbyVar.setTypeface(typefaceCreate);
        }
        fbyVar.setLineSpacing(0.0f, 1.3f);
        fbyVar.setLetterSpacing(0.0067f);
        fbyVar.setTextColor(Color.argb(255, 0, 0, 0));
        fbyVar.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        fbyVar.setEllipsize(truncateAt);
        fbyVar.setId(View.generateViewId());
        fbyVar.setTextSize(0, ycx(14.0f));
        fbyVar.setIncludeFontPadding(false);
        fby fbyVar2 = new fby(this.ycx);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = ycx(4.0f);
        fbyVar2.setLayoutParams(layoutParams);
        Typeface typefaceCreate2 = i2 >= 28 ? Typeface.create(fbyVar.getTypeface(), 400, false) : null;
        if (typefaceCreate2 != null) {
            fbyVar2.setTypeface(typefaceCreate2);
        }
        fbyVar2.setLineSpacing(0.0f, 1.3f);
        fbyVar2.setLetterSpacing(0.0067f);
        fbyVar2.setTextColor(Color.argb(166, 0, 0, 0));
        fbyVar2.setMaxLines(1);
        fbyVar2.setEllipsize(truncateAt);
        fbyVar2.setId(View.generateViewId());
        fbyVar2.setTextSize(0, ycx(14.0f));
        fbyVar2.setIncludeFontPadding(false);
        fby fbyVar3 = new fby(this.ycx);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = ycx(8.0f);
        fbyVar3.setLayoutParams(layoutParams2);
        fbyVar3.setTextAppearance(android.R.style.TextAppearance.Material.Caption);
        fbyVar3.setTextColor(Color.argb(166, 0, 0, 0));
        fbyVar3.setId(View.generateViewId());
        Typeface typefaceCreate3 = i2 >= 28 ? Typeface.create(fbyVar.getTypeface(), 400, false) : null;
        if (typefaceCreate3 != null) {
            fbyVar3.setTypeface(typefaceCreate3);
        }
        fbyVar3.setLineSpacing(0.0f, 1.3f);
        fbyVar3.setLetterSpacing(0.0067f);
        fbyVar3.setTextColor(Color.argb(166, 0, 0, 0));
        fbyVar3.setMaxLines(1);
        fbyVar3.setEllipsize(truncateAt);
        fbyVar3.setId(View.generateViewId());
        fbyVar3.setTextSize(0, ycx(12.0f));
        fbyVar3.setIncludeFontPadding(false);
        ludVar.addView(djVar);
        ludVar.addView(ludVar2);
        ludVar2.addView(fbyVar);
        ludVar2.addView(fbyVar2);
        ludVar2.addView(fbyVar3);
        ludVar.setTag(new View[]{djVar, fbyVar, fbyVar2, fbyVar3});
        return ludVar;
    }

    @Override // androidx.recyclerview.widget.q
    public int getItemCount() {
        return this.zb.size();
    }

    @Override // androidx.recyclerview.widget.q
    public int getItemViewType(int i2) {
        return this.zb.get(i2) instanceof String ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.q
    public void onBindViewHolder(c0 c0Var, int i2) {
        Object obj = this.zb.get(i2);
        if (c0Var.getItemViewType() == 0) {
            ((sya) c0Var).ycx.setText((String) obj);
        } else {
            ((ycx) c0Var).ycx((com.bytedance.sdk.openadsdk.xkz.ycx.ycx) obj);
        }
    }

    @Override // androidx.recyclerview.widget.q
    @NonNull
    public c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        if (i2 != 0) {
            return new ycx(zb());
        }
        fby fbyVar = new fby(this.ycx);
        fbyVar.setPadding(ycx(16.0f), ycx(8.0f), 0, ycx(8.0f));
        fbyVar.setTextSize(14.0f);
        fbyVar.setTextAppearance(android.R.style.TextAppearance.Material.Medium);
        Typeface typefaceCreate = Build.VERSION.SDK_INT >= 28 ? Typeface.create(fbyVar.getTypeface(), 500, false) : null;
        if (typefaceCreate != null) {
            fbyVar.setTypeface(typefaceCreate);
        }
        fbyVar.setTextColor(Color.argb(167, 0, 0, 0));
        fbyVar.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        return new sya(fbyVar);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void ycx(List<com.bytedance.sdk.openadsdk.xkz.ycx.ycx> list) {
        this.sya.clear();
        this.dj.clear();
        if (list != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
            for (com.bytedance.sdk.openadsdk.xkz.ycx.ycx ycxVar : list) {
                try {
                    if (Long.parseLong(ycxVar.lt()) >= jCurrentTimeMillis) {
                        this.sya.add(ycxVar);
                    } else {
                        this.dj.add(ycxVar);
                    }
                } catch (NumberFormatException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArtsiYhDxEmDA7k=", "cs8PvQqvfciSU+RYjwWpJ1XPKZQTqGzV", "SOs5tA+wTcaUSw==", 79);
                    this.sya.add(ycxVar);
                }
            }
        }
        ycx();
        notifyDataSetChanged();
    }

    public void ycx(InterfaceC0150zb interfaceC0150zb) {
        this.lud = interfaceC0150zb;
    }

    private void ycx() {
        this.zb.clear();
        if (!this.sya.isEmpty()) {
            List<Object> list = this.zb;
            Context context = this.ycx;
            list.add(context.getString(wwx.zb(context, "tt_history_this_week")));
            this.zb.addAll(this.sya);
        }
        if (this.dj.isEmpty()) {
            return;
        }
        List<Object> list2 = this.zb;
        Context context2 = this.ycx;
        list2.add(context2.getString(wwx.zb(context2, "tt_history_a_week_ago")));
        this.zb.addAll(this.dj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.openadsdk.xkz.ycx.ycx ycxVar) {
        InterfaceC0150zb interfaceC0150zb = this.lud;
        if (interfaceC0150zb != null) {
            interfaceC0150zb.ycx(ycxVar);
        }
    }

    private int ycx(float f) {
        return dc.zb(this.ycx, f);
    }
}
