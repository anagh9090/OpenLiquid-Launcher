package E3;

import android.content.Context;
import android.content.res.ColorStateList;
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
public final class n extends AbstractC2049D implements F3.b {

    /* renamed from: n, reason: collision with root package name */
    public final F3.d f1149n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f1150o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f1151p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1152q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f1153r = true;

    /* renamed from: s, reason: collision with root package name */
    public l f1154s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1155t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f1156u;

    /* renamed from: v, reason: collision with root package name */
    public int f1157v;

    /* renamed from: w, reason: collision with root package name */
    public int f1158w;

    /* renamed from: x, reason: collision with root package name */
    public int f1159x;

    /* renamed from: y, reason: collision with root package name */
    public ColorStateList f1160y;

    public n(F3.d dVar, ArrayList arrayList, boolean z5) {
        this.f1150o = z5;
        this.f1149n = dVar;
        this.f1151p = arrayList == null ? new ArrayList() : arrayList;
    }

    @Override // F3.b
    public final void a(int i6) {
        ArrayList arrayList = this.f1151p;
        if (i6 >= 0) {
            try {
                if (i6 < arrayList.size()) {
                    h hVar = (h) arrayList.get(i6);
                    l lVar = this.f1154s;
                    if (lVar != null) {
                        lVar.j(hVar.f1123a, hVar.f1124b, hVar.f1125c, hVar.f1126d);
                    }
                    if (this.f1153r) {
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
        ArrayList arrayList = this.f1151p;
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
        l lVar = this.f1154s;
        if (lVar != null) {
            lVar.e();
        }
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f1151p.size();
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        m mVar = (m) e0Var;
        t(mVar.f23681k.getContext());
        boolean z5 = this.f1152q;
        Boolean bool = mVar.f1147J;
        TextView textView = mVar.f1143F;
        if (bool == null || bool.booleanValue() != z5) {
            n nVar = mVar.f1148K;
            mVar.f1142E.setBackgroundResource(nVar.f1157v);
            textView.setTextColor(nVar.f1158w);
            android.support.v4.media.session.i.H(mVar.f1145H, nVar.f1160y);
            View view = mVar.f1146I;
            if (view != null) {
                view.setBackgroundColor(nVar.f1159x);
            }
            mVar.f1147J = Boolean.valueOf(z5);
        }
        h hVar = (h) this.f1151p.get(i6);
        textView.setText(hVar.f1124b);
        mVar.f1144G.setImageBitmap(hVar.f1126d);
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        return new m(this, Up.g(viewGroup, R.layout.item_delete_adapter, viewGroup, false));
    }

    public final void s(int i6, h hVar) {
        ArrayList arrayList = this.f1151p;
        int max = Math.max(0, Math.min(i6, arrayList.size()));
        arrayList.add(max, hVar);
        this.f23586k.e(max, 1);
    }

    public final void t(Context context) {
        int i6;
        int i7;
        int i8;
        int i9;
        if (this.f1155t && this.f1156u == this.f1152q) {
            return;
        }
        boolean z5 = this.f1152q;
        if (z5) {
            i6 = R.drawable.item_color_anim_dark;
        } else {
            i6 = R.drawable.item_color_anim;
        }
        this.f1157v = i6;
        if (z5) {
            i7 = R.color.weather_config_text_primary_dark;
        } else {
            i7 = R.color.weather_config_text_primary_light;
        }
        this.f1158w = android.support.v4.media.session.i.l(context, i7);
        if (this.f1152q) {
            i8 = R.color.weather_config_text_secondary_dark;
        } else {
            i8 = R.color.textlight;
        }
        this.f1160y = ColorStateList.valueOf(android.support.v4.media.session.i.l(context, i8));
        if (this.f1152q) {
            i9 = R.color.weather_config_divider_dark;
        } else {
            i9 = R.color.weather_config_divider_light;
        }
        this.f1159x = android.support.v4.media.session.i.l(context, i9);
        this.f1156u = this.f1152q;
        this.f1155t = true;
    }

    public final void u(boolean z5) {
        if (this.f1152q != z5) {
            this.f1152q = z5;
            this.f1155t = false;
            f();
        }
    }
}
