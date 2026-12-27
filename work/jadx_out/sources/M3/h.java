package M3;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.bumptech.glide.l;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class h extends AbstractC2049D implements Filterable {

    /* renamed from: n, reason: collision with root package name */
    public final int f2145n;

    /* renamed from: p, reason: collision with root package name */
    public final o1.e f2147p;

    /* renamed from: q, reason: collision with root package name */
    public volatile ArrayList f2148q;

    /* renamed from: r, reason: collision with root package name */
    public L3.a f2149r;

    /* renamed from: s, reason: collision with root package name */
    public L3.a f2150s;

    /* renamed from: t, reason: collision with root package name */
    public L3.a f2151t;

    /* renamed from: u, reason: collision with root package name */
    public L3.a f2152u;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f2146o = new ArrayList(8);

    /* renamed from: v, reason: collision with root package name */
    public final d f2153v = new d(this, 0);

    public h(Context context, ArrayList arrayList, int i6) {
        this.f2148q = arrayList;
        this.f2145n = i6;
        int i7 = (int) ((context.getResources().getDisplayMetrics().density * 40.0f) + 0.5f);
        this.f2147p = (o1.e) ((o1.e) ((o1.e) new o1.a().x(i7, i7)).k()).i(Z0.k.f4259c);
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f2146o.size();
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        return this.f2153v;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        float f6;
        g gVar = (g) e0Var;
        N3.a aVar = (N3.a) this.f2146o.get(i6);
        gVar.f23681k.setTag(aVar);
        gVar.f2141G.setText(aVar.f2185b);
        gVar.f2140F.setText(aVar.g);
        ImageView imageView = gVar.f2139E;
        Uri uri = aVar.f2187d;
        if (uri != null) {
            ((l) com.bumptech.glide.c.h(imageView).q(uri).a(gVar.f2144J.f2147p).E(new r1.d(Long.valueOf(aVar.e)))).S(imageView);
        } else {
            com.bumptech.glide.c.h(imageView).n(imageView);
            imageView.setImageDrawable(null);
        }
        boolean isEmpty = aVar.f2186c.isEmpty();
        boolean z5 = !isEmpty;
        ImageButton imageButton = gVar.f2142H;
        imageButton.setEnabled(z5);
        ImageButton imageButton2 = gVar.f2143I;
        imageButton2.setEnabled(z5);
        float f7 = 0.35f;
        if (!isEmpty) {
            f6 = 1.0f;
        } else {
            f6 = 0.35f;
        }
        imageButton.setAlpha(f6);
        if (!isEmpty) {
            f7 = 1.0f;
        }
        imageButton2.setAlpha(f7);
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        View g = Up.g(viewGroup, R.layout.search_contact_item, viewGroup, false);
        int paddingTop = g.getPaddingTop();
        int paddingBottom = g.getPaddingBottom();
        int i7 = this.f2145n;
        g.setPaddingRelative(i7, paddingTop, i7, paddingBottom);
        return new g(this, g);
    }

    @Override // r0.AbstractC2049D
    public final void q(e0 e0Var) {
        ImageView imageView = ((g) e0Var).f2139E;
        com.bumptech.glide.c.h(imageView).n(imageView);
    }
}
