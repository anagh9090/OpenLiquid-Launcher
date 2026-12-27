package E3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcherios.activity.LabelChangeActivity;
import java.util.ArrayList;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class p extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public LabelChangeActivity f1166n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f1167o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1168p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1169q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f1170r;

    /* renamed from: s, reason: collision with root package name */
    public int f1171s;

    /* renamed from: t, reason: collision with root package name */
    public int f1172t;

    /* renamed from: u, reason: collision with root package name */
    public int f1173u;

    @Override // r0.AbstractC2049D
    public final int c() {
        ArrayList arrayList = this.f1167o;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        int i7;
        int i8;
        int i9;
        o oVar = (o) e0Var;
        View view = oVar.f23681k;
        try {
            Context context = view.getContext();
            if (!this.f1169q || this.f1170r != this.f1168p) {
                boolean z5 = this.f1168p;
                if (z5) {
                    i7 = R.drawable.item_press_state_dark;
                } else {
                    i7 = R.drawable.item_press_state;
                }
                this.f1171s = i7;
                if (z5) {
                    i8 = R.color.weather_config_text_primary_dark;
                } else {
                    i8 = R.color.weather_config_text_primary_light;
                }
                this.f1172t = android.support.v4.media.session.i.l(context, i8);
                if (this.f1168p) {
                    i9 = R.color.weather_config_divider_dark;
                } else {
                    i9 = R.color.weather_config_divider_light;
                }
                this.f1173u = android.support.v4.media.session.i.l(context, i9);
                this.f1170r = this.f1168p;
                this.f1169q = true;
            }
            boolean z6 = this.f1168p;
            Boolean bool = oVar.f1164H;
            TextViewCustomFont textViewCustomFont = oVar.f1161E;
            if (bool == null || bool.booleanValue() != z6) {
                p pVar = oVar.f1165I;
                view.setBackgroundResource(pVar.f1171s);
                textViewCustomFont.setTextColor(pVar.f1172t);
                View view2 = oVar.f1163G;
                if (view2 != null) {
                    view2.setBackgroundColor(pVar.f1173u);
                }
                oVar.f1164H = Boolean.valueOf(z6);
            }
            J3.a aVar = (J3.a) this.f1167o.get(i6);
            textViewCustomFont.setText(aVar.f1795c);
            oVar.f1162F.setImageBitmap(aVar.f1794b);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        return new o(this, Up.g(viewGroup, R.layout.item_change_label, viewGroup, false));
    }
}
