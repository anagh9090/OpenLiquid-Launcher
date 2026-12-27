package p3;

import android.content.Context;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.RoundedImageView;
import java.util.ArrayList;
import r0.AbstractC2049D;
import r0.e0;
import r3.C2095c;

/* renamed from: p3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2017l extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f23464n;

    /* renamed from: o, reason: collision with root package name */
    public int f23465o = -1;

    public C2017l(ArrayList arrayList) {
        this.f23464n = arrayList;
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        ArrayList arrayList = this.f23464n;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        C2095c c2095c;
        boolean z5;
        int i7;
        String str;
        C2016k c2016k = (C2016k) e0Var;
        ArrayList arrayList = this.f23464n;
        if (arrayList != null && i6 >= 0 && i6 < arrayList.size()) {
            c2095c = (C2095c) arrayList.get(i6);
        } else {
            c2095c = null;
        }
        if (c2095c != null) {
            int i8 = c2095c.f23908a;
            if (c2095c.f23909b % 10 == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            RoundedImageView roundedImageView = c2016k.f23463E;
            ViewGroup.LayoutParams layoutParams = roundedImageView.getLayoutParams();
            if (layoutParams instanceof androidx.constraintlayout.widget.d) {
                androidx.constraintlayout.widget.d dVar = (androidx.constraintlayout.widget.d) layoutParams;
                if (z5) {
                    str = "2:1";
                } else {
                    str = "1:1";
                }
                if (!str.equals(dVar.f5623G)) {
                    dVar.f5623G = str;
                    roundedImageView.setLayoutParams(dVar);
                }
            }
            Context applicationContext = roundedImageView.getContext().getApplicationContext();
            if (this.f23465o <= 0) {
                this.f23465o = Math.max(320, (int) (applicationContext.getResources().getDisplayMetrics().widthPixels * 0.85f));
            }
            int i9 = this.f23465o;
            if (z5) {
                i7 = Math.max(160, i9 / 2);
            } else {
                i7 = i9;
            }
            try {
                ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.g(applicationContext).r(Integer.valueOf(i8)).x(i9, i7)).n()).F(true)).i(Z0.k.f4259c)).k()).S(roundedImageView);
            } catch (Throwable unused) {
                roundedImageView.setImageResource(i8);
            }
        }
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        return new C2016k(Up.g(viewGroup, R.layout.widgets_app_style_item, viewGroup, false));
    }

    @Override // r0.AbstractC2049D
    public final void q(e0 e0Var) {
        C2016k c2016k = (C2016k) e0Var;
        try {
            com.bumptech.glide.c.g(c2016k.f23463E.getContext().getApplicationContext()).n(c2016k.f23463E);
        } catch (Throwable unused) {
        }
        c2016k.f23463E.setImageDrawable(null);
    }
}
