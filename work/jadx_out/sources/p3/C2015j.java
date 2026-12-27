package p3;

import B3.w;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import r0.AbstractC2049D;
import r0.e0;
import r0.j0;
import r3.C2094b;

/* renamed from: p3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2015j extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f23457n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f23458o;

    /* renamed from: p, reason: collision with root package name */
    public int f23459p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f23460q = -1;

    /* renamed from: r, reason: collision with root package name */
    public int f23461r = -1;

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC2014i f23462s;

    public C2015j(ArrayList arrayList, boolean z5) {
        this.f23457n = arrayList;
        this.f23458o = z5;
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        ArrayList arrayList = this.f23457n;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // r0.AbstractC2049D
    public final int e(int i6) {
        ArrayList arrayList = this.f23457n;
        if (arrayList != null) {
            return ((C2094b) arrayList.get(i6)).f23907d;
        }
        return 0;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        int i7;
        int i8;
        int i9;
        j0 j0Var;
        C2013h c2013h = (C2013h) e0Var;
        C2094b c2094b = (C2094b) this.f23457n.get(i6);
        ImageView imageView = c2013h.f23455E;
        Context applicationContext = imageView.getContext().getApplicationContext();
        if (this.f23459p <= 0) {
            float f6 = applicationContext.getResources().getDisplayMetrics().widthPixels;
            this.f23459p = Math.max(180, (int) (0.44f * f6));
            this.f23460q = Math.max(320, (int) (f6 * 0.88f));
            this.f23461r = this.f23459p;
        }
        int i10 = c2094b.f23907d;
        int i11 = c2094b.f23904a;
        if (i10 == 0) {
            i7 = this.f23459p;
        } else {
            i7 = this.f23460q;
        }
        if (i10 == 0) {
            i8 = this.f23459p;
        } else {
            i8 = this.f23461r;
        }
        try {
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.g(applicationContext).r(Integer.valueOf(i11)).x(i7, i8)).e()).F(true)).i(Z0.k.f4259c)).k()).S(imageView);
        } catch (Throwable unused) {
            imageView.setImageResource(i11);
        }
        String str = c2094b.f23905b;
        TextView textView = c2013h.f23456F;
        textView.setText(str);
        if (this.f23458o) {
            i9 = -1;
        } else {
            i9 = -16777216;
        }
        textView.setTextColor(i9);
        int i12 = c2094b.f23907d % 10;
        View view = c2013h.f23681k;
        if (i12 >= 1 && (j0Var = (j0) view.getLayoutParams()) != null && !j0Var.f23763f) {
            j0Var.f23763f = true;
        }
        view.setOnClickListener(new w(14, this, c2013h));
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        if (i6 == 0) {
            return new C2013h(Up.g(viewGroup, R.layout.left_page_sliding_up_widget_item_square, viewGroup, false));
        }
        return new C2013h(Up.g(viewGroup, R.layout.left_page_sliding_up_widget_item_full, viewGroup, false));
    }

    @Override // r0.AbstractC2049D
    public final void q(e0 e0Var) {
        C2013h c2013h = (C2013h) e0Var;
        try {
            com.bumptech.glide.c.g(c2013h.f23455E.getContext().getApplicationContext()).n(c2013h.f23455E);
        } catch (Throwable unused) {
        }
        c2013h.f23455E.setImageDrawable(null);
    }
}
