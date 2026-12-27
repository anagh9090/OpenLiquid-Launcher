package E3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcherios.activity.AppsLibraryCategoryActivity;
import java.util.ArrayList;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class b extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public AppsLibraryCategoryActivity f1092n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f1093o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1094p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1095q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f1096r;

    /* renamed from: s, reason: collision with root package name */
    public int f1097s;

    /* renamed from: t, reason: collision with root package name */
    public int f1098t;

    /* renamed from: u, reason: collision with root package name */
    public int f1099u;

    /* renamed from: v, reason: collision with root package name */
    public int f1100v;

    @Override // r0.AbstractC2049D
    public final int c() {
        ArrayList arrayList = this.f1093o;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        String string;
        a aVar = (a) e0Var;
        View view = aVar.f23681k;
        try {
            s(view.getContext());
            a.F(aVar, this.f1094p);
            J3.a aVar2 = (J3.a) this.f1093o.get(i6);
            aVar.f1086E.setText(aVar2.f1795c);
            aVar.f1087F.setImageBitmap(aVar2.f1794b);
            TextViewCustomFont textViewCustomFont = aVar.f1088G;
            Resources resources = view.getResources();
            switch (aVar2.e) {
                case 1:
                    string = resources.getString(R.string.game);
                    break;
                case 2:
                    string = resources.getString(R.string.audio);
                    break;
                case 3:
                    string = resources.getString(R.string.video);
                    break;
                case 4:
                    string = resources.getString(R.string.image);
                    break;
                case 5:
                    string = resources.getString(R.string.social);
                    break;
                case 6:
                    string = resources.getString(R.string.news);
                    break;
                case 7:
                    string = resources.getString(R.string.maps);
                    break;
                case 8:
                    string = resources.getString(R.string.productivity);
                    break;
                case 9:
                default:
                    string = resources.getString(R.string.other);
                    break;
                case 10:
                    string = resources.getString(R.string.shopping_finance);
                    break;
                case 11:
                    string = resources.getString(R.string.health_fitness);
                    break;
                case 12:
                    string = resources.getString(R.string.education);
                    break;
            }
            textViewCustomFont.setText(string);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        return new a(this, Up.g(viewGroup, R.layout.item_change_category, viewGroup, false));
    }

    public final void s(Context context) {
        int i6;
        int i7;
        int i8;
        int i9;
        if (this.f1095q && this.f1096r == this.f1094p) {
            return;
        }
        boolean z5 = this.f1094p;
        if (z5) {
            i6 = R.drawable.item_press_state_dark;
        } else {
            i6 = R.drawable.item_press_state;
        }
        this.f1097s = i6;
        if (z5) {
            i7 = R.color.weather_config_text_primary_dark;
        } else {
            i7 = R.color.weather_config_text_primary_light;
        }
        this.f1098t = android.support.v4.media.session.i.l(context, i7);
        if (this.f1094p) {
            i8 = R.color.weather_config_text_secondary_dark;
        } else {
            i8 = R.color.weather_config_text_secondary_light;
        }
        this.f1099u = android.support.v4.media.session.i.l(context, i8);
        if (this.f1094p) {
            i9 = R.color.weather_config_divider_dark;
        } else {
            i9 = R.color.weather_config_divider_light;
        }
        this.f1100v = android.support.v4.media.session.i.l(context, i9);
        this.f1096r = this.f1094p;
        this.f1095q = true;
    }
}
