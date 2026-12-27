package E3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.Collections;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class k extends AbstractC2049D implements F3.b {

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f1133n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f1134o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1135p = true;

    /* renamed from: q, reason: collision with root package name */
    public i f1136q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f1137r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f1138s;

    /* renamed from: t, reason: collision with root package name */
    public int f1139t;

    /* renamed from: u, reason: collision with root package name */
    public int f1140u;

    /* renamed from: v, reason: collision with root package name */
    public int f1141v;

    public k(ArrayList arrayList) {
        this.f1133n = arrayList == null ? new ArrayList() : arrayList;
    }

    @Override // F3.b
    public final void a(int i6) {
        ArrayList arrayList = this.f1133n;
        if (i6 >= 0) {
            try {
                if (i6 < arrayList.size()) {
                    h hVar = (h) arrayList.get(i6);
                    i iVar = this.f1136q;
                    if (iVar != null) {
                        iVar.v(hVar.f1123a, hVar.f1124b, hVar.f1125c, hVar.f1126d);
                    }
                    if (this.f1135p) {
                        arrayList.remove(i6);
                        h(i6);
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    @Override // F3.b
    public final void b(int i6, int i7) {
        ArrayList arrayList = this.f1133n;
        if (i6 < i7) {
            int i8 = i6;
            while (i8 < i7) {
                int i9 = i8 + 1;
                Collections.swap(arrayList, i8, i9);
                i8 = i9;
            }
        } else {
            for (int i10 = i6; i10 > i7; i10--) {
                Collections.swap(arrayList, i10, i10 - 1);
            }
        }
        this.f23586k.c(i6, i7);
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f1133n.size();
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        j jVar = (j) e0Var;
        t(jVar.f23681k.getContext());
        boolean z5 = this.f1134o;
        Boolean bool = jVar.f1131I;
        TextView textView = jVar.f1128F;
        if (bool == null || bool.booleanValue() != z5) {
            k kVar = jVar.f1132J;
            jVar.f1127E.setBackgroundResource(kVar.f1139t);
            textView.setTextColor(kVar.f1140u);
            View view = jVar.f1130H;
            if (view != null) {
                view.setBackgroundColor(kVar.f1141v);
            }
            jVar.f1131I = Boolean.valueOf(z5);
        }
        h hVar = (h) this.f1133n.get(i6);
        textView.setText(hVar.f1124b);
        jVar.f1129G.setImageBitmap(hVar.f1126d);
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        return new j(this, Up.g(viewGroup, R.layout.item_add_adapter, viewGroup, false));
    }

    public final void s(int i6, h hVar) {
        ArrayList arrayList = this.f1133n;
        int max = Math.max(0, Math.min(i6, arrayList.size()));
        arrayList.add(max, hVar);
        this.f23586k.e(max, 1);
    }

    public final void t(Context context) {
        int i6;
        int i7;
        int i8;
        if (this.f1137r && this.f1138s == this.f1134o) {
            return;
        }
        boolean z5 = this.f1134o;
        if (z5) {
            i6 = R.drawable.item_color_anim_dark;
        } else {
            i6 = R.drawable.item_color_anim;
        }
        this.f1139t = i6;
        if (z5) {
            i7 = R.color.weather_config_text_primary_dark;
        } else {
            i7 = R.color.weather_config_text_primary_light;
        }
        this.f1140u = android.support.v4.media.session.i.l(context, i7);
        if (this.f1134o) {
            i8 = R.color.weather_config_divider_dark;
        } else {
            i8 = R.color.weather_config_divider_light;
        }
        this.f1141v = android.support.v4.media.session.i.l(context, i8);
        this.f1138s = this.f1134o;
        this.f1137r = true;
    }

    public final int u(int i6) {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f1133n;
            if (i7 < arrayList.size()) {
                h hVar = (h) arrayList.get(i7);
                if (hVar != null && hVar.f1123a > i6) {
                    return i7;
                }
                i7++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void v(boolean z5) {
        if (this.f1134o != z5) {
            this.f1134o = z5;
            this.f1137r = false;
            f();
        }
    }
}
