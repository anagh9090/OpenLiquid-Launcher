package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import java.util.ArrayList;
import java.util.Locale;
import r0.AbstractC2049D;
import r0.C2058M;

/* loaded from: classes.dex */
public final class l0 extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final Context f18905n;

    /* renamed from: o, reason: collision with root package name */
    public final String f18906o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f18907p;

    /* renamed from: q, reason: collision with root package name */
    public final com.luutinhit.launcher6.appslibrary.m f18908q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f18909r = new ArrayList();

    public l0(Context context, String str, boolean z5, com.luutinhit.launcher6.appslibrary.m mVar) {
        this.f18905n = context;
        this.f18906o = str;
        this.f18907p = z5;
        this.f18908q = mVar;
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f18909r.size();
    }

    @Override // r0.AbstractC2049D
    public final void j(r0.e0 e0Var, int i6) {
        D3.q qVar = (D3.q) this.f18909r.get(i6);
        boolean equalsIgnoreCase = qVar.f947c.equalsIgnoreCase(this.f18906o);
        boolean z5 = this.f18907p;
        SmoothButton smoothButton = ((k0) e0Var).f18901E;
        com.bumptech.glide.d.Z(smoothButton, equalsIgnoreCase, z5);
        String str = qVar.f946b;
        if (equalsIgnoreCase) {
            str = this.f18905n.getString(R.string.smooth_dialog_choice_selected_format, str);
        }
        smoothButton.setText(str);
        smoothButton.setOnClickListener(new B3.w(11, this, qVar));
    }

    @Override // r0.AbstractC2049D
    public final r0.e0 l(ViewGroup viewGroup, int i6) {
        Context context = this.f18905n;
        SmoothButton smoothButton = new SmoothButton(context, null);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_height);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_padding_horizontal);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_spacing);
        C2058M c2058m = new C2058M(-1, dimensionPixelSize);
        ((ViewGroup.MarginLayoutParams) c2058m).bottomMargin = dimensionPixelSize3;
        smoothButton.setLayoutParams(c2058m);
        smoothButton.setGravity(8388627);
        smoothButton.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
        smoothButton.setSingleLine(true);
        smoothButton.setEllipsize(TextUtils.TruncateAt.END);
        smoothButton.setTextSize(13.5f);
        smoothButton.setRoundRadius(context.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_radius));
        return new k0(smoothButton);
    }

    public final void s(String str, ArrayList arrayList) {
        ArrayList arrayList2 = this.f18909r;
        arrayList2.clear();
        String lowerCase = str.trim().toLowerCase(Locale.ROOT);
        if (TextUtils.isEmpty(lowerCase)) {
            arrayList2.addAll(arrayList);
        } else {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                D3.q qVar = (D3.q) obj;
                String str2 = qVar.f946b;
                Locale locale = Locale.ROOT;
                if (str2.toLowerCase(locale).contains(lowerCase) || qVar.f947c.toLowerCase(locale).contains(lowerCase) || qVar.f945a.toLowerCase(locale).contains(lowerCase)) {
                    arrayList2.add(qVar);
                }
            }
        }
        f();
    }
}
