package X3;

import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.leftpage.widgets.C1607j;
import com.luutinhit.launcher6.widget.SwipeMenuLayout;
import com.luutinhit.weather.WeatherCitiesActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class e extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public SparseArray f4063n;

    /* renamed from: o, reason: collision with root package name */
    public LayoutInflater f4064o;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f4065p;

    /* renamed from: q, reason: collision with root package name */
    public WeatherCitiesActivity f4066q;

    /* renamed from: r, reason: collision with root package name */
    public WeatherCitiesActivity f4067r;

    @Override // r0.AbstractC2049D
    public final int c() {
        int size;
        int size2 = this.f4063n.size();
        ArrayList arrayList = this.f4065p;
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        return size + size2;
    }

    @Override // r0.AbstractC2049D
    public final int e(int i6) {
        int size;
        int i7 = 0;
        if (this.f4063n.size() > 0) {
            ArrayList arrayList = this.f4065p;
            if (arrayList == null) {
                size = 0;
            } else {
                size = arrayList.size();
            }
            if (i6 >= size) {
                SparseArray sparseArray = this.f4063n;
                ArrayList arrayList2 = this.f4065p;
                if (arrayList2 != null) {
                    i7 = arrayList2.size();
                }
                return sparseArray.keyAt(i6 - i7);
            }
        }
        return 0;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        int size;
        c cVar = (c) e0Var;
        if (this.f4063n.size() > 0) {
            ArrayList arrayList = this.f4065p;
            if (arrayList == null) {
                size = 0;
            } else {
                size = arrayList.size();
            }
            if (i6 >= size) {
                return;
            }
        }
        C1607j c1607j = (C1607j) this.f4065p.get(i6);
        d dVar = (d) cVar;
        if (c1607j.f18894d.equals("0")) {
            dVar.f4057E.setSwipeEnable(false);
        }
        dVar.f4060H.setText(c1607j.f18891a);
        dVar.f4061I.setText(c1607j.f18892b);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        simpleDateFormat.setTimeZone(c1607j.f18893c);
        dVar.f4059G.setText(simpleDateFormat.format(new Date(System.currentTimeMillis())));
        if (this.f4066q != null) {
            dVar.f4058F.setOnClickListener(new a(this, cVar));
        }
        if (this.f4067r != null) {
            dVar.f4062J.setOnClickListener(new b(this, cVar));
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [r0.e0, X3.d] */
    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        if (this.f4063n.size() > 0) {
            SparseArray sparseArray = this.f4063n;
            if (sparseArray.get(i6) != null) {
                return new e0((View) sparseArray.get(i6));
            }
        }
        View inflate = this.f4064o.inflate(R.layout.recycler_weather_city, viewGroup, false);
        ?? e0Var = new e0(inflate);
        e0Var.f4057E = (SwipeMenuLayout) inflate.findViewById(R.id.swipe_out);
        e0Var.f4058F = (RelativeLayout) inflate.findViewById(R.id.item_visible);
        e0Var.f4059G = (TextView) inflate.findViewById(R.id.local_time);
        e0Var.f4060H = (TextView) inflate.findViewById(R.id.local_city);
        e0Var.f4061I = (TextView) inflate.findViewById(R.id.local_temperature);
        e0Var.f4062J = (TextView) inflate.findViewById(R.id.item_delete);
        return e0Var;
    }
}
