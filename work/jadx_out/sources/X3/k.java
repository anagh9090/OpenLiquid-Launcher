package X3;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.leftpage.widgets.C1609l;
import java.util.ArrayList;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class k extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final LayoutInflater f4080n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f4081o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public boolean f4082p = false;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f4083q = true;

    public k(Context context) {
        this.f4080n = LayoutInflater.from(context);
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        ArrayList arrayList = this.f4081o;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        int i7;
        j jVar = (j) e0Var;
        C1609l c1609l = (C1609l) this.f4081o.get(i6);
        String str = c1609l.f18902a;
        TextView textView = jVar.f4077E;
        textView.setText(str);
        String str2 = c1609l.f18903b;
        TextView textView2 = jVar.f4078F;
        textView2.setText(str2);
        jVar.f4079G.setImageResource(c1609l.f18904c);
        boolean z5 = this.f4083q;
        int i8 = -16777216;
        if (z5) {
            i7 = -1;
        } else {
            i7 = -16777216;
        }
        textView.setTextColor(i7);
        if (z5) {
            i8 = -1;
        }
        textView2.setTextColor(i8);
        if (i6 == 0) {
            textView.setTypeface(null, 1);
            textView2.setTypeface(null, 1);
        }
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        return new j(this, this.f4080n.inflate(R.layout.recycler_hour_forecast, viewGroup, false));
    }

    public final void s(ArrayList arrayList, boolean z5) {
        int size;
        ArrayList arrayList2 = this.f4081o;
        if (arrayList2 != null && this.f4082p == z5 && (size = arrayList2.size()) == arrayList.size()) {
            for (int i6 = 0; i6 < size; i6++) {
                C1609l c1609l = (C1609l) arrayList2.get(i6);
                C1609l c1609l2 = (C1609l) arrayList.get(i6);
                if (c1609l == c1609l2 || (c1609l != null && c1609l2 != null && c1609l.f18904c == c1609l2.f18904c && TextUtils.equals(c1609l.f18902a, c1609l2.f18902a) && TextUtils.equals(c1609l.f18903b, c1609l2.f18903b))) {
                }
            }
            return;
        }
        this.f4082p = z5;
        if (this.f4081o == null) {
            this.f4081o = new ArrayList();
        }
        this.f4081o.clear();
        this.f4081o.addAll(arrayList);
        arrayList.toString();
        f();
    }
}
