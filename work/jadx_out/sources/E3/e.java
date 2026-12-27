package E3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.activity.IconChangeActivity;
import java.util.ArrayList;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class e extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f1112n;

    /* renamed from: o, reason: collision with root package name */
    public IconChangeActivity f1113o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1114p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1115q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f1116r;

    /* renamed from: s, reason: collision with root package name */
    public int f1117s;

    /* renamed from: t, reason: collision with root package name */
    public int f1118t;

    /* renamed from: u, reason: collision with root package name */
    public int f1119u;

    /* renamed from: v, reason: collision with root package name */
    public ColorStateList f1120v;

    @Override // r0.AbstractC2049D
    public final int c() {
        ArrayList arrayList = this.f1112n;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        d dVar = (d) e0Var;
        try {
            s(dVar.f23681k.getContext());
            d.F(dVar, this.f1114p);
            J3.a aVar = (J3.a) this.f1112n.get(i6);
            dVar.f1105E.setText(aVar.f1795c);
            dVar.f1106F.setImageBitmap(aVar.f1794b);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        return new d(this, Up.g(viewGroup, R.layout.item_change_icon, viewGroup, false));
    }

    public final void s(Context context) {
        int i6;
        int i7;
        int i8;
        int i9;
        if (this.f1115q && this.f1116r == this.f1114p) {
            return;
        }
        boolean z5 = this.f1114p;
        if (z5) {
            i6 = R.drawable.item_press_state_dark;
        } else {
            i6 = R.drawable.item_press_state;
        }
        this.f1117s = i6;
        if (z5) {
            i7 = R.color.weather_config_text_primary_dark;
        } else {
            i7 = R.color.weather_config_text_primary_light;
        }
        this.f1118t = android.support.v4.media.session.i.l(context, i7);
        if (this.f1114p) {
            i8 = R.color.weather_config_text_secondary_dark;
        } else {
            i8 = R.color.textlight;
        }
        this.f1120v = ColorStateList.valueOf(android.support.v4.media.session.i.l(context, i8));
        if (this.f1114p) {
            i9 = R.color.weather_config_divider_dark;
        } else {
            i9 = R.color.weather_config_divider_light;
        }
        this.f1119u = android.support.v4.media.session.i.l(context, i9);
        this.f1116r = this.f1114p;
        this.f1115q = true;
    }

    public final void t(Bitmap bitmap, int i6) {
        ArrayList arrayList = this.f1112n;
        if (arrayList != null && i6 >= 0 && i6 < arrayList.size()) {
            ((J3.a) this.f1112n.get(i6)).f1794b = bitmap;
            g(i6);
        }
    }
}
